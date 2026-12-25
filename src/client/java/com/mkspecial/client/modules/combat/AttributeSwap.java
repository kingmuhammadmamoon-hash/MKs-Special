package com.mkspecial.client.modules.combat;

import net.minecraft.client.MinecraftClient;
import net.minecraft.item.SwordItem;
import net.minecraft.item.AxeItem;

public class AttributeSwap {
    public static boolean enabled = false;
    private static int prevSlot = -1;

    public static void tick() {
        if (!enabled) return;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.options == null) return;

        if (mc.options.attackKey.wasPressed()) {
            int bestSlot = findWeaponSlot(mc);
            if (bestSlot != -1 && bestSlot != mc.player.getInventory().selectedSlot) {
                prevSlot = mc.player.getInventory().selectedSlot;
                mc.player.getInventory().selectedSlot = bestSlot;
            }
        } else if (prevSlot != -1 && !mc.options.attackKey.isPressed()) {
            mc.player.getInventory().selectedSlot = prevSlot;
            prevSlot = -1;
        }
    }

    private static int findWeaponSlot(MinecraftClient mc) {
        for (int i = 0; i < 9; i++) {
            var item = mc.player.getInventory().getStack(i).getItem();
            if (item instanceof SwordItem || item instanceof AxeItem) {
                return i;
            }
        }
        return -1;
    }
}
