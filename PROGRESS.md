# Beyond The Truth: progress

The one place that records where the work stands. Update it every session (see `CLAUDE.md`).

## Now

- **Stage:** 0, Foundations (`stages/stage-00.md`).
- **Step:** none started.
- **State:** planning is complete. No code exists. There is no `mod/`, `pack/` or `notes/` folder yet. Git is set up and pushed to the public repo `github.com/Mypatoff/beyond-the-truth`, with `LICENSE`, `NOTICE.md` and `README.md`.

## Who is doing what

Three sessions work on this at once. Each step is one pull request into `main`.

| Session | Job |
|---|---|
| `head` | Reviews, fixes and merges pull requests. Keeps this file |
| `arm1` | The mod: steps 0.1, 0.2, then 0.6, 0.7, 0.8, 0.10 |
| `arm2` | The pack: steps 0.3, 0.4, then 0.5 |

## Waiting on the author

Nothing. On 2026-12-24 the author told the sessions to build according to the plan.

## Next

1. Step 0.1: install Java 21 and an editor, create the mod project in `mod/` from NeoForge's template for Minecraft 1.21.1. Git and the licence files are already done.
2. Step 0.2: the short guide to Java for someone who knows C#.
3. Step 0.3: the mod check, written to `pack/MODS.md`.

## Known open points

- A dodge-roll mod for NeoForge 1.21.1 was not confirmed. Step 0.3 must find one or note that we write our own.
- Builds for 1.21.1 were found, but not yet run together, for: Better Combat, FTB Quests, GeckoLib, Farmer's Delight, MineColonies, Sodium, The Aether, The Twilight Forest, Ice and Fire community edition.
- Who makes the creature models is undecided. Needed before Stage 2's bosses.

## Log

Newest first.

- **2026-12-24:** building started. Work split between three sessions (see above).
- **2026-12-24:** the author named the game Beyond The Truth. Mod id is now `beyondthetruth`, the repo `beyond-the-truth`, the project folder `btt`.
- **2026-12-24:** at the author's request, created the public GitHub repo and pushed. Added the licence files and a short README.
- **2026-12-24:** `CLAUDE.md` and this file created. Progress moved here from `ROADMAP.md`.
- **2026-12-24:** the author asked to keep the Nether, the End, the Aether and the Twilight Forest, and to add plot worlds and a Void. `DECISIONS.md` H2 and H3 rewritten; the Void became Stage 7.
- **2026-12-24:** the author chose a Minecraft mod over the standalone game. Minecraft 1.21.1 on NeoForge, our own mod plus a small pack. All documents rewritten; the Rust plan moved to `archive/standalone-rust/`.
- **2026-12-24:** first plan written, as a standalone Rust game with Bevy. The author chose a block world, open source and the GPL.
- **2026-12-24:** `STORY.md` and the inspiring modpack read in full. `PACK-NOTES.md` written.
