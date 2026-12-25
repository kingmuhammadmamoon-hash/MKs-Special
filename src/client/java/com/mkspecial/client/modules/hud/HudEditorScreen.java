package com.mkspecial.client.modules.hud;

import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class HudEditorScreen extends Screen {
    private final Screen parent;
    private boolean dragging = false;
    private int dragOffsetX = 0;
    private int dragOffsetY = 0;

    public HudEditorScreen(Screen parent) {
        super(Text.literal("Move CPS HUD"));
        this.parent = parent;
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(
                this.textRenderer,
                "Drag the CPS box to move it. Press ESC to save.",
                this.width / 2,
                16,
                0xFFFFFFFF
        );
        CpsHud.render(context);
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        if (click.button() == 0) {
            double mx = click.x();
            double my = click.y();
            if (mx >= CpsConfig.hudX - 4 && mx <= CpsConfig.hudX + 120
                    && my >= CpsConfig.hudY - 4 && my <= CpsConfig.hudY + 24) {
                dragging = true;
                dragOffsetX = (int) mx - CpsConfig.hudX;
                dragOffsetY = (int) my - CpsConfig.hudY;
                return true;
            }
        }
        return super.mouseClicked(click, doubled);
    }

    @Override
    public boolean mouseDragged(Click click, double deltaX, double deltaY) {
        if (dragging && click.button() == 0) {
            CpsConfig.hudX = (int) click.x() - dragOffsetX;
            CpsConfig.hudY = (int) click.y() - dragOffsetY;
            return true;
        }
        return super.mouseDragged(click, deltaX, deltaY);
    }

    @Override
    public boolean mouseReleased(Click click) {
        if (click.button() == 0) {
            dragging = false;
        }
        return super.mouseReleased(click);
    }

    @Override
    public void close() {
        if (this.client != null) {
            this.client.setScreen(parent);
        }
    }
}
