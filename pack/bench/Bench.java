package bench;

import java.io.IOException;
import java.lang.management.ManagementFactory;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.gui.screens.DisconnectedScreen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.resolver.ServerAddress;
import net.minecraft.client.server.IntegratedServer;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.Difficulty;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.LevelSettings;
import net.minecraft.world.level.WorldDataConfiguration;
import net.minecraft.world.level.levelgen.WorldOptions;
import net.minecraft.world.level.levelgen.presets.WorldPresets;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RenderFrameEvent;

/**
 * Measures the game by playing it by itself. It is not part of the mod: run.py
 * copies it into a temporary copy of the mod project.
 *
 * Host: makes a normal world, and at each render distance stands for a while,
 * then flies into new land. Guest (second player): joins the host and stays.
 */
@EventBusSubscriber(modid = "beyondthetruth", value = Dist.CLIENT)
public class Bench {
    private static final boolean GUEST = "guest".equals(System.getProperty("bench.role"));
    private static final boolean EXPECT_GUEST = Boolean.getBoolean("bench.expectGuest");
    private static final int PORT = 25599;
    private static final int[] DISTANCES = {8, 10, 12};
    private static final int SETTLE = 45, STAND = 30, FLY = 45; // seconds

    private static boolean started, ready, joined;
    private static long phaseStart, lastFrame, worldAsked, lastSample;
    private static int distance, phase; // phase: 0 settle, 1 stand, 2 fly
    private static final List<Long> frames = new ArrayList<>();
    private static long peakRss, peakHeap;

    private static void log(String s) {
        System.out.println("BENCH " + s);
    }

    private static double since(long nanos) {
        return (System.nanoTime() - nanos) / 1e9;
    }

    @SubscribeEvent
    public static void tick(ClientTickEvent.Pre event) {
        Minecraft mc = Minecraft.getInstance();
        if (GUEST) {
            guestTick(mc);
            return;
        }
        if (!started) {
            if (mc.screen instanceof TitleScreen && mc.getOverlay() == null) {
                started = true;
                log(String.format("loaded: %.0f s from start of the game to the title screen",
                        ManagementFactory.getRuntimeMXBean().getUptime() / 1000.0));
                worldAsked = System.nanoTime();
                mc.createWorldOpenFlows().createFreshLevel("bench" + System.currentTimeMillis(),
                        new LevelSettings("bench", GameType.CREATIVE, false, Difficulty.NORMAL, true, new GameRules(), WorldDataConfiguration.DEFAULT),
                        new WorldOptions(20261224L, true, false),
                        access -> access.registryOrThrow(Registries.WORLD_PRESET).getHolderOrThrow(WorldPresets.NORMAL).value().createWorldDimensions(),
                        mc.screen);
            }
            return;
        }
        if (mc.player == null || mc.level == null || mc.getOverlay() != null) return;
        IntegratedServer server = mc.getSingleplayerServer();
        if (mc.screen != null) mc.setScreen(null);
        if (!ready) {
            log(String.format("loaded: %.0f s to make and enter a new world", since(worldAsked)));
            ready = true;
            command(server, "gamerule doDaylightCycle false");
            command(server, "gamerule doWeatherCycle false");
            command(server, "time set noon");
            if (EXPECT_GUEST) {
                server.execute(() -> {
                    server.setUsesAuthentication(false); // the test player has no account
                    if (!server.publishServer(GameType.CREATIVE, false, PORT)) log("FAILED to open the world to the second player");
                    else log("waiting for the second player");
                });
            }
            phaseStart = System.nanoTime();
            distance = -1;
            return;
        }
        if (distance < 0) {
            if (EXPECT_GUEST && server.getPlayerCount() < 2) {
                if (since(phaseStart) > 300) stop(mc, "FAILED: the second player never arrived");
                return;
            }
            if (EXPECT_GUEST) log("second player joined");
            startDistance(mc, server, 0);
            return;
        }

        mc.player.getAbilities().flying = true;
        if (phase == 1) mc.player.setYRot(mc.player.getYRot() + 0.3f); // look around: 6 degrees a second
        if (phase == 2) {
            mc.player.setYRot(-90); // east
            mc.player.setDeltaMovement(1.0, 0, 0); // about 20 blocks a second
        }
        sample();

        if (phase == 0 && since(phaseStart) > SETTLE) begin(1);
        else if (phase == 1 && since(phaseStart) > STAND) {
            report(server, "standing");
            begin(2);
        } else if (phase == 2 && since(phaseStart) > FLY) {
            report(server, "flying into new land");
            if (distance + 1 < DISTANCES.length) startDistance(mc, server, distance + 1);
            else stop(mc, "done");
        }
    }

    private static void startDistance(Minecraft mc, IntegratedServer server, int i) {
        distance = i;
        mc.options.renderDistance().set(DISTANCES[i]);
        mc.options.broadcastOptions();
        mc.player.setXRot(20);
        // Each distance gets land nobody has seen; the second player stands far away from it.
        String name = mc.player.getGameProfile().getName();
        command(server, "tp " + name + " " + (i * 4000) + " 150 0 -90 20");
        if (EXPECT_GUEST) command(server, "tp Dev2 " + (i * 4000) + " 150 2000");
        begin(0);
    }

    private static void begin(int next) {
        phase = next;
        phaseStart = System.nanoTime();
        frames.clear();
        lastFrame = 0;
        peakRss = 0;
        peakHeap = 0;
    }

    @SubscribeEvent
    public static void frame(RenderFrameEvent.Post event) {
        if (GUEST || distance < 0 || !ready || phase == 0) return;
        long now = System.nanoTime();
        if (lastFrame != 0) frames.add(now - lastFrame);
        lastFrame = now;
    }

    private static void report(IntegratedServer server, String what) {
        if (frames.isEmpty()) {
            log("FAILED: no frames at distance " + DISTANCES[distance]);
            return;
        }
        long[] sorted = frames.stream().mapToLong(Long::longValue).sorted().toArray();
        long total = 0;
        for (long f : sorted) total += f;
        int slow = Math.max(1, sorted.length / 100);
        long slowTotal = 0;
        for (int i = sorted.length - slow; i < sorted.length; i++) slowTotal += sorted[i];
        long stutters = frames.stream().filter(f -> f > 50_000_000L).count();
        log(String.format("result: distance=%d | %s | fps=%.0f | 1%%low=%.0f | worst=%.0f ms | over50ms=%d | server=%.1f ms/tick | memory=%.1f GB | heap=%.1f GB",
                DISTANCES[distance], what, sorted.length / (total / 1e9), slow / (slowTotal / 1e9),
                sorted[sorted.length - 1] / 1e6, stutters, server.getAverageTickTimeNanos() / 1e6,
                peakRss / 1048576.0, peakHeap / 1073741824.0));
    }

    /** Once a second, remembers the most memory seen. */
    private static void sample() {
        if (since(lastSample) < 1) return;
        lastSample = System.nanoTime();
        Runtime r = Runtime.getRuntime();
        peakHeap = Math.max(peakHeap, r.totalMemory() - r.freeMemory());
        try {
            for (String line : Files.readAllLines(Path.of("/proc/self/status"))) { // Linux only
                if (line.startsWith("VmRSS:")) peakRss = Math.max(peakRss, Long.parseLong(line.replaceAll("\\D", "")));
            }
        } catch (IOException ignored) {
            // no memory figure on other systems
        }
    }

    private static void command(IntegratedServer server, String command) {
        server.execute(() -> server.getCommands().performPrefixedCommand(server.createCommandSourceStack().withSuppressedOutput(), command));
    }

    private static void stop(Minecraft mc, String why) {
        log(why);
        distance = -1;
        ready = false;
        mc.stop();
    }

    private static void guestTick(Minecraft mc) {
        if (!started) {
            if (mc.screen instanceof TitleScreen && mc.getOverlay() == null) {
                started = true;
                String address = "localhost:" + PORT;
                ConnectScreen.startConnecting(mc.screen, mc, ServerAddress.parseString(address),
                        new ServerData("bench", address, ServerData.Type.OTHER), false, null);
            }
            return;
        }
        if (mc.player != null) {
            joined = true;
            mc.player.getAbilities().flying = true;
        }
        if (mc.screen instanceof DisconnectedScreen) {
            log(joined ? "guest: the host left" : "guest: FAILED to join");
            mc.stop();
        }
    }
}
