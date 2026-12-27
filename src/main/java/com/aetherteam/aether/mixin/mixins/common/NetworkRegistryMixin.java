package com.aetherteam.aether.mixin.mixins.common;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.neoforged.neoforge.network.registration.NetworkRegistry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.lang.reflect.Method;

/**
 * Unpacks owo-lib's {@code SidedPacketCodec} on every return of {@code NetworkRegistry.getCodec}.
 * <p>
 * NeoForge 21.4.161 added extra early returns to {@code getCodec}, so owo-lib's mixin (which targets
 * {@code RETURN} with {@code ordinal = 3}) no longer reaches the payload codec return. Without this,
 * joining a world fails when Accessories sends its login payload.
 */
@Mixin(NetworkRegistry.class)
public class NetworkRegistryMixin {
    @ModifyReturnValue(method = "getCodec", at = @At("RETURN"))
    private static StreamCodec<? super FriendlyByteBuf, ? extends CustomPacketPayload> aether$unpackOwoCodec(StreamCodec<? super FriendlyByteBuf, ? extends CustomPacketPayload> original, @Local(argsOnly = true) PacketFlow flow) {
        if (original != null && isOwoSidedCodec(original)) {
            try {
                Method method = original.getClass().getMethod("getCodec", PacketFlow.class);
                Object codec = method.invoke(original, flow);
                if (codec instanceof StreamCodec<?, ?> unpacked && !isOwoSidedCodec(unpacked)) {
                    @SuppressWarnings("unchecked")
                    StreamCodec<? super FriendlyByteBuf, ? extends CustomPacketPayload> result = (StreamCodec<? super FriendlyByteBuf, ? extends CustomPacketPayload>) unpacked;
                    return result;
                }
            } catch (ReflectiveOperationException ignored) {
            }
        }
        return original;
    }

    private static boolean isOwoSidedCodec(Object codec) {
        return codec.getClass().getName().equals("io.wispforest.owo.network.neoforge.SidedPacketCodec");
    }
}
