package com.aetherteam.aether.mixin.mixins.client;

import com.aetherteam.aether.client.gui.screen.menu.CustomPosition;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.LogoRenderer;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.function.Function;

@Mixin(LogoRenderer.class)
public class LogoRendererMixin {
    @WrapOperation(method = "renderLogo(Lnet/minecraft/client/gui/GuiGraphics;IFI)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphics;blit(Ljava/util/function/Function;Lnet/minecraft/resources/ResourceLocation;IIFFIIIII)V"))
    private void render(GuiGraphics instance, Function<ResourceLocation, RenderType> renderType, ResourceLocation atlasLocation, int x, int y, float uOffset, float vOffset, int width, int height, int textureWidth, int textureHeight, int color, Operation<Void> original) {
        LogoRenderer renderer = (LogoRenderer) (Object) this;
        if (renderer instanceof CustomPosition customPosition) {
            original.call(instance, renderType, atlasLocation, (int) customPosition.getXOffset(x), (int) customPosition.getYOffset(y), uOffset, vOffset, width, height, textureWidth, textureHeight, color);
        } else {
            original.call(instance, renderType, atlasLocation, x, y, uOffset, vOffset, width, height, textureWidth, textureHeight, color);
        }
    }
}
