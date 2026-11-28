package dev.pvpclient.client.ui;

import dev.pvpclient.client.PvpClient;
import dev.pvpclient.client.module.Module;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

public final class HudEditorScreen extends Screen {
    private Module drag;
    private int ox, oy;

    public HudEditorScreen() {
        super(Component.literal("HUD Editor"));
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    @Override
    public void render(GuiGraphics g, int mx, int my, float d) {
        super.render(g, mx, my, d);

        for (int i = 0; i < width; i += 16) g.fill(i, 0, i + 1, height, 0x0D38BDF8);
        for (int i = 0; i < height; i += 16) g.fill(0, i, width, i + 1, 0x0D38BDF8);

        for (Module m : PvpClient.modules.all) {
            if (!m.enabled) continue;
            m.render(g, d);
            if (m == drag) {
                g.renderOutline(m.x - 2, m.y - 2, m.width + 4, m.height + 4, Theme.ACCENT);
            }
        }

        g.drawCenteredString(font, "Drag elements to arrange them", width / 2, height - 18, Theme.MUTED);
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        int mx = (int) event.x();
        int my = (int) event.y();

        if (event.button() == 0) {
            for (Module m : PvpClient.modules.all) {
                if (!m.enabled) continue;

                if (mx >= m.x && mx <= m.x + m.width && my >= m.y && my <= m.y + m.height) {
                    drag = m;
                    ox = mx - m.x;
                    oy = my - m.y;
                    return true;
                }
            }
        }

        return super.mouseClicked(event, doubleClick);
    }

    @Override
    public boolean mouseDragged(MouseButtonEvent event, double dx, double dy) {
        if (drag != null && event.button() == 0) {
            int mx = (int) event.x();
            int my = (int) event.y();

            drag.x = Math.max(0, (mx - ox) / 8 * 8);
            drag.y = Math.max(0, (my - oy) / 8 * 8);
            PvpClient.config.save(PvpClient.modules);
            return true;
        }

        return super.mouseDragged(event, dx, dy);
    }

    @Override
    public boolean mouseReleased(MouseButtonEvent event) {
        drag = null;
        return super.mouseReleased(event);
    }
}
