package io.github.mypatoff.beyondthetruth;

import io.github.mypatoff.beyondthetruth.client.ClientKillCount;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.monster.Enemy;
import net.neoforged.neoforge.event.OnDatapackSyncEvent;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;

/** Counts kills. All of the rules are here and run on the server; the client is only told the result. */
final class KillCounter {
    private KillCounter() {
    }

    /** Declares the message, and what the receiving side does with it. */
    static void registerMessages(RegisterPayloadHandlersEvent event) {
        event.registrar("1") // change the number if a message changes, so old and new cannot mix
                .playToClient(KillCountPayload.TYPE, KillCountPayload.CODEC,
                        (payload, context) -> ClientKillCount.set(payload.kills(), payload.highlighted()));
    }

    static void onDeath(LivingDeathEvent event) {
        // getEntity() of the damage is whoever is to blame: for an arrow, the archer.
        if (event.getEntity() instanceof Enemy
                && event.getSource().getEntity() instanceof ServerPlayer killer) {
            killer.setData(ModData.KILLS, killer.getData(ModData.KILLS) + 1);
            send(killer);
        }
    }

    /**
     * Fires for a player who joins, who knows nothing yet, and for everyone after /reload,
     * because the data file may have changed.
     */
    static void onDataSync(OnDatapackSyncEvent event) {
        event.getRelevantPlayers().forEach(KillCounter::send);
    }

    private static void send(ServerPlayer player) {
        // Not every ServerPlayer has a screen behind it: tests and other mods make stand-ins,
        // and sending our message to one is an error.
        if (!player.connection.hasChannel(KillCountPayload.TYPE)) {
            return;
        }
        int kills = player.getData(ModData.KILLS);
        boolean highlighted = kills >= KillMarkSettings.current().highlightAt();
        PacketDistributor.sendToPlayer(player, new KillCountPayload(kills, highlighted));
    }
}
