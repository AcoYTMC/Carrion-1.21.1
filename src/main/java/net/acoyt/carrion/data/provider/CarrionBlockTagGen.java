package net.acoyt.carrion.data.provider;

import net.acoyt.carrion.impl.index.tag.CarrionBlockTags;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBlockTags;
import net.minecraft.block.Blocks;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.BlockTags;

import java.util.concurrent.CompletableFuture;

public class CarrionBlockTagGen extends FabricTagProvider.BlockTagProvider {
    public CarrionBlockTagGen(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public void configure(RegistryWrapper.WrapperLookup wrapperLookup) {
        this.getOrCreateTagBuilder(CarrionBlockTags.WOOD_BASED)
                .forceAddTag(BlockTags.LEAVES).forceAddTag(BlockTags.LOGS).forceAddTag(BlockTags.ALL_SIGNS)
                .forceAddTag(BlockTags.WOODEN_BUTTONS).forceAddTag(BlockTags.WOODEN_DOORS).forceAddTag(BlockTags.WOODEN_FENCES).forceAddTag(BlockTags.WOODEN_PRESSURE_PLATES).forceAddTag(BlockTags.WOODEN_SLABS).forceAddTag(BlockTags.WOODEN_STAIRS).forceAddTag(BlockTags.CAMPFIRES)
                .forceAddTag(CarrionBlockTags.WOODEN_FUNCTIONAL)
                .add(Blocks.MANGROVE_ROOTS, Blocks.CHORUS_FLOWER, Blocks.CHORUS_PLANT, Blocks.CACTUS, Blocks.BAMBOO);

        this.getOrCreateTagBuilder(CarrionBlockTags.WOODEN_FUNCTIONAL)
                .forceAddTag(ConventionalBlockTags.WOODEN_BARRELS).forceAddTag(ConventionalBlockTags.BOOKSHELVES).forceAddTag(ConventionalBlockTags.WOODEN_CHESTS).forceAddTag(BlockTags.BEDS)
                .add(Blocks.CARTOGRAPHY_TABLE, Blocks.FLETCHING_TABLE, Blocks.SMITHING_TABLE, Blocks.CRAFTING_TABLE, Blocks.COMPOSTER, Blocks.LECTERN, Blocks.LOOM)
                .add(Blocks.REDSTONE_TORCH, Blocks.SOUL_TORCH, Blocks.TORCH)
                .add(Blocks.NOTE_BLOCK, Blocks.JUKEBOX)
                .add(Blocks.CRAFTER);
    }
}
