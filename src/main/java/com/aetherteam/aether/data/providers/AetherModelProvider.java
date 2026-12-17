package com.aetherteam.aether.data.providers;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.blockstates.BlockStateGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;

public abstract class AetherModelProvider extends ModelProvider {
    protected BlockModelGenerators blockModels;
    protected ItemModelGenerators itemModels;

    public AetherModelProvider(PackOutput output, String modId) {
        super(output, modId);
    }

    @Override
    protected final void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        this.blockModels = blockModels;
        this.itemModels = itemModels;
        this.registerBlockStatesAndModels();
        this.registerItemModels();
    }

    protected abstract void registerBlockStatesAndModels();

    protected abstract void registerItemModels();

    protected ResourceLocation modLoc(String path) {
        return ResourceLocation.fromNamespaceAndPath(this.modId, path);
    }

    protected ResourceLocation mcLoc(String path) {
        return ResourceLocation.withDefaultNamespace(path);
    }

    protected void saveModel(String path, JsonObject json) {
        this.blockModels.modelOutput.accept(this.modLoc(path), () -> json);
    }

    protected void saveBlockState(Block block, JsonObject json) {
        this.blockModels.blockStateOutput.accept(new RawBlockStateGenerator(block, json));
    }

    protected static final class RawBlockStateGenerator implements BlockStateGenerator {
        private final Block block;
        private final JsonElement json;

        public RawBlockStateGenerator(Block block, JsonElement json) {
            this.block = block;
            this.json = json;
        }

        @Override
        public Block getBlock() {
            return this.block;
        }

        @Override
        public JsonElement get() {
            return this.json;
        }
    }
}
