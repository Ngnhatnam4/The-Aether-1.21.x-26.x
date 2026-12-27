package com.aetherteam.aether.data.generators;

import com.aetherteam.aether.Aether;
import com.aetherteam.aether.block.AetherBlocks;
import com.aetherteam.aether.client.AetherItemModelProperties;
import com.aetherteam.aether.data.providers.AetherModelProvider;
import com.aetherteam.aether.item.AetherItems;
import com.aetherteam.aether.item.miscellaneous.MoaEggItem;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.minecraft.client.color.item.Dye;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.blockstates.BlockStateGenerator;
import net.minecraft.client.data.models.model.ItemModelUtils;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.renderer.item.SelectItemModel;
import net.minecraft.client.renderer.item.properties.numeric.UseDuration;
import net.minecraft.client.renderer.item.properties.select.TrimMaterialProperty;
import net.minecraft.client.renderer.special.BedSpecialRenderer;
import net.minecraft.client.renderer.special.ChestSpecialRenderer;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.equipment.trim.TrimMaterial;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class AetherModelData extends AetherModelProvider {
    private static final int DEFAULT_DYE_COLOR = -6265536;
    private static final List<String> ARMOR_TRIM_MATERIALS = List.of("quartz", "iron", "netherite", "redstone", "copper", "gold", "emerald", "diamond", "lapis", "amethyst", "resin", "zanite", "gravitite", "golden_amber");
    private static final List<String> GLOVES_TRIM_MATERIALS = List.of("quartz", "iron", "netherite", "redstone", "copper", "gold", "emerald", "diamond", "lapis", "amethyst", "resin", "zanite", "gravitite", "golden_amber");

    public AetherModelData(PackOutput output) {
        super(output, Aether.MODID);
    }

    @Override
    protected void registerBlockStatesAndModels() {
        this.portal(AetherBlocks.AETHER_PORTAL.get());

        this.grass(AetherBlocks.AETHER_GRASS_BLOCK.get(), AetherBlocks.AETHER_DIRT.get());
        this.enchantedGrass(AetherBlocks.ENCHANTED_AETHER_GRASS_BLOCK.get(), AetherBlocks.AETHER_GRASS_BLOCK.get(), AetherBlocks.AETHER_DIRT.get());
        this.randomBlockDoubleDrops(AetherBlocks.AETHER_DIRT.get(), "natural/");
        this.randomBlockDoubleDrops(AetherBlocks.QUICKSOIL.get(), "natural/");
        this.blockDoubleDrops(AetherBlocks.HOLYSTONE.get(), "natural/");
        this.blockDoubleDrops(AetherBlocks.MOSSY_HOLYSTONE.get(), "natural/");
        this.farmland(AetherBlocks.AETHER_FARMLAND.get(), AetherBlocks.AETHER_DIRT.get());
        this.dirtPath(AetherBlocks.AETHER_DIRT_PATH.get(), AetherBlocks.AETHER_DIRT.get());

        this.aercloudAll(AetherBlocks.COLD_AERCLOUD.get(), "natural/");
        this.aercloudAll(AetherBlocks.BLUE_AERCLOUD.get(), "natural/");
        this.aercloudAll(AetherBlocks.GOLDEN_AERCLOUD.get(), "natural/");

        this.block(AetherBlocks.ICESTONE.get(), "natural/");
        this.block(AetherBlocks.AMBROSIUM_ORE.get(), "natural/");
        this.block(AetherBlocks.ZANITE_ORE.get(), "natural/");
        this.block(AetherBlocks.GRAVITITE_ORE.get(), "natural/");

        this.block(AetherBlocks.SKYROOT_LEAVES.get(), "natural/");
        this.block(AetherBlocks.GOLDEN_OAK_LEAVES.get(), "natural/");
        this.block(AetherBlocks.CRYSTAL_LEAVES.get(), "natural/");
        this.block(AetherBlocks.CRYSTAL_FRUIT_LEAVES.get(), "natural/");
        this.block(AetherBlocks.HOLIDAY_LEAVES.get(), "natural/");
        this.block(AetherBlocks.DECORATED_HOLIDAY_LEAVES.get(), "natural/");

        this.log(AetherBlocks.SKYROOT_LOG.get());
        this.enchantedLog(AetherBlocks.GOLDEN_OAK_LOG.get(), AetherBlocks.SKYROOT_LOG.get());
        this.log(AetherBlocks.STRIPPED_SKYROOT_LOG.get());
        this.wood(AetherBlocks.SKYROOT_WOOD.get(), AetherBlocks.SKYROOT_LOG.get());
        this.wood(AetherBlocks.GOLDEN_OAK_WOOD.get(), AetherBlocks.GOLDEN_OAK_LOG.get());
        this.wood(AetherBlocks.STRIPPED_SKYROOT_WOOD.get(), AetherBlocks.STRIPPED_SKYROOT_LOG.get());

        this.block(AetherBlocks.SKYROOT_PLANKS.get(), "construction/");
        this.block(AetherBlocks.HOLYSTONE_BRICKS.get(), "construction/");
        this.translucentBlock(AetherBlocks.QUICKSOIL_GLASS.get(), "construction/");
        this.pane(AetherBlocks.QUICKSOIL_GLASS_PANE.get(), AetherBlocks.QUICKSOIL_GLASS.get(), "construction/");
        this.translucentBlock(AetherBlocks.AEROGEL.get(), "construction/");

        this.block(AetherBlocks.AMBROSIUM_BLOCK.get(), "construction/");
        this.block(AetherBlocks.ZANITE_BLOCK.get(), "construction/");
        this.block(AetherBlocks.ENCHANTED_GRAVITITE.get(), "construction/");

        this.altar(AetherBlocks.ALTAR.get());
        this.freezer(AetherBlocks.FREEZER.get());
        this.incubator(AetherBlocks.INCUBATOR.get());

        this.torchBlock(AetherBlocks.AMBROSIUM_TORCH.get(), AetherBlocks.AMBROSIUM_WALL_TORCH.get());

        this.signBlock(AetherBlocks.SKYROOT_SIGN.get(), AetherBlocks.SKYROOT_WALL_SIGN.get(), this.texture("construction/", this.name(AetherBlocks.SKYROOT_PLANKS.get())));
        this.hangingSignBlock(AetherBlocks.SKYROOT_HANGING_SIGN.get(), AetherBlocks.SKYROOT_WALL_HANGING_SIGN.get(), this.texture("natural/", this.name(AetherBlocks.STRIPPED_SKYROOT_LOG.get())));

        this.crossBlockDoubleDrops(AetherBlocks.BERRY_BUSH_STEM.get(), "natural/");
        this.berryBush(AetherBlocks.BERRY_BUSH.get(), AetherBlocks.BERRY_BUSH_STEM.get());
        this.pottedStem(AetherBlocks.POTTED_BERRY_BUSH_STEM.get(), "natural/");
        this.pottedBush(AetherBlocks.POTTED_BERRY_BUSH.get(), AetherBlocks.POTTED_BERRY_BUSH_STEM.get(), "natural/");

        this.crossBlock(AetherBlocks.PURPLE_FLOWER.get(), "natural/");
        this.crossBlock(AetherBlocks.WHITE_FLOWER.get(), "natural/");
        this.pottedPlant(AetherBlocks.POTTED_PURPLE_FLOWER.get(), AetherBlocks.PURPLE_FLOWER.get());
        this.pottedPlant(AetherBlocks.POTTED_WHITE_FLOWER.get(), AetherBlocks.WHITE_FLOWER.get());

        this.crossBlock(AetherBlocks.SKYROOT_SAPLING.get(), "natural/");
        this.crossBlock(AetherBlocks.GOLDEN_OAK_SAPLING.get(), "natural/");
        this.pottedPlant(AetherBlocks.POTTED_SKYROOT_SAPLING.get(), AetherBlocks.SKYROOT_SAPLING.get());
        this.pottedPlant(AetherBlocks.POTTED_GOLDEN_OAK_SAPLING.get(), AetherBlocks.GOLDEN_OAK_SAPLING.get());

        this.block(AetherBlocks.CARVED_STONE.get(), "dungeon/");
        this.block(AetherBlocks.SENTRY_STONE.get(), "dungeon/");
        this.block(AetherBlocks.ANGELIC_STONE.get(), "dungeon/");
        this.block(AetherBlocks.LIGHT_ANGELIC_STONE.get(), "dungeon/");
        this.block(AetherBlocks.HELLFIRE_STONE.get(), "dungeon/");
        this.block(AetherBlocks.LIGHT_HELLFIRE_STONE.get(), "dungeon/");

        this.dungeonBlock(AetherBlocks.LOCKED_CARVED_STONE.get(), AetherBlocks.CARVED_STONE.get());
        this.dungeonBlock(AetherBlocks.LOCKED_SENTRY_STONE.get(), AetherBlocks.SENTRY_STONE.get());
        this.dungeonBlock(AetherBlocks.LOCKED_ANGELIC_STONE.get(), AetherBlocks.ANGELIC_STONE.get());
        this.dungeonBlock(AetherBlocks.LOCKED_LIGHT_ANGELIC_STONE.get(), AetherBlocks.LIGHT_ANGELIC_STONE.get());
        this.dungeonBlock(AetherBlocks.LOCKED_HELLFIRE_STONE.get(), AetherBlocks.HELLFIRE_STONE.get());
        this.dungeonBlock(AetherBlocks.LOCKED_LIGHT_HELLFIRE_STONE.get(), AetherBlocks.LIGHT_HELLFIRE_STONE.get());

        this.dungeonBlock(AetherBlocks.TRAPPED_CARVED_STONE.get(), AetherBlocks.CARVED_STONE.get());
        this.dungeonBlock(AetherBlocks.TRAPPED_SENTRY_STONE.get(), AetherBlocks.SENTRY_STONE.get());
        this.dungeonBlock(AetherBlocks.TRAPPED_ANGELIC_STONE.get(), AetherBlocks.ANGELIC_STONE.get());
        this.dungeonBlock(AetherBlocks.TRAPPED_LIGHT_ANGELIC_STONE.get(), AetherBlocks.LIGHT_ANGELIC_STONE.get());
        this.dungeonBlock(AetherBlocks.TRAPPED_HELLFIRE_STONE.get(), AetherBlocks.HELLFIRE_STONE.get());
        this.dungeonBlock(AetherBlocks.TRAPPED_LIGHT_HELLFIRE_STONE.get(), AetherBlocks.LIGHT_HELLFIRE_STONE.get());

        this.invisibleBlock(AetherBlocks.BOSS_DOORWAY_CARVED_STONE.get(), AetherBlocks.CARVED_STONE.get());
        this.invisibleBlock(AetherBlocks.BOSS_DOORWAY_SENTRY_STONE.get(), AetherBlocks.SENTRY_STONE.get());
        this.invisibleBlock(AetherBlocks.BOSS_DOORWAY_ANGELIC_STONE.get(), AetherBlocks.ANGELIC_STONE.get());
        this.invisibleBlock(AetherBlocks.BOSS_DOORWAY_LIGHT_ANGELIC_STONE.get(), AetherBlocks.LIGHT_ANGELIC_STONE.get());
        this.invisibleBlock(AetherBlocks.BOSS_DOORWAY_HELLFIRE_STONE.get(), AetherBlocks.HELLFIRE_STONE.get());
        this.invisibleBlock(AetherBlocks.BOSS_DOORWAY_LIGHT_HELLFIRE_STONE.get(), AetherBlocks.LIGHT_HELLFIRE_STONE.get());

        this.dungeonBlock(AetherBlocks.TREASURE_DOORWAY_CARVED_STONE.get(), AetherBlocks.CARVED_STONE.get());
        this.dungeonBlock(AetherBlocks.TREASURE_DOORWAY_SENTRY_STONE.get(), AetherBlocks.SENTRY_STONE.get());
        this.dungeonBlock(AetherBlocks.TREASURE_DOORWAY_ANGELIC_STONE.get(), AetherBlocks.ANGELIC_STONE.get());
        this.dungeonBlock(AetherBlocks.TREASURE_DOORWAY_LIGHT_ANGELIC_STONE.get(), AetherBlocks.LIGHT_ANGELIC_STONE.get());
        this.dungeonBlock(AetherBlocks.TREASURE_DOORWAY_HELLFIRE_STONE.get(), AetherBlocks.HELLFIRE_STONE.get());
        this.dungeonBlock(AetherBlocks.TREASURE_DOORWAY_LIGHT_HELLFIRE_STONE.get(), AetherBlocks.LIGHT_HELLFIRE_STONE.get());

        this.chestMimic(AetherBlocks.CHEST_MIMIC.get(), Blocks.OAK_PLANKS);
        this.treasureChest(AetherBlocks.TREASURE_CHEST.get(), AetherBlocks.CARVED_STONE.get());

        this.pillar(AetherBlocks.PILLAR.get());
        this.pillarTop(AetherBlocks.PILLAR_TOP.get());

        this.present(AetherBlocks.PRESENT.get());

        this.fence(AetherBlocks.SKYROOT_FENCE.get(), AetherBlocks.SKYROOT_PLANKS.get(), "construction/");
        this.fenceGateBlock(AetherBlocks.SKYROOT_FENCE_GATE.get(), AetherBlocks.SKYROOT_PLANKS.get(), "construction/");
        this.doorBlock(AetherBlocks.SKYROOT_DOOR.get(), this.texture("construction/", this.name(AetherBlocks.SKYROOT_DOOR.get()), "_bottom"), this.texture("construction/", this.name(AetherBlocks.SKYROOT_DOOR.get()), "_top"));
        this.trapdoorBlock(AetherBlocks.SKYROOT_TRAPDOOR.get(), this.texture("construction/", this.name(AetherBlocks.SKYROOT_TRAPDOOR.get())));
        this.buttonBlock(AetherBlocks.SKYROOT_BUTTON.get(), this.texture("construction/", this.name(AetherBlocks.SKYROOT_PLANKS.get())));
        this.pressurePlateBlock(AetherBlocks.SKYROOT_PRESSURE_PLATE.get(), this.texture("construction/", this.name(AetherBlocks.SKYROOT_PLANKS.get())));

        this.buttonBlock(AetherBlocks.HOLYSTONE_BUTTON.get(), this.texture("natural/", this.name(AetherBlocks.HOLYSTONE.get())));
        this.pressurePlateBlock(AetherBlocks.HOLYSTONE_PRESSURE_PLATE.get(), this.texture("natural/", this.name(AetherBlocks.HOLYSTONE.get())));

        this.wallBlock(AetherBlocks.CARVED_WALL.get(), AetherBlocks.CARVED_STONE.get(), "dungeon/");
        this.wallBlock(AetherBlocks.ANGELIC_WALL.get(), AetherBlocks.ANGELIC_STONE.get(), "dungeon/");
        this.wallBlock(AetherBlocks.HELLFIRE_WALL.get(), AetherBlocks.HELLFIRE_STONE.get(), "dungeon/");
        this.wallBlock(AetherBlocks.HOLYSTONE_WALL.get(), AetherBlocks.HOLYSTONE.get(), "natural/");
        this.wallBlock(AetherBlocks.MOSSY_HOLYSTONE_WALL.get(), AetherBlocks.MOSSY_HOLYSTONE.get(), "natural/");
        this.wallBlock(AetherBlocks.ICESTONE_WALL.get(), AetherBlocks.ICESTONE.get(), "natural/");
        this.wallBlock(AetherBlocks.HOLYSTONE_BRICK_WALL.get(), AetherBlocks.HOLYSTONE_BRICKS.get(), "construction/");
        this.translucentWall(AetherBlocks.AEROGEL_WALL.get(), AetherBlocks.AEROGEL.get(), "construction/");

        this.stairs(AetherBlocks.SKYROOT_STAIRS.get(), AetherBlocks.SKYROOT_PLANKS.get(), "construction/");
        this.stairs(AetherBlocks.CARVED_STAIRS.get(), AetherBlocks.CARVED_STONE.get(), "dungeon/");
        this.stairs(AetherBlocks.ANGELIC_STAIRS.get(), AetherBlocks.ANGELIC_STONE.get(), "dungeon/");
        this.stairs(AetherBlocks.HELLFIRE_STAIRS.get(), AetherBlocks.HELLFIRE_STONE.get(), "dungeon/");
        this.stairs(AetherBlocks.HOLYSTONE_STAIRS.get(), AetherBlocks.HOLYSTONE.get(), "natural/");
        this.stairs(AetherBlocks.MOSSY_HOLYSTONE_STAIRS.get(), AetherBlocks.MOSSY_HOLYSTONE.get(), "natural/");
        this.stairs(AetherBlocks.ICESTONE_STAIRS.get(), AetherBlocks.ICESTONE.get(), "natural/");
        this.stairs(AetherBlocks.HOLYSTONE_BRICK_STAIRS.get(), AetherBlocks.HOLYSTONE_BRICKS.get(), "construction/");
        this.translucentStairs(AetherBlocks.AEROGEL_STAIRS.get(), AetherBlocks.AEROGEL.get(), "construction/");

        this.slab(AetherBlocks.SKYROOT_SLAB.get(), AetherBlocks.SKYROOT_PLANKS.get(), "construction/");
        this.slab(AetherBlocks.CARVED_SLAB.get(), AetherBlocks.CARVED_STONE.get(), "dungeon/");
        this.slab(AetherBlocks.ANGELIC_SLAB.get(), AetherBlocks.ANGELIC_STONE.get(), "dungeon/");
        this.slab(AetherBlocks.HELLFIRE_SLAB.get(), AetherBlocks.HELLFIRE_STONE.get(), "dungeon/");
        this.slab(AetherBlocks.HOLYSTONE_SLAB.get(), AetherBlocks.HOLYSTONE.get(), "natural/");
        this.slab(AetherBlocks.MOSSY_HOLYSTONE_SLAB.get(), AetherBlocks.MOSSY_HOLYSTONE.get(), "natural/");
        this.slab(AetherBlocks.ICESTONE_SLAB.get(), AetherBlocks.ICESTONE.get(), "natural/");
        this.slab(AetherBlocks.HOLYSTONE_BRICK_SLAB.get(), AetherBlocks.HOLYSTONE_BRICKS.get(), "construction/");
        this.translucentSlab(AetherBlocks.AEROGEL_SLAB.get(), AetherBlocks.AEROGEL.get(), "construction/");

        this.sunAltar(AetherBlocks.SUN_ALTAR.get());
        this.bookshelf(AetherBlocks.SKYROOT_BOOKSHELF.get(), AetherBlocks.SKYROOT_PLANKS.get());
        this.bed(AetherBlocks.SKYROOT_BED.get(), AetherBlocks.SKYROOT_PLANKS.get());

        this.frostedIce(AetherBlocks.FROSTED_ICE.get(), Blocks.FROSTED_ICE);
        this.unstableObsidian(AetherBlocks.UNSTABLE_OBSIDIAN.get());
    }

    @Override
    protected void registerItemModels() {
        this.handheldItem(AetherItems.SKYROOT_PICKAXE.get(), "tools/");
        this.handheldItem(AetherItems.SKYROOT_AXE.get(), "tools/");
        this.handheldItem(AetherItems.SKYROOT_SHOVEL.get(), "tools/");
        this.handheldItem(AetherItems.SKYROOT_HOE.get(), "tools/");

        this.handheldItem(AetherItems.HOLYSTONE_PICKAXE.get(), "tools/");
        this.handheldItem(AetherItems.HOLYSTONE_AXE.get(), "tools/");
        this.handheldItem(AetherItems.HOLYSTONE_SHOVEL.get(), "tools/");
        this.handheldItem(AetherItems.HOLYSTONE_HOE.get(), "tools/");

        this.handheldItem(AetherItems.ZANITE_PICKAXE.get(), "tools/");
        this.handheldItem(AetherItems.ZANITE_AXE.get(), "tools/");
        this.handheldItem(AetherItems.ZANITE_SHOVEL.get(), "tools/");
        this.handheldItem(AetherItems.ZANITE_HOE.get(), "tools/");

        this.handheldItem(AetherItems.GRAVITITE_PICKAXE.get(), "tools/");
        this.handheldItem(AetherItems.GRAVITITE_AXE.get(), "tools/");
        this.handheldItem(AetherItems.GRAVITITE_SHOVEL.get(), "tools/");
        this.handheldItem(AetherItems.GRAVITITE_HOE.get(), "tools/");

        this.handheldItem(AetherItems.VALKYRIE_PICKAXE.get(), "tools/");
        this.handheldItem(AetherItems.VALKYRIE_AXE.get(), "tools/");
        this.handheldItem(AetherItems.VALKYRIE_SHOVEL.get(), "tools/");
        this.handheldItem(AetherItems.VALKYRIE_HOE.get(), "tools/");

        this.handheldItem(AetherItems.SKYROOT_SWORD.get(), "weapons/");
        this.handheldItem(AetherItems.HOLYSTONE_SWORD.get(), "weapons/");
        this.handheldItem(AetherItems.ZANITE_SWORD.get(), "weapons/");
        this.handheldItem(AetherItems.GRAVITITE_SWORD.get(), "weapons/");

        this.lanceItem(AetherItems.VALKYRIE_LANCE.get(), "weapons/");

        this.handheldItem(AetherItems.FLAMING_SWORD.get(), "weapons/");
        this.handheldItem(AetherItems.LIGHTNING_SWORD.get(), "weapons/");
        this.handheldItem(AetherItems.HOLY_SWORD.get(), "weapons/");
        this.handheldItem(AetherItems.VAMPIRE_BLADE.get(), "weapons/");
        this.handheldItem(AetherItems.PIG_SLAYER.get(), "weapons/");
        this.nameableWeapon(AetherItems.CANDY_CANE_SWORD.get(), "weapons/", "green_candy_cane_sword");

        this.nameableWeapon(AetherItems.HAMMER_OF_KINGBDOGZ.get(), "weapons/", "hammer_of_jeb");

        this.handheldItem(AetherItems.LIGHTNING_KNIFE.get(), "weapons/");

        this.item(AetherItems.GOLDEN_DART.get(), "weapons/");
        this.item(AetherItems.POISON_DART.get(), "weapons/");
        this.item(AetherItems.ENCHANTED_DART.get(), "weapons/");

        this.dartShooterItem(AetherItems.GOLDEN_DART_SHOOTER.get(), "weapons/");
        this.dartShooterItem(AetherItems.POISON_DART_SHOOTER.get(), "weapons/");
        this.dartShooterItem(AetherItems.ENCHANTED_DART_SHOOTER.get(), "weapons/");

        this.bowItem(AetherItems.PHOENIX_BOW.get(), "weapons/");

        this.armorItem(AetherItems.ZANITE_HELMET.get(), "armor/", "helmet");
        this.armorItem(AetherItems.ZANITE_CHESTPLATE.get(), "armor/", "chestplate");
        this.armorItem(AetherItems.ZANITE_LEGGINGS.get(), "armor/", "leggings");
        this.armorItem(AetherItems.ZANITE_BOOTS.get(), "armor/", "boots");

        this.armorItem(AetherItems.GRAVITITE_HELMET.get(), "armor/", "helmet");
        this.armorItem(AetherItems.GRAVITITE_CHESTPLATE.get(), "armor/", "chestplate");
        this.armorItem(AetherItems.GRAVITITE_LEGGINGS.get(), "armor/", "leggings");
        this.armorItem(AetherItems.GRAVITITE_BOOTS.get(), "armor/", "boots");

        this.armorItem(AetherItems.NEPTUNE_HELMET.get(), "armor/", "helmet");
        this.armorItem(AetherItems.NEPTUNE_CHESTPLATE.get(), "armor/", "chestplate");
        this.armorItem(AetherItems.NEPTUNE_LEGGINGS.get(), "armor/", "leggings");
        this.armorItem(AetherItems.NEPTUNE_BOOTS.get(), "armor/", "boots");

        this.armorItem(AetherItems.PHOENIX_HELMET.get(), "armor/", "helmet");
        this.armorItem(AetherItems.PHOENIX_CHESTPLATE.get(), "armor/", "chestplate");
        this.armorItem(AetherItems.PHOENIX_LEGGINGS.get(), "armor/", "leggings");
        this.armorItem(AetherItems.PHOENIX_BOOTS.get(), "armor/", "boots");

        this.armorItem(AetherItems.OBSIDIAN_HELMET.get(), "armor/", "helmet");
        this.armorItem(AetherItems.OBSIDIAN_CHESTPLATE.get(), "armor/", "chestplate");
        this.armorItem(AetherItems.OBSIDIAN_LEGGINGS.get(), "armor/", "leggings");
        this.armorItem(AetherItems.OBSIDIAN_BOOTS.get(), "armor/", "boots");

        this.item(AetherItems.VALKYRIE_HELMET.get(), "armor/");
        this.item(AetherItems.VALKYRIE_CHESTPLATE.get(), "armor/");
        this.item(AetherItems.VALKYRIE_LEGGINGS.get(), "armor/");
        this.item(AetherItems.VALKYRIE_BOOTS.get(), "armor/");

        this.item(AetherItems.SENTRY_BOOTS.get(), "armor/");

        this.item(AetherItems.BLUE_BERRY.get(), "food/");
        this.item(AetherItems.ENCHANTED_BERRY.get(), "food/");
        this.item(AetherItems.WHITE_APPLE.get(), "food/");
        this.item(AetherItems.BLUE_GUMMY_SWET.get(), "food/");
        this.item(AetherItems.GOLDEN_GUMMY_SWET.get(), "food/");
        this.item(AetherItems.HEALING_STONE.get(), "food/");
        this.item(AetherItems.CANDY_CANE.get(), "food/");
        this.item(AetherItems.GINGERBREAD_MAN.get(), "food/");

        this.item(AetherItems.IRON_RING.get(), "accessories/");
        this.item(AetherItems.GOLDEN_RING.get(), "accessories/");
        this.item(AetherItems.ZANITE_RING.get(), "accessories/");
        this.item(AetherItems.ICE_RING.get(), "accessories/");

        this.item(AetherItems.IRON_PENDANT.get(), "accessories/");
        this.item(AetherItems.GOLDEN_PENDANT.get(), "accessories/");
        this.item(AetherItems.ZANITE_PENDANT.get(), "accessories/");
        this.item(AetherItems.ICE_PENDANT.get(), "accessories/");

        this.dyedGlovesItem(AetherItems.LEATHER_GLOVES.get(), "accessories/");
        this.glovesItem(AetherItems.CHAINMAIL_GLOVES.get(), "accessories/");
        this.glovesItem(AetherItems.IRON_GLOVES.get(), "accessories/");
        this.glovesItem(AetherItems.GOLDEN_GLOVES.get(), "accessories/");
        this.glovesItem(AetherItems.DIAMOND_GLOVES.get(), "accessories/");
        this.glovesItem(AetherItems.NETHERITE_GLOVES.get(), "accessories/");
        this.glovesItem(AetherItems.ZANITE_GLOVES.get(), "accessories/");
        this.glovesItem(AetherItems.GRAVITITE_GLOVES.get(), "accessories/");
        this.glovesItem(AetherItems.NEPTUNE_GLOVES.get(), "accessories/");
        this.glovesItem(AetherItems.PHOENIX_GLOVES.get(), "accessories/");
        this.glovesItem(AetherItems.OBSIDIAN_GLOVES.get(), "accessories/");
        this.glovesItem(AetherItems.VALKYRIE_GLOVES.get(), "accessories/");

        this.item(AetherItems.RED_CAPE.get(), "accessories/");
        this.item(AetherItems.BLUE_CAPE.get(), "accessories/");
        this.item(AetherItems.YELLOW_CAPE.get(), "accessories/");
        this.item(AetherItems.WHITE_CAPE.get(), "accessories/");
        this.item(AetherItems.SWET_CAPE.get(), "accessories/");
        this.item(AetherItems.INVISIBILITY_CLOAK.get(), "accessories/");
        this.item(AetherItems.AGILITY_CAPE.get(), "accessories/");
        this.item(AetherItems.VALKYRIE_CAPE.get(), "accessories/");

        this.item(AetherItems.GOLDEN_FEATHER.get(), "accessories/");
        this.item(AetherItems.REGENERATION_STONE.get(), "accessories/");
        this.item(AetherItems.IRON_BUBBLE.get(), "accessories/");
        this.item(AetherItems.SHIELD_OF_REPULSION.get(), "accessories/");

        this.handheldItem(AetherItems.SKYROOT_STICK.get(), "materials/");
        this.item(AetherItems.GOLDEN_AMBER.get(), "materials/");
        this.item(AetherItems.SWET_BALL.get(), "materials/");
        this.item(AetherItems.AECHOR_PETAL.get(), "materials/");
        this.item(AetherItems.AMBROSIUM_SHARD.get(), "materials/");
        this.item(AetherItems.ZANITE_GEMSTONE.get(), "materials/");

        this.rotatedItem(AetherItems.VICTORY_MEDAL.get(), "miscellaneous/");

        this.rotatedItem(AetherItems.BRONZE_DUNGEON_KEY.get(), "miscellaneous/");
        this.rotatedItem(AetherItems.SILVER_DUNGEON_KEY.get(), "miscellaneous/");
        this.rotatedItem(AetherItems.GOLD_DUNGEON_KEY.get(), "miscellaneous/");

        this.item(AetherItems.SKYROOT_BUCKET.get(), "miscellaneous/");
        this.item(AetherItems.SKYROOT_WATER_BUCKET.get(), "miscellaneous/");
        this.item(AetherItems.SKYROOT_POISON_BUCKET.get(), "miscellaneous/");
        this.item(AetherItems.SKYROOT_REMEDY_BUCKET.get(), "miscellaneous/");
        this.item(AetherItems.SKYROOT_MILK_BUCKET.get(), "miscellaneous/");
        this.item(AetherItems.SKYROOT_POWDER_SNOW_BUCKET.get(), "miscellaneous/");
        this.item(AetherItems.SKYROOT_COD_BUCKET.get(), "miscellaneous/");
        this.item(AetherItems.SKYROOT_SALMON_BUCKET.get(), "miscellaneous/");
        this.item(AetherItems.SKYROOT_PUFFERFISH_BUCKET.get(), "miscellaneous/");
        this.item(AetherItems.SKYROOT_TROPICAL_FISH_BUCKET.get(), "miscellaneous/");
        this.item(AetherItems.SKYROOT_AXOLOTL_BUCKET.get(), "miscellaneous/");
        this.item(AetherItems.SKYROOT_TADPOLE_BUCKET.get(), "miscellaneous/");

        this.item(AetherItems.SKYROOT_BOAT.get(), "miscellaneous/");
        this.item(AetherItems.SKYROOT_CHEST_BOAT.get(), "miscellaneous/");

        this.item(AetherItems.COLD_PARACHUTE.get(), "miscellaneous/");
        this.item(AetherItems.GOLDEN_PARACHUTE.get(), "miscellaneous/");

        this.handheldItem(AetherItems.NATURE_STAFF.get(), "miscellaneous/");
        this.handheldItem(AetherItems.CLOUD_STAFF.get(), "miscellaneous/");

        this.moaEggItem(AetherItems.BLUE_MOA_EGG.get(), "miscellaneous/");
        this.moaEggItem(AetherItems.WHITE_MOA_EGG.get(), "miscellaneous/");
        this.moaEggItem(AetherItems.BLACK_MOA_EGG.get(), "miscellaneous/");

        this.item(AetherItems.LIFE_SHARD.get(), "miscellaneous/");

        this.item(AetherItems.MUSIC_DISC_AETHER_TUNE.get(), "miscellaneous/");
        this.item(AetherItems.MUSIC_DISC_ASCENDING_DAWN.get(), "miscellaneous/");
        this.item(AetherItems.MUSIC_DISC_CHINCHILLA.get(), "miscellaneous/");
        this.item(AetherItems.MUSIC_DISC_HIGH.get(), "miscellaneous/");
        this.item(AetherItems.MUSIC_DISC_KLEPTO.get(), "miscellaneous/");
        this.item(AetherItems.MUSIC_DISC_SLIDERS_WRATH.get(), "miscellaneous/");

        this.item(AetherItems.BOOK_OF_LORE.get(), "miscellaneous/");

        this.portalItem(AetherItems.AETHER_PORTAL_FRAME.get(), "miscellaneous/");

        this.eggItem(AetherItems.PHYG_SPAWN_EGG.get(), 0xFFC1D0, 0xFFD939);
        this.eggItem(AetherItems.FLYING_COW_SPAWN_EGG.get(), 0xD8D8D8, 0xFFD939);
        this.eggItem(AetherItems.SHEEPUFF_SPAWN_EGG.get(), 0xE2FCFF, 0xCB9090);
        this.eggItem(AetherItems.MOA_SPAWN_EGG.get(), 0x87BFEF, 0x7A7A7A);
        this.eggItem(AetherItems.AERWHALE_SPAWN_EGG.get(), 0xC0E7FD, 0x879EAA);
        this.eggItem(AetherItems.AERBUNNY_SPAWN_EGG.get(), 0xE2FCFF, 0xFFDFF9);
        this.eggItem(AetherItems.WHIRLWIND_SPAWN_EGG.get(), 0x9FC3F7, 0xFFFFFF);
        this.eggItem(AetherItems.BLUE_SWET_SPAWN_EGG.get(), 0x4FB1DA, 0xCDDA4F);
        this.eggItem(AetherItems.GOLDEN_SWET_SPAWN_EGG.get(), 0xCDDA4F, 0x4FB1DA);
        this.eggItem(AetherItems.EVIL_WHIRLWIND_SPAWN_EGG.get(), 0x9FC3F7, 0x111111);
        this.eggItem(AetherItems.AECHOR_PLANT_SPAWN_EGG.get(), 0x076178, 0x4BC69E);
        this.eggItem(AetherItems.COCKATRICE_SPAWN_EGG.get(), 0x6CB15C, 0x6C579D);
        this.eggItem(AetherItems.ZEPHYR_SPAWN_EGG.get(), 0xDFDFDF, 0x99CFE8);
        this.eggItem(AetherItems.SENTRY_SPAWN_EGG.get(), 0x808080, 0x3A8AEC);
        this.eggItem(AetherItems.MIMIC_SPAWN_EGG.get(), 0xB18132, 0x605A4E);
        this.eggItem(AetherItems.VALKYRIE_SPAWN_EGG.get(), 0xF9F5E3, 0xF2D200);
        this.eggItem(AetherItems.FIRE_MINION_SPAWN_EGG.get(), 0xFF6D01, 0xFEF500);
        this.eggItem(AetherItems.SLIDER_SPAWN_EGG.get(), 0xA7A7A7, 0x5C9FF2);
        this.eggItem(AetherItems.VALKYRIE_QUEEN_SPAWN_EGG.get(), 0xF2D200, 0xF9F5E3);
        this.eggItem(AetherItems.SUN_SPIRIT_SPAWN_EGG.get(), 0xFEF500, 0xFF6D01);

        this.itemBlock(AetherBlocks.AETHER_GRASS_BLOCK.get());
        this.itemBlock(AetherBlocks.ENCHANTED_AETHER_GRASS_BLOCK.get());
        this.itemBlock(AetherBlocks.AETHER_DIRT.get());
        this.itemBlock(AetherBlocks.QUICKSOIL.get());
        this.itemBlock(AetherBlocks.HOLYSTONE.get());
        this.itemBlock(AetherBlocks.MOSSY_HOLYSTONE.get());
        this.itemBlock(AetherBlocks.AETHER_FARMLAND.get());
        this.itemBlock(AetherBlocks.AETHER_DIRT_PATH.get());

        this.aercloudItem(AetherBlocks.COLD_AERCLOUD.get());
        this.aercloudItem(AetherBlocks.BLUE_AERCLOUD.get());
        this.aercloudItem(AetherBlocks.GOLDEN_AERCLOUD.get());

        this.itemBlock(AetherBlocks.ICESTONE.get());
        this.itemBlock(AetherBlocks.AMBROSIUM_ORE.get());
        this.itemBlock(AetherBlocks.ZANITE_ORE.get());
        this.itemBlock(AetherBlocks.GRAVITITE_ORE.get());

        this.itemBlock(AetherBlocks.SKYROOT_LEAVES.get());
        this.itemBlock(AetherBlocks.GOLDEN_OAK_LEAVES.get());
        this.itemBlock(AetherBlocks.CRYSTAL_LEAVES.get());
        this.itemBlock(AetherBlocks.CRYSTAL_FRUIT_LEAVES.get());
        this.itemBlock(AetherBlocks.HOLIDAY_LEAVES.get());
        this.itemBlock(AetherBlocks.DECORATED_HOLIDAY_LEAVES.get());

        this.itemBlock(AetherBlocks.SKYROOT_LOG.get());
        this.itemBlock(AetherBlocks.GOLDEN_OAK_LOG.get());
        this.itemBlock(AetherBlocks.STRIPPED_SKYROOT_LOG.get());
        this.itemBlock(AetherBlocks.SKYROOT_WOOD.get());
        this.itemBlock(AetherBlocks.GOLDEN_OAK_WOOD.get());
        this.itemBlock(AetherBlocks.STRIPPED_SKYROOT_WOOD.get());

        this.itemBlock(AetherBlocks.SKYROOT_PLANKS.get());
        this.itemBlock(AetherBlocks.HOLYSTONE_BRICKS.get());
        this.itemBlock(AetherBlocks.QUICKSOIL_GLASS.get());
        this.paneItem(AetherBlocks.QUICKSOIL_GLASS_PANE.get(), AetherBlocks.QUICKSOIL_GLASS.get(), "construction/");
        this.itemBlock(AetherBlocks.AEROGEL.get());

        this.itemBlock(AetherBlocks.AMBROSIUM_BLOCK.get());
        this.itemBlock(AetherBlocks.ZANITE_BLOCK.get());
        this.itemBlock(AetherBlocks.ENCHANTED_GRAVITITE.get());

        this.itemBlock(AetherBlocks.ALTAR.get());
        this.itemBlock(AetherBlocks.FREEZER.get());
        this.itemBlock(AetherBlocks.INCUBATOR.get());

        this.itemBlockFlat(AetherBlocks.AMBROSIUM_TORCH.get(), "utility/");
        this.item(AetherBlocks.SKYROOT_SIGN.get().asItem(), "miscellaneous/");
        this.item(AetherBlocks.SKYROOT_HANGING_SIGN.get().asItem(), "miscellaneous/");

        this.itemBlock(AetherBlocks.BERRY_BUSH.get());
        this.itemBlockFlat(AetherBlocks.BERRY_BUSH_STEM.get(), "natural/");

        this.itemBlockFlat(AetherBlocks.WHITE_FLOWER.get(), "natural/");
        this.itemBlockFlat(AetherBlocks.PURPLE_FLOWER.get(), "natural/");

        this.itemBlockFlat(AetherBlocks.SKYROOT_SAPLING.get(), "natural/");
        this.itemBlockFlat(AetherBlocks.GOLDEN_OAK_SAPLING.get(), "natural/");

        this.itemBlock(AetherBlocks.CARVED_STONE.get());
        this.itemBlock(AetherBlocks.SENTRY_STONE.get());
        this.itemBlock(AetherBlocks.ANGELIC_STONE.get());
        this.itemBlock(AetherBlocks.LIGHT_ANGELIC_STONE.get());
        this.itemBlock(AetherBlocks.HELLFIRE_STONE.get());
        this.itemBlock(AetherBlocks.LIGHT_HELLFIRE_STONE.get());

        this.itemLockedDungeonBlock(AetherBlocks.LOCKED_CARVED_STONE.get(), AetherBlocks.CARVED_STONE.get());
        this.itemLockedDungeonBlock(AetherBlocks.LOCKED_SENTRY_STONE.get(), AetherBlocks.SENTRY_STONE.get());
        this.itemLockedDungeonBlock(AetherBlocks.LOCKED_ANGELIC_STONE.get(), AetherBlocks.ANGELIC_STONE.get());
        this.itemLockedDungeonBlock(AetherBlocks.LOCKED_LIGHT_ANGELIC_STONE.get(), AetherBlocks.LIGHT_ANGELIC_STONE.get());
        this.itemLockedDungeonBlock(AetherBlocks.LOCKED_HELLFIRE_STONE.get(), AetherBlocks.HELLFIRE_STONE.get());
        this.itemLockedDungeonBlock(AetherBlocks.LOCKED_LIGHT_HELLFIRE_STONE.get(), AetherBlocks.LIGHT_HELLFIRE_STONE.get());

        this.itemTrappedDungeonBlock(AetherBlocks.TRAPPED_CARVED_STONE.get(), AetherBlocks.CARVED_STONE.get());
        this.itemTrappedDungeonBlock(AetherBlocks.TRAPPED_SENTRY_STONE.get(), AetherBlocks.SENTRY_STONE.get());
        this.itemTrappedDungeonBlock(AetherBlocks.TRAPPED_ANGELIC_STONE.get(), AetherBlocks.ANGELIC_STONE.get());
        this.itemTrappedDungeonBlock(AetherBlocks.TRAPPED_LIGHT_ANGELIC_STONE.get(), AetherBlocks.LIGHT_ANGELIC_STONE.get());
        this.itemTrappedDungeonBlock(AetherBlocks.TRAPPED_HELLFIRE_STONE.get(), AetherBlocks.HELLFIRE_STONE.get());
        this.itemTrappedDungeonBlock(AetherBlocks.TRAPPED_LIGHT_HELLFIRE_STONE.get(), AetherBlocks.LIGHT_HELLFIRE_STONE.get());

        this.itemBossDoorwayDungeonBlock(AetherBlocks.BOSS_DOORWAY_CARVED_STONE.get(), AetherBlocks.CARVED_STONE.get());
        this.itemBossDoorwayDungeonBlock(AetherBlocks.BOSS_DOORWAY_SENTRY_STONE.get(), AetherBlocks.SENTRY_STONE.get());
        this.itemBossDoorwayDungeonBlock(AetherBlocks.BOSS_DOORWAY_ANGELIC_STONE.get(), AetherBlocks.ANGELIC_STONE.get());
        this.itemBossDoorwayDungeonBlock(AetherBlocks.BOSS_DOORWAY_LIGHT_ANGELIC_STONE.get(), AetherBlocks.LIGHT_ANGELIC_STONE.get());
        this.itemBossDoorwayDungeonBlock(AetherBlocks.BOSS_DOORWAY_HELLFIRE_STONE.get(), AetherBlocks.HELLFIRE_STONE.get());
        this.itemBossDoorwayDungeonBlock(AetherBlocks.BOSS_DOORWAY_LIGHT_HELLFIRE_STONE.get(), AetherBlocks.LIGHT_HELLFIRE_STONE.get());

        this.itemTreasureDoorwayDungeonBlock(AetherBlocks.TREASURE_DOORWAY_CARVED_STONE.get(), AetherBlocks.CARVED_STONE.get());
        this.itemTreasureDoorwayDungeonBlock(AetherBlocks.TREASURE_DOORWAY_SENTRY_STONE.get(), AetherBlocks.SENTRY_STONE.get());
        this.itemTreasureDoorwayDungeonBlock(AetherBlocks.TREASURE_DOORWAY_ANGELIC_STONE.get(), AetherBlocks.ANGELIC_STONE.get());
        this.itemTreasureDoorwayDungeonBlock(AetherBlocks.TREASURE_DOORWAY_LIGHT_ANGELIC_STONE.get(), AetherBlocks.LIGHT_ANGELIC_STONE.get());
        this.itemTreasureDoorwayDungeonBlock(AetherBlocks.TREASURE_DOORWAY_HELLFIRE_STONE.get(), AetherBlocks.HELLFIRE_STONE.get());
        this.itemTreasureDoorwayDungeonBlock(AetherBlocks.TREASURE_DOORWAY_LIGHT_HELLFIRE_STONE.get(), AetherBlocks.LIGHT_HELLFIRE_STONE.get());

        this.chestItem(AetherBlocks.CHEST_MIMIC.get(), this.mcLoc("normal"));
        this.chestItem(AetherBlocks.TREASURE_CHEST.get(), this.modLoc("treasure_chest"));

        this.itemBlock(AetherBlocks.PILLAR.get());
        this.itemBlock(AetherBlocks.PILLAR_TOP.get());

        this.itemBlock(AetherBlocks.PRESENT.get());

        this.itemFence(AetherBlocks.SKYROOT_FENCE.get(), AetherBlocks.SKYROOT_PLANKS.get(), "construction/");
        this.itemBlock(AetherBlocks.SKYROOT_FENCE_GATE.get());
        this.item(AetherBlocks.SKYROOT_DOOR.get().asItem(), "miscellaneous/");
        this.itemBlock(AetherBlocks.SKYROOT_TRAPDOOR.get(), "_bottom");
        this.itemButton(AetherBlocks.SKYROOT_BUTTON.get(), AetherBlocks.SKYROOT_PLANKS.get(), "construction/");
        this.itemBlock(AetherBlocks.SKYROOT_PRESSURE_PLATE.get());

        this.itemButton(AetherBlocks.HOLYSTONE_BUTTON.get(), AetherBlocks.HOLYSTONE.get(), "natural/");
        this.itemBlock(AetherBlocks.HOLYSTONE_PRESSURE_PLATE.get());

        this.itemWallBlock(AetherBlocks.CARVED_WALL.get(), AetherBlocks.CARVED_STONE.get(), "dungeon/");
        this.itemWallBlock(AetherBlocks.ANGELIC_WALL.get(), AetherBlocks.ANGELIC_STONE.get(), "dungeon/");
        this.itemWallBlock(AetherBlocks.HELLFIRE_WALL.get(), AetherBlocks.HELLFIRE_STONE.get(), "dungeon/");
        this.itemWallBlock(AetherBlocks.HOLYSTONE_WALL.get(), AetherBlocks.HOLYSTONE.get(), "natural/");
        this.itemWallBlock(AetherBlocks.MOSSY_HOLYSTONE_WALL.get(), AetherBlocks.MOSSY_HOLYSTONE.get(), "natural/");
        this.itemWallBlock(AetherBlocks.ICESTONE_WALL.get(), AetherBlocks.ICESTONE.get(), "natural/");
        this.itemWallBlock(AetherBlocks.HOLYSTONE_BRICK_WALL.get(), AetherBlocks.HOLYSTONE_BRICKS.get(), "construction/");
        this.translucentItemWallBlock(AetherBlocks.AEROGEL_WALL.get(), AetherBlocks.AEROGEL.get(), "construction/");

        this.itemBlock(AetherBlocks.SKYROOT_STAIRS.get());
        this.itemBlock(AetherBlocks.CARVED_STAIRS.get());
        this.itemBlock(AetherBlocks.ANGELIC_STAIRS.get());
        this.itemBlock(AetherBlocks.HELLFIRE_STAIRS.get());
        this.itemBlock(AetherBlocks.HOLYSTONE_STAIRS.get());
        this.itemBlock(AetherBlocks.MOSSY_HOLYSTONE_STAIRS.get());
        this.itemBlock(AetherBlocks.ICESTONE_STAIRS.get());
        this.itemBlock(AetherBlocks.HOLYSTONE_BRICK_STAIRS.get());
        this.itemBlock(AetherBlocks.AEROGEL_STAIRS.get());

        this.itemBlock(AetherBlocks.SKYROOT_SLAB.get());
        this.itemBlock(AetherBlocks.CARVED_SLAB.get());
        this.itemBlock(AetherBlocks.ANGELIC_SLAB.get());
        this.itemBlock(AetherBlocks.HELLFIRE_SLAB.get());
        this.itemBlock(AetherBlocks.HOLYSTONE_SLAB.get());
        this.itemBlock(AetherBlocks.MOSSY_HOLYSTONE_SLAB.get());
        this.itemBlock(AetherBlocks.ICESTONE_SLAB.get());
        this.itemBlock(AetherBlocks.HOLYSTONE_BRICK_SLAB.get());
        this.itemBlock(AetherBlocks.AEROGEL_SLAB.get());

        this.itemBlock(AetherBlocks.SUN_ALTAR.get());

        this.itemBlock(AetherBlocks.SKYROOT_BOOKSHELF.get());

        this.bedItem(AetherBlocks.SKYROOT_BED.get(), AetherBlocks.SKYROOT_PLANKS.get());

        this.lookalikeBlock(AetherBlocks.FROSTED_ICE.get(), this.modLoc("block/frosted_ice_0"));
        this.lookalikeBlock(AetherBlocks.UNSTABLE_OBSIDIAN.get(), this.modLoc("block/unstable_obsidian_0"));
        this.lookalikeBlock(AetherBlocks.AETHER_PORTAL.get(), this.modLoc("block/aether_portal_ns"));
        this.lookalikeBlock(AetherBlocks.SKYROOT_WALL_SIGN.get(), this.modLoc("item/skyroot_sign"));
        this.lookalikeBlock(AetherBlocks.SKYROOT_WALL_HANGING_SIGN.get(), this.modLoc("item/skyroot_hanging_sign"));
    }

    // ---------------------------------------------------------------------
    // Block models and block states
    // ---------------------------------------------------------------------

    private String name(Block block) {
        return BuiltInRegistries.BLOCK.getKey(block).getPath();
    }

    private ResourceLocation texture(String location, String name) {
        return this.modLoc("block/" + location + name);
    }

    private ResourceLocation texture(String location, String name, String suffix) {
        return this.modLoc("block/" + location + name + suffix);
    }

    private String blockModel(String path) {
        return this.modLoc("block/" + path).toString();
    }

    private static JsonObject modelJson(String parent, String renderType, Map<String, String> textures) {
        JsonObject json = new JsonObject();
        if (parent != null) {
            json.addProperty("parent", parent);
        }
        if (renderType != null) {
            json.addProperty("render_type", renderType);
        }
        if (!textures.isEmpty()) {
            JsonObject tex = new JsonObject();
            textures.forEach(tex::addProperty);
            json.add("textures", tex);
        }
        return json;
    }

    private static Map<String, String> textures(String... values) {
        Map<String, String> map = new LinkedHashMap<>();
        for (int i = 0; i + 1 < values.length; i += 2) {
            map.put(values[i], values[i + 1]);
        }
        return map;
    }

    private static JsonObject variant(String model, Integer x, Integer y, Boolean uvLock) {
        JsonObject json = new JsonObject();
        json.addProperty("model", model);
        if (x != null && x != 0) {
            json.addProperty("x", x);
        }
        if (y != null && y != 0) {
            json.addProperty("y", y);
        }
        if (uvLock != null && uvLock) {
            json.addProperty("uvlock", true);
        }
        return json;
    }

    private static JsonObject variant(String model) {
        return variant(model, null, null, null);
    }

    private static JsonArray rotations(String model) {
        JsonArray array = new JsonArray();
        array.add(variant(model));
        array.add(variant(model, null, 90, null));
        array.add(variant(model, null, 180, null));
        array.add(variant(model, null, 270, null));
        return array;
    }

    private void singleState(Block block, String model) {
        JsonObject variants = new JsonObject();
        variants.add("", variant(model));
        JsonObject root = new JsonObject();
        root.add("variants", variants);
        this.saveBlockState(block, root);
    }

    private void saveStates(Block block, JsonObject variants) {
        JsonObject root = new JsonObject();
        root.add("variants", variants);
        this.saveBlockState(block, root);
    }

    private void axisState(Block block, String vertical, String horizontal) {
        JsonObject variants = new JsonObject();
        variants.add("axis=x", variant(horizontal, 90, 90, null));
        variants.add("axis=y", variant(vertical));
        variants.add("axis=z", variant(horizontal, 90, null, null));
        this.saveStates(block, variants);
    }

    private void portal(Block block) {
        this.saveModel("block/aether_portal_ns", modelJson("minecraft:block/nether_portal_ns", "minecraft:translucent", textures("particle", this.modLoc("block/miscellaneous/aether_portal").toString(), "portal", this.modLoc("block/miscellaneous/aether_portal").toString())));
        this.saveModel("block/aether_portal_ew", modelJson("minecraft:block/nether_portal_ew", "minecraft:translucent", textures("particle", this.modLoc("block/miscellaneous/aether_portal").toString(), "portal", this.modLoc("block/miscellaneous/aether_portal").toString())));
        JsonObject variants = new JsonObject();
        variants.add("axis=x", variant(this.blockModel("aether_portal_ns")));
        variants.add("axis=z", variant(this.blockModel("aether_portal_ew")));
        this.saveStates(block, variants);
    }

    private void grass(Block block, Block dirtBlock) {
        this.grassBlock(block, block, dirtBlock);
    }

    private void enchantedGrass(Block block, Block grassBlock, Block dirtBlock) {
        this.grassBlock(block, grassBlock, dirtBlock);
    }

    private void grassBlock(Block baseBlock, Block blockForSnow, Block blockForDirt) {
        String grassName = this.name(baseBlock);
        String grassModel = this.blockModel(grassName);
        this.saveModel("block/" + grassName, modelJson("minecraft:block/cube_bottom_top", null, textures(
                "bottom", this.texture("natural/", this.name(blockForDirt)).toString(),
                "side", this.texture("natural/", grassName, "_side").toString(),
                "top", this.texture("natural/", grassName, "_top").toString())));
        String snowModelName = grassName + "_snow";
        String snowModel = this.blockModel(snowModelName);
        this.saveModel("block/" + snowModelName, modelJson("minecraft:block/cube_bottom_top", null, textures(
                "bottom", this.texture("natural/", this.name(blockForDirt)).toString(),
                "side", this.texture("natural/", this.name(blockForSnow), "_snow").toString(),
                "top", this.texture("natural/", grassName, "_top").toString())));
        JsonObject variants = new JsonObject();
        variants.add("snowy=false", rotations(grassModel));
        variants.add("snowy=true", rotations(snowModel));
        this.saveStates(baseBlock, variants);
    }

    private void randomBlockDoubleDrops(Block block, String location) {
        String name = this.name(block);
        this.saveModel("block/" + name, modelJson("minecraft:block/cube_all", null, textures("all", this.texture(location, name).toString())));
        JsonObject variants = new JsonObject();
        variants.add("", rotations(this.blockModel(name)));
        this.saveStates(block, variants);
    }

    private void blockDoubleDrops(Block block, String location) {
        String name = this.name(block);
        this.saveModel("block/" + name, modelJson("minecraft:block/cube_all", null, textures("all", this.texture(location, name).toString())));
        this.singleState(block, this.blockModel(name));
    }

    private void block(Block block, String location) {
        String name = this.name(block);
        this.saveModel("block/" + name, modelJson("minecraft:block/cube_all", null, textures("all", this.texture(location, name).toString())));
        this.singleState(block, this.blockModel(name));
    }

    private void translucentBlock(Block block, String location) {
        String name = this.name(block);
        this.saveModel("block/" + name, modelJson("minecraft:block/cube_all", "minecraft:translucent", textures("all", this.texture(location, name).toString())));
        this.singleState(block, this.blockModel(name));
    }

    private void farmland(Block block, Block dirtBlock) {
        String name = this.name(block);
        this.saveModel("block/" + name, modelJson("minecraft:block/template_farmland", null, textures(
                "dirt", this.texture("natural/", this.name(dirtBlock)).toString(),
                "top", this.modLoc("block/construction/" + name).toString())));
        this.saveModel("block/" + name + "_moist", modelJson("minecraft:block/template_farmland", null, textures(
                "dirt", this.texture("natural/", this.name(dirtBlock)).toString(),
                "top", this.modLoc("block/construction/" + name + "_moist").toString())));
        JsonObject variants = new JsonObject();
        for (int i = 0; i <= 7; i++) {
            variants.add("moisture=" + i, variant(this.blockModel(i < 7 ? name : name + "_moist")));
        }
        this.saveStates(block, variants);
    }

    private void dirtPath(Block block, Block dirtBlock) {
        String name = this.name(block);
        this.saveModel("block/" + name, modelJson("minecraft:block/dirt_path", null, textures(
                "bottom", this.texture("natural/", this.name(dirtBlock)).toString(),
                "particle", this.texture("natural/", this.name(dirtBlock)).toString(),
                "side", this.modLoc("block/construction/" + name + "_side").toString(),
                "top", this.modLoc("block/construction/" + name + "_top").toString())));
        JsonObject variants = new JsonObject();
        variants.add("", rotations(this.blockModel(name)));
        this.saveStates(block, variants);
    }

    private void aercloudAll(Block block, String location) {
        String name = this.name(block);
        String tex = this.texture(location, name).toString();
        Map<String, String> textureMap = new LinkedHashMap<>();
        for (String key : List.of("up_inside", "up_outside", "down_outside", "down_inside", "north_outside", "north_inside", "south_inside", "south_outside", "west_outside", "west_inside", "east_inside", "east_outside", "particle")) {
            textureMap.put(key, tex);
        }
        JsonObject json = new JsonObject();
        json.addProperty("parent", "minecraft:block/block");
        json.addProperty("render_type", "minecraft:translucent");
        JsonObject texObj = new JsonObject();
        textureMap.forEach(texObj::addProperty);
        json.add("textures", texObj);
        JsonArray elements = new JsonArray();
        elements.add(element(new float[]{0, 15.998F, 0}, new float[]{16, 16, 16}, faces(
                face("down", "#up_inside", new float[]{0, 16, 16, 0}, "up"),
                face("up", "#up_outside", null, "up"))));
        elements.add(element(new float[]{0, 0, 0}, new float[]{16, 0.002F, 16}, faces(
                face("down", "#down_outside", null, "down"),
                face("up", "#down_inside", new float[]{0, 16, 16, 0}, "down"))));
        elements.add(element(new float[]{0, 0, 0}, new float[]{16, 16, 0.002F}, faces(
                face("north", "#north_outside", null, "north"),
                face("south", "#north_inside", new float[]{16, 0, 0, 16}, "north"))));
        elements.add(element(new float[]{0, 0, 15.998F}, new float[]{16, 16, 16}, faces(
                face("north", "#south_inside", new float[]{16, 0, 0, 16}, "south"),
                face("south", "#south_outside", null, "south"))));
        elements.add(element(new float[]{0, 0, 0}, new float[]{0.002F, 16, 16}, faces(
                face("west", "#west_outside", null, "west"),
                face("east", "#west_inside", new float[]{16, 0, 0, 16}, "west"))));
        elements.add(element(new float[]{15.998F, 0, 0}, new float[]{16, 16, 16}, faces(
                face("west", "#east_inside", new float[]{16, 0, 0, 16}, "east"),
                face("east", "#east_outside", null, "east"))));
        json.add("elements", elements);
        this.saveModel("block/" + name, json);
        this.singleState(block, this.blockModel(name));
    }

    private void log(Block block) {
        this.logLike(block, this.name(block), this.name(block));
    }

    private void enchantedLog(Block block, Block baseBlock) {
        this.logLike(block, this.name(block), this.name(baseBlock));
    }

    private void logLike(Block block, String sideName, String endName) {
        String name = this.name(block);
        Map<String, String> textureMap = textures(
                "end", this.texture("natural/", endName, "_top").toString(),
                "side", this.texture("natural/", sideName).toString());
        this.saveModel("block/" + name, modelJson("minecraft:block/cube_column", null, textureMap));
        this.saveModel("block/" + name + "_horizontal", modelJson("minecraft:block/cube_column_horizontal", null, textureMap));
        this.axisState(block, this.blockModel(name), this.blockModel(name + "_horizontal"));
    }

    private void wood(Block block, Block baseLog) {
        String name = this.name(block);
        String baseName = this.name(baseLog);
        Map<String, String> textureMap = textures(
                "end", this.texture("natural/", baseName).toString(),
                "side", this.texture("natural/", baseName).toString());
        this.saveModel("block/" + name, modelJson("minecraft:block/cube_column", null, textureMap));
        this.saveModel("block/" + name + "_horizontal", modelJson("minecraft:block/cube_column_horizontal", null, textureMap));
        this.axisState(block, this.blockModel(name), this.blockModel(name + "_horizontal"));
    }

    private void pane(Block block, Block baseBlock, String location) {
        String name = this.name(block);
        String baseName = this.name(baseBlock);
        String pane = this.texture(location, baseName).toString();
        String edge = this.texture(location, baseName, "_pane_top").toString();
        Map<String, String> textureMap = textures("edge", edge, "pane", pane);
        for (String suffix : List.of("post", "side", "side_alt", "noside", "noside_alt")) {
            String parent = "minecraft:block/template_glass_pane_" + suffix;
            this.saveModel("block/" + name + "_" + suffix, modelJson(parent, "minecraft:translucent", textureMap));
        }
        JsonArray multipart = new JsonArray();
        multipart.add(multipartEntry(variant(this.blockModel(name + "_post")), null));
        multipart.add(multipartEntry(variant(this.blockModel(name + "_side")), singleCondition("north", "true")));
        multipart.add(multipartEntry(variant(this.blockModel(name + "_noside")), singleCondition("north", "false")));
        multipart.add(multipartEntry(variant(this.blockModel(name + "_side_alt")), singleCondition("south", "true")));
        multipart.add(multipartEntry(variant(this.blockModel(name + "_noside_alt"), null, 90, null), singleCondition("south", "false")));
        multipart.add(multipartEntry(variant(this.blockModel(name + "_side_alt"), null, 90, null), singleCondition("west", "true")));
        multipart.add(multipartEntry(variant(this.blockModel(name + "_noside"), null, 270, null), singleCondition("west", "false")));
        multipart.add(multipartEntry(variant(this.blockModel(name + "_side"), null, 90, null), singleCondition("east", "true")));
        multipart.add(multipartEntry(variant(this.blockModel(name + "_noside_alt")), singleCondition("east", "false")));
        JsonObject root = new JsonObject();
        root.add("multipart", multipart);
        this.saveBlockState(block, root);
    }

    private static JsonObject singleCondition(String property, String value) {
        JsonObject when = new JsonObject();
        when.addProperty(property, value);
        return when;
    }

    private static JsonObject multipartEntry(JsonObject apply, JsonObject when) {
        JsonObject entry = new JsonObject();
        entry.add("apply", apply);
        if (when != null) {
            entry.add("when", when);
        }
        return entry;
    }

    private void altar(Block block) {
        String name = this.name(block);
        this.saveModel("block/" + name, modelJson("minecraft:block/cube_bottom_top", null, textures(
                "bottom", this.texture("utility/", name, "_bottom").toString(),
                "side", this.texture("utility/", name, "_side").toString(),
                "top", this.texture("utility/", name, "_bottom").toString())));
        this.singleState(block, this.blockModel(name));
    }

    private void freezer(Block block) {
        this.utility(block);
    }

    private void incubator(Block block) {
        this.utility(block);
    }

    private void utility(Block block) {
        String name = this.name(block);
        this.saveModel("block/" + name, modelJson("minecraft:block/cube_bottom_top", null, textures(
                "bottom", this.texture("utility/", "altar", "_bottom").toString(),
                "side", this.texture("utility/", name, "_side").toString(),
                "top", this.texture("utility/", name, "_top").toString())));
        this.singleState(block, this.blockModel(name));
    }

    private void torchBlock(Block block, Block wallBlock) {
        String name = this.name(block);
        String wallName = this.name(wallBlock);
        String tex = this.texture("utility/", name).toString();
        this.saveModel("block/" + name, modelJson("minecraft:block/template_torch", "minecraft:cutout", textures("torch", tex)));
        this.saveModel("block/" + wallName, modelJson("minecraft:block/template_torch_wall", "minecraft:cutout", textures("torch", tex)));
        this.singleState(block, this.blockModel(name));
        JsonObject variants = new JsonObject();
        variants.add("facing=east", variant(this.blockModel(wallName)));
        variants.add("facing=north", variant(this.blockModel(wallName), null, 270, null));
        variants.add("facing=south", variant(this.blockModel(wallName), null, 90, null));
        variants.add("facing=west", variant(this.blockModel(wallName), null, 180, null));
        this.saveStates(wallBlock, variants);
    }

    private void signBlock(Block sign, Block wallSign, ResourceLocation texture) {
        String name = this.name(sign);
        this.saveModel("block/" + name, modelJson(null, null, textures("particle", texture.toString())));
        this.singleState(sign, this.blockModel(name));
        this.singleState(wallSign, this.blockModel(name));
    }

    private void hangingSignBlock(Block sign, Block wallSign, ResourceLocation texture) {
        String name = this.name(sign);
        this.saveModel("block/" + name, modelJson(null, null, textures("particle", texture.toString())));
        this.singleState(sign, this.blockModel(name));
        this.singleState(wallSign, this.blockModel(name));
    }

    private void crossBlock(Block block, String location) {
        String name = this.name(block);
        this.saveModel("block/" + name, modelJson("minecraft:block/cross", "minecraft:cutout", textures("cross", this.texture(location, name).toString())));
        this.singleState(block, this.blockModel(name));
    }

    private void crossBlockDoubleDrops(Block block, String location) {
        String name = this.name(block);
        this.saveModel("block/" + name, modelJson("minecraft:block/cross", "minecraft:cutout", textures("cross", this.texture(location, name).toString())));
        JsonObject variants = new JsonObject();
        variants.add("double_drops=false", variant(this.blockModel(name)));
        variants.add("double_drops=true", variant(this.blockModel(name)));
        this.saveStates(block, variants);
    }

    private void pottedPlant(Block potted, Block plant) {
        String name = this.name(potted);
        this.saveModel("block/" + name, modelJson("minecraft:block/flower_pot_cross", "minecraft:cutout", textures("plant", this.modLoc("block/natural/" + this.name(plant)).toString())));
        this.singleState(potted, this.blockModel(name));
    }

    private void berryBush(Block block, Block stem) {
        String name = this.name(block);
        String bush = this.texture("natural/", name).toString();
        String stemTex = this.texture("natural/", this.name(stem)).toString();
        JsonObject json = new JsonObject();
        json.addProperty("parent", "minecraft:block/block");
        json.addProperty("render_type", "minecraft:cutout");
        JsonObject tex = new JsonObject();
        tex.addProperty("bush", bush);
        tex.addProperty("particle", bush);
        tex.addProperty("stem", stemTex);
        json.add("textures", tex);
        JsonArray elements = new JsonArray();
        JsonObject allFaces = new JsonObject();
        for (String dir : List.of("down", "east", "north", "south", "up", "west")) {
            allFaces.add(dir, faceSimple("#bush"));
        }
        elements.add(element(new float[]{0, 0, 0}, new float[]{16, 16, 16}, allFaces));
        elements.add(elementWithRotation(new float[]{0.8F, 0, 8}, new float[]{15.2F, 16, 8}, faces(
                faceSimple("north", "#stem"), faceSimple("south", "#stem")),
                rotation(45.0F, "y", 8, 8, 8, true)));
        elements.add(elementWithRotation(new float[]{8, 0, 0.8F}, new float[]{8, 16, 15.2F}, faces(
                faceSimple("east", "#stem"), faceSimple("west", "#stem")),
                rotation(45.0F, "y", 8, 8, 8, true)));
        json.add("elements", elements);
        this.saveModel("block/" + name, json);
        this.singleState(block, this.blockModel(name));
    }

    private void pottedStem(Block block, String location) {
        String name = this.name(block);
        this.saveModel("block/" + name, this.pottedModel(this.texture(location, name).toString(), null, name));
        this.singleState(block, this.blockModel(name));
    }

    private void pottedBush(Block bush, Block stem, String location) {
        String name = this.name(bush);
        this.saveModel("block/" + name, this.pottedModel(this.texture(location, this.name(stem)).toString(), this.texture(location, name).toString(), name));
        this.singleState(bush, this.blockModel(name));
    }

    private JsonObject pottedModel(String stemTexture, String bushTexture, String modelName) {
        JsonObject json = new JsonObject();
        json.addProperty("parent", "minecraft:block/block");
        json.addProperty("render_type", "minecraft:cutout");
        JsonObject tex = new JsonObject();
        tex.addProperty("dirt", "minecraft:block/dirt");
        tex.addProperty("flowerpot", "minecraft:block/flower_pot");
        tex.addProperty("particle", "minecraft:block/flower_pot");
        tex.addProperty("stem", stemTexture);
        if (bushTexture != null) {
            tex.addProperty("bush", bushTexture);
        }
        json.add("textures", tex);
        JsonArray elements = new JsonArray();
        elements.add(element(new float[]{5, 0, 5}, new float[]{6, 6, 11}, potFaces(true, "down", "east", "north", "south", "up", "west")));
        elements.add(element(new float[]{10, 0, 5}, new float[]{11, 6, 11}, potFaces(true, "down", "east", "north", "south", "up", "west")));
        elements.add(element(new float[]{6, 0, 5}, new float[]{10, 6, 6}, potFaces(true, "down", "north", "south", "up")));
        elements.add(element(new float[]{6, 0, 10}, new float[]{10, 6, 11}, potFaces(true, "down", "north", "south", "up")));
        JsonObject dirtElement = new JsonObject();
        JsonArray dirtFrom = numbers(6, 0, 6);
        JsonArray dirtTo = numbers(10, 4, 10);
        dirtElement.add("from", dirtFrom);
        dirtElement.add("to", dirtTo);
        JsonObject dirtFaces = new JsonObject();
        dirtFaces.add("down", face("down", "#flowerpot", new float[]{6.0F, 12.0F, 10.0F, 16.0F}, "down"));
        dirtFaces.add("up", faceSimple("up", "#dirt"));
        dirtElement.add("faces", dirtFaces);
        elements.add(dirtElement);
        JsonObject rot = rotation(45.0F, "y", 8, 8, 8, false);
        elements.add(elementWithRotation(new float[]{7, 4, 8}, new float[]{9, 6, 8}, faces(
                face("north", "#stem", new float[]{7.0F, 14.0F, 9.0F, 16.0F}, null),
                face("south", "#stem", new float[]{7.0F, 14.0F, 9.0F, 16.0F}, null)), rot));
        elements.add(elementWithRotation(new float[]{1, 6, 8}, new float[]{15, 16, 8}, faces(
                face("north", "#stem", new float[]{1.0F, 4.0F, 15.0F, 14.0F}, null),
                face("south", "#stem", new float[]{1.0F, 4.0F, 15.0F, 14.0F}, null)), rot));
        elements.add(elementWithRotation(new float[]{8, 4, 7}, new float[]{8, 6, 9}, faces(
                face("east", "#stem", new float[]{7.0F, 14.0F, 9.0F, 16.0F}, null),
                face("west", "#stem", new float[]{7.0F, 14.0F, 9.0F, 16.0F}, null)), rot));
        elements.add(elementWithRotation(new float[]{8, 6, 1}, new float[]{8, 16, 15}, faces(
                face("east", "#stem", new float[]{1.0F, 4.0F, 15.0F, 14.0F}, null),
                face("west", "#stem", new float[]{1.0F, 4.0F, 15.0F, 14.0F}, null)), rot));
        if (bushTexture != null) {
            JsonObject bushFaces = new JsonObject();
            bushFaces.add("down", faceSimple("down", "#bush"));
            for (String dir : List.of("east", "north", "south", "west")) {
                bushFaces.add(dir, face(dir, "#bush", new float[]{3.0F, 3.0F, 13.0F, 13.0F}, null));
            }
            bushFaces.add("up", faceSimple("up", "#bush"));
            elements.add(element(new float[]{3, 6, 3}, new float[]{13, 16, 13}, bushFaces));
        }
        json.add("elements", elements);
        return json;
    }

    private static JsonObject potFaces(boolean cullDown, String... directions) {
        JsonObject faces = new JsonObject();
        for (String dir : directions) {
            JsonObject f = new JsonObject();
            f.addProperty("texture", "#flowerpot");
            if (cullDown && dir.equals("down")) {
                f.addProperty("cullface", "down");
            }
            faces.add(dir, f);
        }
        return faces;
    }

    private void dungeonBlock(Block block, Block baseBlock) {
        this.singleState(block, this.blockModel(this.name(baseBlock)));
    }

    private void invisibleBlock(Block block, Block baseBlock) {
        String name = this.name(block);
        JsonObject invisible = new JsonObject();
        invisible.add("textures", texturesMap("particle", this.texture("dungeon/", this.name(baseBlock)).toString()));
        this.saveModel("block/" + name, invisible);
        JsonObject variants = new JsonObject();
        variants.add("invisible=false", variant(this.blockModel(this.name(baseBlock))));
        variants.add("invisible=true", variant(this.blockModel(name)));
        this.saveStates(block, variants);
    }

    private void chestMimic(Block block, Block dummyBlock) {
        String name = this.name(block);
        this.saveModel("block/" + name, modelJson(null, null, textures("particle", "minecraft:block/" + this.name(dummyBlock))));
        this.horizontalFacingState(block, this.blockModel(name));
    }

    private void treasureChest(Block block, Block dummyBlock) {
        String name = this.name(block);
        this.saveModel("block/" + name, modelJson(null, null, textures("particle", this.texture("dungeon/", this.name(dummyBlock)).toString())));
        this.horizontalFacingState(block, this.blockModel(name));
    }

    private void horizontalFacingState(Block block, String model) {
        JsonObject variants = new JsonObject();
        for (String facing : List.of("east", "north", "south", "west")) {
            variants.add("facing=" + facing, variant(model));
        }
        this.saveStates(block, variants);
    }

    private void pillar(Block block) {
        String name = this.name(block);
        Map<String, String> textureMap = textures(
                "end", this.texture("dungeon/", name, "_top").toString(),
                "side", this.texture("dungeon/", name, "_side").toString());
        this.saveModel("block/" + name, modelJson("minecraft:block/cube_column", null, textureMap));
        this.saveModel("block/" + name + "_horizontal", modelJson("minecraft:block/cube_column_horizontal", null, textureMap));
        this.axisState(block, this.blockModel(name), this.blockModel(name + "_horizontal"));
    }

    private void pillarTop(Block block) {
        String name = this.name(block);
        String side = this.texture("dungeon/", "pillar_carved").toString();
        String end = this.texture("dungeon/", name).toString();
        Map<String, String> textureMap = textures("end", end, "side", side);
        this.saveModel("block/" + name, modelJson("minecraft:block/cube_column", null, textureMap));
        this.saveModel("block/" + name + "_horizontal", modelJson("minecraft:block/cube_column_horizontal", null, textureMap));
        JsonObject variants = new JsonObject();
        variants.add("facing=down", variant(this.blockModel(name), 180, null, null));
        variants.add("facing=east", variant(this.blockModel(name + "_horizontal"), 90, 90, null));
        variants.add("facing=north", variant(this.blockModel(name + "_horizontal"), 90, null, null));
        variants.add("facing=south", variant(this.blockModel(name + "_horizontal"), 90, 180, null));
        variants.add("facing=up", variant(this.blockModel(name)));
        variants.add("facing=west", variant(this.blockModel(name + "_horizontal"), 90, 270, null));
        this.saveStates(block, variants);
    }

    private void present(Block block) {
        String name = this.name(block);
        this.saveModel("block/" + name, modelJson("minecraft:block/cube_bottom_top", null, textures(
                "bottom", this.texture("miscellaneous/", name, "_top").toString(),
                "side", this.texture("miscellaneous/", name, "_side").toString(),
                "top", this.texture("miscellaneous/", name, "_top").toString())));
        this.singleState(block, this.blockModel(name));
    }

    private void sunAltar(Block block) {
        String name = this.name(block);
        this.saveModel("block/" + name, modelJson("minecraft:block/cube_bottom_top", null, textures(
                "bottom", this.texture("dungeon/", "hellfire_stone").toString(),
                "side", this.texture("utility/", name, "_side").toString(),
                "top", this.texture("utility/", name, "_top").toString())));
        this.singleState(block, this.blockModel(name));
    }

    private void bed(Block block, Block dummyBlock) {
        String name = this.name(block);
        this.saveModel("block/" + name, modelJson(null, null, textures("particle", this.texture("construction/", this.name(dummyBlock)).toString())));
        this.singleState(block, this.blockModel(name));
    }

    private void frostedIce(Block block, Block baseBlock) {
        String name = this.name(block);
        for (int age = 0; age <= 3; age++) {
            this.saveModel("block/" + name + "_" + age, modelJson("minecraft:block/cube_all", "minecraft:translucent", textures("all", "minecraft:block/" + this.name(baseBlock) + "_" + age)));
        }
        JsonObject variants = new JsonObject();
        for (int age = 0; age <= 3; age++) {
            variants.add("age=" + age, variant(this.blockModel(name + "_" + age)));
        }
        this.saveStates(block, variants);
    }

    private void unstableObsidian(Block block) {
        String name = this.name(block);
        for (int age = 0; age <= 3; age++) {
            this.saveModel("block/" + name + "_" + age, modelJson("minecraft:block/cube_all", null, textures("all", this.texture("miscellaneous/", name + "_" + age).toString())));
        }
        JsonObject variants = new JsonObject();
        for (int age = 0; age <= 3; age++) {
            variants.add("age=" + age, variant(this.blockModel(name + "_" + age)));
        }
        this.saveStates(block, variants);
    }

    private void bookshelf(Block block, Block planks) {
        String name = this.name(block);
        this.saveModel("block/" + name, modelJson("minecraft:block/cube_column", null, textures(
                "end", this.texture("construction/", this.name(planks)).toString(),
                "side", this.texture("construction/", name).toString())));
        this.singleState(block, this.blockModel(name));
    }

    private void fence(Block block, Block baseBlock, String location) {
        String name = this.name(block);
        String tex = this.texture(location, this.name(baseBlock)).toString();
        this.saveModel("block/" + name + "_post", modelJson("minecraft:block/fence_post", null, textures("texture", tex)));
        this.saveModel("block/" + name + "_side", modelJson("minecraft:block/fence_side", null, textures("texture", tex)));
        this.blockModels.blockStateOutput.accept(BlockModelGenerators.createFence(block, this.modLoc("block/" + name + "_post"), this.modLoc("block/" + name + "_side")));
    }

    private void fenceGateBlock(Block block, Block baseBlock, String location) {
        String name = this.name(block);
        String tex = this.texture(location, this.name(baseBlock)).toString();
        Map<String, String> textureMap = textures("texture", tex);
        this.saveModel("block/" + name, modelJson("minecraft:block/template_fence_gate", null, textureMap));
        this.saveModel("block/" + name + "_open", modelJson("minecraft:block/template_fence_gate_open", null, textureMap));
        this.saveModel("block/" + name + "_wall", modelJson("minecraft:block/template_fence_gate_wall", null, textureMap));
        this.saveModel("block/" + name + "_wall_open", modelJson("minecraft:block/template_fence_gate_wall_open", null, textureMap));
        this.blockModels.blockStateOutput.accept(BlockModelGenerators.createFenceGate(block,
                this.modLoc("block/" + name + "_open"), this.modLoc("block/" + name),
                this.modLoc("block/" + name + "_wall_open"), this.modLoc("block/" + name + "_wall"), true));
    }

    private void doorBlock(Block block, ResourceLocation bottomTexture, ResourceLocation topTexture) {
        String name = this.name(block);
        Map<String, String> textureMap = textures("bottom", bottomTexture.toString(), "top", topTexture.toString());
        for (String suffix : List.of("bottom_left", "bottom_left_open", "bottom_right", "bottom_right_open", "top_left", "top_left_open", "top_right", "top_right_open")) {
            this.saveModel("block/" + name + "_" + suffix, modelJson("minecraft:block/door_" + suffix, "minecraft:cutout", textureMap));
        }
        BlockStateGenerator generator = BlockModelGenerators.createDoor(block,
                this.modLoc("block/" + name + "_bottom_left"), this.modLoc("block/" + name + "_bottom_left_open"),
                this.modLoc("block/" + name + "_bottom_right"), this.modLoc("block/" + name + "_bottom_right_open"),
                this.modLoc("block/" + name + "_top_left"), this.modLoc("block/" + name + "_top_left_open"),
                this.modLoc("block/" + name + "_top_right"), this.modLoc("block/" + name + "_top_right_open"));
        this.blockModels.blockStateOutput.accept(generator);
    }

    private void trapdoorBlock(Block block, ResourceLocation texture) {
        String name = this.name(block);
        Map<String, String> textureMap = textures("texture", texture.toString());
        for (String suffix : List.of("bottom", "top", "open")) {
            this.saveModel("block/" + name + "_" + suffix, modelJson("minecraft:block/template_trapdoor_" + suffix, "minecraft:cutout", textureMap));
        }
        this.blockModels.blockStateOutput.accept(BlockModelGenerators.createTrapdoor(block,
                this.modLoc("block/" + name + "_top"), this.modLoc("block/" + name + "_bottom"), this.modLoc("block/" + name + "_open")));
    }

    private void buttonBlock(Block block, ResourceLocation texture) {
        String name = this.name(block);
        Map<String, String> textureMap = textures("texture", texture.toString());
        this.saveModel("block/" + name, modelJson("minecraft:block/button", null, textureMap));
        this.saveModel("block/" + name + "_pressed", modelJson("minecraft:block/button_pressed", null, textureMap));
        this.blockModels.blockStateOutput.accept(BlockModelGenerators.createButton(block, this.modLoc("block/" + name), this.modLoc("block/" + name + "_pressed")));
    }

    private void pressurePlateBlock(Block block, ResourceLocation texture) {
        String name = this.name(block);
        Map<String, String> textureMap = textures("texture", texture.toString());
        this.saveModel("block/" + name, modelJson("minecraft:block/pressure_plate_up", null, textureMap));
        this.saveModel("block/" + name + "_down", modelJson("minecraft:block/pressure_plate_down", null, textureMap));
        this.blockModels.blockStateOutput.accept(BlockModelGenerators.createPressurePlate(block, this.modLoc("block/" + name), this.modLoc("block/" + name + "_down")));
    }

    private void wallBlock(Block block, Block baseBlock, String location) {
        this.wallBlock(block, baseBlock, location, null);
    }

    private void translucentWall(Block block, Block baseBlock, String location) {
        this.wallBlock(block, baseBlock, location, "minecraft:translucent");
    }

    private void wallBlock(Block block, Block baseBlock, String location, String renderType) {
        String name = this.name(block);
        String tex = this.texture(location, this.name(baseBlock)).toString();
        Map<String, String> textureMap = textures("wall", tex);
        this.saveModel("block/" + name + "_post", modelJson("minecraft:block/template_wall_post", renderType, textureMap));
        this.saveModel("block/" + name + "_side", modelJson("minecraft:block/template_wall_side", renderType, textureMap));
        this.saveModel("block/" + name + "_side_tall", modelJson("minecraft:block/template_wall_side_tall", renderType, textureMap));
        this.blockModels.blockStateOutput.accept(BlockModelGenerators.createWall(block,
                this.modLoc("block/" + name + "_post"), this.modLoc("block/" + name + "_side"), this.modLoc("block/" + name + "_side_tall")));
    }

    private void stairs(Block block, Block baseBlock, String location) {
        this.stairs(block, baseBlock, location, null);
    }

    private void translucentStairs(Block block, Block baseBlock, String location) {
        this.stairs(block, baseBlock, location, "minecraft:translucent");
    }

    private void stairs(Block block, Block baseBlock, String location, String renderType) {
        String name = this.name(block);
        String tex = this.texture(location, this.name(baseBlock)).toString();
        Map<String, String> textureMap = textures("bottom", tex, "side", tex, "top", tex);
        this.saveModel("block/" + name, modelJson("minecraft:block/stairs", renderType, textureMap));
        this.saveModel("block/" + name + "_inner", modelJson("minecraft:block/inner_stairs", renderType, textureMap));
        this.saveModel("block/" + name + "_outer", modelJson("minecraft:block/outer_stairs", renderType, textureMap));
        this.blockModels.blockStateOutput.accept(BlockModelGenerators.createStairs(block,
                this.modLoc("block/" + name + "_inner"), this.modLoc("block/" + name), this.modLoc("block/" + name + "_outer")));
    }

    private void slab(Block block, Block baseBlock, String location) {
        this.slab(block, baseBlock, location, null);
    }

    private void translucentSlab(Block block, Block baseBlock, String location) {
        this.slab(block, baseBlock, location, "minecraft:translucent");
    }

    private void slab(Block block, Block baseBlock, String location, String renderType) {
        String name = this.name(block);
        String tex = this.texture(location, this.name(baseBlock)).toString();
        Map<String, String> textureMap = textures("bottom", tex, "side", tex, "top", tex);
        this.saveModel("block/" + name, modelJson("minecraft:block/slab", renderType, textureMap));
        this.saveModel("block/" + name + "_top", modelJson("minecraft:block/slab_top", renderType, textureMap));
        this.blockModels.blockStateOutput.accept(BlockModelGenerators.createSlab(block,
                this.modLoc("block/" + name), this.modLoc("block/" + name + "_top"), this.modLoc("block/" + this.name(baseBlock))));
    }

    // ---------------------------------------------------------------------
    // JSON model helpers
    // ---------------------------------------------------------------------

    private static JsonArray numbers(float... values) {
        JsonArray array = new JsonArray();
        for (float value : values) {
            array.add(value);
        }
        return array;
    }

    private static JsonObject faces(JsonObject... faces) {
        JsonObject obj = new JsonObject();
        for (JsonObject face : faces) {
            obj.add(face.remove("direction").getAsString(), face);
        }
        return obj;
    }

    private static JsonObject faceSimple(String texture) {
        return faceSimple(null, texture);
    }

    private static JsonObject faceSimple(String direction, String texture) {
        JsonObject f = new JsonObject();
        if (direction != null) {
            f.addProperty("direction", direction);
        }
        f.addProperty("texture", texture);
        return f;
    }

    private static JsonObject face(String direction, String texture, float[] uv, String cullface) {
        JsonObject f = new JsonObject();
        f.addProperty("direction", direction);
        f.addProperty("texture", texture);
        if (uv != null) {
            f.add("uv", numbers(uv));
        }
        if (cullface != null) {
            f.addProperty("cullface", cullface);
        }
        return f;
    }

    private static JsonObject rotation(float angle, String axis, float originX, float originY, float originZ, boolean rescale) {
        JsonObject rot = new JsonObject();
        rot.addProperty("angle", angle);
        rot.addProperty("axis", axis);
        rot.add("origin", numbers(originX, originY, originZ));
        if (rescale) {
            rot.addProperty("rescale", true);
        }
        return rot;
    }

    private static JsonObject element(float[] from, float[] to, JsonObject faces) {
        return elementWithRotation(from, to, faces, null);
    }

    private static JsonObject elementWithRotation(float[] from, float[] to, JsonObject faces, JsonObject rotation) {
        JsonObject element = new JsonObject();
        element.add("from", numbers(from));
        element.add("to", numbers(to));
        element.add("faces", faces);
        if (rotation != null) {
            element.add("rotation", rotation);
        }
        return element;
    }

    // ---------------------------------------------------------------------
    // Item models and item model definitions
    // ---------------------------------------------------------------------

    private String itemName(Item item) {
        return BuiltInRegistries.ITEM.getKey(item).getPath();
    }

    private void saveItemModel(Item item, JsonObject json) {
        this.saveModel("item/" + this.itemName(item), json);
    }

    private void acceptItemModel(Item item, ItemModel.Unbaked model) {
        this.itemModels.itemModelOutput.accept(item, model);
    }

    private ResourceLocation itemLoc(Item item) {
        return this.modLoc("item/" + this.itemName(item));
    }

    private void flatModel(Item item, String parent, String location) {
        this.saveItemModel(item, modelJson(parent, null, textures("layer0", this.modLoc("item/" + location + this.itemName(item)).toString())));
    }

    private void item(Item item, String location) {
        this.flatModel(item, "minecraft:item/generated", location);
        this.acceptItemModel(item, ItemModelUtils.plainModel(this.itemLoc(item)));
    }

    private void handheldItem(Item item, String location) {
        this.flatModel(item, "minecraft:item/handheld", location);
        this.acceptItemModel(item, ItemModelUtils.plainModel(this.itemLoc(item)));
    }

    private void lanceItem(Item item, String location) {
        JsonObject json = modelJson("minecraft:item/handheld", null, textures("layer0", this.modLoc("item/" + location + this.itemName(item)).toString()));
        json.add("display", display(
                transform("thirdperson_righthand", new float[]{0, -90, 45}, new float[]{0, 1, -5}, new float[]{0.85F, 0.85F, 0.85F}),
                transform("thirdperson_lefthand", new float[]{0, 90, -45}, new float[]{0, 1, -5}, new float[]{0.85F, 0.85F, 0.85F})));
        this.saveItemModel(item, json);
        this.acceptItemModel(item, ItemModelUtils.plainModel(this.itemLoc(item)));
    }

    private void dartShooterItem(Item item, String location) {
        JsonObject json = modelJson("minecraft:item/handheld", null, textures("layer0", this.modLoc("item/" + location + this.itemName(item)).toString()));
        json.add("display", display(
                transform("thirdperson_righthand", new float[]{0, -90, 45}, new float[]{0, 1.5F, -1}, new float[]{0.85F, 0.85F, 0.85F}),
                transform("thirdperson_lefthand", new float[]{0, 90, -45}, new float[]{0, 1.5F, -1}, new float[]{0.85F, 0.85F, 0.85F})));
        this.saveItemModel(item, json);
        this.acceptItemModel(item, ItemModelUtils.plainModel(this.itemLoc(item)));
    }

    private void rotatedItem(Item item, String location) {
        JsonObject json = modelJson("minecraft:item/generated", null, textures("layer0", this.modLoc("item/" + location + this.itemName(item)).toString()));
        json.add("display", display(
                transform("firstperson_righthand", new float[]{90, -90, 25}, new float[]{1.13F, 3.2F, 1.13F}, new float[]{0.68F, 0.68F, 0.68F}),
                transform("firstperson_lefthand", new float[]{90, 90, -25}, new float[]{1.13F, 3.2F, 1.13F}, new float[]{0.68F, 0.68F, 0.68F})));
        this.saveItemModel(item, json);
        this.acceptItemModel(item, ItemModelUtils.plainModel(this.itemLoc(item)));
    }

    private static JsonObject display(JsonObject... transforms) {
        JsonObject display = new JsonObject();
        for (JsonObject transform : transforms) {
            display.add(transform.remove("context").getAsString(), transform);
        }
        return display;
    }

    private static JsonObject transform(String context, float[] rotation, float[] translation, float[] scale) {
        JsonObject json = new JsonObject();
        json.addProperty("context", context);
        if (rotation != null) {
            json.add("rotation", numbers(rotation));
        }
        if (translation != null) {
            json.add("translation", numbers(translation));
        }
        if (scale != null) {
            json.add("scale", numbers(scale));
        }
        return json;
    }

    private void nameableWeapon(Item item, String location, String renamedVariant) {
        String name = this.itemName(item);
        this.saveItemModel(item, modelJson("minecraft:item/handheld", null, textures("layer0", this.modLoc("item/" + location + name).toString())));
        this.saveModel("item/" + renamedVariant, modelJson("minecraft:item/handheld", null, textures("layer0", this.modLoc("item/" + location + renamedVariant).toString())));
        boolean candyCane = item == AetherItems.CANDY_CANE_SWORD.get();
        this.acceptItemModel(item, ItemModelUtils.conditional(
                candyCane ? AetherItemModelProperties.NAMED_CANDY_CANE_SWORD : AetherItemModelProperties.NAMED_HAMMER_OF_JEB,
                ItemModelUtils.plainModel(this.modLoc("item/" + renamedVariant)),
                ItemModelUtils.plainModel(this.itemLoc(item))));
    }

    private void armorItem(Item item, String location, String slot) {
        String name = this.itemName(item);
        String baseTexture = this.modLoc("item/" + location + name).toString();
        this.saveItemModel(item, modelJson("minecraft:item/generated", null, textures("layer0", baseTexture)));
        List<SelectItemModel.SwitchCase<ResourceKey<TrimMaterial>>> cases = new ArrayList<>();
        for (String material : ARMOR_TRIM_MATERIALS) {
            String trimName = name + "_" + material + "_trim";
            this.saveModel("item/" + trimName, modelJson("minecraft:item/generated", null, textures(
                    "layer0", baseTexture,
                    "layer1", "minecraft:trims/items/" + slot + "_trim_" + material)));
            cases.add(ItemModelUtils.when(trimMaterialKey(material), ItemModelUtils.plainModel(this.modLoc("item/" + trimName))));
        }
        this.acceptItemModel(item, ItemModelUtils.select(new TrimMaterialProperty(), ItemModelUtils.plainModel(this.itemLoc(item)), cases));
    }

    private void glovesItem(Item item, String location) {
        String name = this.itemName(item);
        String baseTexture = this.modLoc("item/" + location + name).toString();
        this.saveItemModel(item, modelJson("minecraft:item/generated", null, textures("layer0", baseTexture)));
        List<SelectItemModel.SwitchCase<ResourceKey<TrimMaterial>>> cases = new ArrayList<>();
        for (String material : GLOVES_TRIM_MATERIALS) {
            String trimName = name + "_" + material + "_trim";
            this.saveModel("item/" + trimName, modelJson("minecraft:item/generated", null, textures(
                    "layer0", baseTexture,
                    "layer1", "aether:trims/items/gloves_trim_" + material)));
            cases.add(ItemModelUtils.when(trimMaterialKey(material), ItemModelUtils.plainModel(this.modLoc("item/" + trimName))));
        }
        this.acceptItemModel(item, ItemModelUtils.select(new TrimMaterialProperty(), ItemModelUtils.plainModel(this.itemLoc(item)), cases));
    }

    private void dyedGlovesItem(Item item, String location) {
        String name = this.itemName(item);
        String baseTexture = this.modLoc("item/" + location + name).toString();
        String overlayTexture = this.modLoc("item/" + location + name + "_overlay").toString();
        this.saveItemModel(item, modelJson("minecraft:item/generated", null, textures("layer0", baseTexture, "layer1", overlayTexture)));
        ItemModel.Unbaked baseModel = ItemModelUtils.tintedModel(this.itemLoc(item), new Dye(DEFAULT_DYE_COLOR));
        List<SelectItemModel.SwitchCase<ResourceKey<TrimMaterial>>> cases = new ArrayList<>();
        for (String material : GLOVES_TRIM_MATERIALS) {
            String trimName = name + "_" + material + "_trim";
            this.saveModel("item/" + trimName, modelJson("minecraft:item/generated", null, textures(
                    "layer0", baseTexture,
                    "layer1", overlayTexture,
                    "layer2", "aether:trims/items/gloves_trim_" + material)));
            cases.add(ItemModelUtils.when(trimMaterialKey(material), ItemModelUtils.tintedModel(this.modLoc("item/" + trimName), new Dye(DEFAULT_DYE_COLOR))));
        }
        this.acceptItemModel(item, ItemModelUtils.select(new TrimMaterialProperty(), baseModel, cases));
    }

    private static ResourceKey<TrimMaterial> trimMaterialKey(String material) {
        ResourceLocation location = switch (material) {
            case "zanite", "gravitite", "golden_amber" -> ResourceLocation.fromNamespaceAndPath(Aether.MODID, material);
            default -> ResourceLocation.withDefaultNamespace(material);
        };
        return ResourceKey.create(Registries.TRIM_MATERIAL, location);
    }

    private void bowItem(Item item, String location) {
        String name = this.itemName(item);
        String textureBase = "item/" + location + name;
        this.saveItemModel(item, modelJson("minecraft:item/bow", null, textures("layer0", this.modLoc(textureBase).toString())));
        ResourceLocation[] pullingModels = new ResourceLocation[3];
        for (int i = 0; i < 3; i++) {
            String pullingName = name + "_pulling_" + i;
            this.saveModel("item/" + pullingName, modelJson("minecraft:item/bow", null, textures("layer0", this.modLoc("item/" + location + pullingName).toString())));
            pullingModels[i] = this.modLoc("item/" + pullingName);
        }
        ItemModel.Unbaked base = ItemModelUtils.plainModel(this.itemLoc(item));
        ItemModel.Unbaked pulling0 = ItemModelUtils.plainModel(pullingModels[0]);
        ItemModel.Unbaked pulling1 = ItemModelUtils.plainModel(pullingModels[1]);
        ItemModel.Unbaked pulling2 = ItemModelUtils.plainModel(pullingModels[2]);
        ItemModel.Unbaked using = ItemModelUtils.rangeSelect(new UseDuration(false), 0.05F, pulling0,
                ItemModelUtils.override(pulling1, 0.65F),
                ItemModelUtils.override(pulling2, 0.9F));
        this.acceptItemModel(item, ItemModelUtils.conditional(ItemModelUtils.isUsingItem(), using, base));
    }

    private void moaEggItem(Item item, String location) {
        String name = this.itemName(item);
        this.saveItemModel(item, modelJson("minecraft:item/generated", null, textures(
                "layer0", this.modLoc("item/" + location + "moa_egg").toString(),
                "layer1", this.modLoc("item/" + location + "moa_egg_spot").toString())));
        int color = 0xFF000000 | (((MoaEggItem) item).getColor() & 0xFFFFFF);
        this.acceptItemModel(item, ItemModelUtils.tintedModel(this.itemLoc(item), ItemModelUtils.constantTint(color), ItemModelUtils.constantTint(color)));
    }

    private void portalItem(Item item, String location) {
        String name = this.itemName(item);
        this.saveItemModel(item, modelJson("minecraft:item/generated", null, textures(
                "layer0", this.modLoc("item/" + location + name).toString(),
                "layer1", this.modLoc("item/" + location + name + "_inside").toString())));
        this.acceptItemModel(item, ItemModelUtils.plainModel(this.itemLoc(item)));
    }

    private void eggItem(Item item, int primaryColor, int secondaryColor) {
        ResourceLocation template = this.mcLoc("item/template_spawn_egg");
        this.acceptItemModel(item, ItemModelUtils.tintedModel(template,
                ItemModelUtils.constantTint(0xFF000000 | primaryColor),
                ItemModelUtils.constantTint(0xFF000000 | secondaryColor)));
    }

    private void itemBlock(Block block) {
        this.itemBlock(block, "");
    }

    private void itemBlock(Block block, String suffix) {
        String name = this.name(block);
        this.saveModel("item/" + name, modelJson("aether:block/" + name + suffix, null, Map.of()));
        this.acceptItemModel(block.asItem(), ItemModelUtils.plainModel(this.modLoc("item/" + name)));
    }

    private void itemBlockFlat(Block block, String location) {
        String name = this.name(block);
        this.saveModel("item/" + name, modelJson("minecraft:item/generated", null, textures("layer0", this.texture(location, name).toString())));
        this.acceptItemModel(block.asItem(), ItemModelUtils.plainModel(this.modLoc("item/" + name)));
    }

    private void aercloudItem(Block block) {
        String name = this.name(block);
        this.saveModel("item/" + name, modelJson("minecraft:block/cube_all", "minecraft:translucent", textures("all", this.texture("natural/", name).toString())));
        this.acceptItemModel(block.asItem(), ItemModelUtils.plainModel(this.modLoc("item/" + name)));
    }

    private void paneItem(Block block, Block baseBlock, String location) {
        String name = this.name(block);
        this.saveModel("item/" + name, modelJson("minecraft:item/generated", "minecraft:translucent", textures("layer0", this.texture(location, this.name(baseBlock)).toString())));
        this.acceptItemModel(block.asItem(), ItemModelUtils.plainModel(this.modLoc("item/" + name)));
    }

    private void itemFence(Block block, Block baseBlock, String location) {
        String name = this.name(block);
        this.saveModel("item/" + name, modelJson("minecraft:block/fence_inventory", null, textures("texture", this.texture(location, this.name(baseBlock)).toString())));
        this.acceptItemModel(block.asItem(), ItemModelUtils.plainModel(this.modLoc("item/" + name)));
    }

    private void itemButton(Block block, Block baseBlock, String location) {
        String name = this.name(block);
        this.saveModel("item/" + name, modelJson("minecraft:block/button_inventory", null, textures("texture", this.texture(location, this.name(baseBlock)).toString())));
        this.acceptItemModel(block.asItem(), ItemModelUtils.plainModel(this.modLoc("item/" + name)));
    }

    private void itemWallBlock(Block block, Block baseBlock, String location) {
        String name = this.name(block);
        this.saveModel("item/" + name, modelJson("minecraft:block/wall_inventory", null, textures("wall", this.texture(location, this.name(baseBlock)).toString())));
        this.acceptItemModel(block.asItem(), ItemModelUtils.plainModel(this.modLoc("item/" + name)));
    }

    private void translucentItemWallBlock(Block block, Block baseBlock, String location) {
        String name = this.name(block);
        this.saveModel("item/" + name, modelJson("minecraft:block/wall_inventory", "minecraft:translucent", textures("wall", this.texture(location, this.name(baseBlock)).toString())));
        this.acceptItemModel(block.asItem(), ItemModelUtils.plainModel(this.modLoc("item/" + name)));
    }

    private void lookalikeBlock(Block block, ResourceLocation parent) {
        String name = this.name(block);
        this.saveModel("item/" + name, modelJson(parent.toString(), null, Map.of()));
        this.acceptItemModel(block.asItem(), ItemModelUtils.plainModel(this.modLoc("item/" + name)));
    }

    private void bedItem(Block block, Block planks) {
        String name = this.name(block);
        this.saveModel("item/" + name, modelJson(this.mcLoc("item/template_bed").toString(), null, textures("particle", this.texture("construction/", this.name(planks)).toString())));
        this.acceptItemModel(block.asItem(), ItemModelUtils.specialModel(this.modLoc("item/" + name), new BedSpecialRenderer.Unbaked(this.modLoc(name))));
    }

    private void chestItem(Block block, ResourceLocation texture) {
        this.acceptItemModel(block.asItem(), ItemModelUtils.specialModel(this.mcLoc("item/chest"), new ChestSpecialRenderer.Unbaked(texture)));
    }

    private void itemLockedDungeonBlock(Block block, Block baseBlock) {
        this.itemOverlayDungeonBlock(block, baseBlock, "lock");
    }

    private void itemTrappedDungeonBlock(Block block, Block baseBlock) {
        this.itemOverlayDungeonBlock(block, baseBlock, "exclamation");
    }

    private void itemBossDoorwayDungeonBlock(Block block, Block baseBlock) {
        this.itemOverlayDungeonBlock(block, baseBlock, "door");
    }

    private void itemTreasureDoorwayDungeonBlock(Block block, Block baseBlock) {
        this.itemOverlayDungeonBlock(block, baseBlock, "treasure");
    }

    private void itemOverlayDungeonBlock(Block block, Block baseBlock, String overlay) {
        String name = this.name(block);
        JsonObject json = new JsonObject();
        json.addProperty("parent", "minecraft:block/cube");
        json.add("textures", texturesMap("particle", "#face", "face", this.texture("dungeon/", this.name(baseBlock)).toString(), "overlay", this.modLoc("block/dungeon/" + overlay).toString()));
        JsonArray elements = new JsonArray();
        JsonObject cubeFaces = new JsonObject();
        for (String dir : List.of("down", "east", "north", "south", "up", "west")) {
            JsonObject f = new JsonObject();
            f.addProperty("cullface", dir);
            f.addProperty("texture", "#face");
            cubeFaces.add(dir, f);
        }
        elements.add(element(new float[]{0, 0, 0}, new float[]{16, 16, 16}, cubeFaces));
        JsonObject northFace = new JsonObject();
        JsonObject overlayData = new JsonObject();
        overlayData.addProperty("block_light", 15);
        overlayData.addProperty("sky_light", 15);
        northFace.add("neoforge_data", overlayData);
        northFace.addProperty("texture", "#overlay");
        JsonObject faces = new JsonObject();
        faces.add("north", northFace);
        elements.add(elementWithRotation(new float[]{0, 0, -0.1F}, new float[]{16, 16, -0.1F}, faces, rotation(0.0F, "y", 8, 8, 6.9F, false)));
        json.add("elements", elements);
        json.add("display", display(
                transform("thirdperson_righthand", new float[]{75, 45, 0}, new float[]{0, 2.5F, 0}, new float[]{0.375F, 0.375F, 0.375F}),
                transform("thirdperson_lefthand", new float[]{75, 45, 0}, new float[]{0, 2.5F, 0}, new float[]{0.375F, 0.375F, 0.375F}),
                transform("firstperson_righthand", new float[]{-90, -180, -45}, null, new float[]{0.4F, 0.4F, 0.4F}),
                transform("firstperson_lefthand", new float[]{-90, -180, -45}, null, new float[]{0.4F, 0.4F, 0.4F}),
                transform("ground", new float[]{90, 0, 0}, new float[]{0, 3, 0}, new float[]{0.25F, 0.25F, 0.25F}),
                transform("gui", new float[]{30, 135, 0}, null, new float[]{0.625F, 0.625F, 0.625F}),
                transform("fixed", null, null, new float[]{0.5F, 0.5F, 0.5F})));
        this.saveModel("item/" + name, json);
        this.acceptItemModel(block.asItem(), ItemModelUtils.plainModel(this.modLoc("item/" + name)));
    }

    private static JsonObject texturesMap(String... values) {
        JsonObject obj = new JsonObject();
        for (int i = 0; i + 1 < values.length; i += 2) {
            obj.addProperty(values[i], values[i + 1]);
        }
        return obj;
    }
}
