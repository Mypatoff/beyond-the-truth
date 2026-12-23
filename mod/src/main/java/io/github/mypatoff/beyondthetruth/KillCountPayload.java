package io.github.mypatoff.beyondthetruth;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

/** The message from the server to one player: "this is your kill count, and whether to show it off". */
public record KillCountPayload(int kills, boolean highlighted) implements CustomPacketPayload {
    /** The message's name on the network. */
    public static final Type<KillCountPayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(BeyondTheTruth.MOD_ID, "kill_count"));

    /** How it is written to bytes and read back, field by field. */
    public static final StreamCodec<ByteBuf, KillCountPayload> CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, KillCountPayload::kills,
            ByteBufCodecs.BOOL, KillCountPayload::highlighted,
            KillCountPayload::new);

    @Override
    public Type<KillCountPayload> type() {
        return TYPE;
    }
}
