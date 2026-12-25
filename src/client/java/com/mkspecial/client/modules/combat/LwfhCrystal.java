package com.mkspecial.client.modules.combat;

import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;

public class LwfhCrystal {
    public static boolean enabled = false;
    public static int delayTicks = 1;
    private static int timer = 0;

    public static void tick() {
        if (!enabled) return;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null || mc.interactionManager == null) return;

        if (timer > 0) {
            timer--;
            return;
        }

        HitResult hit = mc.crosshairTarget;
        if (hit instanceof EntityHitResult ehr) {
            Entity entity = ehr.getEntity();
            if (entity instanceof EndCrystalEntity) {
                mc.interactionManager.attackEntity(mc.player, entity);
                mc.player.swingHand(Hand.MAIN_HAND);
                timer = delayTicks;
            }
        } else if (hit instanceof BlockHitResult bhr && mc.player.getMainHandStack().isOf(Items.END_CRYSTAL)) {
            if (mc.world.getBlockState(bhr.getBlockPos()).isOf(Blocks.OBSIDIAN)
                    || mc.world.getBlockState(bhr.getBlockPos()).isOf(Blocks.BEDROCK)) {
                mc.interactionManager.interactBlock(mc.player, Hand.MAIN_HAND, bhr);
                mc.player.swingHand(Hand.MAIN_HAND);
                timer = delayTicks;
            }
        }
    }
}
