package io.github.mypatoff.beyondthetruth;

import com.mojang.serialization.Codec;
import java.util.function.Supplier;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

/** The extra data our mod keeps on things in the game. NeoForge calls each kind an attachment. */
final class ModData {
    static final DeferredRegister<AttachmentType<?>> ATTACHMENTS =
            DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, BeyondTheTruth.MOD_ID);

    /** Monsters a player has killed. */
    static final Supplier<AttachmentType<Integer>> KILLS = ATTACHMENTS.register("kills",
            () -> AttachmentType.builder(() -> 0) // a player starts at 0
                    .serialize(Codec.INT)         // saved to disk; the Codec says how
                    .copyOnDeath()                // and carried over to the new body
                    .build());

    private ModData() {
    }
}
