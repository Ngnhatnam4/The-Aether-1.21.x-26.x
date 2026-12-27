package com.aetherteam.aether.client.renderer.level;

import com.aetherteam.aether.AetherConfig;
import com.aetherteam.aether.attachment.AetherTimeAttachment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.DimensionSpecialEffects;
import net.minecraft.util.ARGB;
import net.minecraft.util.CubicSampler;
import net.minecraft.util.Mth;
import net.minecraft.world.level.biome.BiomeManager;
import net.minecraft.world.phys.Vec3;

public class AetherSkyRenderEffects extends DimensionSpecialEffects {
    private final DimensionSpecialEffects OVERWORLD = new DimensionSpecialEffects.OverworldEffects();

    public AetherSkyRenderEffects() {
        super(9.5F, true, SkyType.OVERWORLD, false, false);
    }

    /**
     * Ported from {@link DimensionSpecialEffects.OverworldEffects#isSunriseOrSunset(float)}.
     */
    @Override
    public boolean isSunriseOrSunset(float timeOfDay) {
        float f = Mth.cos(timeOfDay * Mth.TWO_PI);
        return f >= -0.4F && f <= 0.4F;
    }

    /**
     * Ported from {@link DimensionSpecialEffects.OverworldEffects#getSunriseOrSunsetColor(float)}.<br><br>
     * Modified to have a config for different coloration if {@link AetherConfig.Client#green_sunset} is enabled,
     * along with slight changes to the coloration when it isn't.
     */
    @Override
    public int getSunriseOrSunsetColor(float timeOfDay) {
        float f = Mth.cos(timeOfDay * Mth.TWO_PI);
        float f1 = f / 0.4F * 0.5F + 0.5F;
        float f2 = 1.0F - (1.0F - Mth.sin(f1 * Mth.PI)) * 0.99F;
        f2 *= f2;
        float red;
        float green;
        float blue;
        if (AetherConfig.CLIENT.green_sunset.get()) {
            red = f1 * 0.5F; // Red
            green = f1 * f1 * 0.3F + 0.3F; // Green
            blue = f1 * f1 * 0.5F + 0.3F; // Blue
        } else {
            red = f1 * 0.3F + 0.65F; // Red
            green = f1 * f1 * 0.7F + 0.25F; // Green
            blue = 0.4F; // Blue
        }
        return ARGB.colorFromFloat(f2, red, green, blue);
    }

    /**
     * Modified to check {@link AetherConfig.Client#disable_clouds}. A {@link Float#NaN} height stops cloud rendering.
     */
    @Override
    public float getCloudHeight() {
        return AetherConfig.CLIENT.disable_clouds.get() ? Float.NaN : super.getCloudHeight();
    }

    /**
     * Calculates the opacity of the sun and moon so they fade out when they dip under the horizon,
     * based on the Aether's day time. Copied from the old celestial body rendering code.
     *
     * @param level The {@link ClientLevel} to get the day time from.
     * @return A {@link Float} array with the sun opacity at index 0 and the moon opacity at index 1.
     */
    public static float[] getCelestialOpacities(ClientLevel level) {
        long dayTime = level.getDayTime() % (long) AetherTimeAttachment.getTicksPerDay();
        float sunOpacity;
        float moonOpacity;
        if (dayTime > 23800L * AetherTimeAttachment.getTicksPerDayMultiplier()) {
            dayTime -= 23800L * AetherTimeAttachment.getTicksPerDayMultiplier();
            sunOpacity = Math.min(dayTime * 0.00167F, 1.0F);
            moonOpacity = Math.max(1.0F - dayTime * 0.00167F, 0.0F);
        } else if (dayTime > 12800L * AetherTimeAttachment.getTicksPerDayMultiplier()) {
            dayTime -= 12800L * AetherTimeAttachment.getTicksPerDayMultiplier();
            sunOpacity = Math.max(1.0F - dayTime * 0.00167F, 0.0F);
            moonOpacity = Math.min(dayTime * 0.00167F, 1.0F);
        } else {
            sunOpacity = 1.0F;
            moonOpacity = 0.0F;
        }
        return new float[]{sunOpacity, moonOpacity};
    }

    /**
     * @return The {@link Float} array of sun and moon opacities for the current level if it uses the Aether's effects, otherwise {@code null}.
     */
    public static float[] getCurrentCelestialOpacities() {
        if (Minecraft.getInstance().level instanceof ClientLevel level && level.effects() instanceof AetherSkyRenderEffects) {
            return getCelestialOpacities(level);
        }
        return null;
    }

    @Override
    public Vec3 getBrightnessDependentFogColor(Vec3 color, float brightness) {
        return OVERWORLD.getBrightnessDependentFogColor(color, brightness);
    }

    @Override
    public boolean isFoggyAt(int x, int z) {
        return OVERWORLD.isFoggyAt(x, z);
    }

    /**
     * [CODE COPY] - {@link ClientLevel#getCloudColor(float)}.<br><br>
     * Modified to have lighter cloud coloration than the Overworld during weather.
     */
    public Vec3 getCloudColor(ClientLevel level, float partialTick) {
        float f = level.getTimeOfDay(partialTick);
        float f1 = Mth.cos(f * Mth.TWO_PI) * 2.0F + 0.5F;
        f1 = Mth.clamp(f1, 0.0F, 1.0F);
        float f2 = 1.0F;
        float f3 = 1.0F;
        float f4 = 1.0F;
        float f5 = level.getRainLevel(partialTick);
        if (f5 > 0.0F) {
            float f6 = (f2 * 0.3F + f3 * 0.59F + f4 * 0.11F) * 0.725F; // Modified darkening.
            float f7 = 1.0F - f5 * 0.8F;
            f2 = f2 * f7 + f6 * (1.0F - f7);
            f3 = f3 * f7 + f6 * (1.0F - f7);
            f4 = f4 * f7 + f6 * (1.0F - f7);
        }

        f2 *= f1 * 0.9F + 0.1F;
        f3 *= f1 * 0.9F + 0.1F;
        f4 *= f1 * 0.85F + 0.15F;
        float f9 = level.getThunderLevel(partialTick);
        if (f9 > 0.0F) {
            float f10 = (f2 * 0.3F + f3 * 0.59F + f4 * 0.11F) * 0.5F; // Modified darkening.
            float f8 = 1.0F - f9 * 0.7F;
            f2 = f2 * f8 + f10 * (1.0F - f8);
            f3 = f3 * f8 + f10 * (1.0F - f8);
            f4 = f4 * f8 + f10 * (1.0F - f8);
        }

        return new Vec3(f2, f3, f4);
    }

    /**
     * [CODE COPY] - {@link ClientLevel#getSkyColor(Vec3, float)}.<br><br>
     * Modified to have lighter sky coloration than the Overworld during weather.
     */
    public Vec3 getSkyColor(ClientLevel level, Vec3 pos, float partialTick) {
        float f = level.getTimeOfDay(partialTick);
        Vec3 vec3 = pos.subtract(2.0, 2.0, 2.0).scale(0.25);
        BiomeManager biomeManager = level.getBiomeManager();
        Vec3 vec31 = CubicSampler.gaussianSampleVec3(vec3, (x, y, z) -> Vec3.fromRGB24(biomeManager.getNoiseBiomeAtQuart(x, y, z).value().getSkyColor()));
        float f1 = Mth.cos(f * Mth.TWO_PI) * 2.0F + 0.5F;
        f1 = Mth.clamp(f1, 0.0F, 1.0F);
        float f2 = (float) vec31.x() * f1;
        float f3 = (float) vec31.y() * f1;
        float f4 = (float) vec31.z() * f1;
        float f5 = level.getRainLevel(partialTick);
        if (f5 > 0.0F) {
            float f6 = (f2 * 0.3F + f3 * 0.59F + f4 * 0.11F) * 0.61F; // Modified darkening.
            float f7 = 1.0F - f5 * 0.2F;
            f2 = f2 * f7 + f6 * (1.0F - f7);
            f3 = f3 * f7 + f6 * (1.0F - f7);
            f4 = f4 * f7 + f6 * (1.0F - f7);
        }

        float f9 = level.getThunderLevel(partialTick);
        if (f9 > 0.0F) {
            float f10 = (f2 * 0.3F + f3 * 0.59F + f4 * 0.11F) * 0.48F; // Modified darkening.
            float f8 = 1.0F - f9 * 0.21F;
            f2 = f2 * f8 + f10 * (1.0F - f8);
            f3 = f3 * f8 + f10 * (1.0F - f8);
            f4 = f4 * f8 + f10 * (1.0F - f8);
        }

        if (!Minecraft.getInstance().options.hideLightningFlash().get() && level.getSkyFlashTime() > 0) {
            float f11 = (float) level.getSkyFlashTime() - partialTick;
            if (f11 > 1.0F) {
                f11 = 1.0F;
            }

            f11 *= 0.45F;
            f2 = f2 * (1.0F - f11) + 0.8F * f11;
            f3 = f3 * (1.0F - f11) + 0.8F * f11;
            f4 = f4 * (1.0F - f11) + f11;
        }

        return new Vec3(f2, f3, f4);
    }
}
