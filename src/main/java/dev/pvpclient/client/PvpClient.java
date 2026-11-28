package dev.pvpclient.client;

import dev.pvpclient.client.config.ConfigManager;
import dev.pvpclient.client.module.ModuleManager;
import dev.pvpclient.client.ui.HudEditorScreen;
import dev.pvpclient.client.util.Keybinds;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenKeyboardEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class PvpClient implements ClientModInitializer {
    public static final String MOD_ID = "pvpclient";
    public static final Logger LOGGER = LoggerFactory.getLogger("PvPClient");

    public static ModuleManager modules;
    public static ConfigManager config;
    public static Keybinds keys;

    @Override
    public void onInitializeClient() {
        LOGGER.info("PvP Client initializing");

        modules = new ModuleManager();
        config = new ConfigManager(MOD_ID);
        keys = new Keybinds(modules);

        modules.registerDefaults();
        config.load(modules);
        keys.register();

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            keys.handle(client);

            if (client.player != null) {
                modules.tick(client);
            }
        });

        ScreenEvents.BEFORE_INIT.register((client, currentScreen, width, height) -> {
            if (currentScreen instanceof HudEditorScreen) {
                return;
            }

            ScreenKeyboardEvents.afterKeyPress(currentScreen).register((screen, context) -> {
                if (context.key() == GLFW.GLFW_KEY_RIGHT_SHIFT) {
                    LOGGER.info("Right Shift pressed on screen: {}", currentScreen.getClass().getSimpleName());

                    Minecraft minecraft = Minecraft.getInstance();
                    minecraft.execute(() -> minecraft.setScreen(new HudEditorScreen()));
                }
            });
        });

        ClientPlayConnectionEvents.JOIN.register((handler, sender, client) -> {
            if (client.player != null) {
                client.player.displayClientMessage(
                    Component.literal("§aPvP Client loaded successfully§r — press §eRight Shift§r for HUD editor"),
                    false
                );
            }
        });

        LOGGER.info("PvP Client initialized");
    }
}
