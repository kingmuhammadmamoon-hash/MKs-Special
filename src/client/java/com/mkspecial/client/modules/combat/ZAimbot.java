package com.mkspecial.client.modules.combat;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class ZAimbot {
    public static boolean enabled = false;
    public static double range = 6.0;
    public static float speed = 0.25f;

    public static void tick() {
        if (!enabled) return;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null) return;

        PlayerEntity closest = null;
        double bestDist = range;

        for (PlayerEntity p : mc.world.getPlayers()) {
            if (p == mc.player || !p.isAlive() || p.isSpectator()) continue;
            double d = mc.player.distanceTo(p);
            if (d < bestDist) {
                bestDist = d;
                closest = p;
            }
        }

        if (closest == null) return;

        Vec3d eyePos = mc.player.getEyePos();
        Vec3d targetPos = AimTrajectory.getTargetCenter(closest);
        float[] rots = AimTrajectory.getRotations(eyePos, targetPos);

        float currentYaw = mc.player.getYaw();
        float currentPitch = mc.player.getPitch();

        float nextYaw = currentYaw + MathHelper.wrapDegrees(rots[0] - currentYaw) * speed;
        float nextPitch = currentPitch + (rots[1] - currentPitch) * speed;

        mc.player.setYaw(nextYaw);
        mc.player.setPitch(MathHelper.clamp(nextPitch, -90.0f, 90.0f));
    }
}
