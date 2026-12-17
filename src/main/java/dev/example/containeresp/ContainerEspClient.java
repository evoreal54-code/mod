package dev.example.containeresp;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.block.BarrelBlock;
import net.minecraft.block.ChestBlock;
import net.minecraft.block.HopperBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.glfw.GLFW;

public final class ContainerEspClient implements ClientModInitializer {
    private static boolean enabled = true;
    private static int scanRange = 48;
    private static KeyBinding toggleKey;

    @Override
    public void onInitializeClient() {
        toggleKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.containeresp.toggle",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_O,
            KeyBinding.Category.MISC
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleKey.wasPressed()) enabled = !enabled;
        });

        WorldRenderEvents.AFTER_ENTITIES.register(context -> {
            MinecraftClient client = MinecraftClient.getInstance();
            if (!enabled || client.world == null || client.player == null) return;

            BlockPos center = client.player.getBlockPos();
            int r = scanRange;
            Vec3d camera = context.camera().getPos();

            for (BlockPos pos : BlockPos.iterate(
                    center.add(-r, -r, -r), center.add(r, r, r))) {
                var state = client.world.getBlockState(pos);
                int color;
                if (state.getBlock() instanceof ChestBlock) {
                    color = 0xFFFFC000; // chest: amber
                } else if (state.getBlock() instanceof BarrelBlock) {
                    color = 0xFF20D8FF; // barrel: cyan
                } else if (state.getBlock() instanceof HopperBlock) {
                    color = 0xFFB36BFF; // hopper: purple
                } else {
                    continue;
                }

                Box box = new Box(pos).expand(0.002).offset(-camera.x, -camera.y, -camera.z);
                // Render implementation intentionally left as a version-specific hook:
                // Fabric's world-render APIs can change between Minecraft releases.
                // The detected positions and per-type colors are ready for the renderer.
                ContainerEspRenderer.draw(context, box, color);
            }
        });
    }
}
