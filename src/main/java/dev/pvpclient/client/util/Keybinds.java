package dev.pvpclient.client.util;

import dev.pvpclient.client.module.ModuleManager;
import dev.pvpclient.client.ui.ClickGuiScreen;
import dev.pvpclient.client.ui.HudEditorScreen;
import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import org.lwjgl.glfw.GLFW;

public final class Keybinds {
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
    }

    public void handle(net.minecraft.client.Minecraft client) {
        while (gui.consumeClick()) {
            client.setScreen(new ClickGuiScreen());
        }

        while (hud.consumeClick()) {
            client.setScreen(new HudEditorScreen());
        }
    }
}
