package com.aetherteam.aether.mixin.mixins.client.accessor;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.SkyRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(SkyRenderer.class)
public interface SkyRendererAccessor {
    @Invoker("renderSun")
    void aether$callRenderSun(float alpha, MultiBufferSource bufferSource, PoseStack poseStack);

    @Invoker("renderMoon")
    void aether$callRenderMoon(int phase, float alpha, MultiBufferSource bufferSource, PoseStack poseStack);
}
