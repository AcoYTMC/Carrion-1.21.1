package net.acoyt.carrion.data;

import net.acoyt.carrion.data.provider.CarrionBiomeTagGen;
import net.acoyt.carrion.data.provider.CarrionBlockTagGen;
import net.acoyt.carrion.data.provider.CarrionDynamicRegistryGen;
import net.acoyt.carrion.data.provider.resources.CarrionLangGen;
import net.acoyt.carrion.data.provider.resources.CarrionModelGen;
import net.acoyt.carrion.impl.index.data.CarrionBiomes;
import net.acoyt.carrion.impl.index.data.CarrionDamageTypes;
import net.acoyt.carrion.impl.index.data.CarrionFeatures;
import net.acoyt.carrion.impl.index.data.CarrionStructures;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.registry.RegistryBuilder;
import net.minecraft.registry.RegistryKeys;

public class CarrionDatagen implements DataGeneratorEntrypoint {
    public void onInitializeDataGenerator(FabricDataGenerator generator) {
        FabricDataGenerator.Pack pack = generator.createPack();

        pack.addProvider(CarrionLangGen::new);
        pack.addProvider(CarrionModelGen::new);

        pack.addProvider(CarrionBiomeTagGen::new);
        pack.addProvider(CarrionBlockTagGen::new);

        pack.addProvider(CarrionDynamicRegistryGen::new);
    }

    @Override
    public void buildRegistry(RegistryBuilder builder) {
        builder.addRegistry(RegistryKeys.DAMAGE_TYPE, CarrionDamageTypes::bootstrap);

        builder.addRegistry(RegistryKeys.BIOME, CarrionBiomes::bootstrap);
        //builder.addRegistry(RegistryKeys.STRUCTURE_SET, CarrionStructures::bootstrap);
        builder.addRegistry(RegistryKeys.CONFIGURED_FEATURE, CarrionFeatures::bootstrap);
    }
}
