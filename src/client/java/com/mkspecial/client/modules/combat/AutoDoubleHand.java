package com.mkspecial.client.modules.combat;

import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Items;

public class AutoDoubleHand {
    public static boolean enabled = false;
    public static float healthThreshold = 10.0f;

    public static void tick() {
        if (!enabled) return;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return;

        if (mc.player.getHealth() + mc.player.getAbsorptionAmount() <= healthThreshold) {
            for (int i = 0; i < 9; i++) {
                if (mc.player.getInventory().getStack(i).isOf(Items.TOTEM_OF_UNDYING)) {
                    mc.player.getInventory().setSelectedSlot(i);
                    return;
                }
            }
        }
    }
}
