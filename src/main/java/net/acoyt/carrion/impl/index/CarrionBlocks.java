package net.acoyt.carrion.impl.index;

import net.acoyt.carrion.api.carrion.CarrionBlockItem;
import net.acoyt.carrion.impl.Carrion;
import net.acoyt.carrion.impl.block.CarrionLanternBlock;
import net.minecraft.block.AbstractBlock.Settings;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.MapColor;
import net.minecraft.block.PillarBlock;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.math.Direction;

import java.util.function.Function;

public interface CarrionBlocks {
    Block CARRION_BONE_BLOCK = createWithItem("carrion_bone_block", PillarBlock::new, Settings.copy(Blocks.BONE_BLOCK)
            .mapColor(state -> state.get(PillarBlock.AXIS) == Direction.Axis.Y ? MapColor.RED : MapColor.OFF_WHITE)
            .sounds(BlockSoundGroup.BONE));

    Block CARRION_FLESH = createWithItem("carrion_flesh", Block::new, Settings.create()
            .mapColor(MapColor.RED)
            .strength(1.2F)
            .sounds(BlockSoundGroup.FROGLIGHT));

    Block CARRION_LANTERN = createWithItem("carrion_lantern", CarrionLanternBlock::new, Settings.copy(Blocks.LANTERN));

    static Block create(String name, Function<Settings, Block> factory, Settings settings) {
        Block block = factory.apply(settings);
        return Registry.register(Registries.BLOCK, Carrion.id(name), block);
    }

    static Block createWithItem(String name, Function<Settings, Block> factory, Settings settings) {
        Block block = create(name, factory, settings);
        CarrionItems.create(name, itemProperties -> new CarrionBlockItem(block, itemProperties), new Item.Settings());
        return block;
    }

    static Block createWithItem(String name, Function<Settings, Block> factory, Settings settings, Item.Settings itemSetting) {
        Block block = create(name, factory, settings);
        CarrionItems.create(name, itemProperties -> new CarrionBlockItem(block, itemProperties), itemSetting);
        return block;
    }

    static void init() {
        //
    }

    static void clientInit() {
        //
    }
}
