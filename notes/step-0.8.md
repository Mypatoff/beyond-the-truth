# Step 0.8: the first data file

The kill mark turns gold at a number read from a file.

## Read in this order

All under `mod/src/main/`.

1. `resources/data/beyondthetruth/settings/kill_mark.json`: the file.
2. `java/.../KillMarkSettings.java`: reading and checking it.
3. `java/.../KillCounter.java`: `send` uses it; `onDataSync` sends again after a reload.

## Why it is written this way

- **Data, not code.** The number can change without building the mod, and a pack or a world can replace the file with its own. Curses, races and abilities will work like this.
- **A Codec** says what the file must look like: here one field, a whole number of at least 1. Think of a `JsonSerializer` that also validates.
- **A wrong file is reported, not fatal.** The log names the file and the problem, and the default is used.
- **Only the server reads it.** The client is sent the answer (gold or not), so every client follows the server's file.

## Try it

Start the game, open a world, then:

1. Change `highlight_at` to `1`.
2. In a second terminal, in `mod/`: `./gradlew processResources` (this copies your change to where the running game reads).
3. In the game: `/reload` (needs cheats on). Kill one monster, or look at your mark if you already have one.

Then write `"ten"` instead of a number, reload, and find the complaint in the log.

## Exercise

Add a second field, the colour to use, as a number. Follow it from the file to the screen.
