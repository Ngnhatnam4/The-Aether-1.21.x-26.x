package com.aetherteam.aether.data.resources.registries;

import com.aetherteam.aether.Aether;
import net.minecraft.client.resources.model.EquipmentClientInfo;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;

import java.util.function.BiConsumer;

public class AetherEquipmentModels {
    public static final ResourceKey<EquipmentAsset> ZANITE = createId("zanite");
    public static final ResourceKey<EquipmentAsset> GRAVITITE = createId("gravitite");
    public static final ResourceKey<EquipmentAsset> NEPTUNE = createId("neptune");
    public static final ResourceKey<EquipmentAsset> VALKYRIE = createId("valkyrie");
    public static final ResourceKey<EquipmentAsset> PHOENIX = createId("phoenix");
    public static final ResourceKey<EquipmentAsset> OBSIDIAN = createId("obsidian");
    public static final ResourceKey<EquipmentAsset> SENTRY = createId("sentry");

    private static ResourceKey<EquipmentAsset> createId(String name) {
        return ResourceKey.create(EquipmentAssets.ROOT_ID, ResourceLocation.fromNamespaceAndPath(Aether.MODID, name));
    }

    public static void bootstrap(BiConsumer<ResourceKey<EquipmentAsset>, EquipmentClientInfo> output) {
        output.accept(ZANITE, onlyHumanoid("zanite"));
        output.accept(GRAVITITE, onlyHumanoid("gravitite"));
        output.accept(NEPTUNE, onlyHumanoid("neptune"));
        output.accept(VALKYRIE, onlyHumanoid("valkyrie"));
        output.accept(PHOENIX, onlyHumanoid("phoenix"));
        output.accept(OBSIDIAN, onlyHumanoid("obsidian"));
        output.accept(SENTRY, onlyHumanoidLeggings("sentry"));
    }

    private static EquipmentClientInfo onlyHumanoid(String name) {
        return EquipmentClientInfo.builder().addHumanoidLayers(ResourceLocation.fromNamespaceAndPath(Aether.MODID, name)).build();
    }

    private static EquipmentClientInfo onlyHumanoidLeggings(String name) {
        return EquipmentClientInfo.builder().addLayers(EquipmentClientInfo.LayerType.HUMANOID_LEGGINGS, EquipmentClientInfo.Layer.leatherDyeable(ResourceLocation.fromNamespaceAndPath(Aether.MODID, name), false)).build();
    }
}
