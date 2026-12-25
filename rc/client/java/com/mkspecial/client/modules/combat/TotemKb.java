package com.mkspecial.client.modules.combat;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;

public class TotemKb {
    public static boolean enabled = false;

    public static void tick() {
        if (!enabled) return;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.interactionManager == null) return;

        if (!mc.player.getMainHandStack().isOf(Items.TOTEM_OF_UNDYING)) return;
        Entity target = mc.targetedEntity;
        if (target instanceof PlayerEntity && target != mc.player && mc.player.distanceTo(target) <= 3.5) {
            if (mc.player.getAttackCooldownProgress(0.5f) >= 0.9f) {
                mc.interactionManager.attackEntity(mc.player, target);
                mc.player.swingHand(Hand.MAIN_HAND);
            }
        }
    }
}
