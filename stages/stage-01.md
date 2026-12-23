# Stage 1: The night the ring cracks

**Size:** 5 to 7 weeks at 10 hours a day. **Status:** not started. Needs Stage 0.

This file will be revised when Stage 0 ends, using what that stage teaches.

## Goal

Prove the core loop in co-op: fight, grow, shed a curse, watch the world rise, fall and get back up, and beat a boss. If this is fun to repeat with a friend, the game works. If it is not, no amount of content will fix it.

## Playable at the end

Two players begin in Lowmere at 0:0. Outside the village, Minecraft's monsters are at the world rank, and the rank rises with every kill. The players strike, block, roll and throw mana bolts. They carry curses and remove one by travelling. When one falls, the other can revive them. At nightfall the Hound comes to Lowmere's gate.

## What is real and what is a stand-in

| Real in this stage | Stand-in until later |
|---|---|
| World rank and enemy levels | Monsters are Minecraft's own |
| Aura and mana, the mana bolt | Rank 1 only; nothing to unlock yet |
| Gear levels | One kind of weapon drop |
| Curses, defeat and revival | Two curses: the Claim and Weariness |
| The boss framework and the Hound | The Hound is Minecraft's wolf shape, larger, with our texture |
| Lowmere at 0:0 | A small Lowmere; Bren's death is a few lines of text |
| | No quest book, no races |

## Steps

### 1.1 Lowmere

- The author builds Lowmere in Minecraft and saves it with the game's structure tools: Bren's workshop, a hearth, a few houses, a gate.
- The mod places it at 0:0 in every new world and makes 0:0 the place where players start.
- Inside the village nothing hostile spawns.
- **Runs:** make a new world and start in Lowmere. Make another and it is there again.
- **Learned:** how structures are saved and placed, how world generation is told about a new structure.
- **The author's job:** build the first Lowmere.

### 1.2 World rank

- One number saved with the world. Kills raise it by the rule in `DECISIONS.md` (E7).
- It is shown on every player's screen, the same for all.
- A command sets it, for testing.
- **Runs:** kill 30 monsters and see the world reach rank 1.
- **Learned:** data saved with a world, commands.
- **(you)** the rule for kills needed per rank, as a small function with tests.

### 1.3 Enemy levels

- Each monster gets a level when it appears: the world rank, plus one level per 16 blocks of depth, plus the share its world adds. The shares are a data file; the Nether and the End are in it from the start. (`DECISIONS.md` H2)
- Levels work through the damage calculation (`DECISIONS.md` B4): a hit is multiplied by the attacker's level factor and divided by the defender's.
- The level shows above the monster.
- **Runs:** set the rank to 500 and feel what a late joiner will meet. Step into the Nether and see the levels rise.
- **Learned:** the events around damage, data attached to any creature.

### 1.4 Gear levels

- Items carry a level. A weapon's level raises damage dealt; armor's level lowers damage taken.
- Monsters sometimes drop a weapon at the current world rank.
- The notched practice sword always counts as the current world rank.
- **Runs:** at rank 500 the practice sword still hurts things, and a dropped sword is as strong as the world.
- **Learned:** data stored on an item, tooltips.

### 1.5 Aura and mana

- Two values per player, following the pattern of Stage 0's kill counter.
- Mana refills over time. Aura builds when you land hits and block, and fades out of combat.
- Both show on the screen as bars.
- Each has progress toward rank 2, which stays locked in this stage.
- **Runs:** fight and watch aura build; stand still and watch mana refill.
- **Learned:** drawing bars and text on the screen.

### 1.6 The mana bolt

- A key casts it. The client asks; the server checks mana and cooldown and creates the bolt.
- The bolt is a projectile of our own, with a simple look.
- Its damage follows the level of the item in your hand.
- **Runs:** two players, one with a sword and one throwing bolts.
- **Learned:** key bindings, messages from client to server, projectiles, particles.
- This is the pattern every later ability follows.

### 1.7 Curses

- A curse is a data file: its name, its effect on the player's numbers, and the condition that removes it.
- The Claim, which cannot be removed. Weariness, removed by walking. The distance is short in this stage so the whole loop fits in one sitting.
- A screen lists your curses and how far along each one is.
- **Runs:** walk the distance, lose the curse, feel the difference.
- **Learned:** registries of our own, data files with rules, a simple screen.
- **(you)** a third curse as a data file only, with no new code, to prove the system.

### 1.8 Defeat without death

- When a player would die, they fall instead. A friend can revive them for 30 seconds.
- Otherwise they wake at the Lowmere hearth with a stack of Hollowing.
- Resting at the hearth and eating clears it. (`DECISIONS.md` G4)
- Check it against the melee mod and anything else in the pack that reacts to death.
- **Runs:** lose a fight alone, then lose one with a friend nearby.
- **Risk:** this is where the stage can go wrong. Minecraft and other mods expect death to work their way. If it cannot be made clean, fall back to ordinary death with our rules applied on respawn.

### 1.9 The boss framework and the Hound

- A boss is a creature with phases, attacks that are shown before they land, a health bar, a level fixed when the fight starts, and toughness that grows with the number of players.
- The Hound: Minecraft's wolf shape at a larger size with our own texture. Three attacks, and a change at half health.
- At a new player's first nightfall it comes to Lowmere's gate.
- Beating it wakes the ring: a message and a small permanent bonus for now.
- Bren holding the door is a few lines of text and a sound.
- **Runs:** the whole loop, ending in the boss.
- **Learned:** creatures of our own, their behaviour as goals, timed events.
- **The author's job:** decide what the Hound's fight should feel like.

### 1.10 Play it, measure it

- Play the loop with a friend, several times, over the internet.
- Measure the laptop budget.
- Write down what is fun, what is dull and what is confusing. Fix the worst three.
- Tests inside the game for world rank, levels and curses.

## Finished when

- [ ] Two players can play from the start in Lowmere to the Hound's defeat without commands.
- [ ] The world rank rises from kills and both players see the same rank.
- [ ] At rank 500, a new player with only the practice sword can still win a fight with care.
- [ ] A curse can be removed, and the player is stronger afterwards.
- [ ] A new curse can be added as a data file with no code.
- [ ] Defeat, revival and waking at the hearth work with one player and with two.
- [ ] The laptop budget holds.
- [ ] The author and at least one friend want to play it a second time.

The last line is the real test. Write down honestly whether it is true.

## Main risks

- **Defeat without death.** Has a fallback, in step 1.8.
- **The damage rule meets other mods.** Mods that deal damage in unusual ways may skip our calculation. Test with every mod in the pack.
- **The Hound feels like a big wolf.** It is one. Clear warnings before attacks and a second phase do most of the work; a real model comes in Stage 2.

## Not in this stage

Ranks above 1, elements, elites, quests and dialogue, races, the houses, story structures beyond Lowmere, our own monsters.
