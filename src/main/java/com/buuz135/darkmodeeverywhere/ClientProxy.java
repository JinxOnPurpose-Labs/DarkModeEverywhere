package com.buuz135.darkmodeeverywhere;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiPipeline;

public final class ClientProxy implements ClientModInitializer {
    private static int mode;
    @Override public void onInitializeClient() {
        mode = DarkConfig.load();
        DarkModeEverywhere.LOGGER.info("Experimental Fabric 26.4 port initialized; mode {}", mode);
    }
    public static boolean active() { Minecraft client = Minecraft.getInstance(); return mode != 0 && client != null && client.gui != null && client.gui.screen() != null; }
    public static String label() { return "DME: " + DarkModeEverywhere.MODES[mode]; }
    public static void cycle() { mode = DarkModePolicy.next(mode); DarkConfig.save(mode); }
    public static GuiPipeline pipeline(GuiPipeline original) {
        if (!active() || (original != GuiPipeline.TEXTURED && original != GuiPipeline.TEXTURED_PREMULTIPLIED_ALPHA)) return original;
        return ShaderConfig.pipeline(original, mode);
    }
    public static int textColor(int color) { return DarkModePolicy.readableText(color, active()); }
}
