# Beyond The Truth: progress

The one place that records where the work stands. Update it every session (see `CLAUDE.md`).

## Now

- **Stage:** 0, Foundations (`stages/stage-00.md`).
- **Step:** 0.1 to 0.4, 0.6, 0.7, 0.8 and 0.10 done. Left: the hosting run of 0.5 (solo measured and within budget: `notes/stage0-step5.md`) and running the server for 0.9 (prepared: `pack/setup-server.py`, `pack/JOIN.md`). Automatic builds run on every pull request and on `main`.
- **State:** `pack/MODS.md` names a mod for every borrowed pillar. `mod/` builds and runs on NeoForge 21.1.268; a new player gets the practice sword, the server counts monster kills and shows the number, and 4 in-game tests pass (`./gradlew runGameTestServer`). The pack in `pack/` (12 mods) runs with our mod. To play it: `python3 pack/sync-mods.py mod/run`, then `./gradlew runClient` in `mod/`. Repo: `github.com/Mypatoff/beyond-the-truth` (public).

## Who is doing what

Three sessions work on this at once. Each step is one pull request into `main`.

| Session | Job |
|---|---|
| `head` | Reviews, fixes and merges pull requests. Keeps this file |
| `arm1` | The mod: steps 0.1, 0.2, then 0.6, 0.7, 0.8, 0.10 |
| `arm2` | The pack: steps 0.3, 0.4, then 0.5 |

## Waiting on the author

- **The hosting run (0.5), planned for 2026-12-25:** `python3 pack/bench/run.py --only hosting`, about 10 minutes with the laptop untouched. Its fix (no early loading window for the second player) is untested.
- **Minecraft's EULA,** which the author has to accept before a server can run (0.9).
- **How a friend reaches the server:** same network, a router port forward, or a private network program (`pack/JOIN.md`). The server only lets in paid Java Edition accounts.
- Not blocking: open `mod/` in IntelliJ and check that it imports (`notes/step-0.1.md`). Java 21 and IntelliJ are installed.
- Yours when you have time: the three Java exercises (`notes/step-0.2.md`) and the silver ring (`notes/step-0.6.md`).
- Camera: it starts over the right shoulder, while the stage goal says "behind the character". Compare and choose (`notes/stage0-step4.md`).

On 2026-12-24 the author told the sessions to build according to the plan.

## Next

1. Step 0.5: the hosting run, then add its numbers to `notes/stage0-step5.md`.
2. Step 0.9: run the server once the author accepts the EULA, and have a friend join.
3. Then check `stages/stage-00.md` "Finished when" and write the next stage's file.

## Side job, outside this repo

The author also wants bugs and balance fixed in the modpack they already play with their friend. Waiting for their list. Work on a copy; keep it out of this repo.

## Known open points

- Not yet tried: importing the exported pack into a launcher, a dedicated server, two players, anyone joining a server.
- Dying drops the practice sword (keeping items is step 1.8), and a despawned one is not given back. Its texture is a placeholder.
- Export for CurseForge with `python3 pack/curseforge.py export`, never with packwiz's own command, which copies other people's mod files into the zip (`pack/README.md`).
- FTB Quests, The Twilight Forest and MineColonies are on CurseForge only.
- The Aether brings the Accessories slot mod; prefer it over Curios.
- Who makes the creature models is undecided. Needed before Stage 2's bosses.

## Log

Newest first.

- **2026-12-24:** first measurement. Solo is within budget; the hosting run failed and is left for 2026-12-25.
- **2026-12-24:** the CurseForge export (PR #13) merged. It holds links, not mod files. Importing or uploading it is untried.
- **2026-12-24:** the measuring tool merged (PR #12). No numbers yet.
- **2026-12-24:** server setup (PR #10) and a log message fix (PR #11) merged. A wrong or missing `kill_mark.json` was checked: it is logged and the default is used.
- **2026-12-24:** automatic builds merged (PR #9).
- **2026-12-24:** steps 0.6, 0.7, 0.8 and 0.10 merged (PRs #5 to #8).
- **2026-12-24:** steps 0.2 (PR #3) and 0.4 (PR #4) merged.
- **2026-12-24:** step 0.1 merged (PR #2). Not yet checked: IntelliJ import, `runServer`, the Mods screen by eye.
- **2026-12-24:** step 0.3 merged (PR #1). The dodge roll is Combat Roll.
- **2026-12-24:** building started. Work split between three sessions (see above).
- **2026-12-24:** the author named the game Beyond The Truth. Mod id is now `beyondthetruth`, the repo `beyond-the-truth`, the project folder `btt`.
- **2026-12-24:** at the author's request, created the public GitHub repo and pushed. Added the licence files and a short README.
- **2026-12-24:** `CLAUDE.md` and this file created. Progress moved here from `ROADMAP.md`.
- **2026-12-24:** the author asked to keep the Nether, the End, the Aether and the Twilight Forest, and to add plot worlds and a Void. `DECISIONS.md` H2 and H3 rewritten; the Void became Stage 7.
- **2026-12-24:** the author chose a Minecraft mod over the standalone game. Minecraft 1.21.1 on NeoForge, our own mod plus a small pack. All documents rewritten; the Rust plan moved to `archive/standalone-rust/`.
- **2026-12-24:** first plan written, as a standalone Rust game with Bevy. The author chose a block world, open source and the GPL.
- **2026-12-24:** `STORY.md` and the inspiring modpack read in full. `PACK-NOTES.md` written.
