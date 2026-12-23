#version 330
#extension GL_ARB_separate_shader_objects : require
#include <minecraft:dynamictransforms.glsl>
uniform sampler2D Sampler0;
layout(location = 0) in vec2 texCoord0;
layout(location = 1) in vec4 vertexColor;
layout(location = 0) out vec4 fragColor;
// Saturation-sensitive darkening adapted from upstream's MIT shader.
void main() {
    vec4 color = texture(Sampler0, texCoord0);
    if (color.a == 0.0) discard;
    vec3 perception = vec3(0.299, 0.587, 0.114);
    float grey = dot(color.rgb, perception);
    float saturation = length(pow(abs(color.rgb - vec3(grey)), vec3(1.0) - perception));
    color.rgb /= mix(2.0, 1.0, clamp(pow(saturation, 0.35), 0.0, 1.0));
    fragColor = color * vertexColor * ColorModulator;
}
