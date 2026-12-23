package io.github.mypatoff.beyondthetruth;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

/** Gives a player what they arrive with, once. */
final class StartingItems {
    /** The mark we leave on a player who has had their things. */
    private static final String GIVEN = BeyondTheTruth.MOD_ID + ":starting_items_given";

    private StartingItems() {
    }

    /** Runs on the server every time a player joins. */
    static void onPlayerJoin(PlayerEvent.PlayerLoggedInEvent event) {
        Player player = event.getEntity();

        // Minecraft saves this data with the player. The part under PERSISTED_NBT_TAG
        // is also copied to the new body after a death.
        CompoundTag saved = player.getPersistentData().getCompound(Player.PERSISTED_NBT_TAG);
        if (saved.getBoolean(GIVEN)) {
            return;
        }

        // An Item is the kind of thing; an ItemStack is the one you hold.
        ItemStack sword = new ItemStack(ModItems.NOTCHED_PRACTICE_SWORD.get());
        if (!player.addItem(sword)) {
            player.drop(sword, false); // no room: at their feet
        }

        saved.putBoolean(GIVEN, true);
        player.getPersistentData().put(Player.PERSISTED_NBT_TAG, saved);
    }
}
