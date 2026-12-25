package com.mkspecial.client.modules.combat;

import net.minecraft.block.Blocks;
import net.minecraft.block.RespawnAnchorBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;

public class AnchorMacro {
    public static boolean enabled = false;
    private static int cooldown = 0;

    public static void tick() {
        if (!enabled) return;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null || mc.interactionManager == null) return;

        if (cooldown > 0) {
            cooldown--;
            return;
        }

        if (!(mc.crosshairTarget instanceof BlockHitResult bhr)) return;
        var state = mc.world.getBlockState(bhr.getBlockPos());
        if (!state.isOf(Blocks.RESPAWN_ANCHOR)) return;

        int charges = state.get(RespawnAnchorBlock.CHARGES);
        if (charges == 0) {
            int glowSlot = findItem(mc, Items.GLOWSTONE);
            if (glowSlot != -1) {
                mc.player.getInventory().setSelectedSlot(glowSlot);
                mc.interactionManager.interactBlock(mc.player, Hand.MAIN_HAND, bhr);
                mc.player.swingHand(Hand.MAIN_HAND);
                cooldown = 2;
            }
        } else {
            int nonGlowSlot = findNonGlowstone(mc);
            if (nonGlowSlot != -1) {
                mc.player.getInventory().setSelectedSlot(nonGlowSlot);
                mc.interactionManager.interactBlock(mc.player, Hand.MAIN_HAND, bhr);
                mc.player.swingHand(Hand.MAIN_HAND);
                cooldown = 4;
            }
        }
    }

    private static int findItem(MinecraftClient mc, net.minecraft.item.Item item) {
        for (int i = 0; i < 9; i++) {
            if (mc.player.getInventory().getStack(i).isOf(item)) return i;
        }
        return -1;
    }

    private static int findNonGlowstone(MinecraftClient mc) {
        for (int i = 0; i < 9; i++) {
            if (!mc.player.getInventory().getStack(i).isOf(Items.GLOWSTONE)) return i;
        }
        return -1;
    }
}
