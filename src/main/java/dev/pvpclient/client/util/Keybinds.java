package dev.pvpclient.client.util;

import dev.pvpclient.client.module.ModuleManager;
import dev.pvpclient.client.ui.ClickGuiScreen;
import dev.pvpclient.client.ui.HudEditorScreen;
import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class Keybinds {
    private static final Logger LOGGER = LoggerFactory.getLogger("PvPClient");

    private final ModuleManager modules;
    private KeyMapping gui;
    private KeyMapping hud;

    public Keybinds(ModuleManager modules) {
        this.modules = modules;
    }

    public void register() {
        gui = KeyBindingHelper.registerKeyBinding(new KeyMapping(
            "key.pvpclient.clickgui",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_INSERT,
            KeyMapping.Category.MISC
        ));

        hud = KeyBindingHelper.registerKeyBinding(new KeyMapping(
            "key.pvpclient.hud",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_RIGHT_SHIFT,
            KeyMapping.Category.MISC
        ));

        LOGGER.info("PvP Client keybinds registered");
    }

    public void handle(Minecraft client) {
        while (gui.consumeClick()) {
            LOGGER.info("ClickGUI key pressed");
            client.setScreen(new ClickGuiScreen());
        }

        while (hud.consumeClick()) {
            LOGGER.info("HUD editor key pressed");

            if (client.player != null) {
                client.player.displayClientMessage(
                    Component.literal("PvP Client: HUD editor opened"),
                    false
                );
            }

            client.setScreen(new HudEditorScreen());
        }
    }
}
