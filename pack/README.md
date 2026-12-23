# The pack

The list of other people's mods that the game runs with, as small text files. It holds no mod files: each player downloads those from the mods' own pages. What each mod is for is in `MODS.md`.

It is kept with [packwiz](https://packwiz.infra.link), a small Go program:

```sh
go install github.com/packwiz/packwiz@latest   # puts it in ~/go/bin
```

| File | Holds |
|---|---|
| `pack.toml` | Minecraft and NeoForge versions |
| `mods/*.pw.toml` | One mod each: file, download link, checksum, and whether the client, the server or both need it |
| `index.toml` | The list of files in the pack, written by packwiz |
| `sync-mods.py` | Puts the pack's mods into a game folder |
| `curseforge.py`, `curseforge.toml` | The CurseForge export, and the numbers it needs |
| `setup-server.py` | Sets up a dedicated server folder |
| `JOIN.md` | How to set up a server, and how a friend joins |
| `bench/` | Measures speed and memory on this computer |

## Change it

Run these inside `pack/`.

```sh
packwiz modrinth add combat-roll      # add a mod by its Modrinth name
packwiz remove combat-roll            # take one out
packwiz refresh                       # after editing any file by hand
```

Add a line to `MODS.md` with the reason whenever a mod comes or goes.

## Measure it

At the end of every stage, when you are leaving the computer for half an hour:

```sh
python3 pack/bench/run.py             # from the repository root
```

Plug the laptop in and keep the lid open. It opens the game full screen three times, plays by itself and writes the numbers to the `results.txt` it names at the end. During the second run the test world is open to your local network without a password check.

## Play it

For a server and friends, see `JOIN.md`. To play by yourself:

From the mod project, with our mod loaded beside the pack:

```sh
python3 pack/sync-mods.py mod/run     # from the repository root
cd mod && ./gradlew runClient
```

To make a file that a launcher can import (Prism Launcher or the Modrinth App):

```sh
packwiz modrinth export               # writes a .mrpack
```

Our own mod is not in the exported file yet, because it has no release to link to.

For CurseForge, use our script, not packwiz's own command:

```sh
python3 pack/curseforge.py export     # from the repository root; writes a .zip
```

**Never publish what `packwiz curseforge export` writes on its own.** The entries only know their Modrinth addresses, so it copies every mod's file into the zip, which several licences forbid. The script adds CurseForge's numbers (kept in `curseforge.toml`) to a throwaway copy of the pack, and refuses to write a zip that holds a mod file.

After adding or updating a mod, refresh the numbers with `python3 pack/curseforge.py numbers`; `export` stops until you do.
