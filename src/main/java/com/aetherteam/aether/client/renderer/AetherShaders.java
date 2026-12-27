package com.aetherteam.aether.client.renderer;

import com.aetherteam.aether.Aether;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import net.minecraft.client.renderer.ShaderDefines;
import net.minecraft.client.renderer.ShaderProgram;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.client.event.RegisterShadersEvent;

public class AetherShaders {
    public static final ShaderProgram COLDER_LIGHTMAP = new ShaderProgram(
            ResourceLocation.fromNamespaceAndPath(Aether.MODID, "core/lightmap_cold"),
            DefaultVertexFormat.BLIT_SCREEN,
            ShaderDefines.EMPTY
    );

    /**
     * @see com.aetherteam.aether.client.AetherClient#eventSetup(net.neoforged.bus.api.IEventBus)
     */
    public static void registerShaders(RegisterShadersEvent event) {
        event.registerShader(COLDER_LIGHTMAP);
    }
}
