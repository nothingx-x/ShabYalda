package xyz.nothing.shabyalda.packet;


import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import org.jspecify.annotations.NonNull;
import xyz.nothing.shabyalda.ShabYalda;

public record GreetedPayload(boolean greeted) implements CustomPacketPayload {
    public static final CustomPacketPayload.Type<GreetedPayload> TYPE =
            new CustomPacketPayload.Type<>(ShabYalda.id("greeted"));

    public static final StreamCodec<RegistryFriendlyByteBuf, GreetedPayload> CODEC =
            StreamCodec.composite(
                    ByteBufCodecs.BOOL, GreetedPayload::greeted,
                    GreetedPayload::new
            );

    @Override
    public @NonNull Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
