package dev.pvpclient.client.config;

import dev.pvpclient.client.module.Module;
import dev.pvpclient.client.module.ModuleManager;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import net.fabricmc.loader.api.FabricLoader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public final class ConfigManager {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private final String id;
    public ConfigManager(String id) { this.id = id; }
    private Path file() { return FabricLoader.getInstance().getConfigDir().resolve(id + ".json"); }
    public void save(ModuleManager m) {
        JsonObject root = new JsonObject();
        for (Module mod : m.all) root.add(mod.name, mod.save());
        try {
            Files.createDirectories(file().getParent());
            Files.writeString(file(), GSON.toJson(root), StandardCharsets.UTF_8);
        } catch (Exception e) { throw new RuntimeException(e); }
    }
    public void load(ModuleManager m) {
        try {
            if (!Files.exists(file())) { save(m); return; }
            JsonObject root = GSON.fromJson(Files.readString(file(), StandardCharsets.UTF_8), JsonObject.class);
            if (root == null) return;
            for (Module mod : m.all) if (root.has(mod.name)) mod.load(root.getAsJsonObject(mod.name));
        } catch (Exception e) { throw new RuntimeException(e); }
    }
}
