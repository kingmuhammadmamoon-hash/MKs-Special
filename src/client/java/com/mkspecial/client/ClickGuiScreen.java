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
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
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
        modules
