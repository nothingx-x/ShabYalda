package xyz.nothing.shabyalda.listener;


import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import org.jspecify.annotations.NonNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import xyz.nothing.shabyalda.ShabYalda;

import java.time.Duration;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

public class WorldListener implements ServerTickEvents.EndTick, ServerLifecycleEvents.ServerStopping {
    private final static Logger LOGGER = LoggerFactory.getLogger(ShabYalda.MOD_ID);

    private final Duration worldCheckCooldown = Duration.ofSeconds(4);
    private final AtomicLong lastWorldCheck = new AtomicLong(System.currentTimeMillis());
    private final AtomicBoolean rainApplied = new AtomicBoolean(false);
    private final Set<UUID> nightSlowed = ConcurrentHashMap.newKeySet();

    @Override
    public void onEndTick(@NonNull MinecraftServer server) {
        long now = System.currentTimeMillis();
        if (now - lastWorldCheck.get() < worldCheckCooldown.toMillis()) {
            return;
        }
        lastWorldCheck.set(System.currentTimeMillis());

        ServerLevel overworld = server.overworld();

        long timeOfDay = Math.floorMod(overworld.getOverworldClockTime(), 24000L);

        boolean isNight = timeOfDay >= 13000L && timeOfDay < 23000L;
        long remainingUntilNightEnds = 24000L - (timeOfDay % 24000L);

        if (isNight) {
            if (!overworld.getWeatherData().isRaining() && !rainApplied.get()) {
                overworld.getWeatherData().setRainTime((int) remainingUntilNightEnds);
                overworld.getWeatherData().setRaining(true);
                rainApplied.set(true);
            }

            for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                if (player.hasEffect(MobEffects.SLOWNESS)) {
                    continue;
                }

                if (nightSlowed.contains(player.getUUID())) {
                    continue;
                }

                player.addEffect(
                        new MobEffectInstance(MobEffects.SLOWNESS,
                                (int) remainingUntilNightEnds, // duration ticks
                                0, // amplifier (SLOWNESS I)
                                false, // ambient
                                false // particle
                        ),
                        null // source
                );

                nightSlowed.add(player.getUUID());
            }
        } else {
            // remove effect if it is day
            removeNightEffect(server, overworld);
        }
    }

    @Override
    public void onServerStopping(MinecraftServer server) {
        ServerLevel overworld = server.overworld();

        removeNightEffect(server, overworld);
    }

    private void removeNightEffect(MinecraftServer server, ServerLevel overworld) {
        for (ServerPlayer player : server.getPlayerList().getPlayers()) {
            if (nightSlowed.contains(player.getUUID())) {
                player.removeEffect(MobEffects.SLOWNESS);
                nightSlowed.remove(player.getUUID());
            }
        }

        if (overworld.getWeatherData().isRaining() && rainApplied.get()) {
            overworld.getWeatherData().setRaining(false);
            rainApplied.set(false);
        }
    }
}
