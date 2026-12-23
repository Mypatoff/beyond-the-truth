# Step 0.7: data that belongs to a player

The server counts the monsters each player kills, and a mark in the top left corner shows your own number.

## Read in this order

All under `mod/src/main/java/.../`.

1. `ModData.java`: the number that is saved with a player.
2. `KillCounter.java`: the rule, on the server.
3. `KillCountPayload.java`: the message.
4. `client/ClientKillCount.java`, then `client/KillCountMark.java`: keeping it and drawing it.
5. `client/BeyondTheTruthClient.java`: the client-only half of the mod.

## The two sides

The **server** runs the world; the **client** draws it and reads your keys. They are two sides even when you play alone, because the game then runs a server inside itself. So a kill goes like this:

> monster dies (server) → server adds 1 and saves → sends a message → client remembers it → client draws it

The client never adds anything up. If it did, it could be changed to claim any number, and two players could see different truths. Ranks, aura, mana, curses and story will all follow this path.

## Why it is written this way

- **Attachment** is NeoForge's way of hanging our own data on a player. `serialize` saves it; `copyOnDeath` keeps it, because after a death the game builds a new player object.
- **Codec and StreamCodec** say how a value is written and read: a Codec for saved files, a StreamCodec for the network.
- **Send when it changes, and on joining.** Sending every tick would be waste.
- **`client/`** holds what may only run where there is a screen. A dedicated server has no screen classes, and touching one there crashes it.
- NeoForge can also copy an attachment to the client by itself (`.sync`). We write the message by hand here because later steps need messages of their own.

## Try it

Kill a zombie and watch the number. Leave and join again, then die: it stays. Arrow kills count; a kill by your wolf does not.

## Exercise

Also count how often each player has died. Follow `KILLS` from start to finish: an attachment, an event, and a second field in the message.
