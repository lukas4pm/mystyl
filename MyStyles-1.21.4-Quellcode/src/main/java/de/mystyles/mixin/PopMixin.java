package de.mystyles.mixin;

import de.mystyles.Config;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public class PopMixin {
    @Inject(method = "renderItemActivationAnimation", at = @At("HEAD"))
    private void mystyles$before(GuiGraphics g, float partial, CallbackInfo ci) {
        float s = Config.I.totemPop, x = g.guiWidth() / 2f, y = g.guiHeight() / 2f;
        g.pose().pushPose();
        g.pose().translate(x, y, 0);
        g.pose().scale(s, s, 1);
        g.pose().translate(-x, -y, 0);
    }

    @Inject(method = "renderItemActivationAnimation", at = @At("RETURN"))
    private void mystyles$after(GuiGraphics g, float partial, CallbackInfo ci) {
        g.pose().popPose();
    }
}
