package xyz.nothing.shabyalda;


import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

public class ShabYaldaClient implements ClientModInitializer {
    private static int joinDelayTicks = 0;
    private static boolean pendingWelcomeScreen = false;

    @Override
    public void onInitializeClient() {
        ClientPlayConnectionEvents.JOIN.register((listener, sender, client) -> {
            if (!client.isSingleplayer()) {
                return;
            }

            pendingWelcomeScreen = true;
            joinDelayTicks = 20;
        });

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (pendingWelcomeScreen) {
                if (joinDelayTicks > 0) {
                    joinDelayTicks--;
                } else {
                    pendingWelcomeScreen = false;
                    client.execute(() -> {
                        Minecraft.getInstance().setScreen(new GreetingYaldaScreen(Component.literal("Yalda Mobarak!")));
                    });
                }
            }
        });

    }
}
