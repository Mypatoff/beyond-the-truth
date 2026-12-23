#!/usr/bin/env python3
"""Set up the dedicated server in a folder.

    python3 pack/setup-server.py ~/btt-server --mod beyondthetruth-0.1.0.jar

It puts there NeoForge (the version in pack.toml), the pack's server mods and
our mod. Run it again to update; the world and settings are left alone. It does
not accept Minecraft's EULA: that is for the person who runs the server.
Needs Python 3.11 or newer and Java 21.
"""

import argparse
import hashlib
import os
import shutil
import subprocess
import sys
import tomllib
import urllib.request
from pathlib import Path

PACK = Path(__file__).resolve().parent
BUILT = PACK.parent / "mod" / "build" / "libs"  # where ./gradlew build leaves our mod
MAVEN = "https://maven.neoforged.net/releases/net/neoforged/neoforge"
MEMORY = "-Xmx4G"


def find_java(asked):
    """The path of a Java 21 program. Minecraft 1.21.1 is made for that version."""
    home = os.environ.get("JAVA_HOME")
    candidates = [asked] if asked else [
        home and f"{home}/bin/java",
        "/usr/lib/jvm/java-21-openjdk/bin/java",
        shutil.which("java"),
    ]
    for java in candidates:
        if java and Path(java).is_file():
            version = subprocess.run([java, "-version"], capture_output=True, text=True).stderr
            if 'version "21' in version:
                return Path(java).resolve()
    raise SystemExit("Java 21 not found. Point at it with --java /path/to/bin/java")


def find_mod(asked):
    """Our mod's file: the one named, or the one the last build made."""
    found = [asked] if asked else sorted(BUILT.glob("beyondthetruth-*.jar"))
    if len(found) != 1 or not found[0].is_file():
        raise SystemExit("Say which mod file to use with --mod, "
                         "or build exactly one with ./gradlew build in mod/.")
    return found[0].resolve()


def fetch(url):
    request = urllib.request.Request(url, headers={"User-Agent": "server-setup/1.0"})
    with urllib.request.urlopen(request, timeout=120) as response:
        return response.read()


def install_neoforge(server, java, version):
    installed = server / "libraries" / "net" / "neoforged" / "neoforge" / version
    if (installed / "unix_args.txt").is_file():
        print(f"NeoForge {version} is already there")
        return
    name = f"neoforge-{version}-installer.jar"
    print(f"downloading {name}")
    data = fetch(f"{MAVEN}/{version}/{name}")
    expected = fetch(f"{MAVEN}/{version}/{name}.sha256").decode().strip()
    if hashlib.sha256(data).hexdigest() != expected:
        raise SystemExit(f"{name}: the download does not match NeoForge's checksum")
    installer = server / name
    installer.write_bytes(data)
    subprocess.run([java, "-jar", name, "--installServer"], cwd=server, check=True)
    installer.unlink()


def set_memory(server):
    """Add a memory limit to user_jvm_args.txt, unless one is set already."""
    file = server / "user_jvm_args.txt"
    text = file.read_text(encoding="utf-8") if file.is_file() else ""
    if not any(line.strip().startswith("-Xmx") for line in text.splitlines()):
        file.write_text(f"{text.rstrip()}\n{MEMORY}\n".lstrip(), encoding="utf-8")


def main():
    parser = argparse.ArgumentParser(description=__doc__.split("\n")[0])
    parser.add_argument("server_dir", type=Path)
    parser.add_argument("--mod", type=Path, help="our mod's .jar")
    parser.add_argument("--java", help="a Java 21 program")
    args = parser.parse_args()

    # Check what can fail before anything is downloaded.
    java = find_java(args.java)
    mod = find_mod(args.mod)
    version = tomllib.loads((PACK / "pack.toml").read_text(encoding="utf-8"))["versions"]["neoforge"]

    server = args.server_dir.resolve()
    server.mkdir(parents=True, exist_ok=True)
    install_neoforge(server, java, version)
    subprocess.run([sys.executable, PACK / "sync-mods.py", server, "--side", "server"], check=True)

    for old in (server / "mods").glob("beyondthetruth-*.jar"):
        old.unlink()
    shutil.copy(mod, server / "mods" / mod.name)
    set_memory(server)

    print(f"""
The server is ready in {server}. Start it with:

    cd {server}
    PATH="{java.parent}:$PATH" ./run.sh

The first start stops and writes eula.txt. Read https://aka.ms/MinecraftEULA and,
if you accept it, change eula=false to eula=true yourself. Then start it again.""")


if __name__ == "__main__":
    main()
