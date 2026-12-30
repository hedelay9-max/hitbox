package hvhbox.mixin;

import hvhbox.Config;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
public class PlayerMixin {
    @Inject(method = "entityInteractionRange", at = @At("RETURN"), cancellable = true)
    private void hvhbox$reach(CallbackInfoReturnable<Double> cir) {
        if (Config.enabled && (Object) this == Minecraft.getInstance().player) {
            cir.setReturnValue(Math.max(cir.getReturnValueD(), Config.reach));
        }
    }
}
