# Stage 0: Foundations

**Size:** 2 to 3 weeks at 10 hours a day. **Status:** not started.

## Goal

Prove the ground is solid: the mods we need exist for Minecraft 1.21.1, run together, and run on the laptop; our own mod loads beside them; and friends can join.

There is no world rank, no Lowmere and no story in this stage. It exists so that nothing later is built on a wrong guess.

## Playable at the end

Friends install the pack and join a server. The camera is behind the character, swords swing with weight, and each player holds the notched practice sword with its description from `STORY.md`. A small mark on the screen shows a number the server keeps for each player.

## Steps

Each step ends with the game running and comes with a note in `notes/`. Steps marked **(you)** are good ones for the author to write.

### 0.1 The development setup

- Install Java 21 and an editor made for Java (IntelliJ IDEA Community).
- Create the mod project in `mod/` from NeoForge's template for 1.21.1. Mod id: `beyondthetruth`.
- Git, the GPL licence file, the notice that story and art are reserved, a short README.
- **Runs:** Minecraft starts from the editor with an empty mod named Beyond The Truth in its mod list.
- **Learned:** what Gradle does, how a Java project is laid out, how to start and stop the game from the editor.

### 0.2 Java for someone who knows C#

- A short note on what is the same and what differs: classes and interfaces, records, generics, lambdas, `Optional`, no properties, checked exceptions.
- Three small exercises inside the mod, each printing to the log.
- **(you)** all three.

### 0.3 The mod check

- For every borrowed pillar in `DECISIONS.md` (A5), find the best mod for 1.21.1 on NeoForge and write it in a table: name, version, what it gives, its licence, when it was last updated.
- Already found: Better Combat, FTB Quests, GeckoLib, Farmer's Delight, MineColonies, Sodium, The Aether, The Twilight Forest, Ice and Fire community edition.
- Still to find or confirm: a dodge roll, a third-person camera, fishing, fast travel, extra equipment slots, a recipe viewer, performance mods beyond Sodium.
- Only the Stage 0 and Stage 1 mods go into the pack now. The rest are noted for their stages.
- **Result:** `pack/MODS.md`, the list with reasons.

### 0.4 The pack

- Define the pack in `pack/` as text files, so it lives in git and can be exported for the mod sites.
- Start with performance mods, the camera, melee and the roll.
- **Runs:** Minecraft with the pack: third person, weighty melee, a roll.
- **Learned:** how a pack differs from a mod, and how settings files tune other people's mods.

### 0.5 First measurement

- On the laptop, with the pack: frame rate, worst frame, memory, and time to load, at render distances of 8, 10 and 12.
- The same again while hosting for a second player.
- Write the numbers into `notes/`.
- If the budget fails, remove or swap mods before going on.

### 0.6 The first item

- The notched practice sword: an item with a texture of our own and the description from `STORY.md`.
- It is given to each player when they first join.
- **Runs:** the sword is in your hand, and it works with the melee mod.
- **Learned:** registering things with the game, the difference between an item and one copy of it, language files, events.
- **(you)** a second item, the small silver ring, following the sword as a pattern.

### 0.7 Data that belongs to a player

- A number saved with each player (for now, how many monsters they have killed).
- The server counts; the client is told; a small mark on the screen shows it.
- It survives leaving, joining again, and defeat.
- **Runs:** kill a zombie and watch your number rise. Your friend's number is separate.
- **Learned:** the two sides, why the client must never decide, sending a message from server to client, saving.
- This is the pattern that ranks, aura, mana, curses and story will all follow.

### 0.8 The first data file

- A value the mod reads from a data file and reloads without restarting (for now, how many kills make the mark change colour).
- **Runs:** change the file, reload, see the change.
- **Learned:** how Minecraft loads data, and how a file is checked as it is read.
- This is the pattern curses, races and abilities will follow.

### 0.9 A server, and friends

- A dedicated server running the pack and our mod.
- A friend joins over the local network or the internet.
- Automatic builds: every change is built and checked, and produces the mod file.
- **Runs:** two people on one server, each with their own sword and their own number.

### 0.10 Tests

- A test that runs inside a real Minecraft world and checks the kill counter.
- **Learned:** how to test a mod without playing it by hand.

## Finished when

- [ ] The pack starts and plays on the laptop within the budget: 60 fps at 1080p, render distance 10, no more than 6 GB of memory.
- [ ] `pack/MODS.md` names a mod for every borrowed pillar, or says plainly that none exists and what we do instead.
- [ ] A friend can install the pack and join a server from written instructions.
- [ ] Each player's number is their own, is correct on both sides, and survives a restart.
- [ ] A change to the data file takes effect without restarting the game.
- [ ] The author can explain, in their own words, why the kill counter lives on the server and how the client learns its value.

## If a mod we need is missing or broken

1. Look for another mod that does the same job.
2. If the pillar is small (a roll, a camera), write it ourselves and note the cost.
3. If the pillar is large (colonies, dragons), move it to the end of the roadmap and say so in `ROADMAP.md`.
4. Only if several large pillars are missing: reconsider Minecraft 1.20.1, where the inspiring pack proves they all exist.

## Main risks

- **The laptop.** Minecraft with mods, an editor and a server all share 16 GB. Close what is not needed; measure honestly.
- **A new language and a large new toolkit at once.** Steps are small for this reason.
- **Tuning other mods too early.** This stage only checks that they work.

## Not in this stage

World rank, Lowmere, abilities, curses, defeat, bosses, quests, races.
