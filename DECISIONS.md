# Beyond The Truth: decisions

Written 2026-12-24. Every choice made so far, who made it, and why.

- `STORY.md` stays the source of truth for the story. This file answers its "Still open" list and never rewrites it.
- **Author** means the game's author decided. **Claude** means the author asked Claude to decide gameplay, acts and balance; the author can overrule any of those at any time.
- Every number here is a **starting value**. The real numbers are set by playing, as `STORY.md` says.
- To change a decision, edit its entry and add a line to section M saying what changed and why.

## A. Form and technology

**A1. A Minecraft mod, not a standalone game.** (Author, 2026-12-24) The standalone game was a project of five years or more for one person. Minecraft already supplies the block world, world generation, multiplayer and saving, and good mods already supply colonies, dragons, cooking and fishing. The standalone plan is kept in `archive/standalone-rust/`.

**A2. One mod of our own, plus a small pack of existing mods.** (Author) Our mod holds everything that makes the game ours. Existing mods supply the pillars that already exist. This is how the pack that inspired the design was made.

**A3. Minecraft 1.21.1 on NeoForge.** (Author) It was the most used version for mods in December 2026, with tools that are still maintained. Minecraft 26.1 is expected to replace it; moving to it is a question for after the story is complete.

**A4. Java 21.** (Claude) It is what Minecraft 1.21.1 runs on. It is close to C#, which the author knows.

**A5. What each side supplies.** (Claude)

| Ours | From existing mods |
|---|---|
| Aura and mana ranks and abilities | Melee with weight, and a dodge roll |
| World rank and enemy levels | Third-person camera |
| Gear levels | Quest book |
| Curses, defeat, Hollowing | Animated models (a library our bosses use) |
| The story, its people and dialogue | Cooking and farming |
| The Hound, Dorran, Corvin, the bishops, the Warden, Malrec | Fishing |
| Lowmere and every story structure | Colonies |
| The houses' lands | Dragons |
| The Hollows and the Void | Fast travel |
| Races, oaths, cores, elite traits | The Aether and the Twilight Forest |
| | Extra equipment slots, recipe viewer, performance |

The exact mods, their versions and licences are in `pack/MODS.md`, checked in Stage 0 step 0.3. A mod for 1.21.1 was found for every pillar. The choices where there was more than one: Combat Roll for the dodge roll, Shoulder Surfing Reloaded for the camera (MIT and still updated, unlike Better Third Person), Tide 2 for fishing, and Accessories for equipment slots because the Aether already brings it. (Claude) The author can overrule any of them.

**A6. Not used, although the inspiring pack has them.** (Claude) A hostility mod (world rank is ours), an origins mod (races are ours), spell mods (mana is ours), a skill tree mod, and an affix mod. Each would bring its own version of something that is the centre of our game.

**A7. The pack stays under about 60 mods.** (Claude) Every mod must serve a pillar in `VISION.md`. The pack the author plays has 365, and that does not run well on the laptop.

**A8. Open source under GPL-3.0-or-later.** (Author) The mod's code and data files are under the GPL. The story, names, quest text, textures, models and sound stay the author's, all rights reserved, under a separate notice.

**A9. Free.** (Claude, following Minecraft's rules) Mods may not be sold. The mod and the pack are published free on the usual mod sites. This settles the "free or paid" question. **No public release is planned: see A17.**

**A10. We depend on other mods; we do not copy from them.** (Author for the principle) No code, textures, models, names or text from Minecraft, from other mods or from the inspiring pack go into our mod. The pack lists other mods so that players download them from their own pages, which their authors allow.

**A11. Repository layout.** (Claude)

| Folder | What it holds |
|---|---|
| `mod/` | Our mod: Java code, data files, textures, models |
| `pack/` | The pack: the list of mods, their settings, the quest book |
| `notes/` | One short note per step of work |
| `stages/` | The plan for each stage |
| `archive/` | The standalone plan |

**A12. Performance budget.** (Claude) On the author's laptop: 60 fps at 1080p with a render distance of 10 chunks, running the pack and hosting for four players, with Minecraft given no more than 6 GB of memory. Measured at the end of every stage.

**A13. The title is Beyond The Truth.** (Author, 2026-12-24) It replaces the working title "Two Houses". "Beyond the End" was considered and dropped because a modpack already has that name.

**A14. Mod id `beyondthetruth`.** (Claude) It follows the title. It is changed now, before any code or saved world depends on it. The author can overrule this.

**A15. Java package `io.github.mypatoff.beyondthetruth`.** (Claude) Java names packages after a web address the author controls, and the GitHub account is the one we have. Changing it later only renames folders.

**A16. The pack is kept with packwiz.** (Claude) One small text file per mod, so the pack lives in git and holds no mod files. packwiz is a small Go program that exports for the mod sites. The mods' own settings are left as they are until there is a reason to change one. This is a choice of tool, so the author can overrule it.

**A17. The game is for the author and their friend; no public release.** (Author, 2026-12-24) Sharing it online gives the author nothing. Each stage still ends with something the two of them can play. Publishing work (mod site pages, a public release) is dropped from the plan.

## B. How the mod is built

**B1. The server decides; the client shows.** (Claude) Every rule runs on the server: ranks, damage, curses, world rank, story. The client sends what the player wants to do and draws what the server reports. Minecraft works this way already, and following it keeps the mod correct in multiplayer from the first day.

**B2. Content is data.** (Author for the principle, Claude for the form) Curses, races, abilities, elite traits and rank tables are data files that Minecraft loads and checks. Changing a number needs no code.

**B3. What is saved where.** (Claude) The world rank is saved with the world. Ranks, aura, mana, curses and story progress are saved with each player.

**B4. Levels work through the damage calculation.** (Claude) A hit is multiplied by the attacker's level factor and divided by the defender's. The result is the same as rule E2, and it avoids Minecraft's limits on how large a health value can be.

**B5. The quest book is an existing mod; the story's state is ours.** (Claude) The book shows quests and pays rewards. Our mod tells it when a story step is done, and keeps the choices that matter, such as the Warden's fate. The author can write and edit quests inside the game with no code.

**B6. Other mods' code is changed only as a last resort.** (Claude) We use the hooks NeoForge offers. Reaching into another mod's insides breaks when that mod updates.

**B7. Fighting other players is a server setting, off by default.** (Claude)

## C. Look and art

**C1. The game looks like Minecraft.** (Follows from A1) This removes the largest art cost of the standalone plan.

**C2. Third-person camera by default,** from an existing mod, with first person one key away. (Claude)

**C3. Human bosses and story people use the player's shape with our own skins.** (Claude) Dorran, Corvin, the bishops, the Warden, the parents and Malrec are all people. A skin is a small picture, so most of the cast needs no 3D modelling.

**C4. Creatures are modelled in Blockbench.** (Claude) The Hound, the cult beasts and the curse beasts. In Stage 1 the Hound uses Minecraft's wolf shape at a larger size with our own texture, as a stand-in.

**C5. Who makes the models must be decided before Stage 2's bosses.** (Claude) The author learns Blockbench, or finds someone who knows it.

## D. The story for any player

**D1. "Ash" is a word, not a name.** (Claude) In Lowmere a foundling is called an ash: what the war leaves behind. Each player keeps their own name. People in the story use it, or "the ash of Lowmere". `STORY.md` keeps "Ash" as the name of the hero it was written around.

**D2. Each player has their own Rhen and Isolde.** (Claude) Both houses are made of many peoples, so the player's parents are of the player's own people. Everyone is the main character, as `STORY.md` already accepts with its endless Wardens.

**D3. Story people are shared; what they say is personal.** (Claude) A story character stands at a story place for everyone to see. What they say to a player depends on that player's own story. A choice, such as killing the Warden, changes only the story of the player who made it. A Warden who is killed returns after a time for those who have not chosen, and other Wardens stand elsewhere.

**D4. The opening night belongs to each new player.** (Claude) At a new player's first nightfall the Hound comes to Lowmere's gate. Friends can help. Bren's death holding the door is told to that player in a short scene of words and sound. Bren's shuttered workshop and his door stand in Lowmere as a monument from the start, the same for everyone.

**D5. Immortality is Malrec's claim.** (Claude) The greatest curse is the Arbiter's hold on the body he wants. He will not let it die before he can take it. This gives "players cannot die for good" a reason inside the story, and gives the evil ending its weight.

**D6. The Arbiter's healers are the healing service.** (Claude) Through Acts 1 and 2, the healers in every village heal the player and cure the weakness that follows defeat. The player comes to rely on the villain. When the ledger reveals him, they are no longer a refuge.

**D7. Quests point to the nearest instance.** (Claude) Because story places repeat, a quest always leads to the closest place of the needed kind.

**D8. The monsters of the first hours are Minecraft's own.** (Claude) `STORY.md` says the monsters in the world are the cult's work, so no excuse is needed. Our own cult beasts are added from Stage 3.

## E. World rank and balance

**E1. One rank per world, 0 to 2000.** (Author) Normal enemies are at the world rank, elites one above, bosses two above, curse beasts three above. A boss's level is fixed when its fight starts. Late joiners get no protection.

**E2. Growth is linear.** (Claude) An enemy's toughness is 1 + 0.05 × level; its damage is 1 + 0.03 × level. At level 2000 that is 101 times as tough and 61 times as dangerous. Compound growth cannot work on this scale.

**E3. Gear follows the world.** (Claude) An item's level is the world rank at the moment it drops or is crafted. A weapon's level multiplies the damage you deal; your armor's level divides the damage you take. This fills the hole in the design: player ranks stop at 7, the world goes to 2000, and something has to keep pace.

- At equal level, a fight lasts about the same at rank 5 and at rank 1500.
- A toolmaker's bench can raise an old item to the current world rank for materials.
- The five things the parents left always count as the current world rank. The notched practice sword is never useless, and a late joiner always has one weapon that can hurt what they meet.
- A missing piece of armor counts as level 0.

**E4. Level is parity; the build is the edge.** (Claude) If everything rises together, what makes a strong player? Ranks, shed curses, oaths, ability choices, cores and a full set of current gear.

**E5. What a high rank changes.** (Claude) Every 100 ranks is a band. Each band lets elites carry one more trait (up to 6), opens a better tier of loot, and strengthens the curses on replayed bosses. Gear also falls behind as the rank rises, so it must be renewed.

**E6. The +1, +2, +3 offsets mark the kind of enemy.** (Claude) On a linear scale they add little at high ranks. Elites, bosses and curse beasts are strong because of their own numbers and traits.

**E7. How fast the rank rises.** (Claude) Kills needed for the next rank = (30 + 0.42 × rank) × active players. An elite counts as 3 kills, a boss as 12, a curse beast as 25. In total about 900,000 kills per active player: about 3,000 hours at 300 kills an hour.

**E8. The rank never goes down.** (Claude)

**E9. Depth and other worlds add levels; distance does not.** (Claude) Each 16 blocks below sea level adds one level, up to 8. Every world beyond the first adds a share of the world rank (see H2). Distance from Lowmere changes which enemies appear and how many elites, not their level.

**E10. Lowmere is safe ground.** (Claude) Nothing hostile spawns inside the village. This is a property of the place, not protection for the player.

**E11. Bosses grow with the party.** (Claude) A boss is 60% tougher for each player after the first.

**E12. Minecraft's own enchanting stays as it is.** (Claude) We add nothing to it and do not balance around it.

**E13. The practice sword hits like a stone sword and cannot be lost to wear or fire.** (Claude) It never breaks and does not burn in lava, because it is one of the five things the story rests on. Its damage is a starting value.

## F. Aura and mana

**F1. The rank table in `STORY.md` stands as written.** (Author) Strike and block at aura rank 1 are the melee mod's attacks and Minecraft's shield.

**F2. Aura is earned; mana is pooled.** (Claude) Aura builds as you land hits and block, and is spent on aura abilities. Mana refills over time and is spent on spells. The two powers then play differently, and a build is a way of feeding one with the other.

**F3. Each power grows by use.** (Claude) Damage dealt with the weapon raises aura; damage dealt with spells raises mana. Quests and bosses raise both.

**F4. Rank limits are bishops' curses.** (Claude) Brood's Seal holds both ranks at 3. Tether's Seal holds them at 5. Killing that bishop removes the seal, whether or not the player follows the story. The limits in `STORY.md` (3, 5, 7) hold exactly for story players, and a player who ignores the story hunts the bishops as open-world bosses.

**F5. Elements at mana rank 2:** fire (burns over time), frost (slows), storm (jumps between enemies), stone (staggers and shields). (Claude)

**F6. Forms and weaves in place of a skill tree.** (Claude) At each rank the player picks one of three changes to that rank's ability: aura forms taught by House Vaelor, mana weaves taught by House Seren. 42 choices in total. They can be changed with a teacher for a price. Ranks 4 and up need standing with the house.

**F7. Merging follows `STORY.md`:** its power equals the lower of the two ranks and it costs health. The twin-core pendant unlocks it.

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
| Weariness | Slower on foot, and the roll recovers slowly | Walking 50 km |
| Dread | Weaker in darkness | Surviving 10 nights outside safe ground |
| Frailty | A fifth less health | Being defeated by 8 different kinds of enemy |
| Soft Hands | Slower mining and crafting | Placing 2,000 blocks |

**G2. The sandbox is a path to power.** (Claude) Five curses are removed by eating, walking, surviving, falling and building. A player who never touches the story still grows.

**G3. The parents' items can be found without the story.** (Claude) Each exists in the world at story places.

**G4. What defeat costs.** (Claude)

1. You fall and can be revived by a friend for 30 seconds.
2. Otherwise you wake at your last hearth (Lowmere at first) with one stack of **Hollowing**: 8% less health, aura and mana per stack, up to five.
3. Resting at a hearth and eating a meal clears it. So do the Arbiter's healers.
4. You lose no items, ranks or progress.
5. A boss heals fully if every player in the fight is down.

The cost is small on purpose. Late joiners in a high-rank world will fall often.

**G5. Defeat is part of suffering, once per enemy.** (Claude) Frailty advances when you are defeated, but each kind of enemy counts once, so dying cannot be farmed.

## H. Races, builds, other worlds

**H1. Six races, with placeholder names.** (Claude) Each belongs to the war. The first three ship in Stage 2. A race is chosen once, when a player first joins.

| Race | Strengths | Drawbacks |
|---|---|---|
| Marchfolk (border people) | Both powers grow 10% faster | Merging costs 25% more health |
| Deepkin (under the mountains) | 20% more health, faster mining, sees in the dark | 10% slower, 30% less mana, swims badly |
| Reedfolk (river and marsh) | 30% more mana and faster refill, breathes underwater | 20% less health, slowed by heavy armor |
| Cinderborn (lands the war burned) | Barely harmed by fire, stronger when hurt | A quarter less health in cold and rain |
| Kitefolk (the cliffs) | Glides, no fall damage, quick roll | 20% less health, no heavy armor, carries less |
| Hollow-marked (born near Synod places) | Sees hidden things, Hollowing hurts half as much | Healing works 30% less, both houses distrust them |

**H2. Seven worlds beyond the first.** (Author for which worlds, Claude for the details) The author asked to keep the Nether, the End, the Aether and the Twilight Forest, to add worlds for the plot, and to add a Void that is very hard to reach and holds the highest bosses.

| World | Where it comes from | Its part in the game | Added levels |
|---|---|---|---|
| The Nether | Minecraft | Open to anyone. Holds Brood's Kennels, where cult beasts are bred | 10% of world rank, at least 5 |
| The Aether | Existing mod | Open to anyone. Holds Tether's Strung Lands, islands chained together | 15%, at least 8 |
| The Twilight Forest | Existing mod | Open to anyone, with its own ladder of bosses | 20%, at least 10 |
| The End | Minecraft | Open to anyone. The way down to the Void | 30%, at least 15 |
| The Remembered War | Ours, a Hollow | Grudge's world: a battlefield of both houses' dead that repeats. The ground and the map lie | 40%, at least 20 |
| The Rot | Ours, a Hollow | Malrec's world: the inside of his failing body. Nothing heals by itself | 50%, at least 25 |
| The Void | Ours | The endgame. See H3 | 100%, at least 50 |

**H2a. A Hollow is a pocket world that Synod curses have eaten out of the land,** which is what the Hollow Synod is named for. (Claude) Two are whole worlds of our own, for Act 3. Two bishops instead keep their seats inside worlds that already exist: Brood's Kennels in the Nether and Tether's Strung Lands in the Aether. This gives those worlds a part in the story, and it means two fewer worlds to build from nothing.

**H2b. The bosses of the borrowed worlds are part of the ladder.** (Claude) They take their level from the world rank like any boss, and killing them counts toward it. Each is tested, because a boss from another mod may deal damage in a way that skips our level rule.

**H2c. No world is locked behind the story.** (Claude) Anyone can go anywhere. The added levels are the gate.

**H3. The Void.** (Author for the idea, Claude for the details)

- **What it is:** what lies under every world. The Synod's curses were drawn up from it, and Malrec learned them there. Islands of dark stone over nothing.
- **How it is reached:** by falling out of the bottom of the End while carrying the Void Key. Without the key, the fall is only a defeat.
- **The Void Key** is forged from four shards, one from the last boss of each of the Nether, the Aether, the Twilight Forest and the End. Only a player who has finished the story can forge it, because Malrec's claim is what kept them out.
- **What is there:** the highest bosses in the game, older than Malrec; the eldest curse beasts; and the story's bosses again under stronger curses. This is where the endgame in `STORY.md` takes place.
- **Its rule:** no hearth can be set there. Defeat sends the player home with two stacks of Hollowing.

**H4. Oaths in place of blessings.** (Claude) This world has no gods, and the Warden's blood oath is the centre of the plot. A player swears one oath, at the Warden's trial or at an oathstone in the world. An oath gives a boon and a rule that binds, and it grows after Tether dies. Breaking it has a cost. The list is written in Stage 3.

**H5. Cores in place of gems.** (Claude) Aura and mana harden into cores, as the twin-core pendant shows. Gear has sockets for them. An elite drops a core that counters the trait it carried.

**H6. Food variety is kept.** (Claude) Eating many different meals gives lasting buffs and removes Hunger.

## I. The world

**I1. Lowmere is at 0:0, always.** (Author) Every player begins there.

**I2. Near Lowmere, House Vaelor is to the west and House Seren to the east.** (Claude) Lowmere sits on the border between them.

**I3. Further out, the houses hold a patchwork of provinces.** (Claude) The contested land between them is where battlefields, ruins and Synod places appear, because the Synod's curses feed where the two meet.

**I4. Story places repeat on a grid.** (Claude) Every Act 1 place is guaranteed within about 2 km of Lowmere. Every kind of story place appears again at regular distances, so one is always within a few kilometres.

**I5. Structures are built in the game** with Minecraft's own structure tools and saved as templates. (Claude) The author builds them.

**I6. Minecraft's terrain and villages stay for now.** (Claude) Better terrain can come from an existing mod later. Whether Minecraft's villages remain beside the houses' own settlements is decided in Stage 3.

## J. Kingdoms and sandbox life

**J1. Kingdoms are free holds.** (Claude) A hold is a neutral settlement that takes in people displaced from both houses.

**J2. Holds use an existing colony mod.** (Claude) Our mod adds what makes a hold part of this world: workers who belong to one house or the other, and crafting that needs both.

**J3. Two houses under one roof.** (Claude) A hold with workers from both houses can craft the twin armor set.

**J4. Holds are raided** by Synod beasts at night, at the world rank. (Claude)

**J5. Farming, cooking and fishing come from existing mods.** (Claude) Our mod connects them to the food buff, the Hunger curse and fish collections.

## K. Dragons and mounts

**K1. Dragons come from an existing mod.** (Claude) In this world they are older than the houses and belong to neither.

**K2. Only someone with both powers can hatch a dragon.** (Claude) That is why players can and nobody else does.

**K3. Horses are the first mounts,** and fast travel between wayposts comes from an existing mod, both in Stage 3. (Claude)

## L. Still open

| Question | Decide by |
|---|---|
| Who makes the creature models | Before Stage 2's bosses |
| Final names of the first three races | During Stage 2 |
| The list of oaths | Stage 3 |
| Whether Minecraft's villages stay | Stage 3 |
| How play continues after each ending, above all the evil one | Stage 6 |
| The Void's bosses: how many, and what they are | Stage 7 |
| Moving to a newer Minecraft version | After Stage 7 |
| Building the standalone game | After the mod is released |

## M. History

- **2026-12-24, morning:** planned as a standalone game in Rust with Bevy. See `archive/standalone-rust/`.
- **2026-12-24, later:** the author chose to build a Minecraft mod, saying the standalone game seemed an unrealistic dream for a first game. Sections A, B and C were rewritten. Sections D to K kept their gameplay decisions, changed only where Minecraft or an existing mod now does the work: stamina was dropped, the Nether and End were closed (reversed later the same day), levels moved into the damage calculation, holds and dragons moved to existing mods, and story people became shared with personal dialogue.
- **2026-12-24, later still:** the author asked to keep the Nether, the End, the Aether and the Twilight Forest, to add worlds for the plot, and to add a Void for the highest bosses. H2 and H3 were rewritten. The Nether and the End are open again. Two bishops' seats moved into borrowed worlds, two Hollows stay as worlds of our own, and the Void became the endgame.
- **2026-12-24, title:** the author named the game Beyond The Truth. A13 and A14 were added and the title left the open list.
- **2026-12-24, mod check:** A5 now points to `pack/MODS.md` and names the mods chosen where there was a choice.
- **2026-12-24, step 0.1:** A15 added when the mod project was created.
- **2026-12-24, step 0.4:** A16 added when the pack was defined.
- **2026-12-24, step 0.6:** E13 added with the practice sword.
- **2026-12-24, no publishing:** the author said the game will not be shared publicly. A17 added; the public release left the roadmap.
