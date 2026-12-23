# Stage 0, step 3: the mod check

**Read first:** `pack/MODS.md`.

## What was done

Every borrowed pillar now has a mod for Minecraft 1.21.1 on NeoForge. The dodge roll, which was the open question, is Combat Roll, so we do not need to write one.

## Why it is written this way

- **A mod is tied to a game version and a loader.** A mod for 1.20.1 Forge (the inspiring pack) will not load on 1.21.1 NeoForge. So "it exists" always means "for our version".
- **Libraries count.** Many mods need other mods, much like a Go module needs its dependencies. Here the game downloads nothing for you: the pack has to list every one.
- **The licence says what we may do.** Listing a mod in a pack is one thing; copying its code or art is another, and we never do the second (`DECISIONS.md` A10).
- **Only Stage 0 and 1 mods go in now.** Each extra mod costs memory and loading time, and makes a crash harder to trace.

## Exercise

Check one entry yourself. Run this and find the newest version and its date:

```sh
curl -s 'https://api.modrinth.com/v2/project/combat-roll/version' \
  -G --data-urlencode 'loaders=["neoforge"]' --data-urlencode 'game_versions=["1.21.1"]' \
  | jq -r '.[] | "\(.date_published[0:10])  \(.version_number)"'
```

Then change `combat-roll` to `better-combat`. Does it still match the table? If it shows something newer, the table has aged; that is normal.
