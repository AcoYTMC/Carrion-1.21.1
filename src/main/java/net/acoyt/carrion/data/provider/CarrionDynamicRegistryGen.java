package net.acoyt.carrion.data.provider;

import net.acoyt.carrion.impl.Carrion;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;

public class CarrionDynamicRegistryGen extends FabricDynamicRegistryProvider {
    public CarrionDynamicRegistryGen(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    public void configure(RegistryWrapper.WrapperLookup registries, Entries entries) {
        entries.addAll(registries.getWrapperOrThrow(RegistryKeys.DAMAGE_TYPE));

        entries.addAll(registries.getWrapperOrThrow(RegistryKeys.BIOME));
        //entries.addAll(registries.getWrapperOrThrow(RegistryKeys.STRUCTURE_SET));
        entries.addAll(registries.getWrapperOrThrow(RegistryKeys.CONFIGURED_FEATURE));
    }

    public String getName() {
        return Carrion.MOD_ID + "_dynamic";
    }
}
