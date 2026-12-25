package com.mkspecial.client.modules.combat;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Hand;

public class LungeAssist {
    public static boolean enabled = false;
    public static double maxRange = 4.2;

    public static void tick() {
        if (!enabled) return;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null || mc.interactionManager == null) return;

        if (!mc.options.attackKey.isPressed()) return;
        if (mc.player.getAttackCooldownProgress(0.5f) < 0.9f) return;

        Entity target = mc.targetedEntity;
        if (target instanceof PlayerEntity && target != mc.player && mc.player.distanceTo(target) <= maxRange) {
            mc.interactionManager.attackEntity(mc.player, target);
            mc.player.swingHand(Hand.MAIN_HAND);
        }
    }
}
