package com.aetherteam.aether.mixin.mixins.client;

import com.aetherteam.aether.client.renderer.level.AetherSkyRenderEffects;
import com.aetherteam.aether.mixin.mixins.client.accessor.SkyRendererAccessor;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.SkyRenderer;
import net.minecraft.util.Mth;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(SkyRenderer.class)
public abstract class SkyRendererMixin {
    /**
     * Makes the sun fade out when it dips under the horizon in the Aether.
     */
    @Redirect(method = "renderSunMoonAndStars", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/SkyRenderer;renderSun(FLnet/minecraft/client/renderer/MultiBufferSource;Lcom/mojang/blaze3d/vertex/PoseStack;)V"))
    private void aether$renderSun(SkyRenderer skyRenderer, float alpha, MultiBufferSource bufferSource, PoseStack poseStack) {
        float[] opacities = AetherSkyRenderEffects.getCurrentCelestialOpacities();
        float newAlpha = opacities != null ? Mth.clamp(alpha - (1.0F - opacities[0]), 0.0F, 1.0F) : alpha;
        if (newAlpha > 0.0F) {
            ((SkyRendererAccessor) skyRenderer).aether$callRenderSun(newAlpha, bufferSource, poseStack);
        }
    }

    /**
     * Makes the moon fade out when it dips under the horizon in the Aether.
     */
    @Redirect(method = "renderSunMoonAndStars", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/SkyRenderer;renderMoon(IFLnet/minecraft/client/renderer/MultiBufferSource;Lcom/mojang/blaze3d/vertex/PoseStack;)V"))
    private void aether$renderMoon(SkyRenderer skyRenderer, int phase, float alpha, MultiBufferSource bufferSource, PoseStack poseStack) {
        float[] opacities = AetherSkyRenderEffects.getCurrentCelestialOpacities();
        float newAlpha = opacities != null ? Mth.clamp(alpha - (1.0F - opacities[1]), 0.0F, 1.0F) : alpha;
        if (newAlpha > 0.0F) {
            ((SkyRendererAccessor) skyRenderer).aether$callRenderMoon(phase, newAlpha, bufferSource, poseStack);
        }
    }
}
