package com.aetherteam.aether.mixin.mixins.client;

import com.aetherteam.aether.client.renderer.level.AetherSkyRenderEffects;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.util.ARGB;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientLevel.class)
public abstract class ClientLevelMixin {
    /**
     * Uses the Aether's lighter sky color during weather in Aether dimensions.
     */
    @Inject(method = "getSkyColor", at = @At("RETURN"), cancellable = true)
    private void aether$adjustSkyColor(Vec3 pos, float partialTick, CallbackInfoReturnable<Integer> cir) {
        ClientLevel level = (ClientLevel) (Object) this;
        if (level.effects() instanceof AetherSkyRenderEffects effects) {
            Vec3 color = effects.getSkyColor(level, pos, partialTick);
            cir.setReturnValue(ARGB.colorFromFloat(1.0F, (float) color.x(), (float) color.y(), (float) color.z()));
        }
    }

    /**
     * Uses the Aether's lighter cloud color during weather in Aether dimensions.
     */
    @Inject(method = "getCloudColor", at = @At("RETURN"), cancellable = true)
    private void aether$adjustCloudColor(float partialTick, CallbackInfoReturnable<Integer> cir) {
        ClientLevel level = (ClientLevel) (Object) this;
        if (level.effects() instanceof AetherSkyRenderEffects effects) {
            Vec3 color = effects.getCloudColor(level, partialTick);
            cir.setReturnValue(ARGB.colorFromFloat(1.0F, (float) color.x(), (float) color.y(), (float) color.z()));
        }
    }
}
