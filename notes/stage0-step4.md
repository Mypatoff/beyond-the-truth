# Stage 0, step 4: the pack

**Read first:** `pack/README.md`, then `pack/pack.toml` and one file in `pack/mods/`.

## Run it

From the repository root:

```sh
python3 pack/sync-mods.py mod/run
cd mod && ./gradlew runClient
```

Make a world. Left click swings, **R** rolls, **F5** changes between third person and first person.

## What was checked

On the laptop, with our mod and the 12 pack mods, by a throwaway script that made a flat world:

- the camera started in third person, and one press of F5 gave first person;
- an iron sword used Better Combat's swing and hurt a zombie;
- the roll moved the character about 3 blocks;
- the game closed cleanly. The log had three "Missing translations" errors for Combat Roll's attribute names, early in loading, and nothing else at error level.

**Not checked:** how any of it feels, importing the `.mrpack` into a launcher, and a dedicated server (step 0.9).

## Why it is written this way

- **A mod changes the game; a pack is a shopping list.** `pack/` holds no code and no mod files, only which file to fetch, from where, and its checksum. It is like `go.mod` and `go.sum`.
- **Each entry says which side needs it.** The camera and the drawing mods run only on your screen (`client`); melee and the roll run on the server too (`both`). A dedicated server takes only the second kind.
- **No settings files yet.** The mods' own starting settings already do what Stage 0 needs. When the pack does need to set one, the file goes in `pack/config/`, and `sync-mods.py` will have to learn to copy it.

## Exercise

After one run, open `mod/run/config/shouldersurfing-client.toml` and find `offset_x = -0.75` under `[camera]`. That number is how far the camera sits to one side. Set it to `0.0`, start the game again, and decide which you like. If you prefer the new one, say so, and it becomes the pack's first setting.
