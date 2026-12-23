# Stage 0: Shared ground

**Size:** 4 to 6 weeks at 10 hours a day. **Status:** not started.

## Goal

Prove the hard technical parts before anything depends on them: a block world that is generated as players travel, drawn at 60 fps on the laptop, changed by players, kept in sync between them, and saved.

There is no combat, no story and no Lowmere in this stage. That is on purpose. If the block world cannot run well on the laptop, nothing else matters, and it is far cheaper to learn that now.

## Playable at the end

Two players join the same world. They walk, jump, dig and build together, each seeing the other's changes at once. They quit. They start again, and everything is as they left it.

## Before the first step

- Check crates.io for the current stable Bevy and the versions of `bevy_replicon` and its transport crates that match it. Pin them. (`DECISIONS.md` A3)
- Set up fast builds: dynamic linking in development, a fast linker, optimised dependencies with an unoptimised game. A slow compile loop costs more than any other single thing in a Rust project.

## Steps

Each step ends with the game running and comes with a note in `notes/`. Steps marked **(you)** are good ones for the author to write, with tests provided as the guide.

### 0.1 Workspace

- A cargo workspace with the seven crates from `DECISIONS.md` (A11), most of them empty.
- The GPL licence file, the notice that story and art are reserved, a short README, git.
- Formatting, linting and a licence check for dependencies.
- **Runs:** a window opens and shows one cube.
- **Rust:** cargo, workspaces, crates, modules, `pub`.

### 0.2 Blocks, chunks and coordinates

- In `voxel`: a block id, a chunk of 32 × 32 × 32 blocks, and three kinds of position (a block in the world, a chunk, a block inside a chunk) as separate types so they cannot be mixed up.
- Converting between them, including below zero, where ordinary division gives the wrong answer.
- A chunk is either one block type throughout or a full array.
- **Runs:** tests only.
- **Rust:** structs, newtypes, enums, `impl`, integer maths, unit tests.
- **(you)** the coordinate conversions.

### 0.3 The first mesh

- A mesher that takes one chunk and produces triangles, skipping every face that touches another solid block. Its output is plain data, with no Bevy types.
- The client turns that data into something Bevy can draw.
- **Runs:** one chunk of test terrain on screen.
- **Rust:** `Vec`, slices, iterators, borrowing.

### 0.4 A world of chunks

- In `worldgen`: simple hills from noise, the same every time for the same seed.
- A map from chunk position to chunk. Chunks load around a flying camera.
- Meshing looks at neighbouring chunks, so no faces appear where two chunks meet.
- **Runs:** fly over endless hills. It will stutter; the next step fixes that.
- **Rust:** `HashMap`, `Option`, references between data that lives in a map.

### 0.5 Work off the main thread

- Generating and meshing run on worker threads. Results come back through channels.
- Nearest chunks first. Chunks far behind the camera are dropped.
- **Runs:** fly over the hills with no stutter.
- **Rust:** threads, channels, `Arc`, `Send` and `Sync`, why the compiler refuses some sharing.

### 0.6 First measurement, and the fast mesher

- Measure on the laptop at view distances of 4, 6 and 8 chunks: frame rate, worst frame, memory, time to generate a chunk, time to mesh one.
- Then greedy meshing (merging flat runs of the same block into one rectangle), a compact vertex format, and ambient occlusion baked into the vertices.
- Measure again. Write both sets of numbers into `notes/`.
- **Runs:** the same world, faster and with soft shading in the corners.
- **Rust:** benchmarks, bit operations, reading a profiler.
- **(you)** baked ambient occlusion, from the simple mesher's version.

### 0.7 A body in the world

- In `sim`: a box that collides with blocks, gravity, walking, jumping, stepping up one block.
- The simulation runs at a fixed 20 steps a second. Drawing blends between steps so movement stays smooth.
- Movement is a pure function: the same state and the same input always give the same result. Prediction in step 0.10 depends on this.
- **Runs:** walk and jump over the hills.
- **Rust:** traits, pure functions, floating-point care, tests for movement.

### 0.8 Breaking and placing

- A ray from the camera steps through the grid to find the block being looked at and the face it hits.
- Break and place. The chunk is meshed again, and so is its neighbour when the block is on an edge.
- **Runs:** dig a hole, build a tower.
- **Rust:** small algorithms, returning rich results with enums.
- **(you)** the ray through the grid.

### 0.9 Server and client

- In `protocol`: the messages each side can send, as enums.
- The server is a headless program that owns the world. The client asks to join, and the server sends chunks, compressed, nearest first.
- For solo play the client starts the server in the background and connects to it.
- **Runs:** the same game as before, but the world now lives in another program.
- **Rust:** enums as messages, serde, `Result` and error types, child processes.

### 0.10 Two players

- Each player sees the other move, drawn slightly in the past so it is smooth.
- Your own movement is predicted at once and corrected when the server disagrees.
- A block edit is shown at once, sent to the server, checked, and sent on to everyone. A refused edit is undone.
- **Runs:** two clients on one machine, digging and building together.
- **Rust:** shared code that runs on both sides, buffers of past inputs.

### 0.11 Saving

- The world records its seed and its generator version.
- Only chunks that players changed are written to disk. The rest are generated again.
- Player positions are saved. The world saves on a timer and on a clean shutdown.
- **Runs:** build something, quit, start again, and it is there.
- **Rust:** files, binary formats, version numbers in saved data.

### 0.12 Second measurement and the hard tests

- The full budget on the laptop: client and server together.
- Artificial delay and packet loss on the network.
- A build for Windows, made automatically, and run on a real Windows machine.
- A friend joins over the local network or the internet.
- Fix what these find.

## Finished when

All of these are true:

- [ ] Two players on two machines can walk, dig and build together.
- [ ] After a restart the world is as it was left.
- [ ] On the laptop, hosting and playing: at least 60 fps at 1080p with a view distance of 8 chunks.
- [ ] No frame longer than 50 ms while running across new terrain.
- [ ] Client and server together use less than 3 GB of memory.
- [ ] With 150 ms of delay and 2% packet loss, movement stays smooth and the two worlds never disagree.
- [ ] The game builds and runs on Windows.
- [ ] The author can explain, in their own words, how a block change travels from one player's click to the other player's screen.

## If the frame rate fails

Try these in order, and stop at the first that works:

1. Draw at 75% resolution and scale up.
2. Lower the default view distance to 6 chunks and offer 8 as a setting.
3. Simpler meshes for distant chunks.
4. Rethink how chunks are sent to the graphics card.

If none works, stop and reconsider the block size or the form of the world before starting Stage 1.

## Main risks

- **Frame rate on integrated graphics.** The reason this stage exists.
- **Compile times.** Addressed before the first step.
- **Prediction bugs** that only show under delay. Movement is kept a pure function so they can be found with tests.
- **Too much polish.** This stage needs correct and fast, not pretty. Flat colours are enough.

## Not in this stage

Combat, enemies, Lowmere, items and inventory, biomes, caves, light, water, sound, menus beyond a way to join.
