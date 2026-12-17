package com.aetherteam.aether.data.generators;

import com.aetherteam.aether.data.resources.registries.AetherEquipmentModels;
import net.minecraft.client.resources.model.EquipmentClientInfo;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class AetherEquipmentModelData implements DataProvider {
    private final PackOutput.PathProvider pathProvider;

    public AetherEquipmentModelData(PackOutput packOutput) {
        this.pathProvider = packOutput.createPathProvider(PackOutput.Target.RESOURCE_PACK, "equipment");
    }

    @Override
    public CompletableFuture<?> run(CachedOutput output) {
        Map<ResourceLocation, EquipmentClientInfo> map = new HashMap<>();
        AetherEquipmentModels.bootstrap((key, model) -> {
            ResourceLocation location = key.location();
            if (map.putIfAbsent(location, model) != null) {
                throw new IllegalStateException("Tried to register equipment model twice for id: " + location);
            }
        });
        return DataProvider.saveAll(output, EquipmentClientInfo.CODEC, this.pathProvider, map);
    }

    @Override
    public String getName() {
        return "Aether Equipment Model Definitions";
    }
}
