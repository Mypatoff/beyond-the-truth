# The mods in the pack

Checked **2026-12-24** for Minecraft **1.21.1** on **NeoForge**. Versions move; check again before relying on one.

**Run together:** the 12 mods in the pack now, with our mod, started and worked on the laptop (step 0.4). Nothing under "later stages" has been run.

**NeoForge:** the newest 1.21.1 build on `maven.neoforged.net` was **21.1.268**. The pack and our mod both use it. (Sodium alone would need 21.1.262.)

## In the pack now (Stages 0 and 1)

Dates are the release date of that version. "Side" is where the mod is needed.

| Mod | Version | Released | What it gives | Licence | Side |
|---|---|---|---|---|---|
| [Better Combat](https://modrinth.com/mod/better-combat) | 2.4.0+1.21.1 | 2026-07-14 | Melee with weight and combos | All rights reserved | both |
| [Combat Roll](https://modrinth.com/mod/combat-roll) | 2.0.6+1.21.1 | 2025-12-17 | The dodge roll | GPL-3.0 | both |
| [Shoulder Surfing Reloaded](https://modrinth.com/mod/shoulder-surfing-reloaded) | 1.21.1-5.4.0 | 2026-12-12 | Third-person camera | MIT | client |
| [Sodium](https://modrinth.com/mod/sodium) | 0.8.15+mc1.21.1 | 2026-12-08 | Much faster drawing | PolyForm Shield 1.0.0 | client |
| [Lithium](https://modrinth.com/mod/lithium) | 0.15.4+mc1.21.1 | 2026-06-27 | Faster game logic, helps hosting | LGPL-3.0 | both |
| [FerriteCore](https://modrinth.com/mod/ferrite-core) | 7.0.3 | 2026-01-25 | Less memory | MIT | both |
| [ModernFix](https://modrinth.com/mod/modernfix) | 5.29.0+mc1.21.1 | 2026-12-22 | Faster loading, less memory | LGPL-3.0 | both |
| [ImmediatelyFast](https://modrinth.com/mod/immediatelyfast) | 1.6.15+1.21.1 | 2026-10-13 | Faster screen and entity drawing | LGPL-3.0-or-later | client |
| [Entity Culling](https://modrinth.com/mod/entityculling) | 1.12.3 | 2026-12-08 | Skips what you cannot see | tr7zw Protective License | client |
| [spark](https://modrinth.com/mod/spark) | 1.10.124 | 2025-02-23 | Measures where time and memory go (step 0.5) | GPL-3.0 | both |

Libraries they need:

| Library | Version | Released | Needed by | Licence |
|---|---|---|---|---|
| [playerAnimator](https://modrinth.com/mod/playeranimator) | 2.0.4+1.21.1 (marked beta; the file name says "forge" but it is listed for NeoForge) | 2025-12-28 | Better Combat, Combat Roll | MIT |
| [Cloth Config](https://modrinth.com/mod/cloth-config) | 15.0.166 | 2026-12-13 | Better Combat | LGPL-3.0 |

That is 12 mods, plus ours.

The performance mods and spark serve no pillar. They are here for the laptop budget (`DECISIONS.md` A12). Step 0.5 measures them; any that does not help should go.

## Noted for later stages (not in the pack yet)

| Pillar | Mod | Newest 1.21.1 NeoForge release | Licence | Where | Stage |
|---|---|---|---|---|---|
| Animated models | [GeckoLib](https://modrinth.com/mod/geckolib) | 4.9.6, 2026-11-30 | MIT | Modrinth | 2 |
| Quest book | [FTB Quests](https://www.curseforge.com/minecraft/mc-mods/ftb-quests-forge) | 2101.1.42, 2026-12-18 | All rights reserved | **CurseForge** | 2 |
| Recipe viewer | [JEI](https://modrinth.com/mod/jei) | 19.76.1.484, 2026-11-29 | MIT | Modrinth | 2 |
| Cooking and farming | [Farmer's Delight](https://modrinth.com/mod/farmers-delight) | 1.3.4, 2026-08-29 | MIT | Modrinth | 4 |
| Fishing | [Tide 2](https://modrinth.com/mod/tide) | 2.1.1, 2026-08-03 | MPL-2.0 | Modrinth | 4 |
| The Aether | [The Aether](https://modrinth.com/mod/aether) | 1.5.10, 2025-09-28 | Code LGPL-3.0, art all rights reserved | Modrinth | 4 |
| Twilight Forest | [The Twilight Forest](https://www.curseforge.com/minecraft/mc-mods/the-twilight-forest) | 4.8.3345, 2026-03-22 | Code LGPL-2.1-or-later, the rest all rights reserved | **CurseForge** | 4 |
| Fast travel | [Waystones](https://modrinth.com/mod/waystones) | 21.1.48, 2026-12-04 | All rights reserved; modpacks allowed | Modrinth | 3 |
| Extra equipment slots | Accessories (comes inside The Aether), see below | 1.1.0-beta.54, 2026-10-16 | MIT | Modrinth | when first needed |
| Colonies | [MineColonies](https://www.curseforge.com/minecraft/mc-mods/minecolonies) | 1.1.1448, 2026-12-20 | Code GPL-3.0, art all rights reserved | **CurseForge** | 8 |
| Dragons | [Ice and Fire Community Edition](https://modrinth.com/mod/iceandfire-ce) | 2.0, 2026-07-18 | LGPL-3.0-or-later | Modrinth | 9 |

What these bring with them:

| Mod | Also needs |
|---|---|
| FTB Quests | FTB Library 2101.1.41 and FTB Teams 2101.1.12 (CurseForge, all rights reserved), Architectury API 13.0.12 (LGPL-3.0). FTB XMod Compat 21.1.15 is optional, for showing recipes from JEI |
| Tide 2 | Cloth Config (already in the pack) |
| JEI | MezzConfig and MezzConfigGUI (both MIT, both beta; JEI changed to them recently, so pick the JEI version again at Stage 2) |
| The Aether | oωo (owo-lib) 0.12.15.6-beta.1 (MIT). Accessories and Cumulus are inside the Aether's file |
| Waystones | Balm 21.0.68 (all rights reserved; modpacks allowed) |
| MineColonies | Structurize 1.0.840, BlockUI 1.0.209, Domum Ornamentum 1.0.231, Multi-Piston 1.2.58 (all GPL-3.0), and TownTalk 1.2.0 (all rights reserved, not updated since 2024-08-22) |
| Ice and Fire CE | Uranus 2.4.1 and Jupiter 2.3.7 (both LGPL-3.0-or-later). The 2.1 beta also needs GeckoLib |

All of it together is about 36 mods, well under the limit of 60.

## Why these, where there was a choice

- **Camera: Shoulder Surfing Reloaded,** not Better Third Person (which the inspiring pack uses). It is MIT and was updated this month; Better Third Person is all rights reserved and its 1.21.1 build dates from 2024-10-22. The two cannot be installed together. Leawind's Third Person only has a beta. It starts over the right shoulder, not dead centre. How it *feels* is for you to judge; overrule if it is wrong.
- **Roll: Combat Roll.** It exists for 1.21.1, so we do not write our own. It has attributes for roll recharge, distance and count, which the Weariness curse and the Kitefolk can use.
- **Melee: Better Combat.** Same author as the roll, and both use the same animation library. A weapon of ours gets its moves from a small data file, `data/beyondthetruth/weapon_attributes/<item>.json` containing `{"parent": "bettercombat:sword"}`.
- **Fishing: Tide 2.** It adds many kinds of fish, which the fish collections need. Aquaculture 2 (all rights reserved) also works; Stardew Fishing mainly changes how catching plays.

## Things to watch

- **Two places to download from.** FTB, Twilight Forest and MineColonies were not found on Modrinth; get them from CurseForge. Step 0.4 has to define the pack so that it can point at both, and must never put their files in our repository or inside an exported pack.
- **Equipment slots.** The Aether brings Accessories. Adding Curios as well would give two slot systems, so prefer Accessories, although its 1.21.1 builds are still beta. Decide when our ring or pendant first needs a slot.
- **All rights reserved** mods (Better Combat, FTB, Waystones, TownTalk) may be listed in the pack, so players download them from their own pages. We may not copy anything from them or re-upload their files.

## How this was checked

- **Modrinth mods:** Modrinth's public API, filtered to NeoForge and 1.21.1: version, date, licence, dependencies.
- **Licences:** compared with the licence files on GitHub where the site said "custom" or the licence mattered.
- **The 12 mods in the pack now:** downloaded, checksums compared with Modrinth's, and the dependencies and version ranges inside each file read.
- **CurseForge mods:** read from their project, files and dependency pages. Not downloaded. Their dependency lists are for the whole project, not one Minecraft version.
- **Not confirmed:** what FTB XMod Compat strictly needs on NeoForge (its page lists only Fabric dependencies). Whether Better Combat's authors say anything about modpacks (nothing found on its pages).
