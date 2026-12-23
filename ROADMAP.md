# Two Houses: roadmap

Written 2026-12-24, for the Minecraft mod. Read `VISION.md` and `DECISIONS.md` first.

## Status

Where the work stands is recorded in `PROGRESS.md`, and nowhere else.

## Rules of the road

1. **Every stage ends with something playable,** as a pack friends can install.
2. **The riskiest parts come first.** Stage 0 checks that the mods we need exist, run together, and run on the laptop.
3. **The story comes before the borrowed pillars.** Cooking, holds and dragons are other people's mods and can be added at any time. The Void comes straight after the story, because it is the story's endgame. The story is ours and nobody else will write it.
4. **One idea per step.** Each step can be read in one sitting and ends with the game running. Each comes with a short note in `notes/`: what to read first, why the code is written that way, and one small exercise. The author can take any step and write it themselves.
5. **Measure on the laptop at the end of every stage.** The budget is in `DECISIONS.md` (A12).
6. **One Minecraft version.** No ports until the story is complete.
7. **A mod joins the pack only if it serves a pillar.**
8. **Detail only the next stage.** Stages 0 to 2 have files in `stages/`. Later stages are sketches. Write a stage's file when the stage before it ends.

## The honest size

Building on Minecraft removes the largest parts of the standalone plan: the block world, multiplayer, the art style, colonies, dragons. What remains is still a large mod: fourteen abilities, twelve curses, six races, six story bosses and several finales, two bishops' seats, three worlds of our own, and three acts of quests.

At 10 hours a day:

| Milestone | Rough time from the start |
|---|---|
| Stage 0: a lean pack with our mod loaded | 2 to 3 weeks |
| Stage 1: a night in Lowmere | 2 months |
| Stage 2: all of Act 1, first public release | 4 months |
| Stage 6: the whole story | 12 to 13 months |
| Stage 7: the Void | about 14 months |
| Stage 10: version 1.0 | about 18 months |

When the author first asked about a mod, the estimate for Act 1 was two to three months. Worked out step by step it is nearer four. These are still guesses; Stages 0 and 1 will show how good they are.

## Stages

### Stage 0: Foundations

- **Goal:** prove the ground is solid before building on it.
- **Playable at the end:** friends join a server running a lean pack with weighty melee and a third-person camera, and each finds the notched practice sword, with its description, in their hands.
- **Built:** the development setup, the empty mod, the pack and its mod list, the first item, data saved per player and shown on screen, a server, automatic builds.
- **Learned:** Java for someone who knows C#, how a mod is put together, the two sides (server and client), Gradle.
- **Main risk:** a mod we counted on is missing, broken or too heavy for the laptop.
- **Size:** 2 to 3 weeks.
- **Detail:** `stages/stage-00.md`

### Stage 1: The night the ring cracks

- **Goal:** prove the core loop in co-op.
- **Playable at the end:** players start in Lowmere at 0:0, fight monsters at the world rank, watch the rank rise, throw mana bolts, remove one curse, fall and get back up, and face the Hound at nightfall.
- **Built:** Lowmere as a structure, world rank and enemy levels, aura and mana at rank 1, the first spell, gear levels, curses, defeat and revival, the boss framework, the Hound, the HUD.
- **Learned:** events, saved data, messages between client and server, data files, entities and their behaviour, drawing on the screen.
- **Main risk:** defeat without death fights against how Minecraft and other mods expect death to work.
- **Size:** 5 to 7 weeks.
- **Detail:** `stages/stage-01.md`

### Stage 2: The road

- **Goal:** all of Act 1, released to the public as an early version.
- **Playable at the end:** a group plays from the Hound to Bishop Brood: both houses' lands, ranks to 3 with the choice of element, elites with traits, three races, the quest book, Captain Dorran, Bishop Brood, the first sword awakening.
- **Built:** ranks 2 and 3, elites and cores, story structures and where they appear, people and dialogue, quests, two bosses, race choice, four more curses, the server pack and a guide.
- **Learned:** world generation, models and animation, screens and menus, tests that run inside the game, publishing.
- **Main risk:** the first modelled creatures and bosses take longer than the code.
- **Size:** 8 to 10 weeks.
- **Detail:** `stages/stage-02.md`

### Stage 3: The two houses

- **Goal:** the first half of Act 2.
- **Playable at the end:** the Warden's trial, standing with House Vaelor and House Seren, oaths, forms and weaves, ranks 4 and 5, the Vaelor and Seren armor sets, Corvin Seren, the unsent letter, wayposts, our first cult beasts.
- **Main risk:** the amount of quest writing.
- **Size:** 8 to 10 weeks.

### Stage 4: Other worlds, and living in the world

- **Goal:** the borrowed worlds and the sandbox join the game.
- **Playable at the end:** the Nether, the Aether, the Twilight Forest and the End with their added levels and their bosses at the world rank; cooking and farming, the food-variety buff, fishing with collections, the Hunger curse, bounty boards.
- **Mostly:** adding existing mods and connecting them to world rank, curses and buffs.
- **Main risk:** a boss from another mod that ignores our level rule. Each is tested.
- **Size:** 4 to 5 weeks.

### Stage 5: The bishops' seats

- **Goal:** the second half of Act 2.
- **Playable at the end:** Brood's Kennels in the Nether and Tether's Strung Lands in the Aether, Bishop Tether, the twin-core pendant and merging, the twin armor set, the parents' return.
- **Main risk:** large structures inside worlds that other mods generate.
- **Size:** 8 to 10 weeks.

### Stage 6: The lie

- **Goal:** the whole story.
- **Playable at the end:** Act 3, ranks 6 and 7, the Remembered War and the Rot as worlds of our own, Bishop Grudge, the choice about the Warden, three endings with their finales and final sword forms.
- **Main risk:** three endings are three sets of content, and these are the first two worlds built from nothing.
- **Size:** 12 to 14 weeks.

### Stage 7: The Void

- **Goal:** the endgame.
- **Playable at the end:** the four shards and the Void Key, the fall out of the End, the Void itself, its first three high bosses, and the story's bosses fought again under stronger curses.
- **Main risk:** bosses that must stay hard and fair at any world rank.
- **Size:** 6 to 8 weeks.

### Stage 8: Free holds

- **Goal:** the kingdom pillar.
- **Playable at the end:** found a hold with the colony mod, take in workers from both houses, craft what needs both, defend against night raids.
- **Size:** 4 to 6 weeks.

### Stage 9: Dragons

- **Goal:** the dragon pillar.
- **Playable at the end:** dragons as apex enemies at the world rank, eggs that only a player's two powers can hatch, riding.
- **Size:** 3 to 4 weeks.

### Stage 10: Version 1.0

- **Goal:** a finished release.
- **Playable at the end:** the other three races, more creatures of our own, more Void bosses, balance checked at high world ranks, a complete guide.
- **Size:** 6 to 8 weeks.

### Afterwards

Moving to a newer Minecraft version, affixes and reforging, wave arenas, more Hollows, and the question of the standalone game.

## Deadlines for the author

| Decision | Latest point |
|---|---|
| Who makes the creature models | Before Stage 2's bosses |
| Final names of the first three races | During Stage 2 |
| The real title | Before the public release at the end of Stage 2 |

## The author's own jobs

Things only the author can do, because they are the game's taste:

- Build Lowmere and the story structures inside Minecraft.
- Decide how each boss fight should feel.
- Write and edit the quests in the quest book.
- Grow the story in `STORY.md`.

## Biggest risks

1. **Depending on other people's mods.** One can be missing, abandoned or changed. Answer: everything that is the game's identity is in our own mod, the pack is small, and each borrowed pillar can be swapped or dropped.
2. **Performance on the laptop.** Answer: tested in Stage 0 with the real pack, and the pack is kept under about 60 mods.
3. **Models and animation.** The code for a boss is the smaller half. Answer: human bosses use the player's shape with skins; only creatures need modelling.
4. **Scope.** Still a large mod. Answer: every stage is a release, and the cut order below is agreed now.
5. **Minecraft moves on.** Version 1.21.1 will age. Answer: finish the story first, then decide about moving.
6. **Understanding falls behind the code.** Answer: small steps, a note with each, and the author writes some steps themselves.

## If the project stalls

Cut or postpone, in this order:

1. Dragons (Stage 9).
2. Free holds (Stage 8).
3. Our own cult beasts (keep Minecraft's monsters).
4. Void bosses beyond the first three.
5. The second three races.
6. The Rot as its own world (set Malrec's finale in the Remembered War instead).
7. The evil ending's finale as fights (tell it as a short scene instead).

Never cut: co-op, the three acts, world rank, curses, the two powers.
