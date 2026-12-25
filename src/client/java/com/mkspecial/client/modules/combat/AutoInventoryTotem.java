package com.mkspecial.client.modules.combat;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.SlotActionType;

public class AutoInventoryTotem {
    public static boolean enabled = false;
    public static int delayTicks = 1;
    private static int timer = 0;

    public static void tick() {
        if (!enabled) return;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.interactionManager == null) return;
        if (!(mc.currentScreen instanceof InventoryScreen)) return;
        if (mc.player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING)) return;

        if (timer > 0) {
            timer--;
            return;
        }

        for (int i = 9; i < 45; i++) {
            if (mc.player.playerScreenHandler.getSlot(i).getStack().isOf(Items.TOTEM_OF_UNDYING)) {
                int syncId = mc.player.playerScreenHandler.syncId;
                mc.interactionManager.clickSlot(syncId, i, 40, SlotActionType.SWAP, mc.player);
                timer = delayTicks;
                return;
            }
        }
    }
}
