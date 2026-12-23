# Step 0.1: the development setup

There is now a mod. It does one thing: it says in the log that it has loaded.

## Set up your computer (once)

```bash
sudo pacman -S jdk21-openjdk intellij-idea-oss
```

Java 21 is what Minecraft 1.21.1 runs on. IntelliJ IDEA is the editor; to C# eyes it is Rider for Java.

In IntelliJ choose **Open** and pick the `mod/` folder, not the whole repository. Let it finish importing (slow the first time). The run buttons then appear in the Gradle panel under `Tasks > mod development`.

From a terminal it works without the editor:

```bash
cd mod
./gradlew runClient
```

On the title screen, **Mods** should list Beyond The Truth. To stop the game, quit it as usual, or press Ctrl+C in the terminal.

## Read in this order

1. `mod/src/main/java/.../BeyondTheTruth.java`: the whole mod.
2. `mod/gradle.properties`: the names and version numbers.
3. `mod/src/main/templates/META-INF/neoforge.mods.toml`: what NeoForge reads about us.
4. `mod/build.gradle`: how it is all built.

## Why it is written this way

- **Gradle** is `dotnet build` and NuGet in one. `gradlew` is a small script that downloads the right Gradle, so everyone builds with the same one.
- **Folders are packages.** `io/github/mypatoff/beyondthetruth/` must match the `package` line in the file, unlike a C# namespace. The long name keeps our classes from colliding with another mod's.
- **No `Main`.** Minecraft is the program; NeoForge finds our class by `@Mod` (an annotation is what C# calls an attribute) and creates it.
- **Versions live in one file**, `gradle.properties`, and are filled into the `.toml` at build time.
- The first build is slow because Gradle downloads Minecraft and unpacks it into readable Java. Later builds are quick. In IntelliJ you can then jump into Minecraft's own code with Ctrl+B, which is the best documentation there is.

## Exercise

Add your own line to the constructor, for example the `MOD_ID`, run the game and find the line in the terminal. `{}` in a log message works like `{0}` in C#.
