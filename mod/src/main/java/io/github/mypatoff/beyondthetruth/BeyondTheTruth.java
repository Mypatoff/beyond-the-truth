package io.github.mypatoff.beyondthetruth;

import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.AddReloadListenerEvent;
import org.slf4j.Logger;

/**
 * Where the mod starts. There is no Main method: NeoForge finds this class by its
 * {@code @Mod} annotation and creates it once while the game loads, both in the
 * game you play and on a server.
 */
@Mod(BeyondTheTruth.MOD_ID)
public final class BeyondTheTruth {
    /** The name the game knows us by. Must match mod_id in gradle.properties. */
    public static final String MOD_ID = "beyondthetruth";

    private static final Logger LOGGER = LogUtils.getLogger();

    /** NeoForge passes in whatever the constructor asks for, here two things. */
    public BeyondTheTruth(IEventBus modBus, ModContainer container) {
        LOGGER.info("{} {} is loaded",
                container.getModInfo().getDisplayName(),
                container.getModInfo().getVersion());

        // The mod bus carries events about loading; NeoForge.EVENT_BUS carries what happens in the game.
        // addListener is Java's version of C#'s += on an event.
        ModItems.ITEMS.register(modBus);
        modBus.addListener(ModItems::addToCreativeTabs);
        NeoForge.EVENT_BUS.addListener(StartingItems::onPlayerJoin);

        ModData.ATTACHMENTS.register(modBus);
        modBus.addListener(KillCounter::registerMessages);
        NeoForge.EVENT_BUS.addListener(KillCounter::onDataSync);
        // LOWEST: heard last, so that a death another mod has called off is not counted.
        NeoForge.EVENT_BUS.addListener(EventPriority.LOWEST, KillCounter::onDeath);
        NeoForge.EVENT_BUS.addListener((AddReloadListenerEvent event) ->
                event.addListener(new KillMarkSettings.Loader()));

        JavaExercises.run(); // Step 0.2
    }
}
