package de.mystyles.mixin;

import de.mystyles.Config;
import de.mystyles.MyStyles;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GameRenderer.class)
public class ZoomMixin {
    @Inject(method = "getFov", at = @At("RETURN"), cancellable = true)
    private void mystyles$zoom(CallbackInfoReturnable<Float> cir) {
        if (Config.I.zoom && MyStyles.zoomKey != null && MyStyles.zoomKey.isDown())
            cir.setReturnValue(cir.getReturnValueF() / 4f);
    }
}
