package com.aetherteam.aether.client;

import com.aetherteam.aether.Aether;
import com.mojang.serialization.MapCodec;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.item.properties.conditional.ConditionalItemModelProperty;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.client.event.RegisterConditionalItemModelPropertyEvent;

public class AetherItemModelProperties {
    public static final NamedProperty NAMED_CANDY_CANE_SWORD = new NamedProperty("named_candy_cane_sword", "green candy cane sword");
    public static final NamedProperty NAMED_HAMMER_OF_JEB = new NamedProperty("named_hammer_of_jeb", "hammer of jeb");

    public static void register(RegisterConditionalItemModelPropertyEvent event) {
        event.register(ResourceLocation.fromNamespaceAndPath(Aether.MODID, NAMED_CANDY_CANE_SWORD.id()), NAMED_CANDY_CANE_SWORD.codec());
        event.register(ResourceLocation.fromNamespaceAndPath(Aether.MODID, NAMED_HAMMER_OF_JEB.id()), NAMED_HAMMER_OF_JEB.codec());
    }

    public static final class NamedProperty implements ConditionalItemModelProperty {
        private final String id;
        private final String name;
        private final MapCodec<NamedProperty> codec;

        private NamedProperty(String id, String name) {
            this.id = id;
            this.name = name;
            this.codec = MapCodec.unit(this);
        }

        public String id() {
            return this.id;
        }

        public MapCodec<NamedProperty> codec() {
            return this.codec;
        }

        @Override
        public boolean get(ItemStack stack, ClientLevel level, LivingEntity entity, int seed, ItemDisplayContext displayContext) {
            return stack.getHoverName().getString().equalsIgnoreCase(this.name);
        }

        @Override
        public MapCodec<? extends ConditionalItemModelProperty> type() {
            return this.codec;
        }
    }
}
