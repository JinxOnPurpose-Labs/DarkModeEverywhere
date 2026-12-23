package com.buuz135.darkmodeeverywhere.mixins;

import com.buuz135.darkmodeeverywhere.ClientProxy;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/** Extraction-only: avoid changing the item atlas, world or HUD pipeline globally. */
@Mixin(GuiGraphicsExtractor.class)
public abstract class GameRenderMixin {
    @ModifyVariable(method = {
        "innerBlit(Lnet/minecraft/client/gui/GuiPipeline;Lcom/mojang/renderpearl/api/textures/GpuTextureView;Lcom/mojang/renderpearl/api/textures/GpuSampler;IIIIFFFFI)V",
        "innerTiledBlit(Lnet/minecraft/client/gui/GuiPipeline;Lcom/mojang/renderpearl/api/textures/GpuTextureView;Lcom/mojang/renderpearl/api/textures/GpuSampler;IIIIIIFFFFI)V"
    }, at = @At("HEAD"), argsOnly = true, ordinal = 0, require = 2)
    private GuiPipeline darkmode$texture(GuiPipeline original) { return ClientProxy.pipeline(original); }
}
