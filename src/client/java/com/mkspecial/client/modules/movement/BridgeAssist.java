package com.mkspecial.client.modules.movement;

import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.BlockPos;

public class BridgeAssist {
    public static boolean enabled = false;
    private static boolean autoSneaking = false;

    public static void tick() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null || mc.options == null) return;

        if (!enabled) {
            if (autoSneaking) {
                mc.options.sneakKey.setPressed(false);
                autoSneaking = false;
            }
            return;
        }

        if (mc.player.isOnGround() && mc.player.getPitch() > 45.0f) {
            BlockPos below = mc.player.getBlockPos().down();
            boolean overAir = mc.world.getBlockState(below).isAir();
            if (overAir) {
                mc.options.sneakKey.setPressed(true);
                autoSneaking = true;
            } else if (autoSneaking) {
                mc.options.sneakKey.setPressed(false);
                autoSneaking = false;
            }
        } else if (autoSneaking) {
            mc.options.sneakKey.setPressed(false);
            autoSneaking = false;
        }
    }
}
