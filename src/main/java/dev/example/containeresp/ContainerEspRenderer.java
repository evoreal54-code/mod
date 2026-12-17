package dev.example.containeresp;

import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.util.math.Box;

/**
 * Renderer adapter placeholder.
 * Bind this to the line/box rendering API exposed by the exact Fabric API build
 * for Minecraft 26.2. Kept separate because render-state APIs can change.
 */
public final class ContainerEspRenderer {
    private ContainerEspRenderer() {}

    public static void draw(WorldRenderContext context, Box cameraRelativeBox, int argb) {
        // TODO: implement with the 26.2 Fabric WorldRenderContext matrix stack
        // and VertexConsumerProvider. No occlusion/anti-cheat bypass is implemented.
    }
}
