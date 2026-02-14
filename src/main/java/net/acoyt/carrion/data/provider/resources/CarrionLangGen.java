package net.acoyt.carrion.data.provider.resources;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.Util;

import java.util.concurrent.CompletableFuture;

import static net.acoyt.carrion.impl.index.CarrionBlocks.*;
import static net.acoyt.carrion.impl.index.CarrionItemGroup.GROUP_KEY;
import static net.acoyt.carrion.impl.index.CarrionItems.*;

public class CarrionLangGen extends FabricLanguageProvider {
    public CarrionLangGen(FabricDataOutput dataOutput, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
        super(dataOutput, registryLookup);
    }

    public void generateTranslations(RegistryWrapper.WrapperLookup wrapperLookup, TranslationBuilder builder) {
        builder.add(CARRION_BONE_BLOCK, "Carrion Bone Block");
        builder.add(CARRION_FLESH, "Carrion Flesh");
        builder.add(CARRION_LANTERN, "Carrion Lantern");

        builder.add(CARRION_CLEAVER, "Carrion Cleaver");
        builder.add(getItemKey(CARRION_CLEAVER, "ability.false"), "× Breaks Blocks");
        builder.add(getItemKey(CARRION_CLEAVER, "ability.true"), "✔ Breaks Blocks");
        builder.add(CARRION_SCYTHE, "Carrion Scythe");

        builder.add(CARRION_INGOT, "Carrion Ingot");
        builder.add(CARRION_BONE, "Carrion Bone");

        builder.add(GROUP_KEY, "Carrion");
    }

    public String getItemKey(Item item) {
        return Util.createTranslationKey("item", Registries.ITEM.getId(item));
    }

    public String getItemKey(Item item, String suffix) {
        return getItemKey(item) + "." + suffix;
    }
}
