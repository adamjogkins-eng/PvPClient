package dev.pvpclient.client.module;

import com.google.gson.JsonObject;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public abstract class Module {
    public enum Category { COMBAT, MOVEMENT, HUD, VISUALS }
    public final String name, description;
    public final Category category;
    public boolean enabled;
    public int x = 8, y = 8, width = 120, height = 24;

    protected Module(String name, String description, Category category) {
        this.name = name; this.description = description; this.category = category;
    }
    public void toggle() { enabled = !enabled; }
    public void tick(Minecraft c) {}
    public void render(GuiGraphics g, float d) {}
    public JsonObject save() {
        JsonObject o = new JsonObject();
        o.addProperty("enabled", enabled);
        o.addProperty("x", x);
        o.addProperty("y", y);
        return o;
    }
    public void load(JsonObject o) {
        if (o.has("enabled")) enabled = o.get("enabled").getAsBoolean();
        if (o.has("x")) x = o.get("x").getAsInt();
        if (o.has("y")) y = o.get("y").getAsInt();
    }
}
