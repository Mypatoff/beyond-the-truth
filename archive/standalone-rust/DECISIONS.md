# Two Houses: decisions

Written 2026-12-24. Every choice made so far, who made it, and why.

- `STORY.md` stays the source of truth for the story. This file answers its "Still open" list and never rewrites it.
- **Author** means the game's author decided. **Claude** means the author asked Claude to decide gameplay, acts and balance; the author can overrule any of those at any time.
- Every number here is a **starting value**. The real numbers are set by playing, as `STORY.md` says.
- To change a decision, edit its entry and add a dated line saying what changed and why. Do not delete history.

## A. Form and technology

**A1. An endless block world.** (Author) The world is generated as players travel. Players dig and build anywhere, block by block. A smooth world like Valheim or Rust was considered on 2026-12-24 and turned down: it is easier to program, but every tree, rock and building must be modelled by hand, and it loses caves and mining. In a block world the world is its own art, and Lowmere and every dungeon can be built inside the game.

**A2. Bevy, with our own block-world code.** (Author) Bevy supplies the ECS, renderer, model loading, animation, UI, audio and a headless mode for the server. A custom engine would cost 6 to 12 months before any gameplay. Chunk storage, meshing, world generation and saving are our own plain Rust crates that do not depend on Bevy: they are the part that must be fast on the laptop, and the best Rust lessons.

**A3. Pin Bevy and upgrade only between stages.** (Claude) Bevy was at 0.20 in December 2026 and makes breaking releases about every three months. Check crates.io for the current versions of Bevy and of every crate named here when Stage 0 starts.

**A4. Open source under GPL-3.0-or-later.** (Author) Anyone may read and change the code; anyone who shares a changed version must keep it open. This allows reuse of GPL code such as Veloren's, with credit. The game can still be sold.

- Code and data files (numbers, definitions) are under the GPL.
- The story, names, quest text, art, music and sound stay the author's, all rights reserved, under a separate notice in the repository.
- Every dependency must have a licence that is compatible with the GPL. Check this with a tool in Stage 0.

**A5. Rust, Linux and Windows from one codebase.** (Author) Windows builds are made and run from Stage 0 on, so the two never drift apart.

**A6. Cubic chunks of 32 blocks; a block is 1 metre.** (Claude) Cubic chunks allow real depth and tall dimensions. One metre keeps the amount of data within what the laptop can draw. Half-metre blocks would hold eight times as much.

**A7. Chunk storage.** (Claude) A chunk is either one block type throughout (most of the sky and deep stone) or a full array. Palette compression is added when memory or bandwidth needs it.

**A8. Meshing on worker threads.** (Claude) A simple face-culling mesher first, then greedy meshing with ambient occlusion baked into the vertices. The `binary-greedy-meshing` crate is a reference to read; it only supports 64-block chunks.

**A9. No physics engine.** (Claude) Movement uses our own box-against-blocks collision. Combat uses simple hit shapes. Both are small, predictable and cheap.

**A10. Content is data.** (Author for the principle, Claude for the format) Enemies, items, abilities, quests, bosses, races, curses and blocks are RON files, checked on load and reloaded while the game runs. No scripting language until data proves too weak.

**A11. Workspace layout.** (Claude)

| Crate | Job | Depends on Bevy |
|---|---|---|
| `voxel` | Blocks, chunks, coordinates, meshing | No |
| `worldgen` | Terrain, biomes, structures, from a seed | No |
| `content` | Loading and checking data files | No |
| `protocol` | Messages between client and server | No |
| `sim` | Game rules shared by both sides | ECS only |
| `server` | The world, authority, saving | Headless |
| `client` | Rendering, input, UI, audio | Yes |

**A12. Saving.** (Claude) Only chunks that players changed are saved; the rest are generated again from the seed. Each world records its seed and its generator version. Each player has their own save for character and story.

**A13. Performance budget.** (Claude) On the author's laptop: 60 fps at 1080p with a view distance of 8 chunks (about 250 m), while hosting the server for four players, with client and server together under 3 GB of memory. Measured at the end of every stage.

## B. Networking

**B1. The server owns the world, from the first day.** (Author for multiplayer-first, Claude for the model) Clients send what they want to do; the server decides what happened.

**B2. Solo play runs the real server.** (Claude) The client starts the server program in the background and connects to it. There is no separate single-player code, so multiplayer is tested every day.

**B3. Simulation at a fixed 20 steps per second.** (Claude) Drawing happens as often as the screen allows and blends between steps.

**B4. The client predicts its own movement and block edits.** (Claude) The server confirms or corrects them. Other players and creatures are drawn slightly in the past so that their movement is smooth.

**B5. The server generates and sends chunks.** (Claude) Compressed, nearest first. One source of truth is simpler than having each client generate terrain. Each client receives only the chunks and entities near it.

**B6. `bevy_replicon` for entities; our own messages for chunks and edits.** (Claude) `lightyear` offers more built in, but it is harder to read and ties the project more tightly to Bevy versions. The `protocol` crate keeps our messages independent of both, so the replication layer can be replaced.

**B7. Combat is shown at once and checked by the server.** (Claude) The attacker sees the hit immediately. The server checks range, timing and cooldown, and owns all damage. This is right for co-op and can be made stricter for public servers.

**B8. Scale: 50 to 100 players per world.** (Claude) One simulation per dimension, so dimensions can later run on separate threads or machines. Thousands of players in one world is a different project.

**B9. Fighting other players is a server setting, off by default.** (Claude) No balance work is planned for it.

## C. Look and camera

**C1. Third-person orbit camera with soft lock-on.** (Claude) A first-person toggle exists for precise building.

**C2. Characters and creatures are built from small cubes in rigid parts.** (Claude, by default: the author did not answer this one directly) Each body part is a small voxel model on a bone. One person can make them, they need no skinning, they are cheap to draw, and they do not look like Minecraft's flat-textured boxes. Reviewed at Stage 3.

**C3. Baked light, fog at the edge of view, no dynamic shadows on the low setting.** (Claude)

**C4. Placeholder art until Stage 3.** (Author) Art direction must be decided before Stage 3 begins, because everything made after it is final. Music and sound must be decided before the first public demo.

## D. The story for any player

**D1. "Ash" is a word, not a name.** (Claude) In Lowmere a foundling is called an ash: what the war leaves behind. Each player names their own character. People in the story use that name, or "the ash of Lowmere". `STORY.md` keeps "Ash" as the name of the hero it was written around.

**D2. Each player has their own Rhen and Isolde.** (Claude) Both houses are made of many peoples, so the player's parents are shown as the player's own people. This is the usual online-game agreement that everyone is the main character, and `STORY.md` already accepts it with its endless Wardens.

**D3. Story characters appear per player or party.** (Claude) A story character is placed at the nearest story place of the right kind for the player whose step it is. Friends can see them and help. A fight belongs to one player's story; friends on the same step also get credit. A choice, such as killing the Warden, changes only the story of the player who made it.

**D4. The opening night is a scene for the new player or party.** (Claude) The Hound attacks, and Bren dies holding the door. Afterwards the shared Lowmere has Bren's shuttered workshop and his door as a monument, the same for every player. In Stage 1 the Hound simply comes to Lowmere at the first nightfall; the separate scene arrives in Stage 2.

**D5. Immortality is Malrec's claim.** (Claude) The greatest curse is the Arbiter's hold on the body he wants. He will not let it die before he can take it. This gives the rule "players cannot die for good" a reason inside the story, and it gives the evil ending its weight.

**D6. The Arbiter's healers are the healing service.** (Claude) Through Acts 1 and 2, the healers in every village heal the player and cure the weakness that follows defeat. The player comes to rely on the villain. When the ledger reveals him, they are no longer a refuge.

**D7. Quests point to the nearest instance.** (Claude) Because story places repeat, a quest marker always leads to the closest place of the needed kind.

## E. World rank and balance

**E1. One rank per world, 0 to 2000.** (Author) Normal enemies are at the world rank, elites one above, bosses two above, curse beasts three above. A boss's level is fixed when its fight starts. Late joiners get no protection.

**E2. Growth is linear.** (Claude) Enemy health is base × (1 + 0.05 × level); enemy damage is base × (1 + 0.03 × level). At level 2000 that is 101 times the health and 61 times the damage. Compound growth cannot work on this scale: 8% compounded over 2000 levels is a number with 66 digits.

**E3. Gear follows the world.** (Claude) An item's level is the world rank at the moment it drops or is crafted, and it grows by the same rule as enemies. This fills the hole in the design: player ranks stop at 7, the world goes to 2000, and something has to keep pace.

- At equal level, a fight lasts about the same at rank 5 and at rank 1500.
- A toolmaker's bench can raise an old item to the current world rank for materials.
- The five things the parents left always count as the current world rank. The notched practice sword is therefore never useless, and a late joiner always has one weapon that can hurt what they meet.

**E4. Level is parity; the build is the edge.** (Claude) If everything rises together, what makes a strong player? Ranks, shed curses, oaths, ability choices, cores and a full set of current gear. A fresh character with only the practice sword is far weaker than a veteran at the same world rank.

**E5. What a high rank changes.** (Claude) Every 100 ranks is a band. Each band lets elites carry one more trait (up to 6), opens a better tier of loot, and strengthens the curses on replayed bosses. Gear also falls behind as the rank rises, so it must be renewed.

**E6. The +1, +2, +3 offsets mark the kind of enemy.** (Claude) On a linear scale they add little at high ranks. Elites, bosses and curse beasts are strong because of their own base numbers and traits.

**E7. How fast the rank rises.** (Claude) Kills needed for the next rank = (30 + 0.42 × rank) × active players. An elite counts as 3 kills, a boss as 12, a curse beast as 25. In total about 900,000 kills per active player: about 3,000 hours at 300 kills an hour. Multiplying by active players keeps a busy server from reaching the cap in a week.

**E8. The rank never goes down.** (Claude) It is the world's memory of what was killed in it.

**E9. Depth and Hollows add levels; distance does not.** (Claude) Each 32 blocks below sea level adds one level, up to 10. Hollows add a share of the world rank (see H2). Distance from Lowmere changes which enemies appear and how many elites, not their level.

**E10. Lowmere is safe ground.** (Claude) Nothing hostile spawns inside the village. This is a property of the place, not protection for the player: one step outside, the world is at its full rank.

**E11. Bosses grow with the party.** (Claude) Boss health is multiplied by 1 + 0.6 for each player after the first.

## F. Aura and mana

**F1. The rank table in `STORY.md` stands as written.** (Author)

**F2. Aura is earned; mana is pooled.** (Claude) Aura builds as you land hits and block, and is spent on aura abilities. Mana refills over time and is spent on spells. The two powers then play differently, and a build is a way of feeding one with the other. Stamina pays for dodging and blocking.

**F3. Each power grows by use.** (Claude) Damage dealt with the weapon raises aura; damage dealt with spells raises mana. Missions and bosses raise both.

**F4. Rank limits are bishops' curses.** (Claude) Brood's Seal holds both ranks at 3. Tether's Seal holds them at 5. Killing that bishop removes the seal, whether or not the player follows the story. So the limits in `STORY.md` (3, 5, 7) hold exactly for story players, and a player who ignores the story hunts the bishops as open-world bosses.

**F5. Elements at mana rank 2:** fire (burns over time), frost (slows), storm (jumps between enemies), stone (staggers and shields). (Claude)

**F6. Forms and weaves in place of a skill tree.** (Claude) At each rank the player picks one of three changes to that rank's ability: aura forms taught by House Vaelor, mana weaves taught by House Seren. That is 42 choices in total. They can be changed with a teacher for a price. Ranks 4 and up need standing with the house, earned through its quest line or its bounties.

**F7. Merging follows `STORY.md`:** its power equals the lower of the two ranks and it costs health. The twin-core pendant unlocks it. Details are set in Stage 6.

## G. Curses and defeat

**G1. Twelve curses to start.** (Claude) Each has an effect and one way to remove it. Removing one makes the player permanently stronger.

| Curse | Effect | Removed by |
|---|---|---|
| The Claim | You cannot die for good | Finishing the story |
| Brood's Seal | Ranks cannot pass 3 | Killing Bishop Brood |
| Tether's Seal | Ranks cannot pass 5 | Killing Bishop Tether |
| The Grudge | Each defeat weakens you twice as much | Killing Bishop Grudge |
| The Split | Aura and mana cannot be merged | The twin-core pendant |
| Nameless | Neither house will trade with you or teach you | The unsent letter |
| Blind | Synod places and curse beasts are hidden from you | The healer's ledger page |
| Hunger | Food restores half as much | Eating 20 different meals |
| Weariness | A quarter less stamina | Walking 50 km |
| Dread | Weaker in darkness | Surviving 10 nights outside safe ground |
| Frailty | A fifth less health | Being defeated by 8 different kinds of enemy |
| Soft Hands | Slower gathering and crafting | Placing 2,000 blocks |

**G2. The sandbox is a path to power.** (Claude) Five curses are removed by eating, walking, surviving, falling and building. A player who never touches the story still grows.

**G3. The parents' items can be found without the story.** (Claude) Each exists in the world at story places, so the item curses can be removed by exploring.

**G4. What defeat costs.** (Claude)

1. You fall and can be revived by a friend for 30 seconds.
2. Otherwise you wake at your last hearth (Lowmere at first) with one stack of **Hollowing**: 8% less health, aura and mana per stack, up to five.
3. Resting at a hearth and eating a meal clears it. So do the Arbiter's healers.
4. You lose no items, ranks or progress.
5. A boss heals fully if every player in the fight is down.

The cost is small on purpose. Late joiners in a high-rank world will fall often, and a heavy cost would lock them out.

**G5. Defeat is part of suffering, once per enemy.** (Claude) Frailty advances when you are defeated, but each kind of enemy counts once, so dying cannot be farmed.

## H. Races, builds, dimensions

**H1. Six races, with placeholder names.** (Claude) Each belongs to the war. The first three ship in Stage 2.

| Race | Strengths | Drawbacks |
|---|---|---|
| Marchfolk (border people) | Both powers grow 10% faster | Merging costs 25% more health |
| Deepkin (under the mountains) | 20% more health, faster mining, sees in the dark | 10% slower, 30% less mana, swims badly |
| Reedfolk (river and marsh) | 30% more mana and faster refill, breathes underwater | 20% less health, slowed by heavy armor |
| Cinderborn (lands the war burned) | Barely harmed by fire, stronger when hurt | A quarter less health in cold and rain |
| Kitefolk (the cliffs) | Glides, no fall damage, cheap dodge | 20% less health, no heavy armor, carries less |
| Hollow-marked (born near Synod places) | Sees hidden things, Hollowing hurts half as much | Healing works 30% less, both houses distrust them |

**H2. Dimensions are Hollows.** (Claude) A Hollow is a pocket world that Synod curses have eaten out of the land, which is what the Hollow Synod is named for. They are entered at Synod places.

| Hollow | What it is | Its rule | Added levels |
|---|---|---|---|
| Brood's Kennels | Warm caves where cult beasts are bred | Darkness, beasts hunt in packs | 10% of world rank, at least 5 |
| Tether's Strung Lands | Sky islands chained together | Falling is defeat, enemies pull you | 20%, at least 10 |
| Grudge's Remembered War | A battlefield of both houses' dead that repeats | The ground and the map lie | 30%, at least 15 |
| Malrec's Rot | The inside of his failing body | Nothing heals by itself | 50%, at least 25 |

**H3. Oaths in place of blessings.** (Claude) This world has no gods, and the Warden's blood oath is the centre of the plot. A player swears one oath, at the Warden's trial or at an oathstone in the world. An oath gives a boon and a rule that binds, and it grows after Tether dies. Breaking it has a cost. The list of oaths is written in Stage 4.

**H4. Cores in place of gems.** (Claude) Aura and mana harden into cores, as the twin-core pendant shows. Gear has sockets for them. An elite drops a core that counters the trait it carried. This joins two of the pack's systems into one.

**H5. Affixes and reforging are small and late.** (Claude) Gear can roll a few random bonuses. Depth is added after the story is complete.

**H6. Food variety is kept.** (Claude) Eating many different meals gives lasting buffs and removes Hunger. It gives farming, cooking and fishing a purpose.

**H7. Not taken from the pack.** (Claude) Enchanting as its own system, the 110-point skill tree, regional hostility, and trinkets that trade difficulty for loot. The last may return as the "stronger curses" of the endgame.

## I. The world

**I1. Lowmere is at 0:0, always.** (Author) Every player begins there.

**I2. Near Lowmere, House Vaelor is to the west and House Seren to the east.** (Claude) Lowmere sits on the border between them.

**I3. Further out, the houses hold a patchwork of provinces.** (Claude) Slow noise decides who holds what. The contested land between them is where battlefields, ruins and Synod places appear, because the Synod's curses feed where the two meet.

**I4. A grid of regions places the story.** (Claude) A region is about 1 km across. Every Act 1 place is guaranteed within about 2 km of Lowmere. Every kind of story place appears again at least once in every block of 5 by 5 regions, so one is always within a few kilometres.

**I5. Structures are built in the game and saved as templates.** (Claude) World generation places them where they belong and fits the ground to them.

**I6. Water is still.** (Claude) Seas, lakes and rivers exist. Water does not flow or spread.

## J. Kingdoms and sandbox life

**J1. Kingdoms are free holds.** (Claude) A hold is a neutral settlement that takes in people displaced from both houses. Workers are those people.

**J2. Two houses under one roof.** (Claude) A hold with workers from both houses can craft the twin armor set. The good ending's idea becomes something the player builds.

**J3. Holds are raided.** (Claude) Synod beasts come at night, at the world rank.

**J4. Workers stand at stations first, and walk later.** (Claude) In the first version a worker and a workstation produce goods over time. Workers that walk, carry and build come afterwards, because moving characters through a changing block world is one of the largest systems in the project.

**J5. Farming, cooking and fishing** feed the hold, give the food buff and remove Hunger. Fish are collected per biome and per Hollow. (Claude)

## K. Dragons and mounts

**K1. Dragons are older than the houses and belong to neither.** (Claude) Wild ones cannot be tamed.

**K2. Only someone with both powers can hatch a dragon.** (Claude) That is why players can and nobody else does.

**K3. Vaelor riders bond mounts by aura; Seren mages bind familiars by mana.** (Claude)

**K4. Ground mounts and fast travel between wayposts arrive in Stage 4.** (Claude) Story places can be a few kilometres apart, which is too far to walk every time.

**K5. Flight comes last.** (Claude) Its speed is limited by how fast chunks can be generated and sent.

## L. Still open

| Question | Decide by |
|---|---|
| The real title | Before any public page |
| Free or paid (the lean: one purchase, no in-game shop, free server program) | Before any public page |
| Art direction | Before Stage 3 |
| Music and sound | Before the first public demo |
| Final names of the races | Before Stage 2 ships them |
| The list of oaths | Stage 4 |
| How play continues after each ending, above all the evil one | Stage 7 |
| How players are identified on public servers | Stage 10 |
| How strict the server must be about cheating | Stage 10 |
