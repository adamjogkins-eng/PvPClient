package dev.pvpclient.client.module.impl;

import dev.pvpclient.client.module.Module;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.player.LocalPlayer;

public final class MiscModules {
    public static final class ToggleSprint extends Module {
        public ToggleSprint() { super("Toggle Sprint", "Maintains sprinting", Category.MOVEMENT); }
        @Override public void tick(Minecraft c) {
            LocalPlayer p = c.player;
            if (p != null) p.setSprinting(true);
        }
        @Override public void render(GuiGraphics g, float d) {
            Minecraft c = Minecraft.getInstance();
            if (c.player == null || !c.player.isSprinting()) return;
            g.fill(x, y, x + 52, y + 18, 0xD9121417);
            g.drawString(c.font, "Sprint", x + 6, y + 5, 0xFF38BDF8, false);
        }
    }

    public static final class ToggleSneak extends Module {
        public boolean on;
        public ToggleSneak() { super("Toggle Sneak", "Maintains sneaking", Category.MOVEMENT); }
        @Override public void tick(Minecraft c) {
            LocalPlayer p = c.player;
            if (p != null && on) p.setShiftKeyDown(true);
        }
        @Override public void render(GuiGraphics g, float d) {
            if (!on) return;
            g.fill(x, y, x + 52, y + 18, 0xD9121417);
            g.drawString(Minecraft.getInstance().font, "Sneak", x + 6, y + 5, 0xFF38BDF8, false);
        }
    }

    public static final class LowFire extends Module {
        public static boolean active;
        public LowFire() { super("Low Fire", "Lowers fire overlay", Category.VISUALS); }
        @Override public void toggle() { super.toggle(); active = enabled; }
    }

    public static final class NoHurtCam extends Module {
        public static boolean active;
        public NoHurtCam() { super("No Hurt Cam", "Reduces damage shake", Category.VISUALS); }
        @Override public void toggle() { super.toggle(); active = enabled; }
    }

    public static final class Freelook extends Module {
        public boolean active;
        public float yaw, pitch;
        public Freelook() { super("Freelook", "Camera-only perspective rotation", Category.VISUALS); }
        @Override public void tick(Minecraft c) {
            LocalPlayer p = c.player;
            if (p == null) { active = false; return; }
            if (c.options.keyTogglePerspective.isDown()) {
                active = true;
                yaw = p.getYRot();
                pitch = p.getXRot();
            } else active = false;
        }
    }
}
