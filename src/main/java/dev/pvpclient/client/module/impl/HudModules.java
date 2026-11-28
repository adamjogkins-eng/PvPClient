package dev.pvpclient.client.module.impl;

import dev.pvpclient.client.module.Module;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class HudModules {
    public static final class SwordCooldown extends Module {
        public SwordCooldown() { super("Sword Cooldown", "Attack recharge indicator", Category.COMBAT); }
        @Override public void render(GuiGraphics g, float d) {
            Minecraft c = Minecraft.getInstance();
            LocalPlayer p = c.player;
            if (p == null) return;
            float progress = p.getAttackStrengthScale(0.0F);
            int w = 78, x = g.guiWidth() / 2 - w / 2, y = g.guiHeight() / 2 + 18;
            g.fill(x, y, x + w, y + 4, 0x99000000);
            g.fill(x, y, x + (int)(w * progress), y + 4, progress >= 1 ? 0xFF38BDF8 : 0xFF5A6472);
            g.drawCenteredString(c.font, progress >= 1 ? "CRIT READY" : (int)(progress * 100) + "%", g.guiWidth() / 2, y - 11, 0xFFF3F4F6);
        }
    }

    public static final class TargetHud extends Module {
        private LivingEntity target;
        private float shown;
        private long seen;
        public TargetHud() { super("Target HUD", "Target health and distance", Category.HUD); }
        @Override public void tick(Minecraft c) {
            LocalPlayer p = c.player;
            if (p == null) { target = null; return; }
            if (p.getLastHurtMob() instanceof LivingEntity l && l.isAlive()) { target = l; seen = System.currentTimeMillis(); }
            else if (System.currentTimeMillis() - seen > 2500) target = null;
            if (target != null) shown += (target.getHealth() - shown) * 0.18F;
        }
        @Override public void render(GuiGraphics g, float d) {
            Minecraft c = Minecraft.getInstance();
            if (target == null || !target.isAlive()) return;
            int x = g.guiWidth() / 2 + 28, y = g.guiHeight() / 2 - 28, w = 148, h = 40;
            g.fill(x, y, x + w, y + h, 0xD9121417);
            g.drawCenteredString(c.font, target.getName().getString(), x + w / 2, y + 6, 0xFFF3F4F6);
            float ratio = Math.min(1, shown / Math.max(1, target.getMaxHealth()));
            g.fill(x + 8, y + 20, x + w - 8, y + 25, 0xFF20242A);
            g.fill(x + 8, y + 20, x + 8 + (int)((w - 16) * ratio), y + 25, 0xFF38BDF8);
            String dist = String.format("%.1fm", target.distanceTo(c.player));
            g.drawString(c.font, dist, x + 8, y + 29, 0xFFA8B0BB, false);
        }
    }

    public static final class Keystrokes extends Module {
        private int l, r;
        private long second;
        public Keystrokes() { super("Keystrokes", "WASD, space and CPS", Category.HUD); }
        public void click(boolean left) { if (left) l++; else r++; }
        @Override public void tick(Minecraft c) {
            if (System.currentTimeMillis() - second >= 1000) { l = r = 0; second = System.currentTimeMillis(); }
        }
        @Override public void render(GuiGraphics g, float d) {
            Minecraft c = Minecraft.getInstance();
            if (c.player == null || c.options == null) return;
            int x = this.x, y = this.y, s = 20, gap = 3;
            key(g, c, x + s + gap, y, s, "W", c.options.keyUp.isDown());
            key(g, c, x, y + s + gap, s, "A", c.options.keyLeft.isDown());
            key(g, c, x + s + gap, y + s + gap, s, "S", c.options.keyDown.isDown());
            key(g, c, x + (s + gap) * 2, y + s + gap, s, "D", c.options.keyRight.isDown());
            key(g, c, x + s + gap, y + (s + gap) * 2, s, "SPC", c.options.keyJump.isDown());
            g.drawString(c.font, l + " | " + r + " CPS", x, y + (s + gap) * 3 + 4, 0xFFA8B0BB, false);
        }
        private void key(GuiGraphics g, Minecraft c, int x, int y, int s, String t, boolean on) {
            g.fill(x, y, x + s, y + s, on ? 0xE638BDF8 : 0xD9121417);
            g.drawCenteredString(c.font, t, x + s / 2, y + (s - c.font.lineHeight) / 2, on ? 0xFF0B0E11 : 0xFFF3F4F6);
        }
    }

    public static final class ArmorTotems extends Module {
        public ArmorTotems() { super("Armor & Totems", "Armor durability and totems", Category.HUD); }
        @Override public void render(GuiGraphics g, float d) {
            Minecraft c = Minecraft.getInstance();
            LocalPlayer p = c.player;
            if (p == null) return;
            int x = this.x, y = this.y, w = 124, h = 54;
            g.fill(x, y, x + w, y + h, 0xD9121417);
            g.drawString(c.font, "Armor", x + 7, y + 6, 0xFFF3F4F6, false);
            EquipmentSlot[] slots = { EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET };
            int line = 0;
            for (EquipmentSlot s : slots) {
                ItemStack item = p.getItemBySlot(s);
                if (item.isEmpty() || !item.isDamageableItem()) continue;
                int percent = (item.getMaxDamage() - item.getDamageValue()) * 100 / item.getMaxDamage();
                g.drawString(c.font, s.getName().substring(0, 1).toUpperCase() + " " + percent + "%", x + 7, y + 18 + line++ * 10, percent > 40 ? 0xFFA8B0BB : 0xFFF87171, false);
            }
            int totems = 0;
            for (int i = 0; i < p.getInventory().getContainerSize(); i++)
                if (p.getInventory().getItem(i).is(Items.TOTEM_OF_UNDYING)) totems += p.getInventory().getItem(i).getCount();
            g.drawString(c.font, "Totems: " + totems, x + 7, y + h - 13, totems > 0 ? 0xFF38BDF8 : 0xFFF87171, false);
        }
    }

    public static final class PotionStatus extends Module {
        public PotionStatus() { super("Potion Status", "Active effect timers", Category.HUD); }
        @Override public void render(GuiGraphics g, float d) {
            Minecraft c = Minecraft.getInstance();
            LocalPlayer p = c.player;
            if (p == null) return;
            int x = this.x, y = this.y, w = 136;
            int rows = p.getActiveEffects().size();
            int h = 20 + rows * 13;
            g.fill(x, y, x + w, y + h, 0xD9121417);
            g.drawString(c.font, "Effects", x + 7, y + 5, 0xFFF3F4F6, false);
            int line = 0;
            for (var e : p.getActiveEffects()) {
                g.drawString(c.font, e.getEffect().value().getDisplayName().getString(), x + 7, y + 17 + line * 13, 0xFFA8B0BB, false);
                g.drawString(c.font, (e.getDuration() / 20) + "s", x + w - 7 - c.font.width((e.getDuration() / 20) + "s"), y + 17 + line * 13, 0xFF38BDF8, false);
                line++;
            }
            if (rows == 0) g.drawString(c.font, "No active effects", x + 7, y + 17, 0xFF6B7280, false);
        }
    }
}
