package dev.pvpclient.client.ui;

import dev.pvpclient.client.PvpClient;
import dev.pvpclient.client.module.Module;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

import java.util.List;

public final class ClickGuiScreen extends Screen {
    private static final int SIDE = 148;
    private static final int W = 460;
    private static final int H = 280;

    private Module.Category selected = Module.Category.COMBAT;
    private float anim;

    public ClickGuiScreen() {
        super(Component.literal("PvP Client"));
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    @Override
    public void tick() {
        anim += (1 - anim) * 0.18F;
    }

    @Override
    public void render(GuiGraphics g, int mx, int my, float d) {
        super.render(g, mx, my, d);

        int x = (width - W) / 2;
        int y = (height - H) / 2;

        g.fill(x, y, x + W, y + H, Theme.BG);
        g.fill(x, y, x + SIDE, y + H, Theme.SURFACE);
        g.drawString(font, "PvP Client", x + 14, y + 14, Theme.TEXT, false);

        int cy = y + 40;

        for (Module.Category category : Module.Category.values()) {
            boolean active = category == selected;
            g.fill(x + 8, cy, x + SIDE - 8, cy + 22, active ? 0x2838BDF8 : 0);
            g.drawString(font, category.name(), x + 16, cy + 6, active ? Theme.ACCENT : Theme.MUTED, false);
            cy += 28;
        }

        List<Module> modules = PvpClient.modules.byCategory(selected);
        int cardX = x + SIDE + 14;
        int cardY = y + 16;
        int cardWidth = W - SIDE - 28;

        g.enableScissor(cardX, y + 12, cardX + cardWidth, y + H - 12);

        for (Module module : modules) {
            boolean hovered = mx >= cardX && mx <= cardX + cardWidth && my >= cardY && my <= cardY + 38;

            g.fill(cardX, cardY, cardX + cardWidth, cardY + 38, hovered ? 0xE61C2026 : 0xE6161A1F);
            g.drawString(font, module.name, cardX + 10, cardY + 7, Theme.TEXT, false);
            g.drawString(font, module.description, cardX + 10, cardY + 21, Theme.MUTED, false);

            int toggleX = cardX + cardWidth - 40;
            int toggleY = cardY + 12;

            g.fill(toggleX, toggleY, toggleX + 28, toggleY + 14, module.enabled ? 0x3338BDF8 : 0xFF20242A);
            g.fill(
                module.enabled ? toggleX + 16 : toggleX + 2,
                toggleY + 2,
                module.enabled ? toggleX + 26 : toggleX + 12,
                toggleY + 12,
                module.enabled ? Theme.ACCENT : 0xFF4B5563
            );

            cardY += 44;
        }

        g.disableScissor();
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        int mx = (int) event.x();
        int my = (int) event.y();
        int x = (width - W) / 2;
        int y = (height - H) / 2;
        int categoryY = y + 40;

        for (Module.Category category : Module.Category.values()) {
            if (mx >= x + 8 && mx <= x + SIDE - 8 && my >= categoryY && my <= categoryY + 22) {
                selected = category;
                return true;
            }
            categoryY += 28;
        }

        int cardX = x + SIDE + 14;
        int cardY = y + 16;
        int cardWidth = W - SIDE - 28;

        for (Module module : PvpClient.modules.byCategory(selected)) {
            if (mx >= cardX && mx <= cardX + cardWidth && my >= cardY && my <= cardY + 38) {
                module.toggle();
                PvpClient.config.save(PvpClient.modules);
                return true;
            }
            cardY += 44;
        }

        return super.mouseClicked(event, doubleClick);
    }
}
