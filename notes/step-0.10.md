# Step 0.10: tests

The kill counter is now checked inside a real world, with nobody playing.

```bash
cd mod
./gradlew runGameTestServer
```

It starts a server with no window, runs the tests, and stops. The last lines say how many passed; a failure names the test and what it expected.

## Read in this order

1. `mod/src/main/java/.../BeyondTheTruthTests.java`: four tests.
2. `mod/src/main/resources/data/beyondthetruth/structure/empty.nbt`: the little space each test gets (3x3x3 blocks of air). It is a binary file, the same kind the game's structure blocks save.

## Why it is written this way

- **A test is a method marked `@GameTest`,** like `[Fact]` in xUnit. The `helper` spawns things and asserts.
- **It runs in the real game** because most of our rules are events. A test with no game would only check that we can add 1.
- **The stand-in player joins for real,** so the joining events fire. It has no screen behind it, which is why `KillCounter.send` checks before sending. The first run of these tests found that it did not.
- Tests share one server and run side by side, so each makes its own player and removes it at the end.

## Exercise

Write a test that a killed player still has their count. `PlayerList.respawn` gives you the new body. Make it fail first, by removing `.copyOnDeath()`.
