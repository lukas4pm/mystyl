package de.mystyles.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import de.mystyles.Config;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemInHandRenderer.class)
public class HandMixin {
    @Unique private boolean mystyles$pushed;

    @Inject(method = "renderItem", at = @At("HEAD"))
    private void mystyles$before(LivingEntity entity, ItemStack stack, ItemDisplayContext ctx, boolean left,
                                 PoseStack pose, MultiBufferSource buffer, int light, CallbackInfo ci) {
        mystyles$pushed = ctx.firstPerson();
        if (!mystyles$pushed) return;
        float s = stack.is(Items.TOTEM_OF_UNDYING) ? Config.I.totemHand
                : stack.is(Items.SHIELD) ? Config.I.shield : Config.I.items;
        pose.pushPose();
        pose.scale(s, s, s);
    }

    @Inject(method = "renderItem", at = @At("RETURN"))
    private void mystyles$after(LivingEntity entity, ItemStack stack, ItemDisplayContext ctx, boolean left,
                                PoseStack pose, MultiBufferSource buffer, int light, CallbackInfo ci) {
        if (mystyles$pushed) { pose.popPose(); mystyles$pushed = false; }
    }
}
