package xyz.nothing.shabyalda;


import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.toasts.SystemToast;
import net.minecraft.network.chat.Component;
import xyz.nothing.shabyalda.packet.GreetedPayload;

public class ShabYaldaClient implements ClientModInitializer {
    private static int joinDelayTicks = 0;
    private static boolean pendingWelcomeScreen = false;
    private static boolean greeted = false;
    @Override
    public void onInitializeClient() {
        ClientPlayNetworking.registerGlobalReceiver(GreetedPayload.TYPE, (payload, context) -> {
            greeted = payload.greeted();
        });

        ClientPlayConnectionEvents.JOIN.register((listener, sender, client) -> {
            if (!client.isSingleplayer()) {
                return;
            }

            pendingWelcomeScreen = true;
            joinDelayTicks = 40; // 2s
        });

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (pendingWelcomeScreen) {
                if (joinDelayTicks > 0) {
                    joinDelayTicks--;
                } else {
                    pendingWelcomeScreen = false;
                    if (greeted) {
                        return;
                    }

                    client.execute(() -> {
                        client.setScreen(new GreetingYaldaScreen(Component.literal("Yalda Mobarak!")));
                    });
                }
            }
        });

    }
}
