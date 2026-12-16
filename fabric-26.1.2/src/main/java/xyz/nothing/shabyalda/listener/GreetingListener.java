package xyz.nothing.shabyalda.listener;


import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import org.jspecify.annotations.NonNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import xyz.nothing.shabyalda.ShabYalda;
import xyz.nothing.shabyalda.data.YaldaWorldData;
import xyz.nothing.shabyalda.packet.GreetedPayload;

public class GreetingListener implements ServerPlayerEvents.Join {
    private final static Logger LOGGER = LoggerFactory.getLogger(ShabYalda.MOD_ID);

    @Override
    public void onJoin(@NonNull ServerPlayer player) {
        ServerLevel level = player.level();
        MinecraftServer server = level.getServer();
        YaldaWorldData data = YaldaWorldData.get(server);
        ServerPlayNetworking.send(player, new GreetedPayload(data.isGreeted()));
        if (data.isGreeted()) {
            return;
        }

        player.sendSystemMessage(Component.literal("Yalda Mobarak!"));

        if (server.isRunning()) {
            data.setGreeted(true);
        }

    }
}
