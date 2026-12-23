package io.github.mypatoff.beyondthetruth.client;

import io.github.mypatoff.beyondthetruth.BeyondTheTruth;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;

/** The small mark in the corner of the screen. */
final class KillCountMark {
    private static final int WHITE = 0xFFFFFF;
    private static final int GOLD = 0xFFAA00;

    private KillCountMark() {
    }

    static void register(RegisterGuiLayersEvent event) {
        event.registerAboveAll(
                ResourceLocation.fromNamespaceAndPath(BeyondTheTruth.MOD_ID, "kill_count"),
                KillCountMark::draw);
    }

    /** Called every frame, so it only reads and draws. */
    private static void draw(GuiGraphics graphics, DeltaTracker delta) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.options.hideGui) { // F1
            return;
        }
        Component text = Component.translatable("hud." + BeyondTheTruth.MOD_ID + ".kills", ClientKillCount.get());
        graphics.drawString(minecraft.font, text, 4, 4, ClientKillCount.highlighted() ? GOLD : WHITE);
    }
}
