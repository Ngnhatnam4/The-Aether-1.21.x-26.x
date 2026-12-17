package com.aetherteam.aether.data;

import com.aetherteam.aether.data.generators.*;
import com.aetherteam.aether.data.generators.tags.*;
import com.aetherteam.aether.data.resources.AetherMobCategory;
import com.google.common.reflect.Reflection;
import net.minecraft.DetectedVersion;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.advancements.AdvancementProvider;
import net.minecraft.data.metadata.PackMetadataGenerator;
import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.metadata.pack.PackMetadataSection;
import net.minecraft.util.InclusiveRange;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public class AetherData {
    public static void clientDataSetup(GatherDataEvent.Client event) {
        DataGenerator generator = event.getGenerator();
        PackOutput packOutput = generator.getPackOutput();

        Reflection.initialize(AetherMobCategory.class);

        generator.addProvider(true, new AetherModelData(packOutput));
        generator.addProvider(true, new AetherEquipmentModelData(packOutput));
        generator.addProvider(true, new AetherLanguageData(packOutput));
        generator.addProvider(true, new AetherSoundData(packOutput));
        addPackMetadata(generator, packOutput);
    }

    public static void serverDataSetup(GatherDataEvent.Server event) {
        DataGenerator generator = event.getGenerator();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();
        PackOutput packOutput = generator.getPackOutput();

        Reflection.initialize(AetherMobCategory.class);

        generator.addProvider(true, new AetherRecipeData.Runner(packOutput, lookupProvider));
        generator.addProvider(true, AetherLootTableData.create(packOutput, lookupProvider));
        generator.addProvider(true, new AetherLootModifierData(packOutput, lookupProvider));
        generator.addProvider(true, new AdvancementProvider(packOutput, lookupProvider, List.of(new AetherAdvancementData.AetherAdvancements())));
        generator.addProvider(true, new AetherDataMapData(packOutput, lookupProvider));
        DatapackBuiltinEntriesProvider registrySets = new AetherRegistrySets(packOutput, lookupProvider);
        CompletableFuture<HolderLookup.Provider> registryProvider = registrySets.getRegistryProvider();
        generator.addProvider(true, registrySets);
        // Tags
        AetherBlockTagData blockTags = new AetherBlockTagData(packOutput, lookupProvider);
        generator.addProvider(true, blockTags);
        generator.addProvider(true, new AetherItemTagData(packOutput, lookupProvider, blockTags.contentsGetter()));
        generator.addProvider(true, new AetherEntityTagData(packOutput, lookupProvider));
        generator.addProvider(true, new AetherFluidTagData(packOutput, lookupProvider));
        generator.addProvider(true, new AetherBiomeTagData(packOutput, registryProvider));
        generator.addProvider(true, new AetherStructureTagData(packOutput, registryProvider));
        generator.addProvider(true, new AetherDamageTypeTagData(packOutput, registryProvider));
        generator.addProvider(true, new AetherSoundTagData(packOutput, registryProvider));
        addPackMetadata(generator, packOutput);
    }

    private static void addPackMetadata(DataGenerator generator, PackOutput packOutput) {
        generator.addProvider(true, new PackMetadataGenerator(packOutput).add(PackMetadataSection.TYPE, new PackMetadataSection(
                Component.translatable("pack.aether.mod.description"),
                DetectedVersion.BUILT_IN.getPackVersion(PackType.SERVER_DATA),
                Optional.of(new InclusiveRange<>(0, Integer.MAX_VALUE)))));
    }
}
