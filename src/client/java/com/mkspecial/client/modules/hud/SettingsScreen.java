package com.mkspecial.client.modules.hud;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;

public class SettingsScreen extends Screen {
    private final Screen parent;

    private TextFieldWidget leftTargetField;
    private TextFieldWidget leftMinField;
    private TextFieldWidget leftMaxField;
    private TextFieldWidget rightTargetField;
    private TextFieldWidget rightMinField;
    private TextFieldWidget rightMaxField;
    private TextFieldWidget colorField;
    private TextFieldWidget opacityField;

    private static final int[] PRESETS = {100, 150, 200, 500, 1000, 2000, 3000};

    public SettingsScreen(Screen parent) {
        super(Text.literal("CPS Settings"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int colWidth = 140;
        int gap = 16;
        int totalWidth = colWidth * 3 + gap * 2;
        int startX = (this.width - totalWidth) / 2;
        int leftX = startX;
        int midX = startX + colWidth + gap;
        int rightX = startX + (colWidth + gap) * 2;
        int topY = 36;

        // --- LEFT CLICK COLUMN ---
        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("Mode: " + CpsConfig.leftMode.name()),
                btn -> {
                    CpsConfig.leftMode = (CpsConfig.leftMode == CpsConfig.Mode.FIXED)
                            ? CpsConfig.Mode.RANGE : CpsConfig.Mode.FIXED;
                    btn.setMessage(Text.literal("Mode: " + CpsConfig.leftMode.name()));
                }
        ).dimensions(leftX, topY, colWidth, 20).build());

        leftTargetField = makeField(leftX, topY + 34, colWidth, String.valueOf(CpsConfig.leftTargetCps));
        leftMinField = makeField(leftX, topY + 70, (colWidth - 6) / 2, String.valueOf(CpsConfig.leftMinCps));
        leftMaxField = makeField(leftX + (colWidth + 6) / 2, topY + 70, (colWidth - 6) / 2, String.valueOf(CpsConfig.leftMaxCps));

        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("Ramp: " + CpsConfig.leftRamp.name()),
                btn -> {
                    CpsConfig.leftRamp = nextRamp(CpsConfig.leftRamp);
                    btn.setMessage(Text.literal("Ramp: " + CpsConfig.leftRamp.name()));
                }
        ).dimensions(leftX, topY + 98, colWidth, 20).build());

        addPresets(leftX, topY + 124, colWidth, true);

        // --- GENERAL COLUMN ---
        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("Mod: " + (CpsConfig.enabled ? "ON" : "OFF")),
                btn -> {
                    CpsConfig.enabled = !CpsConfig.enabled;
                    btn.setMessage(Text.literal("Mod: " + (CpsConfig.enabled ? "ON" : "OFF")));
                }
        ).dimensions(midX, topY, colWidth, 20).build());

        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("Show: " + CpsConfig.showMode.name()),
                btn -> {
                    CpsConfig.showMode = nextShowMode(CpsConfig.showMode);
                    btn.setMessage(Text.literal("Show: " + CpsConfig.showMode.name()));
                }
        ).dimensions(midX, topY + 26, colWidth, 20).build());

        colorField = makeField(midX, topY + 60, colWidth, CpsConfig.textColorHex);

        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("Shadow: " + (CpsConfig.shadow ? "ON" : "OFF")),
                btn -> {
                    CpsConfig.shadow = !CpsConfig.shadow;
                    btn.setMessage(Text.literal("Shadow: " + (CpsConfig.shadow ? "ON" : "OFF")));
                }
        ).dimensions(midX, topY + 88, colWidth, 20).build());

        opacityField = makeField(midX, topY + 122, colWidth, String.valueOf(CpsConfig.backgroundOpacity));

        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("Move HUD"),
                btn -> {
                    saveFields();
                    if (this.client != null) {
                        this.client.setScreen(new HudEditorScreen(this));
                    }
                }
        ).dimensions(midX, topY + 150, colWidth, 20).build());

        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("Done"),
                btn -> {
                    saveFields();
                    close();
                }
        ).dimensions(midX, topY + 174, colWidth, 20).build());

        // --- RIGHT CLICK COLUMN ---
        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("Mode: " + CpsConfig.rightMode.name()),
                btn -> {
                    CpsConfig.rightMode = (CpsConfig.rightMode == CpsConfig.Mode.FIXED)
                            ? CpsConfig.Mode.RANGE : CpsConfig.Mode.FIXED;
                    btn.setMessage(Text.literal("Mode: " + CpsConfig.rightMode.name()));
                }
        ).dimensions(rightX, topY, colWidth, 20).build());

        rightTargetField = makeField(rightX, topY + 34, colWidth, String.valueOf(CpsConfig.rightTargetCps));
        rightMinField = makeField(rightX, topY + 70, (colWidth - 6) / 2, String.valueOf(CpsConfig.rightMinCps));
        rightMaxField = makeField(rightX + (colWidth + 6) / 2, topY + 70, (colWidth - 6) / 2, String.valueOf(CpsConfig.rightMaxCps));

        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("Ramp: " + CpsConfig.rightRamp.name()),
                btn -> {
                    CpsConfig.rightRamp = nextRamp(CpsConfig.rightRamp);
                    btn.setMessage(Text.literal("Ramp: " + CpsConfig.rightRamp.name()));
                }
        ).dimensions(rightX, topY + 98, colWidth, 20).build());

        addPresets(rightX, topY + 124, colWidth, false);
    }

    private TextFieldWidget makeField(int x, int y, int width, String initial) {
        TextFieldWidget field = new TextFieldWidget(this.textRenderer, x, y, width, 18, Text.empty());
        field.setText(initial);
        this.addDrawableChild(field);
        return field;
    }

    private void addPresets(int x, int y, int colWidth, boolean isLeft) {
        int btnW = (colWidth - 8) / 3;
        int btnH = 18;
        for (int i = 0; i < PRESETS.length; i++) {
            int val = PRESETS[i];
            int row = i / 3;
            int col = i % 3;
            this.addDrawableChild(ButtonWidget.builder(
                    Text.literal(String.valueOf(val)),
                    btn -> {
                        if (isLeft) {
                            CpsConfig.leftTargetCps = val;
                            leftTargetField.setText(String.valueOf(val));
                        } else {
                            CpsConfig.rightTargetCps = val;
                            rightTargetField.setText(String.valueOf(val));
                        }
                    }
            ).dimensions(x + col * (btnW + 4), y + row * (btnH + 4), btnW, btnH).build());
        }
    }

    private void saveFields() {
        CpsConfig.leftTargetCps = parseInt(leftTargetField.getText(), CpsConfig.leftTargetCps);
        CpsConfig.leftMinCps = parseInt(leftMinField.getText(), CpsConfig.leftMinCps);
        CpsConfig.leftMaxCps = parseInt(leftMaxField.getText(), CpsConfig.leftMaxCps);
        CpsConfig.rightTargetCps = parseInt(rightTargetField.getText(), CpsConfig.rightTargetCps);
        CpsConfig.rightMinCps = parseInt(rightMinField.getText(), CpsConfig.rightMinCps);
        CpsConfig.rightMaxCps = parseInt(rightMaxField.getText(), CpsConfig.rightMaxCps);
        CpsConfig.textColorHex = colorField.getText().trim();
        CpsConfig.backgroundOpacity = Math.max(0, Math.min(100, parseInt(opacityField.getText(), CpsConfig.backgroundOpacity)));
    }

    private int parseInt(String text, int fallback) {
        try {
            return Integer.parseInt(text.trim());
        } catch (NumberFormatException e) {
            return fallback;
        }
    }

    private CpsConfig.Ramp nextRamp(CpsConfig.Ramp current) {
        return switch (current) {
            case FAST -> CpsConfig.Ramp.MEDIUM;
            case MEDIUM -> CpsConfig.Ramp.SLOW;
            case SLOW -> CpsConfig.Ramp.FAST;
        };
    }

    private CpsConfig.ShowMode nextShowMode(CpsConfig.ShowMode current) {
        return switch (current) {
            case BOTH -> CpsConfig.ShowMode.LEFT;
            case LEFT -> CpsConfig.ShowMode.RIGHT;
            case RIGHT -> CpsConfig.ShowMode.BOTH;
        };
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);

        int colWidth = 140;
        int gap = 16;
        int totalWidth = colWidth * 3 + gap * 2;
        int leftX = (this.width - totalWidth) / 2;
        int midX = leftX + colWidth + gap;
        int rightX = leftX + (colWidth + gap) * 2;

        context.drawTextWithShadow(this.textRenderer, "Left Click", leftX, 22, 0xFFFFFFFF);
        context.drawTextWithShadow(this.textRenderer, "Target CPS", leftX, 60, 0xFFCCCCCC);
        context.drawTextWithShadow(this.textRenderer, "Min / Max", leftX, 96, 0xFFCCCCCC);

        context.drawTextWithShadow(this.textRenderer, "General", midX, 22, 0xFFFFFFFF);
        context.drawTextWithShadow(this.textRenderer, "Text color (hex)", midX, 86, 0xFFCCCCCC);
        context.drawTextWithShadow(this.textRenderer, "BG opacity 0-100", midX, 148, 0xFFCCCCCC);

        context.drawTextWithShadow(this.textRenderer, "Right Click", rightX, 22, 0xFFFFFFFF);
        context.drawTextWithShadow(this.textRenderer, "Target CPS", rightX, 60, 0xFFCCCCCC);
        context.drawTextWithShadow(this.textRenderer, "Min / Max", rightX, 96, 0xFFCCCCCC);
    }

    @Override
    public void close() {
        saveFields();
        if (this.client != null) {
            this.client.setScreen(parent);
        }
    }
}
