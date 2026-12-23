# Play together

Two parts: the host sets up the server once; each friend installs the game once.

**Not tried yet:** nobody has followed these to the end. A server has been set up as far as Minecraft's licence question, and no launcher has imported the pack file.

## Host: set up the server

You need Python 3.11 or newer, Java 21, and our mod's file, `beyondthetruth-<version>.jar`. Get the file from the latest run on `main` under **Actions** on GitHub (`beyondthetruth-mod`, a zip with the jar inside), or build it with `./gradlew build` in `mod/`.

From the repository root:

```sh
python3 pack/setup-server.py ~/btt-server --mod path/to/beyondthetruth-0.1.0.jar
```

It ends by printing the command that starts the server. The first start stops at once and writes `eula.txt`. Running a server means accepting [Minecraft's EULA](https://aka.ms/MinecraftEULA): read it, and if you agree, change `eula=false` to `eula=true`. Start the server again. It is ready when it says `Done`.

In the server's window:

```
whitelist add FriendsName
whitelist on
stop
```

The first two let only the people you name join. `stop` saves and closes the server.

After the mod or the pack changes, run `setup-server.py` again. The world and settings stay.

## Host: make the pack file for friends

This needs packwiz (see `README.md`). In `pack/`:

```sh
packwiz modrinth export
```

Send each friend the `.mrpack` file it makes **and** our mod's `.jar`. The jar must be the same one the server has.

## Host: let friends reach you

- **Same network** (same home Wi-Fi): they use your local address, shown by `ip -4 -brief addr`, often starting `192.168.`.
- **Over the internet,** one of these:
  - Forward TCP port 25565 on your router to your computer. Free, but it opens your computer to the internet, so keep the whitelist on. Some internet providers do not allow it.
  - Install a private network program such as Tailscale on both computers and use the address it gives. Nothing is opened to the internet, but each friend installs one more thing, and its free plan has limits.

## Friend: join

You need your own Minecraft: Java Edition account.

1. Install [Prism Launcher](https://prismlauncher.org) or the [Modrinth App](https://modrinth.com/app) and sign in.
2. Add a new instance from a file, and pick the `.mrpack` you were sent.
3. Add `beyondthetruth-<version>.jar` to that instance's mods.
4. In the launcher's settings give the game 4 to 6 GB of memory. If it asks which Java, choose 21.
5. Start the game, choose **Multiplayer**, then **Add Server**, and type the address the host gives you.

You should arrive holding the notched practice sword, with a kill count in the top left corner.
