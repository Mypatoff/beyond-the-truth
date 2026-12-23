# Notes on the modpack that inspired the design

Written 2026-12-24 so that no later session has to read the pack again.

**The rule:** Beyond The Truth is now a Minecraft mod with a small pack of its own (see `DECISIONS.md` A1 and A2). From this pack we take mechanics and structure, and nothing else: no names, characters, story text, quest text or settings files. Some of the same mods may join our pack, each downloaded from its own page; nothing is copied out of them into our mod. The pack's own names appear below only to say where a mechanic was found.

## Where it is

A Minecraft 1.20.1 Forge pack with 365 mods, installed at:

`/home/user/.minecraft/versions/Cisco's Fantasy Medieval RPG [Dragonfyre 3C Beta(1)/`

| Path | What it holds |
|---|---|
| `config/ftbquests/quests/chapters/*.snbt` | The whole campaign: 21 chapters, about 500 quests, tutorials and story text |
| `config/ftbquests/quests/chapter_groups.snbt` | How chapters are grouped |
| `config/paxi/datapacks/CiscoRpgLeveling/` | Enemy level by dimension and by boss |
| `config/paxi/datapacks/Cisco's Rpg Origins 1.1.4.zip` | Origins, blessings and their powers |
| `config/paxi/datapacks/CARPG L2/`, `config/l2_configs/l2hostility-common.toml` | Hostility: kills per level, traits, caps |
| `config/paxi/datapacks/Cisco Rpg Affix settings/` and the two "Spell Power" packs | Gems and affixes |
| `config/autoleveling-common.toml`, `config/skilltree-common.toml` | Stat growth per level, skill point costs |
| `kubejs/startup_scripts/carpgitemmod.js`, `scripts/Cisco.zs` | Armor and weapon numbers, recipe changes |

## How the campaign is organised

The quest book has seven groups:

1. **Campaign** (9 chapters): a tutorial, the hostility guide, early gear and magic, travel through the dimensions, dragons, themed caves, and three chapters of bosses.
2. **Story** (3 chapters): the backstory, told one piece at a time as the player crafts the hero's gear. The last chapter is the betrayal path.
3. **Forged for Gods:** the final weapons.
4. **Intermission:** fishing collections and wine-making.
5. **Shop:** a currency traded for loot crates, boss summons and rare items.
6. **Path to Glory:** the endgame: new-game-plus tiers, wave arenas, side bosses.
7. **Monarchy:** the colony, from supply camp to town.

Things worth copying from this structure:

- **The quest book is the reward economy.** Almost every quest pays skill XP or the shop currency.
- **The story is told through gear.** Each piece of the hero's equipment is a quest whose text is one page of backstory.
- **The one moral choice** is to betray the mentor for the villain. It unlocks a different gear set.
- **The mentor tests the player in a duel** before allowing the final fight.

## Bosses and gates

- About 80 boss fights in total, far more than a linear ladder of 25.
- About a dozen are marked **Gatekeeper**. A gatekeeper must die before the next tier opens.
- Bosses sit in tiers with a minimum enemy level: tier 1 at 75, tier 2 at 200, tier 3 at 500. Higher tiers are more likely to carry strong traits.
- Several bosses grow stronger each time they are beaten.
- Bosses are found with locator items, or summoned at an altar with a crafted key.
- The author's guidance to the player is a short text per boss: where it is, and the one trick that makes the fight easier.

## Enemy level

Level comes from where the enemy is:

| Place | Starting level | Per block from spawn | Per block of depth |
|---|---|---|---|
| Main world | 1 | 0.008 | 0.01 |
| Second and third dimensions | 35 | 0.020 to 0.022 | none |
| Last dimension | 150 | 0.030 | none |

Some bosses have their own starting level and a random bonus.

Growth per level is **linear, not compound**: roughly +3% health and +2% damage per level from one mod, with a second mod adding more on top. Nothing multiplies level by level. This is why levels in the hundreds and thousands stay playable.

Loot depends on enemy level. Enemies at 400 to 749 drop reforging materials; above 750 they drop the shop currency. High level is a reward as well as a threat.

## Hostility

- Each player has a difficulty level that rises by one every **30 kills**, to a cap of **2000**. Enemies can reach 3000.
- Dying lowers the player's level by 20%.
- Each region also has its own level, which rises as players spend time and fight there. An item lowers it again, making a place safe to build in.
- New players are protected within a short range of spawn.
- Empowered enemies ("champions") carry up to 9 **traits**: more health, speed, regeneration, reflecting damage, invisibility, summoning, adapting to repeated attacks, and others.
- For each trait there is an item that counters it. Learning which item answers which trait is part of the game.
- **Difficulty is partly chosen.** Seven wearable trinkets each make the game harder in one way in return for better loot. Another item lowers the world level.
- The world also steps up at three fixed moments: at the start, on first entering another dimension, and after a milestone boss.

Beyond The Truth turns this per-player level into one rank for the whole world, drops the regional level, and keeps the 30-kill start and the 2000 cap. See `DECISIONS.md`.

## Character builds

- **Origin:** 7 choices, two of them demigods and five tied to nations. Each has real drawbacks: 20% more damage taken, no shields, 30 to 40% less health, 40% less damage with one weapon type, a restricted diet, weakness in cold places.
- **Blessing:** a separate layer, 18 gods plus "none". Each gives a small boon at once and a large one after a milestone boss.
- **Passive skill tree:** up to 110 points bought with XP. The first point costs 15 XP and the last 1,400. A reset item costs 20% of the points.
- **Enchanting:** described in the pack as the second main source of power.
- **Gems and sockets:** gems of several qualities, found mostly in dungeons, slotted into gear. Some are crafted from a specific boss's drop.
- **Affixes and reforging:** random bonuses on gear, rerolled at tables of rising tiers.
- **Two magic systems:** one where the player assembles spells from parts, one where spells are found as scrolls and written into a book.
- **Relic and trinket slots,** extended by rare items.
- **Food variety:** every distinct food eaten raises a score, and the score gives lasting buffs.
- **Gear ladder:** a chain of materials, each needing the dimension or boss before it.

## Dragons and mounts

- Dragons come in three elements and five growth stages. Young ones roost on the surface; old ones live in caverns.
- Wild dragons cannot be tamed. Killing one can give an egg, and each element hatches under its own conditions.
- Tamed dragons can be ridden, commanded and recalled. Their breath powers a forge that makes top-tier metal.
- Other creatures can be tamed with specific foods, including flying and swimming mounts.

## Sandbox life

- **Colony:** town hall, builder, cook, warehouse, courier, fisher, miner, housing, guard tower, school, farm, tavern. Workers ask the player for materials. Friends can be made officers.
- **Fishing:** about 30 species to collect, with rods, bait, hooks and a tool that shows what lives in nearby water.
- **Wine-making:** about 20 drinks, each a buff.
- **Comfort:** backpacks with upgrades, better furnaces, storage systems, building wands, automated villager trades.
- **Finding things:** compasses for biomes and structures, locator items for bosses, waystones, maps, a bestiary filled from found pages.
- **Villages:** bounty boards and a reputation reward.
- **Events:** night raids and invasions.
- **Death:** the player's items stay in a corpse where they fell.
- Six themed cave regions inside the main world work like small dimensions.

## Endgame

- Three new-game-plus tiers. Each raises the world level (by 150, then more, then 500) and resets the boss chapters so they can be fought again.
- Wave arenas hold empowered versions of the bosses and pay a currency.
- That currency buys perfect gems and rare items.

## Combat feel

Third-person camera, melee combos that depend on the direction of movement, dodge rolls, many weapon types with their own move sets, and spells on hotkeys.

## What Beyond The Truth does not copy

- The level-by-distance rule. World rank replaces it.
- The regional hostility level.
- Anything built on top of enchanting.
- The 110-point skill tree.
- Gods and blessings.
- Protection for new players.

The reasons are in `DECISIONS.md`.

## The pack as a guide to mods

The pack runs on Minecraft 1.20.1 with Forge; Beyond The Truth uses 1.21.1 with NeoForge, so each mod has to be found again for that version. The pack is still the best list of what exists. The kinds of mod it uses for the pillars we borrow:

| Pillar | What the pack uses |
|---|---|
| Melee with weight, dodge roll, third-person camera | Better Combat, Combat Roll, Better Third Person |
| Quest book and teams | FTB Quests, FTB Teams |
| Animated creature models | GeckoLib, AzureLib |
| Cooking and farming | Farmer's Delight and its add-ons |
| Fishing | Tide |
| Drinks | Vinery |
| Colonies | MineColonies |
| Dragons | Ice and Fire |
| Fast travel | Waystones |
| Extra equipment slots | Curios |
| Maps | Xaero's Minimap and World Map |
| Storage and comfort | Sophisticated Backpacks, Storage Drawers |
| Performance | Embeddium, FerriteCore, ModernFix and others |

The full list of its 365 mods is the `mods/` folder at the path above. The choices for our own pack are made in Stage 0 and recorded in `pack/MODS.md`.
