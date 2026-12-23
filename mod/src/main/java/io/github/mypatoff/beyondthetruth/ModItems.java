package io.github.mypatoff.beyondthetruth;

import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.item.component.ItemLore;
import net.minecraft.world.item.component.Unbreakable;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

/** Every item of our mod. */
final class ModItems {
    /** A list of items waiting for the game to ask for them. BeyondTheTruth hands it to NeoForge. */
    static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(BeyondTheTruth.MOD_ID);

    /** Its id in the game is beyondthetruth:notched_practice_sword. It hits like a stone sword. */
    static final DeferredItem<SwordItem> NOTCHED_PRACTICE_SWORD = ITEMS.register("notched_practice_sword",
            () -> new SwordItem(Tiers.STONE, keepsake("notched_practice_sword")
                    .attributes(SwordItem.createAttributes(Tiers.STONE, 3, -2.4F))));

    private ModItems() {
    }

    /**
     * What the things the parents left have in common: one to a slot, never wears out,
     * does not burn, and carries its line from STORY.md (the text is in the language file).
     */
    private static Item.Properties keepsake(String name) {
        Component description = Component
                .translatable("item." + BeyondTheTruth.MOD_ID + "." + name + ".description")
                .withStyle(ChatFormatting.GRAY);
        return new Item.Properties()
                .stacksTo(1)
                .fireResistant()
                .component(DataComponents.UNBREAKABLE, new Unbreakable(false))
                .component(DataComponents.LORE, new ItemLore(List.of(description)));
    }

    /** So that the items can be found in creative mode. */
    static void addToCreativeTabs(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.COMBAT) {
            event.accept(NOTCHED_PRACTICE_SWORD);
        }
    }
}
