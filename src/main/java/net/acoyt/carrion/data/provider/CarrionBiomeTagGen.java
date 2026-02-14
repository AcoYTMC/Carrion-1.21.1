package net.acoyt.carrion.data.provider;

import net.acoyt.carrion.impl.index.data.CarrionBiomes;
import net.acoyt.carrion.impl.index.tag.CarrionBiomeTags;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.BiomeTags;
import net.minecraft.world.biome.Biome;

import java.util.concurrent.CompletableFuture;

public class CarrionBiomeTagGen extends FabricTagProvider<Biome> {
    public CarrionBiomeTagGen(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, RegistryKeys.BIOME, registriesFuture);
    }

    @Override
    public void configure(RegistryWrapper.WrapperLookup wrapperLookup) {
        this.getOrCreateTagBuilder(BiomeTags.IS_NETHER)
                .add(CarrionBiomes.CARRION_VALLEY);

        this.getOrCreateTagBuilder(CarrionBiomeTags.CARRION_FOSSIL_HAS_STRUCTURE)
                .add(CarrionBiomes.CARRION_VALLEY);
    }

    @Override
    public RegistryKey<Biome> reverseLookup(Biome element) {
        return super.reverseLookup(element);
    }
}
