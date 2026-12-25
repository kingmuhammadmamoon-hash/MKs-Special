package com.mkspecial.client.modules.player;

import net.minecraft.client.MinecraftClient;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;

public class AntiTrap {
    public static boolean enabled = false;

    public static void tick() {
        if (!enabled) return;

        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null || mc.options == null) return;

        BlockPos feet = mc.player.getBlockPos();
        if (mc.world.getBlockState(feet).isOf(Blocks.COBWEB)
                || mc.world.getBlockState(feet).isOf(Blocks.POWDER_SNOW)) {
            mc.options.jumpKey.setPressed(true);
        }
    }
}
