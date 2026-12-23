# Two Houses: roadmap

Written 2026-12-24. Read `VISION.md` and `DECISIONS.md` first.

## Status

**Current stage: Stage 0, not started.** No game code exists yet. The author must approve these documents before any is written.

Update this section at the end of every working session: the stage, the step, and what is half done.

## Rules of the road

1. **Every stage ends with something playable.** If the project stops after any stage, what exists is a game.
2. **The hard parts come first.** World generation, meshing, performance on the laptop and syncing a changing world are all in Stage 0.
3. **The story comes before the side pillars.** Farming, holds and dragons wait until there is a story to play.
4. **One idea per step.** Each step can be read in one sitting and ends with the game running. Each comes with a short note in `notes/`: what to read first, why the code is written that way, and one small exercise. The author can take any step and write it themselves.
5. **Measure on the laptop at the end of every stage.** The budget is in `DECISIONS.md` (A13).
6. **Upgrade Bevy only between stages.**
7. **Detail only the next stage.** Stages 0 to 2 have their own files in `stages/`. Later stages are sketches and will change. Write a stage's file when the stage before it ends.

## The honest size

This is a block sandbox, an action RPG, a colony game and a multiplayer server in one. The nearest Rust game, Veloren, has had hundreds of contributors over more than seven years and is not finished.

At 10 hours a day:

| Milestone | Rough time from the start |
|---|---|
| Stage 0: digging and building together | 1 to 1.5 months |
| Stage 1: a night in Lowmere | 3 to 4 months |
| Stage 2: all of Act 1 on a server | 6 to 8 months |
| Stage 7: the whole story | about 2.5 years |
| Every pillar | 5 years or more |

These are guesses. The first two stages will show how good they are.

## Stages

### Stage 0: Shared ground

- **Goal:** prove the hard technical parts before anything depends on them.
- **Playable at the end:** two players walk, dig and build together in an endless world. They quit, come back, and it is as they left it.
- **Systems:** workspace, blocks and chunks, meshing, terrain from a seed, loading chunks around players, collision and movement, breaking and placing blocks, server and client, sending chunks, syncing players and edits, saving.
- **Rust learned:** cargo and crates, ownership and borrowing, structs and enums, pattern matching, traits, collections, tests, threads and channels, serde, error handling, the ECS.
- **Main risk:** frame rate on Iris Xe graphics. If the budget fails here, the design changes before anything else is built.
- **Size:** 4 to 6 weeks.
- **Detail:** `stages/stage-00.md`

### Stage 1: The night the ring cracks

- **Goal:** prove the core loop in co-op.
- **Playable at the end:** players start in Lowmere at 0:0, fight three kinds of enemy at the world rank, watch the rank rise, remove one curse, fall and get back up, and face the Hound at nightfall.
- **Systems:** data files for content, structure templates, third-person camera, characters and animation, health and damage, melee and blocking and dodging, mana bolt, enemy AI and pathfinding, world rank, aura and mana at rank 1, curses, defeat and revival, the boss framework, HUD.
- **Rust learned:** lifetimes, generics, state machines, deserialising data, larger ECS design.
- **Main risk:** melee that feels bad over a network.
- **Size:** 8 to 10 weeks.
- **Detail:** `stages/stage-01.md`

### Stage 2: The road

- **Goal:** all of Act 1, on a server friends can join over the internet.
- **Playable at the end:** a group plays Act 1 from the Hound to Bishop Brood: real terrain with biomes and caves, both houses' lands, day and night, crafting and gear, ranks to 3 with the choice of element, elites with traits, Captain Dorran, Bishop Brood, the first sword awakening.
- **Systems:** terrain and biomes and caves, light, the region grid and structure placement, inventory and crafting, gear with levels, ranks 2 and 3, elites and cores, quests and journal, people and dialogue, the opening scene, two bosses, character creation with three races, more curses, the dedicated server.
- **Rust learned:** procedural generation, profiling, graph data, versioned saves, async, continuous integration.
- **Main risk:** world generation eats the schedule.
- **Size:** 12 to 16 weeks.
- **Detail:** `stages/stage-02.md`

### Stage 3: Look and feel

- **Goal:** the game looks and sounds like itself.
- **Playable at the end:** Act 1 again, with final-style characters, animation, effects, sound and interface.
- **Systems:** the art pipeline, animation polish, particles, audio, UI style, settings, a first pass at far-terrain detail levels.
- **Main risk:** art takes far longer than code. Decide the art direction before this stage begins.
- **Size:** 8 to 12 weeks.
- **Why here:** everything made after this is in the final style. It is also the first build worth showing to strangers.

### Stage 4: The two houses

- **Goal:** the first half of Act 2.
- **Playable at the end:** the Warden's trial, standing with House Vaelor and House Seren, oaths, forms and weaves, ranks 4 and 5, the Vaelor and Seren armor sets, Corvin Seren, the unsent letter, wayposts and ground mounts.
- **Main risk:** the amount of quest content.
- **Size:** 12 to 16 weeks.

### Stage 5: Living in the world

- **Goal:** the sandbox becomes a path to power.
- **Playable at the end:** farming, cooking, the food-variety buff, fishing with collections, the Hunger curse and the rest of the suffering curses, bounty boards in villages.
- **Size:** 8 to 10 weeks.

### Stage 6: The first Hollow

- **Goal:** the second half of Act 2.
- **Playable at the end:** Brood's Kennels as a second world, the Strung Lands, Bishop Tether, the twin-core pendant and merging, the twin armor set, the parents' return.
- **Main risk:** running more than one world at once on the server.
- **Size:** 12 to 16 weeks.

### Stage 7: The lie

- **Goal:** the whole story.
- **Playable at the end:** Act 3, ranks 6 and 7, the Remembered War, Bishop Grudge, the choice about the Warden, three endings with their finales and final sword forms, Malrec's Rot, and bosses replayed under stronger curses.
- **Main risk:** three endings are three sets of content.
- **Size:** 16 to 20 weeks.

### Stage 8: Free holds

- **Goal:** the kingdom pillar.
- **Playable at the end:** found a hold, take in workers from both houses, stations that produce goods, night raids, crafting that needs both houses. Walking workers afterwards.
- **Size:** 12 to 20 weeks.

### Stage 9: Mounts and dragons

- **Goal:** the dragon pillar.
- **Playable at the end:** tamed mounts and familiars, dragons as apex enemies, eggs and hatching, riding and fighting from the air.
- **Main risk:** flight speed against chunk loading.
- **Size:** 12 to 16 weeks.

### Stage 10: Many players, and release

- **Goal:** a public release.
- **Playable at the end:** servers with dozens of players, player accounts, tools for server owners, stricter checks against cheating, installers, a store page.
- **Size:** unknown. Plan it when it is close.

### Afterwards

Deeper affixes and reforging, wave arenas, a currency shop, more Hollows, the other three races, curse beasts beyond the first few.

## Deadlines for the author

| Decision | Latest point |
|---|---|
| Block size and chunk format | Start of Stage 0 (set: 1 m, 32 blocks) |
| Final names of the first three races | During Stage 2 |
| Art direction | Before Stage 3 begins |
| Music and sound | Before the first public demo |
| Title, and free or paid | Before any public page |

## Biggest risks

1. **Total scope.** Answer: every stage is a complete game, and the cut order below is agreed now.
2. **Performance on integrated graphics.** Answer: it is tested first, in Stage 0, on the real laptop.
3. **Combat feel over a network.** Answer: it is tested with artificial delay in Stage 1, before any content depends on it.
4. **Content volume.** Every boss, enemy and armor set is art and tuning as well as code. Answer: content is data, bosses share one framework, and the story is kept to six bosses.
5. **Bevy changing underneath.** Answer: the block world and the rules do not depend on Bevy, and upgrades happen only between stages.
6. **Years of 10-hour days.** Answer: stages end in something to play and show, and the plan does not need that pace to hold.
7. **Understanding falls behind the code.** Answer: small steps, a note with each, and the author writes some steps themselves.

## If the project stalls

Cut or postpone, in this order:

1. Dragon flight (keep ground mounts).
2. Walking workers in holds (keep stations).
3. Hollows beyond the first.
4. Affixes and reforging.
5. The second three races.
6. Work for large servers.
7. The evil ending's finale as fights (tell it as a short scene instead).

Never cut: co-op, building anywhere, the three acts, world rank, curses.
