package com.mkspecial.client.modules.combat;

import net.minecraft.client.MinecraftClient;
import net.minecraft.item.AxeItem;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.ItemTags;

public class AttributeSwap {
    public static boolean enabled = false;
    private static int prevSlot = -1;

    public static void tick() {
        if (!enabled) return;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.options == null) return;

        if (mc.options.attackKey.wasPressed()) {
            int bestSlot = findWeaponSlot(mc);
            if (bestSlot != -1 && bestSlot != mc.player.getInventory().getSelectedSlot()) {
                prevSlot = mc.player.getInventory().getSelectedSlot();
                mc.player.getInventory().setSelectedSlot(bestSlot);
            }
        } else if (prevSlot != -1 && !mc.options.attackKey.isPressed()) {
            mc.player.getInventory().setSelectedSlot(prevSlot);
            prevSlot = -1;
        }
    }

    private static int findWeaponSlot(MinecraftClient mc) {
        for (int i = 0; i < 9; i++) {
            ItemStack stack = mc.player.getInventory().getStack(i);
            if (stack.isIn(ItemTags.SWORDS) || stack.getItem() instanceof AxeItem) {
                return i;
            }
        }
        return -1;
    }
}
