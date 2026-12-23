# Two Houses: vision

Working title. Written 2026-12-24. The story lives in `STORY.md`; every choice and its reason lives in `DECISIONS.md`; the order of work lives in `ROADMAP.md`.

## The game in one paragraph

A co-op block-world RPG for Linux and Windows. Players start as foundlings in the border village of Lowmere, at the centre of an endless world they can dig into and build on anywhere. Each carries two powers, sword aura and mana, and a set of curses. The world has one rank shared by everyone in it, and it rises with every kill. Players grow by raising their two powers, shedding curses and hunting the bishops of the Hollow Synod. They can follow the story of the two houses to one of three endings, or ignore it and live in the world.

## Pillars

Each pillar is a test. A feature that serves none of them does not belong in the game.

1. **Two powers in one body.** Aura is earned in the fight; mana is a pool you spend. Every build is a way of combining them, and the story is about the one body that holds both.
2. **A world that grows with every kill.** One rank for the whole world, the same for every player in it. It never goes down. Gear follows it, so level is parity and your build is your edge.
3. **Curses shed by living in the world.** You start weighed down. Each curse comes off in its own way: by killing a bishop, by finding something your parents left, or by eating, walking, building and surviving.
4. **A story told by objects.** Five things your parents left you carry the plot in their descriptions. The story is optional and per player; nobody is a sidekick.
5. **Build anywhere, with friends.** Every block can be dug and placed. Co-op is the default way to play, and everything is built on a server from the first day.

## The core loop

**Minute to minute:** explore, fight (strike, block, dash, spell), gather, build.

**Hour to hour:** remove a curse or kill a boss, raise a rank or choose a new form of an ability, watch the world rank climb, then push into a new region or grow your hold.

**Week to week:** finish an act, enter a Hollow, raise a hold, and after any ending, fight the bosses again under stronger curses.

## What a session should feel like

- Fights are short and readable. Enemy attacks are shown before they land, so skill counts for more than numbers.
- Being defeated costs little. You cannot die for good, and the game is built so that late joiners in a high-rank world fall often and get back up.
- There is always something to do that is not fighting: a house to finish, a field to plant, a curse that needs ten more kilometres on foot.

## Who it is for

Friends who like modded block-world RPG packs: a campaign of bosses inside a sandbox, deep builds, and a world that pushes back. It must be fun for two people on one evening and for a server that runs for a year.

## Constraints that shape everything

- **One developer** who is learning Rust and learns by reading code. Work comes in small steps that can each be read and understood.
- **The reference machine is a laptop:** i5-1235U, Intel Iris Xe graphics, 16 GB RAM. Target: 60 fps at 1080p with a 250 m view distance while the same machine hosts the server for four players.
- **Fully original.** Mechanics and structure may come from the modpack that inspired this (see `PACK-NOTES.md`). Names, characters, text, art, music and assets may not.
- **Open source** under the GPL. The story, names, art and music stay the author's.
- **Content is data.** Enemies, items, abilities, quests, bosses, races and curses are files, so the game can keep growing without rewriting code.

## Out of scope

Said here so that nobody builds them by accident. Any of these can be reopened later, as a decision.

- Thousands of players in one world. The design aims at 50 to 100 per world.
- Balanced player-versus-player combat. It exists as a server setting, off by default, with no balance work.
- A scripting language for mods. Content is data; behaviour is Rust.
- Consoles, mobile and the web.
- Machines, wiring and automation technology.
- Flowing water and other fluid simulation.
- Voice chat.
- Quests written by a generator. Quests are hand-written data.

## What "done" means

The project is far larger than one person normally ships, so it is planned as a series of games, each complete in itself:

1. Two players digging and building together in a saved world (Stage 0).
2. A night in Lowmere worth replaying (Stage 1).
3. All of Act 1 with friends on a server (Stage 2). This is the first thing worth showing to strangers.
4. The whole story with its three endings (Stage 7).
5. Everything else.

If the project stops after any of these, what exists is still a playable game.
