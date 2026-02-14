package net.acoyt.carrion.data.provider.resources;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.client.BlockStateModelGenerator;
import net.minecraft.data.client.ItemModelGenerator;
import net.minecraft.data.client.Models;
import net.minecraft.data.client.TexturedModel;

import static net.acoyt.carrion.impl.index.CarrionBlocks.*;
import static net.acoyt.carrion.impl.index.CarrionItems.*;

public class CarrionModelGen extends FabricModelProvider {
    public CarrionModelGen(FabricDataOutput output) {
        super(output);
    }

    public void generateBlockStateModels(BlockStateModelGenerator generator) {
        generator.registerAxisRotated(CARRION_BONE_BLOCK, TexturedModel.END_FOR_TOP_CUBE_COLUMN, TexturedModel.END_FOR_TOP_CUBE_COLUMN_HORIZONTAL);
        generator.registerSimpleCubeAll(CARRION_FLESH);
    }

    public void generateItemModels(ItemModelGenerator generator) {
        generator.register(CARRION_CLEAVER, Models.GENERATED);
        generator.register(CARRION_SCYTHE, Models.GENERATED);

        generator.register(CARRION_INGOT, Models.GENERATED);

        generator.register(CARRION_LANTERN.asItem(), Models.GENERATED);
    }
}
