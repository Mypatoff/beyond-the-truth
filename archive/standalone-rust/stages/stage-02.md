# Stage 2: The road

**Size:** 12 to 16 weeks at 10 hours a day. **Status:** not started. Needs Stage 1.

This file is a first draft. It will be rewritten when Stage 1 ends. Expect the order of steps to change and some to move to later stages.

## Goal

All of Act 1 from `STORY.md`, in a real world, on a server that friends can join over the internet. At the end of this stage the game is worth showing to people who do not know the author.

## Playable at the end

A group of friends makes characters, starts on the night the ring cracks, and plays through to the death of Bishop Brood. On the way they cross real terrain with biomes and caves, find House Vaelor's land to the west and House Seren's to the east, craft tools and gear, raise aura and mana to rank 3, choose an element, fight elites with traits, and are ambushed by Captain Dorran. About 6 to 10 hours of play.

## Steps

The steps fall into four groups. The world comes first because everything else stands on it.

### The world

**2.1 Terrain and biomes.** Layers of noise for the shape of the land; temperature and moisture decide the biome. Six to eight biomes with their own blocks, trees and plants. Still water at sea level.

**2.2 Caves and ores.** Caves from 3D noise and winding tunnels. Ores by depth. Depth adds enemy levels. (`DECISIONS.md` E9)

**2.3 Light.** Sunlight and light from blocks spread through the world and are baked into the meshes. A day and night cycle. Torches.

**2.4 The region grid.** The world is divided into regions about 1 km across. Each gets a role from the seed and its position. Near Lowmere, Vaelor is to the west and Seren to the east; further out, a patchwork. (`DECISIONS.md` I2 to I4)

**2.5 Structures.** Templates with variations, placed where they belong, with the ground fitted to them. Roads out of Lowmere. Every Act 1 place within about 2 km. A way to find the nearest place of a given kind.

- **Rust:** procedural generation, deterministic randomness, profiling.
- **The author's job:** build the structure templates in the game: a Vaelor outpost, a Seren outpost, a ruin, Dorran's checkpoint, Brood's shrine.
- **Risk:** this group can swallow the whole stage. Give it a fixed number of weeks and stop when they are spent.

### Items and growth

**2.6 Inventory and crafting.** A full inventory, containers, a workbench, a forge, the toolmaker's bench. Tools in tiers. Blocks drop what they are made of.

**2.7 Gear.** Weapons and armor with item levels that follow the world rank. Equipment slots. Keepsake slots for what the parents left. Raising old gear at the toolmaker's bench. (`DECISIONS.md` E3)

**2.8 Ranks 2 and 3.** Aura: the aura-coated blade, then the combat dash. Mana: the choice of element, then the shield. Brood's Seal holds both at 3.

**2.9 Elites and cores.** Elites carry traits; five to start: regenerating, reflecting, swift, summoning, hidden. An elite drops a core that counters its trait. Gear has one socket.

**2.10 More curses.** Dread, Frailty and Soft Hands, with their full distances and counts. Weariness gets its real distance.

### The story

**2.11 Quests.** A quest is data: steps, conditions, rewards and a marker. Each player has their own progress. A journal. The rule for who gets credit in a party. (`DECISIONS.md` D3)

**2.12 People and dialogue.** Simple conversations. Traders in Lowmere. The Arbiter's healers, who heal and cure Hollowing. The Arbiter binding the player's wounds.

**2.13 The opening scene.** The Hound night as its own scene for a new player or party, and Bren's door in the shared Lowmere afterwards. (`DECISIONS.md` D4)

**2.14 Captain Dorran.** A duel with a swordsman on the road. He drops the Vaelor blade.

**2.15 Bishop Brood.** A boss who fights with summoned beasts. The first sword awakening. Brood's Seal lifts, and the rank limit becomes 5; ranks 4 and 5 arrive in Stage 4.

**2.16 The parents' items of Act 1.** The small silver ring and the notched practice sword, with their descriptions from `STORY.md`.

- **Rust:** graph data for quests, state per player, versioned saves.

### Players and the server

**2.17 Character creation.** A name, one of three races (Marchfolk, Deepkin, Reedfolk), and colours.

**2.18 The dedicated server.** A settings file, a password or a list of allowed players, a save per player, commands for the owner, backups, clean shutdown. A short guide to hosting it at home or on a cheap rented machine.

**2.19 Automatic builds.** Every change is built and tested for Linux and Windows. Releases are made by the same process.

**2.20 Play it, measure it.** A full play of Act 1 with friends on the server. The laptop budget with real terrain and light.

- **Rust:** async, continuous integration.

## Finished when

- [ ] A group of friends can play Act 1 from start to finish on a dedicated server, over the internet.
- [ ] Two new worlds with different seeds both put every Act 1 place within reach of Lowmere.
- [ ] A player who ignores every quest can still reach and kill Bishop Brood, and their rank limit lifts.
- [ ] Each player's story progress is their own, and survives a server restart.
- [ ] All three races play differently enough that friends argue about which is best.
- [ ] The laptop budget holds in the heaviest biome, at night, with torches.
- [ ] Someone who has never seen the game can install it and join a server using only the guide.

## Main risks

- **World generation eats the schedule.** It is the part with no natural end. Fixed weeks, then stop.
- **The quest system is built too large.** It needs only what Act 1 needs.
- **Light is hard to get both right and fast.** If it threatens the stage, ship sunlight only and add block light afterwards.
- **Content volume.** This is the first stage where writing, building and tuning take as long as programming.

## Not in this stage

Final art and sound, ranks 4 and above, oaths, forms and weaves, the Warden, standing with the houses, cooking and farming, Hollows, holds, mounts, the other three races.
