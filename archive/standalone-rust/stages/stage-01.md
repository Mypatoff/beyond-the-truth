# Stage 1: The night the ring cracks

**Size:** 8 to 10 weeks at 10 hours a day. **Status:** not started. Needs Stage 0.

This file will be revised when Stage 0 ends, using what that stage teaches.

## Goal

Prove the core loop in co-op: fight, grow, shed a curse, watch the world rise, fall and get back up, and beat a boss. If these twenty minutes are fun to repeat with a friend, the game works. If they are not, no amount of content will fix it.

## Playable at the end

Two players begin in Lowmere at 0:0. Outside the village they fight three kinds of enemy, all at the world rank, and watch that rank rise with their kills. They carry curses, and remove one by travelling. When one falls, the other can revive them. At nightfall the Hound comes to Lowmere.

## What is real and what is a stand-in

| Real in this stage | Stand-in until later |
|---|---|
| Combat: strike, block, dodge, mana bolt | Characters are coloured boxes with simple animation |
| World rank and enemy levels | Terrain is still Stage 0's hills |
| Curses, defeat and revival | Lowmere is a handful of buildings |
| The boss framework and the Hound | The Hound night is an event in the main world, not a separate scene |
| Content in data files | Rank 1 only; nothing to unlock yet |
| | One race, no character creation |

## Steps

### 1.1 Content from data files

- In `content`: definitions for blocks first, then items, enemies and abilities, as RON files.
- Mistakes are reported with the file and the line. Files reload while the game runs.
- **Runs:** change a block's colour in a file and see it change in the game.
- **Rust:** deserialising, error types, generics over kinds of content.

### 1.2 Lowmere

- A tool in the game to select a box of blocks and save it as a template.
- World generation places the Lowmere template at 0:0 and fits the ground to it.
- Players start there. The village is safe ground: nothing hostile spawns inside it.
- **Runs:** the author builds Lowmere in the game, saves it, makes a new world, and starts in it.
- **The author's job:** build the first Lowmere. Bren's workshop, a hearth, a few houses, a gate.

### 1.3 Third-person camera

- The camera orbits the character and does not pass through blocks.
- A toggle switches to first person for building.
- **Runs:** walk around Lowmere seeing your own character.

### 1.4 Characters and animation

- A character is a set of rigid parts on a skeleton. For now the parts are boxes.
- An animation state machine: idle, walk, run, jump, strike, block, dodge, hurt, down.
- The same system drives players and enemies.
- **Runs:** your box-person walks, jumps and swings.
- **Rust:** state machines as enums, why invalid states should be impossible to write.

### 1.5 Health, damage and the three resources

- Health. Stamina for dodging and blocking. Mana, which refills over time. Aura, which builds as you land hits and block. (`DECISIONS.md` F2)
- The server owns all damage. A hit is an event the server creates and both sides react to.
- **Runs:** a training dummy that can be hurt, with numbers on screen.

### 1.6 Melee

- A three-hit strike chain. Blocking, which costs stamina and builds aura. A dodge roll with a short moment of safety.
- The attacker sees the hit at once; the server checks it. (`DECISIONS.md` B7)
- A brief pause and a push on each hit, so blows feel heavy.
- Tested with artificial delay from the first day.
- **Runs:** fight the dummy, then another player with the fighting-players setting on.
- **Risk:** this is where the stage can fail. If melee feels wrong at 150 ms of delay, stop and fix it before going on.

### 1.7 Mana bolt

- A projectile the server moves. The caster sees it leave at once.
- A bar of abilities on hotkeys.
- **Runs:** two players, one with a sword and one throwing bolts.

### 1.8 Enemies

- Enemy definitions in data. Three kinds with stand-in names: one that runs at you, one that spits from a distance, one that is slow and hits hard with a clear warning.
- Spawning around players outside safe ground, with a limit per player.
- Behaviour as a state machine: idle, wander, chase, attack, return.
- Pathfinding over blocks: straight lines and jumps first, then a bounded search for when something is in the way.
- Every attack is shown before it lands.
- **Runs:** fight all three outside Lowmere.
- **Rust:** search algorithms, limiting work per step.
- **(you)** one enemy's behaviour, start to finish.

### 1.9 World rank

- One counter for the whole world. Kills raise it by the rule in `DECISIONS.md` (E7).
- An enemy's level is the world rank plus its offset, and its health and damage follow the linear rule (E2).
- The rank is on the HUD, levels are above enemies, and both are saved with the world.
- A command sets the rank for testing.
- **Runs:** kill 30 enemies and see the world reach rank 1. Then set the rank to 500 and feel what a late joiner will meet.

### 1.10 Rank 1 and the first gear

- Aura and mana grow by use and show progress toward rank 2, which stays locked in this stage.
- The notched practice sword, with its description. It always counts as the current world rank. (E3)
- One kind of weapon drop, with an item level.
- A small inventory: a hotbar and a few slots.
- **Runs:** find a sword that is stronger because the world rank has risen.

### 1.11 Curses

- Curse definitions in data: an effect on the player's numbers, and a condition that removes it.
- The Claim, which cannot be removed. Weariness, removed by walking. The distance is short in this stage so the whole loop can be seen in one sitting.
- A screen that lists your curses and how far along each one is.
- **Runs:** walk the distance, lose the curse, see your stamina rise.

### 1.12 Defeat

- You fall. A friend can revive you for 30 seconds.
- Otherwise you wake at the Lowmere hearth with a stack of Hollowing.
- Resting at the hearth and eating bread clears it. (`DECISIONS.md` G4)
- **Runs:** lose a fight alone, then lose one with a friend nearby.

### 1.13 The Hound

- The boss framework: phases, attacks that are shown before they land, a health bar, a level fixed when the fight starts, health that grows with the number of players.
- At the first nightfall the Hound comes to Lowmere's gate.
- Beating it wakes the ring. In this stage that is a message and a small permanent bonus.
- Bren holding the door is a few lines of text for now.
- **Runs:** the whole loop, ending in the boss.
- **The author's job:** decide what the Hound's fight should feel like. Three attacks, and what changes at half health.

### 1.14 HUD and menus

- Health, stamina, mana and aura. The ability bar. The world rank. The boss bar.
- A screen to host or join. Settings for view distance and resolution scale.

### 1.15 Play it, measure it

- Play the loop with a friend, several times, with real delay.
- Measure the budget on the laptop, now with enemies.
- Write down what is fun, what is dull and what is confusing. Fix the worst three.

## Finished when

- [ ] Two players can play from the start in Lowmere to the Hound's defeat without leaving the game or using commands.
- [ ] The world rank rises from kills and both players see the same rank.
- [ ] A curse can be removed, and the player is stronger afterwards.
- [ ] Defeat, revival and waking at the hearth all work with one player and with two.
- [ ] Every enemy, item and ability number can be changed in a data file without building the game again.
- [ ] Melee still feels right with 150 ms of delay.
- [ ] The laptop budget holds with 30 enemies near the players.
- [ ] The author and at least one friend want to play it a second time.

The last line is the real test. Write down honestly whether it is true.

## Main risks

- **Melee over a network.** Tested from step 1.6, with a stop rule.
- **Pathfinding in a world players can change.** Kept simple: enemies that cannot reach you give up and return.
- **The boss framework grows too large.** It needs only what the Hound needs. Later bosses will extend it.
- **Stand-in art hides whether combat feels good.** A pause on hit, a push and a sound do most of the work, and all three are cheap.

## Not in this stage

Real terrain, day and night beyond a simple clock, crafting, ranks above 1, elements, elites, quests and dialogue, races, the houses, a dedicated server for the internet.
