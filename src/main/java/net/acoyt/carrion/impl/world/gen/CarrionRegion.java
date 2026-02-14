package net.acoyt.carrion.impl.world.gen;

import com.mojang.datafixers.util.Pair;
import net.acoyt.carrion.impl.Carrion;
import net.acoyt.carrion.impl.index.data.CarrionBiomes;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.source.util.MultiNoiseUtil;
import terrablender.api.Region;
import terrablender.api.RegionType;

import java.util.function.Consumer;

public class CarrionRegion extends Region {
    public CarrionRegion(int weight) {
        super(Carrion.id("nether"), RegionType.NETHER, weight);
    }

    @Override
    public void addBiomes(Registry<Biome> registry, Consumer<Pair<MultiNoiseUtil.NoiseHypercube, RegistryKey<Biome>>> mapper) {
        this.addBiome(
                mapper,
                MultiNoiseUtil.ParameterRange.of(0.0F),
                MultiNoiseUtil.ParameterRange.of(0.0F),
                MultiNoiseUtil.ParameterRange.of(0.0F),
                MultiNoiseUtil.ParameterRange.of(0.0F),
                MultiNoiseUtil.ParameterRange.of(0.0F),
                MultiNoiseUtil.ParameterRange.of(0.0F),
                0.0F,
                CarrionBiomes.CARRION_VALLEY
        );
    }
}
