# Beyond The Truth: vision

Written 2026-12-24, as a Minecraft mod. The story lives in `STORY.md`; every choice and its reason lives in `DECISIONS.md`; the order of work lives in `ROADMAP.md`.

## The game in one paragraph

A co-op RPG for Minecraft, made of one mod of our own and a small pack of existing mods around it. Players start as foundlings in the border village of Lowmere, at the centre of the world. Each carries two powers, sword aura and mana, and a set of curses. The world has one rank shared by everyone in it, and it rises with every kill. Players grow by raising their two powers, shedding curses and hunting the bishops of the Hollow Synod. They can follow the story of the two houses to one of three endings, or ignore it and live in the world.

## What is ours and what is borrowed

**Our mod is the game's identity:** aura and mana, world rank, curses, defeat without death, the story and its people, the bosses, Lowmere, the houses' lands, the Hollows, the Void, races, oaths, cores.

**Minecraft supplies the ground:** the block world, building, multiplayer, saving, and the creatures of the first hours.

**Existing mods supply the pillars that already exist:** melee with weight, a quest book, cooking, fishing, colonies, dragons, fast travel, and two more worlds, the Aether and the Twilight Forest.

The rule for adding a mod to the pack: it must serve a pillar below, and the pack stays under about 60 mods so it runs on the author's laptop.

## Pillars

Each pillar is a test. A feature that serves none of them does not belong.

1. **Two powers in one body.** Aura is earned in the fight; mana is a pool you spend. Every build is a way of combining them, and the story is about the one body that holds both.
2. **A world that grows with every kill.** One rank for the whole world, the same for every player in it. It never goes down. Gear follows it, so level is parity and your build is your edge.
3. **Curses shed by living in the world.** You start weighed down. Each curse comes off in its own way: by killing a bishop, by finding something your parents left, or by eating, walking, building and surviving.
4. **A story told by objects.** Five things your parents left you carry the plot in their descriptions. The story is optional and per player; nobody is a sidekick.
5. **Build anywhere, with friends.** This is Minecraft's own promise, and the mod must never get in its way.

## The core loop

**Minute to minute:** explore, fight (strike, block, roll, spell), gather, build.

**Hour to hour:** remove a curse or kill a boss, raise a rank or choose a new form of an ability, watch the world rank climb, then push into a new region or grow your hold.

**Week to week:** finish an act, cross into another world, raise a hold, and after any ending, earn the way down to the Void, where the highest bosses wait.

## What a session should feel like

- Fights are short and readable. Enemy attacks are shown before they land.
- Being defeated costs little. You cannot die for good, and late joiners in a high-rank world will fall often and get back up.
- There is always something to do that is not fighting.
- It still feels like Minecraft. A player who knows Minecraft needs no manual for the first ten minutes.

## Who it is for

Friends who like RPG modpacks: a campaign of bosses inside a sandbox, deep builds, and a world that pushes back. It must be fun for two people on one evening and for a server that runs for a year.

## Constraints that shape everything

- **One developer,** new to game development, who knows C# and Go and learns by reading code. Mods are written in Java, which is close to C#. Work comes in small steps that can each be read and understood.
- **The reference machine is a laptop:** i5-1235U, Intel Iris Xe graphics, 16 GB RAM. Target: 60 fps at 1080p with a render distance of 10 chunks, running the pack and hosting for four players.
- **Free.** Minecraft's rules do not allow mods to be sold. The game is not published: it is for the author and their friend (`DECISIONS.md` A17).
- **Our own work is original.** The story, names, bosses, textures and text in our mod are ours. We do not copy assets or text from Minecraft, from other mods or from the pack that inspired the design; we depend on other mods, we do not take from them.
- **Open source** under the GPL. The story, names, art and text stay the author's.
- **Content is data.** Curses, races, abilities, traits and ranks are data files, so the game can keep growing without rewriting code.

## Out of scope

- A standalone game. That plan is kept in `archive/standalone-rust/` and can be reopened if the mod proves the design.
- Balanced player-versus-player combat.
- Rewriting what a good mod already does: colonies, dragons, cooking, fishing.
- Support for more than one Minecraft version or mod loader at a time.
- Machines and automation.

## What "done" means

The project is planned as a series of releases, each complete in itself:

1. A lean pack that friends can join, with our mod loaded (Stage 0).
2. A night in Lowmere worth replaying (Stage 1).
3. All of Act 1 on a server (Stage 2). The first big version to play with a friend.
4. The whole story with its three endings (Stage 6).
5. The Void (Stage 7).
6. Holds, dragons and the rest.

If the project stops after any of these, what exists is still a playable pack.
