package net.acoyt.carrion.impl.index.data;

import net.acoyt.carrion.impl.Carrion;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.world.gen.feature.ConfiguredFeature;
import net.minecraft.world.gen.feature.ConfiguredFeatures;
import net.minecraft.world.gen.feature.DefaultFeatureConfig;
import net.minecraft.world.gen.feature.Feature;

public interface CarrionFeatures {
    RegistryKey<ConfiguredFeature<?, ?>> CARRION_VINES = register("carrion_vines");

    static RegistryKey<ConfiguredFeature<?, ?>> register(String name) {
        return RegistryKey.of(RegistryKeys.CONFIGURED_FEATURE, Carrion.id(name));
    }

    static void bootstrap(Registerable<ConfiguredFeature<?, ?>> registerable) {
        ConfiguredFeatures.register(
                registerable,
                CARRION_VINES,
                Feature.WEEPING_VINES,
                new DefaultFeatureConfig()
        );
    }
}
