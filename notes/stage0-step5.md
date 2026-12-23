# Stage 0, step 5: the first measurement

**Read first:** the results below, then `pack/bench/run.py`.

Measured 2026-12-24 on the laptop, plugged in, full screen on its 1920x1080, 60 Hz screen, with our mod and the 12 pack mods. The game flew by itself (`python3 pack/bench/run.py`).

## What it says

- **Playing alone, the target is met** at render distance 10: 60 fps standing, 59 flying into new land, about 2 GB of memory (limit 6).
- **It dips while new land loads:** the slowest 1% of frames run at about 25 fps.
- **The performance mods are worth keeping.** Without them there were 18 stutters over 50 ms at distance 10 instead of 1.
- **Loading:** 33 s to the title screen, then 19 s to make a new world.

## What it does not say

- **Hosting a second player has no numbers yet.** The second player never joined: its hidden window stalled NeoForge's early loading window. `run.py` now turns that off for the second player; this fix has not been run.
- The frame rate is capped at 60 by the screen, so it does not show how much room is left.
- No fights and few mobs.

## Why it is written this way

- **The slowest 1%** matters more than the average: you feel a stutter, not a mean.
- **Flying into new land** is the worst ordinary case, because the server must generate it while the client draws it.
- **A temporary copy of `mod/`** gets the measuring code, so none of it ships in the mod.

## Exercise

Compare the `pack` and `without` lines at distance 12, standing. Which number would you notice while playing, and which only on paper?

## Raw results

```
building pack/host
building hosting/host
building hosting/guest
building without/host
=== pack === 2026-12-24 04:14 | plugged in: yes | load: 2.38 | memory free: 10.6 GB | screen locked: no
loaded: 33 s from start of the game to the title screen
loaded: 19 s to make and enter a new world
result: distance=8 | standing | fps=60 | 1%low=37 | worst=37 ms | over50ms=0 | server=9.8 ms/tick | memory=1.5 GB | heap=0.7 GB
result: distance=8 | flying into new land | fps=59 | 1%low=23 | worst=72 ms | over50ms=2 | server=15.5 ms/tick | memory=1.7 GB | heap=0.7 GB
result: distance=10 | standing | fps=60 | 1%low=41 | worst=37 ms | over50ms=0 | server=9.7 ms/tick | memory=1.8 GB | heap=0.8 GB
result: distance=10 | flying into new land | fps=59 | 1%low=25 | worst=77 ms | over50ms=1 | server=14.0 ms/tick | memory=1.9 GB | heap=1.0 GB
result: distance=12 | standing | fps=60 | 1%low=30 | worst=53 ms | over50ms=1 | server=14.5 ms/tick | memory=2.1 GB | heap=1.1 GB
result: distance=12 | flying into new land | fps=59 | 1%low=24 | worst=57 ms | over50ms=5 | server=21.0 ms/tick | memory=2.2 GB | heap=1.2 GB
done
=== hosting === 2026-12-24 04:22 | plugged in: yes | load: 2.35 | memory free: 10.3 GB | screen locked: no
loaded: 33 s from start of the game to the title screen
loaded: 19 s to make and enter a new world
waiting for the second player
FAILED: the second player never arrived
the test world is closed
hosting: did not finish
=== without === 2026-12-24 04:30 | plugged in: yes | load: 1.58 | memory free: 10.3 GB | screen locked: no
loaded: 32 s from start of the game to the title screen
loaded: 23 s to make and enter a new world
result: distance=8 | standing | fps=60 | 1%low=32 | worst=43 ms | over50ms=0 | server=11.2 ms/tick | memory=1.8 GB | heap=0.9 GB
result: distance=8 | flying into new land | fps=55 | 1%low=17 | worst=78 ms | over50ms=24 | server=13.4 ms/tick | memory=1.9 GB | heap=0.9 GB
result: distance=10 | standing | fps=60 | 1%low=29 | worst=58 ms | over50ms=1 | server=12.5 ms/tick | memory=2.0 GB | heap=1.0 GB
result: distance=10 | flying into new land | fps=57 | 1%low=18 | worst=100 ms | over50ms=18 | server=11.6 ms/tick | memory=2.1 GB | heap=1.1 GB
result: distance=12 | standing | fps=51 | 1%low=15 | worst=83 ms | over50ms=38 | server=32.5 ms/tick | memory=2.4 GB | heap=1.3 GB
result: distance=12 | flying into new land | fps=55 | 1%low=17 | worst=70 ms | over50ms=31 | server=16.2 ms/tick | memory=2.5 GB | heap=1.4 GB
done
finished 04:37
```
