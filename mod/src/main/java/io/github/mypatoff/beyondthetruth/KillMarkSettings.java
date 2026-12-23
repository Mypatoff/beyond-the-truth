package io.github.mypatoff.beyondthetruth;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.JsonOps;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Map;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import net.minecraft.util.profiling.ProfilerFiller;
import org.slf4j.Logger;

/**
 * What data/beyondthetruth/settings/kill_mark.json says. The server reads it when a
 * world opens and again on /reload.
 */
record KillMarkSettings(int highlightAt) {
    /** Describes the file: which fields it has and what each may hold. */
    static final Codec<KillMarkSettings> CODEC = RecordCodecBuilder.create(file -> file.group(
            Codec.intRange(1, Integer.MAX_VALUE).fieldOf("highlight_at").forGetter(KillMarkSettings::highlightAt)
    ).apply(file, KillMarkSettings::new));

    /** Used when the file is missing or wrong, so a typing mistake does not stop the game. */
    private static final KillMarkSettings DEFAULT = new KillMarkSettings(10);

    private static final ResourceLocation FILE =
            ResourceLocation.fromNamespaceAndPath(BeyondTheTruth.MOD_ID, "kill_mark");
    private static final Logger LOGGER = LogUtils.getLogger();

    private static KillMarkSettings current = DEFAULT;

    static KillMarkSettings current() {
        return current;
    }

    /** Asks Minecraft for every JSON file in a data folder called settings, and picks ours. */
    static final class Loader extends SimpleJsonResourceReloadListener {
        Loader() {
            super(new Gson(), "settings");
        }

        @Override
        protected void apply(Map<ResourceLocation, JsonElement> files, ResourceManager manager, ProfilerFiller profiler) {
            current = DEFAULT;
            JsonElement json = files.get(FILE);
            if (json == null) {
                // Minecraft also leaves out a file that is not valid JSON, after logging why.
                LOGGER.error("{} is missing or is not valid JSON; using {}", FILE, DEFAULT);
                return;
            }
            DataResult<KillMarkSettings> result = CODEC.parse(JsonOps.INSTANCE, json);
            result.result().ifPresent(read -> current = read);
            result.error().ifPresent(error -> LOGGER.error("{} is wrong: {}", FILE, error.message()));
            LOGGER.info("Kill mark settings: {}", current);
        }
    }
}
