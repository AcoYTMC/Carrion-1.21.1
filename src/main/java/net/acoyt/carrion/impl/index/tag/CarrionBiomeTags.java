package net.acoyt.carrion.impl.index.tag;

import net.acoyt.carrion.impl.Carrion;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.world.biome.Biome;

public interface CarrionBiomeTags {
    TagKey<Biome> CARRION_FOSSIL_HAS_STRUCTURE = create("has_structure/carrion_fossil");

    private static TagKey<Biome> create(String id) {
        return TagKey.of(RegistryKeys.BIOME, Carrion.id(id));
    }
}
