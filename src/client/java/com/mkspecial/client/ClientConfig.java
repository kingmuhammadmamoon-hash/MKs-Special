package com.mkspecial.client;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.HashMap;
import java.util.Map;
import net.fabricmc.loader.api.FabricLoader;

public class ClientConfig {
    private static final File FILE = new File(FabricLoader.getInstance().getConfigDir().toFile(), "mk-special.json");
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    public static int menuKey = 344; // GLFW_KEY_RIGHT_SHIFT
    public static Map<String, Boolean> modules = new HashMap<>();
    public static Map<String, Integer> keybinds = new HashMap<>();
    public static Map<String, Map<String, Double>> moduleSettings = new HashMap<>();

    // HUD positions (x, y)
    public static float hudCornerX = 10;
    public static float hudCornerY = 10;
    public static float hudCpsX = 10;
    public static float hudCpsY = 40;
    public static float hudFpsX = -1; // -1 means top-right default
    public static float hudFpsY = 10;
    public static float hudCoordsX = 10;
    public static float hudCoordsY = -30; // negative means from bottom

    public static void load() {
        if (!FILE.exists()) return;
        try (FileReader reader = new FileReader(FILE)) {
            ClientConfigData data = GSON.fromJson(reader, ClientConfigData.class);
            if (data != null) {
                menuKey = data.menuKey;
                if (data.modules != null) modules = data.modules;
                if (data.keybinds != null) keybinds = data.keybinds;
                if (data.moduleSettings != null) moduleSettings = data.moduleSettings;
                hudCornerX = data.hudCornerX;
                hudCornerY = data.hudCornerY;
                hudCpsX = data.hudCpsX;
                hudCpsY = data.hudCpsY;
                hudFpsX = data.hudFpsX;
                hudFpsY = data.hudFpsY;
                hudCoordsX = data.hudCoordsX;
                hudCoordsY = data.hudCoordsY;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void save() {
        try (FileWriter writer = new FileWriter(FILE)) {
            GSON.toJson(new ClientConfigData(), writer);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static class ClientConfigData {
        int menuKey = ClientConfig.menuKey;
        Map<String, Boolean> modules = ClientConfig.modules;
        Map<String, Integer> keybinds = ClientConfig.key
