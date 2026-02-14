package net.acoyt.carrion.impl.index.data;

import net.acoyt.carrion.impl.Carrion;
import net.acoyt.carrion.impl.world.gen.CarrionNetherBiomes;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.gen.carver.ConfiguredCarver;
import net.minecraft.world.gen.feature.PlacedFeature;

public interface CarrionBiomes {
    RegistryKey<Biome> CARRION_VALLEY = register("carrion_valley");

    private static RegistryKey<Biome> register(String name) {
        return RegistryKey.of(RegistryKeys.BIOME, Carrion.id(name));
    }

    static void bootstrap(Registerable<Biome> registerable) {
        RegistryEntryLookup<PlacedFeature> featureLookup = registerable.getRegistryLookup(RegistryKeys.PLACED_FEATURE);
        RegistryEntryLookup<ConfiguredCarver<?>> carverLookup = registerable.getRegistryLookup(RegistryKeys.CONFIGURED_CARVER);
        registerable.register(CARRION_VALLEY, CarrionNetherBiomes.carrionValley(featureLookup, carverLookup));
    }
}
