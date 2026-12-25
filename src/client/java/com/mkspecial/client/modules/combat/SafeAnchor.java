package com.mkspecial.client.modules.combat;

import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;

public class SafeAnchor {
    public static boolean enabled = false;

    public static void tick() {
        if (!enabled) return;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null || mc.interactionManager == null) return;

        if (!(mc.crosshairTarget instanceof BlockHitResult bhr)) return;
        if (!mc.world.getBlockState(bhr.getBlockPos()).isOf(Blocks.RESPAWN_ANCHOR)) return;

        if (!mc.player.isSneaking()) {
            int totemSlot = findItem(mc, Items.TOTEM_OF_UNDYING);
            if (totemSlot != -1 && !mc.player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING)) {
                mc.player.getInventory().setSelectedSlot(totemSlot);
            }
            mc.interactionManager.interactBlock(mc.player, Hand.MAIN_HAND, bhr);
        }
    }

    private static int findItem(MinecraftClient mc, net.minecraft.item.Item item) {
        for (int i = 0; i < 9; i++) {
            if (mc.player.getInventory().getStack(i).isOf(item)) return i;
        }
        return -1;
    }
}
