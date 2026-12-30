package hvhbox.mixin;

import com.mojang.blaze3d.platform.InputConstants;
import hvhbox.Config;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public class MinecraftMixin {
    @Unique private final boolean[] hvhbox$down = new boolean[6];
    @Unique private static final int[] KEYS = {
        GLFW.GLFW_KEY_H, GLFW.GLFW_KEY_UP, GLFW.GLFW_KEY_DOWN,
        GLFW.GLFW_KEY_RIGHT, GLFW.GLFW_KEY_LEFT, GLFW.GLFW_KEY_RIGHT_SHIFT
    };

    @Inject(method = "tick", at = @At("TAIL"))
    private void hvhbox$keys(CallbackInfo ci) {
        Minecraft mc = (Minecraft) (Object) this;
        if (mc.player == null) return;
        for (int i = 0; i < KEYS.length; i++) {
            boolean now = mc.screen == null && InputConstants.isKeyDown(mc.getWindow(), KEYS[i]);
            if (now && !hvhbox$down[i] && i == 5) {
                mc.setScreen(new hvhbox.MenuScreen());
            } else if (now && !hvhbox$down[i]) {
                switch (i) {
                    case 0 -> Config.enabled = !Config.enabled;
                    case 1 -> Config.expand = Math.min(2.0f, Config.expand + 0.1f);
                    case 2 -> Config.expand = Math.max(0.0f, Config.expand - 0.1f);
                    case 3 -> Config.reach = Math.min(6.0, Config.reach + 0.1);
                    case 4 -> Config.reach = Math.max(3.0, Config.reach - 0.1);
                }
                mc.player.displayClientMessage(Component.literal(String.format(
                    "HvH %s | хітбокс +%.1f | дальність %.1f",
                    Config.enabled ? "ON" : "OFF", Config.expand, Config.reach)), true);
            }
            hvhbox$down[i] = now;
        }
    }
}
