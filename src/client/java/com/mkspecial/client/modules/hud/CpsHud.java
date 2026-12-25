package com.mkspecial.client.modules.hud;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public class CpsHud {
    public static void render(DrawContext context) {
        if (!CpsConfig.enabled) return;

        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.textRenderer == null) return;

        String text = switch (CpsConfig.showMode) {
            case BOTH -> "CPS: " + CpsTracker.getLeftCps() + " | " + CpsTracker.getRightCps();
            case LEFT -> "LMB: " + CpsTracker.getLeftCps();
            case RIGHT -> "RMB: " + CpsTracker.getRightCps();
        };

        int x = CpsConfig.hudX;
        int y = CpsConfig.hudY;
        int pad = 4;
        int textWidth = mc.textRenderer.getWidth(text);
        int bgWidth = textWidth + pad * 2;
        int bgHeight = mc.textRenderer.fontHeight + pad * 2;

        if (CpsConfig.backgroundOpacity > 0) {
            context.fill(x, y, x + bgWidth, y + bgHeight, CpsConfig.getBackgroundColor());
        }

        context.drawText(mc.textRenderer, text, x + pad, y + pad, CpsConfig.parseTextColor(), CpsConfig.shadow);
    }
}
