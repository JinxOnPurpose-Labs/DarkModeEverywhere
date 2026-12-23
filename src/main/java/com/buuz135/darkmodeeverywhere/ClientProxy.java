package com.buuz135.darkmodeeverywhere;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.resources.Identifier;

public final class ClientProxy implements ClientModInitializer {
    private static int mode;
    private static volatile boolean shaderResourcesReady;
    @Override public void onInitializeClient() {
        mode = DarkConfig.load();
        DarkModeEverywhere.LOGGER.info("Experimental Fabric 26.4 port initialized; mode {}", mode);
    }
    public static boolean active() {
        Minecraft client = Minecraft.getInstance();
        if (client == null || client.gui == null) return false;
        return DarkModePolicy.canShade(mode, client.gui.screen() != null,
                client.gui.overlay() != null, shaderResourcesReady);
    }
    /** Called before each shader reload: early/old providers must never see custom pipelines. */
    public static void beginShaderReload() { shaderResourcesReady = false; }
    /** Runs only after ShaderManager successfully installs the real resource-backed pipeline cache. */
    public static void finishShaderReload() {
        shaderResourcesReady = false;
        ShaderConfig.clear();
        Minecraft client = Minecraft.getInstance();
        if (client == null || client.getResourceManager() == null) return;
        for (String name : new String[]{"perfect_dark", "less_perfect_dark", "toasted_light"}) {
            Identifier path = Identifier.fromNamespaceAndPath("darkmodeeverywhere", "shaders/core/" + name + ".fsh");
            if (client.getResourceManager().getResource(path).isEmpty()) {
                DarkModeEverywhere.LOGGER.warn("DME shader assets unavailable after reload; leaving GUI unchanged.");
                return;
            }
        }
        shaderResourcesReady = true;
        DarkModeEverywhere.LOGGER.info("DME shader resources ready after successful shader reload.");
    }
    public static String label() { return "DME: " + DarkModeEverywhere.MODES[mode]; }
    public static void cycle() { mode = DarkModePolicy.next(mode); DarkConfig.save(mode); }
    public static GuiPipeline pipeline(GuiPipeline original) {
        if (!active() || (original != GuiPipeline.TEXTURED && original != GuiPipeline.TEXTURED_PREMULTIPLIED_ALPHA)) return original;
        return ShaderConfig.pipeline(original, mode);
    }
    public static int textColor(int color) { return DarkModePolicy.readableText(color, active()); }
}
