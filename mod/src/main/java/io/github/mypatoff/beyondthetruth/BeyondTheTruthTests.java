package io.github.mypatoff.beyondthetruth;

import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

/**
 * Tests that run inside a real world: ./gradlew runGameTestServer
 * Each one gets a small space of its own, described by data/beyondthetruth/structure/empty.nbt.
 */
@GameTestHolder(BeyondTheTruth.MOD_ID)
@PrefixGameTestTemplate(false)
public final class BeyondTheTruthTests {
    private static final String SPACE = "empty";
    private static final BlockPos MIDDLE = new BlockPos(1, 1, 1);

    private BeyondTheTruthTests() {
    }

    @GameTest(template = SPACE)
    public static void killingAMonsterCounts(GameTestHelper helper) {
        ServerPlayer player = join(helper);
        helper.assertValueEqual(player.getData(ModData.KILLS), 0, "kills before");

        kill(helper, player, helper.spawn(EntityType.ZOMBIE, MIDDLE));

        helper.assertValueEqual(player.getData(ModData.KILLS), 1, "kills after a zombie");
        leave(helper, player);
    }

    @GameTest(template = SPACE)
    public static void killingAnAnimalDoesNotCount(GameTestHelper helper) {
        ServerPlayer player = join(helper);

        kill(helper, player, helper.spawn(EntityType.PIG, MIDDLE));

        helper.assertValueEqual(player.getData(ModData.KILLS), 0, "kills after a pig");
        leave(helper, player);
    }

    @GameTest(template = SPACE)
    public static void aNewPlayerGetsOnePracticeSword(GameTestHelper helper) {
        ServerPlayer player = join(helper);
        helper.assertValueEqual(swords(player), 1, "swords after joining");

        StartingItems.onPlayerJoin(new PlayerEvent.PlayerLoggedInEvent(player));

        helper.assertValueEqual(swords(player), 1, "swords after joining again");
        leave(helper, player);
    }

    @GameTest(template = SPACE)
    public static void theKillMarkFileIsRead(GameTestHelper helper) {
        helper.assertValueEqual(KillMarkSettings.current().highlightAt(), 10, "highlight_at");
        helper.succeed();
    }

    /** A stand-in player that the server treats as having really joined. */
    @SuppressWarnings("removal") // the only way Minecraft offers to fire the joining events
    private static ServerPlayer join(GameTestHelper helper) {
        return helper.makeMockServerPlayerInLevel();
    }

    private static void leave(GameTestHelper helper, ServerPlayer player) {
        helper.getLevel().getServer().getPlayerList().remove(player);
        helper.succeed();
    }

    private static void kill(GameTestHelper helper, ServerPlayer killer, LivingEntity target) {
        target.hurt(helper.getLevel().damageSources().playerAttack(killer), 1000);
    }

    private static int swords(ServerPlayer player) {
        return player.getInventory().countItem(ModItems.NOTCHED_PRACTICE_SWORD.get());
    }
}
