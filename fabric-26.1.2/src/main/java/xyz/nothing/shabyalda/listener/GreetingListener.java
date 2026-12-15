package xyz.nothing.shabyalda.listener;


import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import org.jspecify.annotations.NonNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import xyz.nothing.shabyalda.YaldaItems;
import xyz.nothing.shabyalda.data.YaldaWorldData;

public class GreetingListener implements ServerPlayerEvents.Join {
    private final static Logger LOGGER = LoggerFactory.getLogger(YaldaItems.MOD_ID);

    @Override
    public void onJoin(@NonNull ServerPlayer player) {
        ServerLevel level = player.level();
        MinecraftServer server = level.getServer();
        YaldaWorldData data = YaldaWorldData.get(server);
        if (data.isGreeted()) {
            return;
        }
        player.sendSystemMessage(Component.literal("Yalda Mobarak!"));
        if (server.isRunning()) {
            data.setGreeted(true);
        }

    }
}
