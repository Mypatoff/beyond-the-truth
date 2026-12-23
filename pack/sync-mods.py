#!/usr/bin/env python3
"""Put the pack's mods into a game folder.

    python3 pack/sync-mods.py mod/run                  for playing from the mod project
    python3 pack/sync-mods.py DIR --side server        for a dedicated server

It reads the pack's own list (pack/mods/*.pw.toml), downloads each file into
DIR/mods, checks it, and removes files it put there before that the pack no
longer lists. It leaves every other file alone. Needs Python 3.11 or newer.
"""

import argparse
import hashlib
import tomllib
import urllib.request
from pathlib import Path

PACK = Path(__file__).resolve().parent
MANIFEST = ".from-pack"  # the names of the files this script put in DIR/mods


def wanted(side):
    """Yield (filename, url, hash format, hash) for every mod this side needs."""
    for entry in sorted((PACK / "mods").glob("*.pw.toml")):
        mod = tomllib.loads(entry.read_text(encoding="utf-8"))
        if mod.get("side", "both") not in ("both", side):
            continue
        download = mod["download"]
        if "url" not in download:
            raise SystemExit(f"{entry.name}: no download link (a CurseForge mod?). "
                             "This script cannot fetch it yet.")
        yield mod["filename"], download["url"], download["hash-format"], download["hash"]


def matches(path, hash_format, expected):
    return path.is_file() and hashlib.new(hash_format, path.read_bytes()).hexdigest() == expected


def main():
    parser = argparse.ArgumentParser(description=__doc__.split("\n")[0])
    parser.add_argument("game_dir", type=Path)
    parser.add_argument("--side", choices=("client", "server"), default="client")
    args = parser.parse_args()

    mods = args.game_dir / "mods"
    mods.mkdir(parents=True, exist_ok=True)
    manifest = mods / MANIFEST
    before = set(manifest.read_text(encoding="utf-8").splitlines()) if manifest.is_file() else set()

    now = set()
    for name, url, hash_format, expected in wanted(args.side):
        if Path(name).name != name:
            raise SystemExit(f"refusing a file name with a path in it: {name}")
        target = mods / name
        if not matches(target, hash_format, expected):
            print(f"downloading {name}")
            part = target.with_name(name + ".part")
            request = urllib.request.Request(url, headers={"User-Agent": "pack-sync/1.0"})
            with urllib.request.urlopen(request, timeout=60) as response:
                part.write_bytes(response.read())
            if not matches(part, hash_format, expected):
                part.unlink()
                raise SystemExit(f"{name}: the download does not match the pack's checksum")
            part.replace(target)
        now.add(name)

    for name in sorted(before - now):
        if Path(name).name == name and (mods / name).is_file():
            print(f"removing {name}")
            (mods / name).unlink()

    manifest.write_text("".join(f"{n}\n" for n in sorted(now)), encoding="utf-8")
    print(f"{len(now)} mods in {mods}")


if __name__ == "__main__":
    main()
