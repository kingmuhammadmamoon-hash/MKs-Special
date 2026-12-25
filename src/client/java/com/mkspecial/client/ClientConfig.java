package com.mkspecial.client;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;
import org.lwjgl.glfw.GLFW;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.HashMap;
import java.util.Map;

public class ClientConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final File CONFIG_FILE = new File(
            FabricLoader.getInstance().getConfigDir().toFile(),
            "mk-special.json"
    );

    public static int menuKey = GLFW.GLFW_KEY_RIGHT_SHIFT;
    public static Map<String, Boolean> modules = new HashMap<>();
    public static Map<String, Integer> keybinds = new HashMap<>();

    private static class ConfigData {
        int menuKey = GLFW.GLFW_KEY_RIGHT_SHIFT;
        Map<String, Boolean> modules = new HashMap<>();
        Map<String, Integer> keybinds = new HashMap<>();
    }

    public static void load() {
        if (!CONFIG_FILE.exists()) {
            save();
            return;
        }
        try (FileReader reader = new FileReader(CONFIG_FILE)) {
            ConfigData data = GSON.fromJson(reader, ConfigData.class);
            if (data != null) {
                menuKey = data.menuKey;
                if (data.modules != null) modules = data.modules;
                if (data.keybinds != null) keybinds = data.keybinds;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void save() {
        try {
            ConfigData data = new ConfigData();
            data.menuKey = menuKey;
            data.modules = modules;
            data.keybinds = keybinds;
            try (FileWriter writer = new FileWriter(CONFIG_FILE)) {
                GSON.toJson(data, writer);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
