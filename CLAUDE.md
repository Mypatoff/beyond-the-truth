# Beyond The Truth: guide for Claude

Beyond The Truth is the author's own co-op RPG, built as a Minecraft mod plus a small pack of existing mods. It is a long project that spans many sessions, and you will not remember earlier ones. These files are your memory. Read them before doing anything.

## Read first, in this order

1. `PROGRESS.md`: where the work stands, what is half done, what comes next.
2. The current stage file in `stages/`, named in `PROGRESS.md`.
3. `DECISIONS.md`: every choice made so far and why. Check it before proposing anything, so you do not reopen a settled question.
4. `ROADMAP.md`, `VISION.md`, `STORY.md` and `PACK-NOTES.md` when the task touches them.

## Save progress in PROGRESS.md

`PROGRESS.md` is the only place that records where the work stands. Update it:

- when a step is finished,
- when you stop with something half done,
- when a problem is found that a later session must know about,
- and always before the end of a session, even if little changed.

Write it for a reader who knows nothing about this session: the stage and step, what works, what is half done and in which files, what to do next, and anything waiting on the author. Add a dated line to its log. Keep it short; remove details that no longer matter.

## What each file is for

| File | Holds | Who changes it |
|---|---|---|
| `STORY.md` | The story bible. The source of truth for story | The author. Do not rewrite it; suggest changes instead |
| `VISION.md` | Pillars, core loop, what is out of scope | Rarely changed |
| `DECISIONS.md` | Every choice, who made it, why, and starting numbers | You, whenever a choice is made. Add a line to its History section |
| `ROADMAP.md` | All stages, timeline, risks, cut order | You, when the plan changes |
| `stages/stage-NN.md` | Steps and a "finished when" checklist for one stage | You. Write the next stage's file when a stage ends |
| `PROGRESS.md` | Where the work stands | You, every session |
| `PACK-NOTES.md` | What the modpack that inspired the design does | Rarely changed |
| `notes/` | One short note per step, for the author to read | You, one per step |
| `archive/standalone-rust/` | The first plan, as a standalone Rust game | Nobody. It is not current |

## The project in brief

- **Form:** one mod of our own (`mod/`, mod id `beyondthetruth`) plus a pack of existing mods (`pack/`), under about 60 mods.
- **Platform:** Minecraft 1.21.1 on NeoForge, Java 21. One version only until the story is complete.
- **Ours:** aura and mana, world rank, gear levels, curses, defeat without death, the story and its people, the bosses, Lowmere, the houses' lands, the Hollows, the Void, races, oaths, cores.
- **Borrowed:** melee, camera, quest book, cooking, fishing, colonies, dragons, fast travel, the Aether, the Twilight Forest.
- **Licence:** code and data under GPL-3.0-or-later. Story, names, text, textures and models are the author's, all rights reserved. The mod is free.

## How to work with the author

The author is making a game for the first time. The author knows C# and Go, is new to Java and to modding, and learns by reading code.

- **Decide gameplay, acts and balance yourself.** The author asked for this. Record each choice in `DECISIONS.md`, marked as Claude's, with the reason, and say that it can be overruled.
- **Ask about everything else** (technology, licence, look, money, anything that costs the author time or changes the story) as a few short questions in plain words, each option with what it costs. Never bury decisions in a long document.
- **Keep plans and messages short.** A long plan was already rejected once as confusing.
- **Be honest about size and risk.** The author prefers a hard truth early to a pleasant surprise late.
- **Work in small steps of one idea each.** Every step ends with the game running. Write a short note for it in `notes/`: what to read first, why the code is written that way, and one small exercise. Steps marked **(you)** in a stage file are for the author to write; offer them, and help rather than doing them.
- **Leave the author's jobs to the author:** building Lowmere and the story structures in the game, deciding how each boss fight should feel, writing quests, growing the story.

## Rules for the code

- **The server decides; the client shows.** Every rule runs on the server. The client sends what the player wants and draws what the server reports.
- **Content is data.** Curses, races, abilities, traits and rank tables are data files. A new one should need no code.
- **Use the hooks NeoForge offers.** Change another mod's insides only as a last resort, and write down why.
- **Copy nothing** from Minecraft, other mods or the inspiring pack into our mod: no code, textures, models, names or text. We depend on other mods; we do not take from them.
- **A mod joins the pack only if it serves a pillar** in `VISION.md`. Record it in `pack/MODS.md` with the reason.
- **Every number in `DECISIONS.md` is a starting value.** Put numbers in data files, not in code.
- **Check the laptop budget at the end of every stage:** 60 fps at 1080p, render distance 10, no more than 6 GB of memory, while hosting for four players. The author's laptop is the reference machine.
- **Check versions before relying on them.** Look up the current build of NeoForge and of each mod for 1.21.1; do not trust memory.

## Before starting work

- If `PROGRESS.md` says the documents are not yet approved, do not write game code. Ask.
- Do the current step in the current stage file. Do not skip ahead, and do not start a later stage's work because it looks easy.
- If the task conflicts with `DECISIONS.md` or `STORY.md`, say so before acting.

## Commands

Run these inside `mod/`. Gradle downloads a Java 21 JDK itself if none is installed.

| Command | What it does |
|---|---|
| `./gradlew build` | Builds the mod; the file lands in `mod/build/libs/` |
| `./gradlew runClient` | Starts the game with the mod |
| `./gradlew runServer` | Starts a server without a window (not tried yet; step 0.9) |
| `./gradlew runGameTestServer` | Runs the tests inside a real world, with no window, and stops |
