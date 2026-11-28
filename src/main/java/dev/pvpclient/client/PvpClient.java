package dev.pvpclient.client;

import dev.pvpclient.client.config.ConfigManager;
import dev.pvpclient.client.module.ModuleManager;
import dev.pvpclient.client.util.Keybinds;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

public final class PvpClient implements ClientModInitializer {
    public static final String MOD_ID = "pvpclient";
    public static ModuleManager modules;
    public static ConfigManager config;
    public static Keybinds keys;

    @Override
    public void onInitializeClient() {
        modules = new ModuleManager();
        config = new ConfigManager(MOD_ID);
        keys = new Keybinds(modules);
        modules.registerDefaults();
        config.load(modules);
        keys.register();
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player != null) modules.tick(client);
        });
    }
}
