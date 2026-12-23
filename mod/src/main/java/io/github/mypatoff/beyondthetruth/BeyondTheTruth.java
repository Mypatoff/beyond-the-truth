package io.github.mypatoff.beyondthetruth;

import com.mojang.logging.LogUtils;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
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

    /** NeoForge passes in whatever the constructor asks for, here the description of our own mod. */
    public BeyondTheTruth(ModContainer container) {
        LOGGER.info("{} {} is loaded",
                container.getModInfo().getDisplayName(),
                container.getModInfo().getVersion());

        JavaExercises.run(); // Step 0.2
    }
}
