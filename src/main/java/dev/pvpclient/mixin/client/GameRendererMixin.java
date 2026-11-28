package dev.pvpclient.mixin.client;

import dev.pvpclient.client.module.impl.MiscModules;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public abstract class GameRendererMixin {
    @Inject(method = "bobHurt", at = @At("HEAD"), cancellable = true)
    private void noHurtCam(org.joml.Matrix4f m, float d, CallbackInfo info) {
        if (MiscModules.NoHurtCam.active) info.cancel();
    }
}
