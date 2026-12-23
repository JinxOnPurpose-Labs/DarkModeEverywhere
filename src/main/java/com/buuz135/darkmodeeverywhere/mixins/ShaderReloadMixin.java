package com.buuz135.darkmodeeverywhere.mixins;

import com.buuz135.darkmodeeverywhere.ClientProxy;
import net.minecraft.client.renderer.ShaderManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import java.util.concurrent.CompletableFuture;

/** FancyMenu/Drippy may render a Screen while only vanilla early shaders are available. */
@Mixin(ShaderManager.class)
public abstract class ShaderReloadMixin {
    @Inject(method = "reload", at = @At("HEAD"), require = 1)
    private void darkmode$reloadStart(CallbackInfoReturnable<CompletableFuture<Void>> cir) {
        ClientProxy.beginShaderReload();
    }
    @Inject(method = "apply", at = @At("TAIL"), require = 1)
    private void darkmode$reloadApplied(CallbackInfo ci) {
        ClientProxy.finishShaderReload();
    }
}
