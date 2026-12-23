# Step 0.9: automatic builds, and a server

Every pull request, and every change to `main`, is now built and tested on GitHub's computers. The server for friends can be set up, but has not run yet: that needs Minecraft's EULA accepted, and a friend.

## Read

`.github/workflows/build.yml`, top to bottom. It does what you would do by hand: get the code, get Java 21, `./gradlew build`, `./gradlew runGameTestServer`, keep the jar.

## Using it

- On a pull request, a green tick means it built and the tests passed. A red cross opens the log of the step that failed.
- The mod file: open the run under the **Actions** tab and download `beyondthetruth-mod` at the bottom of the page.
- The first run is slow, because it downloads and unpacks Minecraft.

## Why it is written this way

- **A clean machine.** It has none of what is on your laptop, so it finds a file you forgot to commit.
- **It can only read.** It has no passwords and publishes nothing.
- **Actions are fixed to a commit,** written as the long code after `@`. A tag such as `v7` can be moved to different code; a commit cannot.

## Exercise

Break a test on purpose on a branch (expect 2 kills after one zombie), open a pull request, and read the log until you find the line that says what went wrong.

## The server

`pack/JOIN.md` says how to set it up and how a friend joins. `pack/setup-server.py` does the setting up.

- **A dedicated server is its own program,** with no window and none of the client's classes. That is why screen code lives in `client/`.
- **The server folder is made, not kept.** NeoForge and the mods are downloaded and checked against their checksums, so the script can rebuild it. Only the world and the settings are worth a backup.
- **Both sides need the same mods,** except those only for the screen, which the server leaves out (`side` in `pack/mods/*.pw.toml`).

