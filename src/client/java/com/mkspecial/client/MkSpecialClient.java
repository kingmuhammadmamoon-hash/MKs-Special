package com.mkspecial.client;

import com.mkspecial.client.modules.combat.*;
import com.mkspecial.client.modules.hud.CpsHud;
import com.mkspecial.client.modules.hud.CpsTracker;
import com.mkspecial.client.modules.movement.BridgeAssist;
import com.mkspecial.client.modules.movement.Scaffold;
import com.mkspecial.client.modules.movement.Sprint;
import com.mkspecial.client.modules.player.AntiTrap;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;

public class MkSpecialClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null) return;

            // HUD tracker
            CpsTracker.tick(
                    client.options.attackKey.isPressed(),
                    client.options.useKey.isPressed()
            );

            // Movement
            BridgeAssist.tick();
            Scaffold.tick();
            Sprint.tick();

            // Player
            AntiTrap.tick();

            // Combat
            LungeAssist.tick();
            PearlCatch.tick();
            ZAimbot.tick();
            TotemOffhand.tick();
            AutoInventoryTotem.tick();
            AutoDoubleHand.tick();
            TotemKb.tick();
            LwfhCrystal.tick();
            AutoHitCrystal.tick();
            AnchorMacro.tick();
            SafeAnchor.tick();
            AttributeSwap.tick();
        });

        HudRenderCallback.EVENT.register((drawContext, tickCounter) -> {
            MinecraftClient mc = MinecraftClient.getInstance();
            if (!mc.options.hudHidden) {
                CpsHud.render(drawContext);
            }
        });
    }
}
