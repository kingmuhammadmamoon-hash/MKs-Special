package com.mkspecial.client;

import com.mkspecial.client.modules.combat.*;
import com.mkspecial.client.modules.hud.CpsConfig;
import com.mkspecial.client.modules.hud.SettingsScreen;
import com.mkspecial.client.modules.movement.BridgeAssist;
import com.mkspecial.client.modules.movement.Scaffold;
import com.mkspecial.client.modules.movement.Sprint;
import com.mkspecial.client.modules.player.AntiTrap;
import com.mkspecial.client.modules.player.FastPlace;
import com.mkspecial.client.modules.player.FastUse;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

import java.util.*;

public class ClickGuiScreen extends Screen {
    private static final Identifier BG_IMAGE = Identifier.of("mk-special", "bg.png");
    private String currentCategory = "Combat";
    private final List<String> categories = Arrays.asList("Combat", "Movement", "Render", "Misc", "World", "Configs");

    public static class Module {
        public String name;
        public String category;
        public String desc;
        public boolean enabled;
        public int key = GLFW.GLFW_KEY_UNKNOWN;
        public boolean expanded = false;
        public Map<String, Double> settings = new LinkedHashMap<>();

        public Module(String name, String category, String desc) {
            this.name = name;
            this.category = category;
            this.desc = desc;
            this.enabled = ClientConfig.modules.getOrDefault(name, false);
            this.key = ClientConfig.keybinds.getOrDefault(name, GLFW.GLFW_KEY_UNKNOWN);
        }
    }

    public static final List<Module> modules = new ArrayList<>();
    static {
        // Combat
        Module zaimbot = new Module("ZAimbot", "Combat", "Aim at targets automatically.");
        zaimbot.settings.put("Speed", 14.5);
        zaimbot.settings.put("Range", 4.5);
        zaimbot.settings.put("FOV", 90.0);
        zaimbot.settings.put("Smoothing", 0.72);
        modules.add(zaimbot);
        modules.add(new Module("LungeAssist", "Combat", "Auto-attacks when holding attack."));
        modules.add(new Module("Auto Hit Crystal", "Combat", "Attacks crystals automatically."));
        modules.add(new Module("lwfh Crystal", "Combat", "Smart crystal placements."));
        modules.add(new Module("Anchor Macro", "Combat", "Auto anchor detonation."));
        modules.add(new Module("SafeAnchor", "Combat", "Safely uses respawn anchors."));
        modules.add(new Module("Totem Offhand", "Combat", "Equips totems to offhand."));
        modules.add(new Module("AutoInventoryTotem", "Combat", "Auto-equips totem in inventory."));
        modules.add(new Module("AutoDoubleHand", "Combat", "Switches to totem on low HP."));
        modules.add(new Module("TotemKb", "Combat", "Knockback attacks with totem."));
        modules.add(new Module("AttributeSwap", "Combat", "Swaps to best weapon on hit."));
        modules.add(new Module("Anti Trap", "Combat", "Detects and breaks trap setups."));

        // Movement
        modules.add(new Module("Scaffold", "Movement", "Places blocks underneath you."));
        modules.add(new Module("Sprint", "Movement", "Keeps sprinting automatically."));
        modules.add(new Module("BridgeAssist", "Movement", "Assists with speed bridging."));

        // Render
        modules.add(new Module("ESP", "Render", "See players through walls."));
        modules.add(new Module("Fullbright", "Render", "Max brightness everywhere."));

        // Misc
        Module cps = new Module("CPS Counter", "Misc", "Tracks & displays CPS (Right-click for GUI).");
        cps.settings.put("Mode (0=REAL,1=FIXED,2=RANGE)", 0.0);
        cps.settings.put("Base CPS", 12.0);
        cps.settings.put("Range", 2.5);
        cps.settings.put("Opacity %", 65.0);
        modules.add(cps);
        modules.add(new Module("PearlCatch", "Misc", "Catches thrown ender pearls."));

        // World
        modules.add(new Module("FastPlace", "World", "Removes placement delay."));
        modules.add(new Module("FastUse", "World", "Removes item use delay."));

        // Sync initial saved config state to all module classes
        for (Module m : modules) {
            syncModule(m.name, m.enabled);
        }
    }

    public static void syncModule(String name, boolean state) {
        switch (name) {
            case "ZAimbot" -> ZAimbot.enabled = state;
            case "LungeAssist" -> LungeAssist.enabled = state;
            case "Auto Hit Crystal" -> AutoHitCrystal.enabled = state;
            case "lwfh Crystal" -> LwfhCrystal.enabled = state;
            case "Anchor Macro" -> AnchorMacro.enabled = state;
            case "SafeAnchor" -> SafeAnchor.enabled = state;
            case "Totem Offhand" -> TotemOffhand.enabled = state;
            case "AutoInventoryTotem" -> AutoInventoryTotem.enabled = state;
            case "AutoDoubleHand" -> AutoDoubleHand.enabled = state;
            case "TotemKb" -> TotemKb.enabled = state;
            case "AttributeSwap" -> AttributeSwap.enabled = state;
            case "Anti Trap" -> AntiTrap.enabled = state;
            case "Scaffold" -> Scaffold.enabled = state;
            case "Sprint" -> Sprint.enabled = state;
            case "BridgeAssist" -> BridgeAssist.enabled = state;
            case "CPS Counter" -> CpsConfig.enabled = state;
            case "PearlCatch" -> PearlCatch.enabled = state;
            case "FastPlace" -> FastPlace.enabled = state;
            case "FastUse" -> FastUse.enabled = state;
        }
    }

    public ClickGuiScreen() {
        super(Text.literal("MK Special Client"));
    }

    @Override
    public void render(DrawContext graphics, int mouseX, int mouseY, float delta) {
        // Dark transparent tint instead of renderBackground() to avoid "Can only blur once per frame"
        graphics.fill(0, 0, this.width, this.height, 0x80000000);

        int panelW = 620;
        int panelH = 360;
        int panelX = (this.width - panelW) / 2;
        int panelY = (this.height - panelH) / 2;

        // Dark background panel
        graphics.fill(panelX, panelY, panelX + panelW, panelY + panelH, 0xEE121214);

        // Kaneki background overlay (18% opacity)
        graphics.drawTexture(
                RenderPipelines.GUI_TEXTURED,
                BG_IMAGE,
                panelX + 130,
                panelY + 40,
                0.0f,
                0.0f,
                panelW - 130,
                panelH - 40,
                panelW - 130,
                panelH - 40,
                0x2EFFFFFF
        );

        // Header Title
        graphics.drawCenteredTextWithShadow(this.textRenderer, "MK SPECIAL CLIENT", panelX + panelW / 2, panelY + 12, 0xFFFF3344);
        graphics.drawCenteredTextWithShadow(this.textRenderer, "FABRIC 1.21.11 • PRESS [RSHIFT] TO CLOSE", panelX + panelW / 2, panelY + 24, 0xFF33AAFF);

        // Sidebar Categories
        int sidebarX = panelX + 10;
        int sidebarY = panelY + 45;
        graphics.drawText(this.textRenderer, "CATEGORIES", sidebarX + 5, sidebarY - 12, 0xFF888888, false);
        for (int i = 0; i < categories.size(); i++) {
            String cat = categories.get(i);
            boolean active = cat.equals(currentCategory);
            int itemY = sidebarY + (i * 24);
            int boxColor = active ? 0x44FF3344 : 0x22222222;
            int textColor = active ? 0xFFFF3344 : 0xFFAAAAAA;
            graphics.fill(sidebarX, itemY, sidebarX + 110, itemY + 20, boxColor);
            graphics.drawText(this.textRenderer, cat, sidebarX + 8, itemY + 6, textColor, false);
        }

        // Modules Area
        int modX = panelX + 130;
        int modY = panelY + 45;
        int currentY = modY;

        graphics.drawText(this.textRenderer, currentCategory.toUpperCase() + " MODULES", modX, currentY - 12, 0xFF33AAFF, false);

        for (Module m : modules) {
            if (!m.category.equals(currentCategory)) continue;

            int itemH = m.expanded ? 110 : 24;
            if (currentY + itemH > panelY + panelH - 10) break;

            int bgCol = m.enabled ? 0x33FF3344 : 0x1A1A1A1A;
            int borderCol = m.enabled ? 0xFFFF3344 : 0x33333333;

            graphics.fill(modX, currentY, panelX + panelW - 10, currentY + itemH, bgCol);
            graphics.drawHorizontalLine(modX, panelX + panelW - 10, currentY, borderCol);
            graphics.drawHorizontalLine(modX, panelX + panelW - 10, currentY + itemH, borderCol);
            graphics.drawVerticalLine(modX, currentY, currentY + itemH, borderCol);
            graphics.drawVerticalLine(panelX + panelW - 10, currentY, currentY + itemH, borderCol);

            graphics.drawText(this.textRenderer, m.name, modX + 10, currentY + 8, m.enabled ? 0xFFFF3344 : 0xFFFFFFFF, false);
            graphics.drawText(this.textRenderer, m.desc, modX + 140, currentY + 8, 0xFF888888, false);
            String status = m.enabled ? "[ON]" : "[OFF]";
            graphics.drawText(this.textRenderer, status, panelX + panelW - 45, currentY + 8, m.enabled ? 0xFF33FF33 : 0xFFFF4444, false);

            if (m.expanded && !m.settings.isEmpty()) {
                int sY = currentY + 26;
                for (Map.Entry<String, Double> entry : m.settings.entrySet()) {
                    graphics.drawText(this.textRenderer, entry.getKey() + ": " + entry.getValue(), modX + 20, sY, 0xFF33AAFF, false);
                    sY += 16;
                }
            }
            currentY += itemH + 4;
        }

        super.render(graphics, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        double mouseX = click.x();
        double mouseY = click.y();
        int button = click.button();

        int panelW = 620;
        int panelH = 360;
        int panelX = (this.width - panelW) / 2;
        int panelY = (this.height - panelH) / 2;

        // Sidebar click
        int sidebarX = panelX + 10;
        int sidebarY = panelY + 45;
        for (int i = 0; i < categories.size(); i++) {
            int itemY = sidebarY + (i * 24);
            if (mouseX >= sidebarX && mouseX <= sidebarX + 110 && mouseY >= itemY && mouseY <= itemY + 20) {
                currentCategory = categories.get(i);
                return true;
            }
        }

        // Module clicks
        int modX = panelX + 130;
        int modY = panelY + 45;
        int currentY = modY;
        for (Module m : modules) {
            if (!m.category.equals(currentCategory)) continue;
            int itemH = m.expanded ? 110 : 24;
            if (mouseX >= modX && mouseX <= panelX + panelW - 10 && mouseY >= currentY && mouseY <= currentY + 24) {
                if (button == 0) { // Left-Click toggle
                    m.enabled = !m.enabled;
                    syncModule(m.name, m.enabled);
                    ClientConfig.modules.put(m.name, m.enabled);
                    ClientConfig.save();
                } else if (button == 1) { // Right-Click: open CPS SettingsScreen or expand
                    if ("CPS Counter".equals(m.name) && this.client != null) {
                        this.client.setScreen(new SettingsScreen(this));
                    } else {
                        m.expanded = !m.expanded;
                    }
                }
                return true;
            }
            currentY += itemH + 4;
        }

        return super.mouseClicked(click, doubled);
    }

    @Override
    public boolean keyPressed(KeyInput input) {
        int keyCode = input.key();
        if (keyCode == ClientConfig.menuKey || keyCode == GLFW.GLFW_KEY_ESCAPE) {
            this.close();
            return true;
        }
        return super.keyPressed(input);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
