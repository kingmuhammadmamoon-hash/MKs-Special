package com.mkspecial.client.mixin;

import com.mkspecial.client.modules.player.FastPlace;
import com.mkspecial.client.modules.player.FastUse;
import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MinecraftClient.class)
public class FastPlaceMixin {
    @Shadow
    private int itemUseCooldown;

    @Inject(method = "doItemUse", at = @At("TAIL"))
    private void onDoItemUse(CallbackInfo ci) {
        if (FastPlace.enabled) {
            this.itemUseCooldown = Math.min(this.itemUseCooldown, FastPlace.delay);
        } else if (FastUse.enabled) {
            this.itemUseCooldown = Math.min(this.itemUseCooldown, FastUse.delay);
        }
    }
}
