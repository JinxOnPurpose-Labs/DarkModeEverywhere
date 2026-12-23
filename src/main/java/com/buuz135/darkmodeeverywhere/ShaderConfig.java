package com.buuz135.darkmodeeverywhere;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.resources.Identifier;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Optional;

/** Preserve vanilla RenderPearl pipeline layout/state; replace only its fragment shader. */
public final class ShaderConfig {
    private static final Map<GuiPipeline, GuiPipeline[]> CACHE = new IdentityHashMap<>();
    private static final String[] SHADERS = {"", "perfect_dark", "less_perfect_dark", "toasted_light"};
    public static GuiPipeline pipeline(GuiPipeline original, int mode) {
        GuiPipeline[] modes = CACHE.computeIfAbsent(original, key -> new GuiPipeline[4]);
        if (modes[mode] == null) modes[mode] = GuiPipeline.of(() -> copy(original.pipeline(), mode));
        return modes[mode];
    }
    private static RenderPipeline copy(RenderPipeline original, int mode) {
        ColorTargetState[] colors = original.getColorTargetStates().toArray(ColorTargetState[]::new);
        RenderPipeline.Snippet state = new RenderPipeline.Snippet(
            original.getShaders(), Optional.of(original.getShaderDefines()),
            Optional.of(original.getBindGroupLayouts()), colors, colors.length,
            Optional.ofNullable(original.getDepthStencilState()), Optional.of(original.getPolygonMode()),
            Optional.of(original.isCull()), original.getVertexFormatBindings().toArray(VertexFormat[]::new),
            Optional.of(original.getPrimitiveTopology()), original.pushConstantSize());
        Identifier id = original.getLocation();
        return RenderPipeline.builder(state)
            .withLocation(Identifier.fromNamespaceAndPath("darkmodeeverywhere", "pipeline/" + id.getNamespace() + "/" + id.getPath() + "/" + mode))
            .withFragmentShader(Identifier.fromNamespaceAndPath("darkmodeeverywhere", "core/" + SHADERS[mode]))
            .build();
    }
    public static void clear() { CACHE.clear(); }
    private ShaderConfig() {}
}
