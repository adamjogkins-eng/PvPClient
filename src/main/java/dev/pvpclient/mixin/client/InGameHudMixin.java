package dev.pvpclient.mixin.client;

import dev.pvpclient.client.module.impl.MiscModules;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Gui.class)
public abstract class InGameHudMixin {
    @Inject(method = "renderCameraOverlays", at = @At("HEAD"), cancellable = true)
    private void lowFire(GuiGraphics g, float d, CallbackInfo info) {
        if (MiscModules.LowFire.active) info.cancel();
    }
}
