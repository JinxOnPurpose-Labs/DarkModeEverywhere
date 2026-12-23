package com.buuz135.darkmodeeverywhere.mixins;

import com.buuz135.darkmodeeverywhere.ClientProxy;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.narration.NarratableEntry;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Historical filename retained; now supplies 26.4 screen controls, not obsolete ShaderInstance patches. */
@Mixin(Screen.class)
public abstract class ShaderInstanceMixin {
    @Shadow public int width;
    @Shadow public int height;
    @Shadow protected abstract <T extends GuiEventListener & Renderable & NarratableEntry> T addRenderableWidget(T widget);
    @Unique private Button darkmode$button;
    @Inject(method = "init(II)V", at = @At("TAIL"), require = 1)
    private void darkmode$button(int width, int height, CallbackInfo ci) {
        Screen self = (Screen)(Object)this;
        if (!(self instanceof TitleScreen) && !(self instanceof AbstractContainerScreen<?>)) return;
        int y = Math.max(0, height - (self instanceof TitleScreen ? 64 : 24));
        if (darkmode$button == null || !self.children().contains(darkmode$button)) {
            darkmode$button = Button.builder(Component.literal(ClientProxy.label()), button -> {
                ClientProxy.cycle(); button.setMessage(Component.literal(ClientProxy.label()));
            }).bounds(4, y, Math.min(140, Math.max(20, width - 8)), 20)
                .tooltip(Component.literal("Cycle Off / Perfect Dark / Less Perfect Dark / Toasted Light. F8 also cycles."))
                .build();
            addRenderableWidget(darkmode$button);
        } else { darkmode$button.setY(y); darkmode$button.setMessage(Component.literal(ClientProxy.label())); }
    }
    @Inject(method = "keyPressed", at = @At("HEAD"), cancellable = true, require = 1)
    private void darkmode$key(KeyEvent key, CallbackInfoReturnable<Boolean> cir) {
        if (key.key() == InputConstants.KEY_F8) {
            ClientProxy.cycle();
            if (darkmode$button != null) darkmode$button.setMessage(Component.literal(ClientProxy.label()));
            cir.setReturnValue(true);
        }
    }
}
