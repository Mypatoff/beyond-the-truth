#!/usr/bin/env python3
"""Measure the pack and our mod on this computer (Linux).

    python3 pack/bench/run.py                 all three runs, one after another
    python3 pack/bench/run.py --only pack     one of: pack, hosting, without

The runs are: the pack as it is; the same while hosting a second player; and
without the performance mods, to see what they are worth. All three take about
25 minutes. The game opens full screen and plays by itself, so start it when you
are leaving the computer: plug it in and keep the lid open. It keeps the screen
from blanking or locking until it finishes. It works on a temporary copy of
mod/, so nothing in the project changes. While the second-player run lasts, its
test world is open to your local network without a password check.
"""

import argparse
import ctypes
import ctypes.util
import os
import shutil
import signal
import socket
import subprocess
import sys
import tempfile
import time
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
PORT = 25599  # the same number as in Bench.java
RUNS = {"pack": {}, "hosting": {"guest": True}, "without": {"without_performance_mods": True}}
PERFORMANCE_MODS = ("sodium", "lithium", "ferritecore", "modernfix", "ImmediatelyFast", "entityculling")


def prepare(work, role, args):
    """Copy the mod project, add the measuring class and the pack's mods."""
    shutil.rmtree(work, ignore_errors=True)
    shutil.copytree(ROOT / "mod", work, ignore=shutil.ignore_patterns("run", "build", ".gradle"))
    source = work / "src/main/java/bench"
    source.mkdir(parents=True)
    shutil.copy(ROOT / "pack/bench/Bench.java", source)

    heap = args.heap if role == "host" else "2G"
    lines = ["", "neoForge.runs.client {",
             f"    jvmArgument '-Xmx{heap}'",
             f"    systemProperty 'bench.role', '{role}'",
             f"    systemProperty 'bench.expectGuest', '{str(args.guest).lower()}'"]
    if role == "guest":
        for word in ("--username", "Dev2", "--width", "480", "--height", "270"):
            lines.append(f"    programArgument '{word}'")
    with (work / "build.gradle").open("a", encoding="utf-8") as build:
        build.write("\n".join(lines + ["}", ""]))

    run = work / "run"
    subprocess.run([sys.executable, ROOT / "pack/sync-mods.py", run], check=True, stdout=subprocess.DEVNULL)
    if args.without_performance_mods:
        for jar in (run / "mods").glob("*.jar"):
            if jar.name.startswith(PERFORMANCE_MODS):
                jar.unlink()

    options = {"onboardAccessibility": "false", "skipMultiplayerWarning": "true", "joinedFirstServer": "true",
               "tutorialStep": "none", "pauseOnLostFocus": "false", "soundCategory_master": "0.0",
               "enableVsync": "false", "maxFps": "260", "renderDistance": "10",
               "fullscreen": "true"}
    if role == "guest":  # as light as it can be: it shares the computer with the host
        options.update(fullscreen="false", maxFps="10", renderDistance="2")
    if role == "guest":
        # Its window is hidden behind the host's full screen one, and NeoForge's early
        # loading window stalls while hidden, until the host gives up waiting. Do without it.
        (run / "config").mkdir(exist_ok=True)
        (run / "config/fml.toml").write_text("earlyWindowControl = false\n", encoding="utf-8")
    (run / "options.txt").write_text("".join(f"{k}:{v}\n" for k, v in options.items()), encoding="utf-8")


def start(work, log, task="runClient"):
    return subprocess.Popen(["./gradlew", task, "--no-daemon", "--console=plain"], cwd=work,
                            stdout=log.open("w"), stderr=subprocess.STDOUT, start_new_session=True)


def keep_awake():
    """Stop the screen blanking or locking while this script lives. Changes no settings."""
    try:
        x11 = ctypes.CDLL(ctypes.util.find_library("X11"))
        xss = ctypes.CDLL(ctypes.util.find_library("Xss"))
        x11.XOpenDisplay.restype = ctypes.c_void_p
        xss.XScreenSaverSuspend.argtypes = [ctypes.c_void_p, ctypes.c_int]
        x11.XFlush.argtypes = [ctypes.c_void_p]
        display = x11.XOpenDisplay(None)
        if not display:
            raise OSError("no X display")
        xss.XScreenSaverSuspend(display, 1)  # ends by itself when this program does
        x11.XFlush(display)
        return display
    except (OSError, AttributeError, TypeError) as error:
        print(f"WARNING: cannot keep the screen awake ({error}); it may lock during the run")
        return None


def conditions():
    """What else was going on, so that a strange number can be explained."""
    def read(path):
        try:
            return Path(path).read_text().strip()
        except OSError:
            return "?"
    free = next((line.split()[1] for line in read("/proc/meminfo").splitlines()
                 if line.startswith("MemAvailable:")), "0")
    power = [read(p / "online") for p in Path("/sys/class/power_supply").glob("*")
             if read(p / "type") == "Mains"]
    locked = subprocess.run(["pgrep", "-x", "i3lock"], stdout=subprocess.DEVNULL).returncode == 0
    return (f"{time.strftime('%Y-%m-%d %H:%M')} | plugged in: {'yes' if '1' in power else 'NO'} | "
            f"load: {read('/proc/loadavg').split()[0]} | memory free: {int(free) / 1048576:.1f} GB | "
            f"screen locked: {'YES' if locked else 'no'}")


def stop_leftovers(work, processes):
    """Stop what this script started: its process groups, and anything still running inside work."""
    for process in processes:
        if process.poll() is None:
            try:
                process.wait(timeout=30)
            except subprocess.TimeoutExpired:
                os.killpg(process.pid, signal.SIGTERM)
    inside = str(work.resolve()) + os.sep
    for sign in (signal.SIGTERM, signal.SIGKILL):
        found = []
        for proc in Path("/proc").iterdir():
            if not proc.name.isdigit() or int(proc.name) == os.getpid():
                continue
            try:
                if os.readlink(proc / "cwd").startswith(inside):
                    os.kill(int(proc.name), sign)
                    found.append(proc.name)
            except OSError:
                pass  # not ours to read, or already gone
        if not found:
            return
        time.sleep(10)


def port_open():
    with socket.socket() as probe:
        probe.settimeout(1)
        return probe.connect_ex(("127.0.0.1", PORT)) == 0


def results_in(log):
    return [line.split("BENCH ", 1)[1] for line in log.read_text(errors="replace").splitlines() if "BENCH " in line]


def measure(work, guest, say):
    """One run of a prepared folder. True if it got to the end."""
    logs = {"host": work / "host.log", "guest": work / "guest.log"}
    running = {"host": start(work / "host", logs["host"])}
    deadline = time.monotonic() + 900
    shown = 0
    try:
        while True:
            ended = running["host"].poll() is not None
            results = results_in(logs["host"])
            for line in results[shown:]:
                say(line)
            shown = len(results)
            if ended or time.monotonic() > deadline:
                break
            if guest and "guest" not in running and any("waiting for the second player" in r for r in results):
                running["guest"] = start(work / "guest", logs["guest"])
            time.sleep(2)
    finally:
        stop_leftovers(work, running.values())
        if guest:
            say("the test world is closed" if not port_open() else f"WARNING: something still listens on port {PORT}")
    return "done" in results_in(logs["host"])


def interrupted(*_):
    raise KeyboardInterrupt


def main():
    parser = argparse.ArgumentParser(description=__doc__.split("\n")[0])
    parser.add_argument("--only", choices=RUNS, action="append", help="do just this run (may be repeated)")
    parser.add_argument("--heap", default="4G", help="most memory Java may use for objects (default 4G)")
    parser.add_argument("--work", type=Path, help="folder to work in (default: a new temporary one)")
    args = parser.parse_args()
    for sign in (signal.SIGTERM, signal.SIGHUP):
        signal.signal(sign, interrupted)

    work = (args.work or Path(tempfile.mkdtemp(prefix="btt-bench-"))).resolve()
    work.mkdir(parents=True, exist_ok=True)
    report = work / "results.txt"

    def say(line):
        print(line, flush=True)
        with report.open("a", encoding="utf-8") as out:
            out.write(line + "\n")

    # Build everything first, so that no compiling happens while frames are counted.
    chosen = args.only or list(RUNS)
    for name in chosen:
        options = argparse.Namespace(heap=args.heap, guest=False, without_performance_mods=False)
        vars(options).update(RUNS[name])
        for role in ["host", "guest"] if options.guest else ["host"]:
            folder = work / name / role
            prepare(folder, role, options)
            say(f"building {name}/{role}")
            if start(folder, work / name / f"{role}-build.log", "compileJava").wait(timeout=900):
                sys.exit(f"the build failed; see {work / name / f'{role}-build.log'}")

    awake = keep_awake()  # noqa: F841 (the connection must stay open)
    failed = []
    for number, name in enumerate(chosen):
        if number:
            time.sleep(60)  # let the processor cool, so each run starts alike
        say(f"=== {name} === {conditions()}")
        if not measure(work / name, RUNS[name].get("guest", False), say):
            failed.append(name)
            say(f"{name}: did not finish")
    say(f"finished {time.strftime('%H:%M')}")
    print(f"results: {report}")
    if failed:
        sys.exit("did not finish: " + ", ".join(failed))


if __name__ == "__main__":
    # Ask the system not to sleep while we run; this needs no password and ends with us.
    if shutil.which("systemd-inhibit") and "BENCH_INHIBITED" not in os.environ:
        os.environ["BENCH_INHIBITED"] = "1"
        os.execvp("systemd-inhibit", ["systemd-inhibit", "--what=sleep:idle:handle-lid-switch",
                                      "--who=pack/bench", "--why=measuring the game",
                                      sys.executable, *sys.argv])
    main()
