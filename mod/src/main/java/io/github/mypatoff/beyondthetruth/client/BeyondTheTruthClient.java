package io.github.mypatoff.beyondthetruth.client;

import io.github.mypatoff.beyondthetruth.BeyondTheTruth;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

/** Where the client-only half starts. A server never creates this, because of dist. */
@Mod(value = BeyondTheTruth.MOD_ID, dist = Dist.CLIENT)
public final class BeyondTheTruthClient {
    public BeyondTheTruthClient(IEventBus modBus) {
        modBus.addListener(KillCountMark::register);
    }
}
