package com.aetherteam.aether.mixin.mixins.client;

import com.aetherteam.aether.AetherConfig;
import com.aetherteam.aether.client.renderer.AetherShaders;
import com.aetherteam.aether.client.renderer.level.AetherSkyRenderEffects;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.CompiledShaderProgram;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.ShaderProgram;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(LightTexture.class)
public class LightTextureMixin {
    /**
     * Uses the colder lightmap shader in the Aether when {@link AetherConfig.Client#colder_lightmap} is enabled.
     */
    @Redirect(method = "updateLightTexture", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/systems/RenderSystem;setShader(Lnet/minecraft/client/renderer/ShaderProgram;)Lnet/minecraft/client/renderer/CompiledShaderProgram;"))
    private CompiledShaderProgram aether$useColderLightmap(ShaderProgram shader) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.level != null && minecraft.level.effects() instanceof AetherSkyRenderEffects && AetherConfig.CLIENT.colder_lightmap.get()) {
            return RenderSystem.setShader(AetherShaders.COLDER_LIGHTMAP);
        }
        return RenderSystem.setShader(shader);
    }
}
