#!/usr/bin/env python3
"""Make the CurseForge form of the pack, holding links and no mod files.

    python3 pack/curseforge.py export       writes Beyond-The-Truth-<version>.zip
    python3 pack/curseforge.py numbers      after adding or updating a mod

The pack's entries point at Modrinth. CurseForge needs its own project and file
numbers, or packwiz copies the mod file into the zip. The numbers are kept in
curseforge.toml, not in the entries: with two sources in one entry,
`packwiz update` changes one and leaves the other behind.

Needs Python 3.11 or newer and packwiz.
"""

import argparse
import hashlib
import shutil
import subprocess
import sys
import tempfile
import tomllib
import zipfile
from pathlib import Path

PACK = Path(__file__).resolve().parent
NUMBERS = PACK / "curseforge.toml"
PACKWIZ = shutil.which("packwiz") or str(Path.home() / "go/bin/packwiz")


def toml(path):
    return tomllib.loads(path.read_text(encoding="utf-8"))


def entries():
    """The pack's mods: {entry name: its settings}."""
    return {p.name.removesuffix(".pw.toml"): toml(p) for p in sorted((PACK / "mods").glob("*.pw.toml"))}


def packwiz(folder, *words):
    done = subprocess.run([PACKWIZ, *words], cwd=folder, capture_output=True, text=True)
    if done.returncode:
        raise SystemExit(f"packwiz {' '.join(words)} failed:\n{done.stdout}{done.stderr}")
    return done.stdout


def numbers(work):
    """Ask CurseForge which of its files are identical to ours, and write curseforge.toml."""
    jars = work / "mods"
    jars.mkdir()
    for side in ("client", "server"):
        subprocess.run([sys.executable, PACK / "sync-mods.py", work / side, "--side", side],
                       check=True, stdout=subprocess.DEVNULL)
        for jar in (work / side / "mods").glob("*.jar"):
            shutil.copy(jar, jars / jar.name)
    ours = {hashlib.sha1((jars / m["filename"]).read_bytes()).hexdigest(): name
            for name, m in entries().items()}

    shutil.copy(PACK / "pack.toml", work / "pack.toml")
    (work / "index.toml").write_text('hash-format = "sha256"\n', encoding="utf-8")
    packwiz(work, "curseforge", "detect")  # replaces each jar it knows with an entry

    found = {}
    for path in jars.glob("*.pw.toml"):
        theirs = toml(path)
        if theirs["download"]["hash-format"] == "sha1" and theirs["download"]["hash"] in ours:
            found[ours[theirs["download"]["hash"]]] = theirs["update"]["curseforge"]

    mods = entries()
    text = ["# CurseForge's numbers for each mod. Written by `curseforge.py numbers`; do not edit.",
            "# sha512 is the file they were matched to, so that a changed mod is noticed."]
    for name in sorted(found):
        text += ["", f"[{name}]", f"project-id = {found[name]['project-id']}",
                 f"file-id = {found[name]['file-id']}", f'sha512 = "{mods[name]["download"]["hash"]}"']
    NUMBERS.write_text("\n".join(text) + "\n", encoding="utf-8")
    print(f"{len(found)} of {len(mods)} mods have an identical file on CurseForge")
    missing = sorted(set(mods) - set(found))
    if missing:
        raise SystemExit("not found there: " + ", ".join(missing))


def export(work):
    # An entry added with `packwiz curseforge add` has its numbers already.
    mods = {n: m for n, m in entries().items() if "curseforge" not in m.get("update", {})}
    known = toml(NUMBERS)
    stale = [n for n, m in mods.items() if known.get(n, {}).get("sha512") != m["download"]["hash"]]
    if stale:
        raise SystemExit("no up to date CurseForge numbers for: " + ", ".join(stale)
                         + "\nrun: python3 pack/curseforge.py numbers")

    copy = work / "pack"
    shutil.copytree(PACK, copy, ignore=shutil.ignore_patterns("*.jar", "*.zip", "*.mrpack", "__pycache__"))
    for name in mods:
        with (copy / "mods" / f"{name}.pw.toml").open("a", encoding="utf-8") as entry:
            entry.write(f"\n[update.curseforge]\nfile-id = {known[name]['file-id']}\n"
                        f"project-id = {known[name]['project-id']}\n")
    packwiz(copy, "refresh")
    target = PACK / f"Beyond-The-Truth-{toml(PACK / 'pack.toml')['version']}.zip"
    made = work / target.name
    packwiz(copy, "curseforge", "export", "-o", str(made))

    with zipfile.ZipFile(made) as archive:
        jars = [n for n in archive.namelist() if n.endswith(".jar")]
    if jars:
        raise SystemExit("not written: the zip would hold mod files: " + ", ".join(jars))
    shutil.move(made, target)
    print(f"wrote {target}")


def main():
    parser = argparse.ArgumentParser(description=__doc__.split("\n")[0])
    parser.add_argument("action", choices=("export", "numbers"))
    args = parser.parse_args()
    with tempfile.TemporaryDirectory(prefix="btt-curseforge-") as work:
        (export if args.action == "export" else numbers)(Path(work))


if __name__ == "__main__":
    main()
