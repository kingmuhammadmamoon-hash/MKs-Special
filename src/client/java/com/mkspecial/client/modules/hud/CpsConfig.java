package com.mkspecial.client.modules.hud;

public class CpsConfig {
    public enum Mode {
        FIXED,
        RANGE
    }

    public enum Ramp {
        FAST,
        MEDIUM,
        SLOW
    }

    public enum ShowMode {
        BOTH,
        LEFT,
        RIGHT
    }

    // General
    public static boolean enabled = true;
    public static ShowMode showMode = ShowMode.BOTH;
    public static String textColorHex = "FFFFFF";
    public static boolean shadow = true;
    public static int backgroundOpacity = 50; // 0-100
    public static int hudX = 10;
    public static int hudY = 10;

    // Left Click
    public static Mode leftMode = Mode.FIXED;
    public static int leftTargetCps = 200;
    public static int leftMinCps = 100;
    public static int leftMaxCps = 300;
    public static Ramp leftRamp = Ramp.FAST;

    // Right Click
    public static Mode rightMode = Mode.FIXED;
    public static int rightTargetCps = 200;
    public static int rightMinCps = 100;
    public static int rightMaxCps = 200;
    public static Ramp rightRamp = Ramp.FAST;

    public static int parseTextColor() {
        try {
            String clean = textColorHex.replace("#", "").trim();
            return (0xFF << 24) | Integer.parseInt(clean, 16);
        } catch (NumberFormatException e) {
            return 0xFFFFFFFF;
        }
    }

    public static int getBackgroundColor() {
        int clamped = Math.max(0, Math.min(100, backgroundOpacity));
        int alpha = (int) ((clamped / 100.0) * 255.0);
        return (alpha << 24);
    }
}
