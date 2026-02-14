package net.acoyt.carrion.impl.index.data;

import net.acoyt.carrion.impl.Carrion;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.structure.StructureSet;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.gen.chunk.placement.RandomSpreadStructurePlacement;
import net.minecraft.world.gen.chunk.placement.SpreadType;
import net.minecraft.world.gen.structure.Structure;

public interface CarrionStructures {
    RegistryKey<Structure> CARRION_FOSSIL = RegistryKey.of(RegistryKeys.STRUCTURE, Carrion.id("carrion_fossil"));
    RegistryKey<StructureSet> CARRION_FOSSILS = RegistryKey.of(RegistryKeys.STRUCTURE_SET, Carrion.id("carrion_fossils"));

//    static void bootstrap(Registerable<StructureSet> registerable) {
//        RegistryEntryLookup<Structure> structureLookup = registerable.getRegistryLookup(RegistryKeys.STRUCTURE);
//        RegistryEntryLookup<Biome> biomeLookup = registerable.getRegistryLookup(RegistryKeys.BIOME);
//
//        registerable.register(
//                CARRION_FOSSILS,
//                new StructureSet(
//                        structureLookup.getOrThrow(CARRION_FOSSIL),
//                        new RandomSpreadStructurePlacement(2, 1, SpreadType.LINEAR, 14357921)
//                )
//        );
//    }
}
