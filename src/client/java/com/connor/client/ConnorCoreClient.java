
package com.connor.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.HudLayerRegistrationCallback;
import net.fabricmc.fabric.api.client.rendering.v1.IdentifiedLayer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public class ConnorCoreClient implements ClientModInitializer {

    public static final String MOD_ID = "connorcore";

    @Override
    public void onInitializeClient() {
        ClientInitializer.initialize();

        System.out.println("[ConnorCore] Started!");

        KeyBinding openMenuKey = KeyBindingHelper.registerKeyBinding(
                new KeyBinding(
                        "key.connorcore.open_menu",
                        InputUtil.Type.KEYSYM,
                        GLFW.GLFW_KEY_B,
                        "category.connorcore"
                )
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenuKey.wasPressed()) {
                if (client.currentScreen == null) {
                    client.setScreen(new ConnorMenuScreen());
                }
            }
        });

        HudLayerRegistrationCallback.EVENT.register(drawer -> {
            drawer.attachLayerAfter(
                IdentifiedLayer.MISC_OVERLAYS,
                Identifier.of(MOD_ID, "main_hud"),
                (context, tickCounter) -> {
                    MinecraftClient client = MinecraftClient.getInstance();

                    if (client.player == null) return;

                    int fps = client.getCurrentFps();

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
