package com.mkspecial.client.modules.hud;

import java.util.Random;

public class CpsTracker {
    private static final Random RANDOM = new Random();
    private static double currentLeft = 0.0;
    private static double currentRight = 0.0;
    private static long lastUpdateMs = System.currentTimeMillis();

    public static void tick(boolean leftHeld, boolean rightHeld) {
        long now = System.currentTimeMillis();
        double dt = Math.min(0.2, (now - lastUpdateMs) / 1000.0);
        lastUpdateMs = now;

        double targetLeft = 0.0;
        if (CpsConfig.enabled && leftHeld) {
            targetLeft = (CpsConfig.leftMode == CpsConfig.Mode.FIXED)
                    ? CpsConfig.leftTargetCps
                    : randomInRange(CpsConfig.leftMinCps, CpsConfig.leftMaxCps);
        }

        double targetRight = 0.0;
        if (CpsConfig.enabled && rightHeld) {
            targetRight = (CpsConfig.rightMode == CpsConfig.Mode.FIXED)
                    ? CpsConfig.rightTargetCps
                    : randomInRange(CpsConfig.rightMinCps, CpsConfig.rightMaxCps);
        }

        currentLeft = approach(currentLeft, targetLeft, getRampSpeed(CpsConfig.leftRamp), dt);
        currentRight = approach(currentRight, targetRight, getRampSpeed(CpsConfig.rightRamp), dt);
    }

    private static double approach(double current, double target, double speed, double dt) {
        double factor = 1.0 - Math.exp(-speed * dt);
        double next = current + (target - current) * factor;
        if (Math.abs(next - target) < 0.5) return target;
        return next;
    }

    private static double getRampSpeed(CpsConfig.Ramp ramp) {
        return switch (ramp) {
            case FAST -> 18.0;
            case MEDIUM -> 9.0;
            case SLOW -> 4.0;
        };
    }

    private static int randomInRange(int min, int max) {
        if (max <= min) return min;
        return min + RANDOM.nextInt(max - min + 1);
    }

    public static int getLeftCps() {
        return (int) Math.round(currentLeft);
    }

    public static int getRightCps() {
        return (int) Math.round(currentRight);
    }
}
