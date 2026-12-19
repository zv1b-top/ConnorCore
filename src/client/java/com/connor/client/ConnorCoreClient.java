
package com.connor.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.HudLayerRegistrationCallback;
import net.fabricmc.fabric.api.client.rendering.v1.IdentifiedLayer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ConnorCoreClient implements ClientModInitializer {

    public static final String MOD_ID = "connorcore";

    @Override
    public void onInitializeClient() {
        ClientInitializer.initialize();
    }
        System.out.println("[ConnorCore] Started!");

        HudLayerRegistrationCallback.EVENT.register(drawer -> {
            drawer.attachLayerAfter(
                IdentifiedLayer.MISC_OVERLAYS,
                Identifier.of(MOD_ID, "main_hud"),
                (context, tickCounter) -> {
                    MinecraftClient client =
                        MinecraftClient.getInstance();

                    if (client.player == null) return;

                    int fps = MinecraftClient.getInstance().getCurrentFps();

                    context.fill(6, 6, 145, 49, 0xCC100B19);

                    context.drawTextWithShadow(
                        client.textRenderer,
                        Text.literal("CONNOR"),
                        12, 11, 0xFFB56BFF
                    );

                    context.drawTextWithShadow(
                        client.textRenderer,
                        Text.literal("FPS: " + fps),
                        12, 25, 0xFFFFFFFF
                    );
                }
            );
        });
    }
}
