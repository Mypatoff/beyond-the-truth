# Step 0.6: the first item

A new player now arrives with the notched practice sword.

## Read in this order

All under `mod/src/main/`.

1. `java/.../ModItems.java`: the sword.
2. `resources/assets/beyondthetruth/`: its name and text (`lang/`), how it is held (`models/item/`), its picture (`textures/item/`).
3. `java/.../StartingItems.java`: giving it, once.
4. `resources/data/`: the melee moves (`weapon_attributes/`) and the `swords` tag.
5. `BeyondTheTruth.java`: the three new lines that connect it all.

## Why it is written this way

- **Registering.** The game must know every kind of item before a world opens. We do not create one directly; we hand `DeferredRegister` a recipe (`() -> new SwordItem(...)`, a `Func<SwordItem>`) and it is called at the right moment.
- **Item and ItemStack.** There is one `Item` for all practice swords. The one in your hand is an `ItemStack`: that item, a count, and its own data. Gear levels in Stage 1 will live on the stack.
- **The text is not in the code.** The code holds a key, the language file holds the words, so the game can be translated.
- **assets and data.** `assets/` is what the client draws; `data/` is what the server's rules use.
- **Once per player.** A mark saved with the player stops a second sword. It runs on the server only, so friends cannot give themselves one.

## Try it

`./gradlew runClient`, make a new world, and look in your first slot. To get another: creative mode, Combat tab, or `/give @s beyondthetruth:notched_practice_sword`.

The melee mod is part of the pack, not of this project, so here the sword swings like any Minecraft sword.

## Exercise (yours): the silver ring

The second thing left with the child. Follow the sword:

1. In `ModItems`, register `silver_ring` with `ITEMS.register("silver_ring", () -> new Item(keepsake("silver_ring")))`.
2. Add its name and its line from `STORY.md` to `en_us.json`.
3. Add `models/item/silver_ring.json` with parent `minecraft:item/generated`, and draw a 16x16 `textures/item/silver_ring.png`.
4. Put it in a creative tab, and give it to new players beside the sword. Players who already joined are marked as served, so test in a new world.
