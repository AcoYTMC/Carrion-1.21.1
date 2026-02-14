package net.acoyt.carrion.impl.index;

import net.acoyt.carrion.impl.Carrion;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.text.Text;

import static net.acoyt.carrion.impl.index.CarrionBlocks.*;
import static net.acoyt.carrion.impl.index.CarrionItems.*;

public interface CarrionItemGroup {
    RegistryKey<ItemGroup> GROUP_KEY = RegistryKey.of(RegistryKeys.ITEM_GROUP, Carrion.id(Carrion.MOD_ID));
    ItemGroup ITEM_GROUP = FabricItemGroup.builder()
            .icon(() -> new ItemStack(CarrionItems.CARRION_CLEAVER))
            .displayName(Text.translatable("itemGroup." + Carrion.MOD_ID).withColor(0xFF5a1e2e))
            .build();

    static void init() {
        Registry.register(Registries.ITEM_GROUP, GROUP_KEY, ITEM_GROUP);

        ItemGroupEvents.modifyEntriesEvent(GROUP_KEY).register(CarrionItemGroup::addEntries);
    }

    private static void addEntries(FabricItemGroupEntries itemGroup) {
        itemGroup.add(CARRION_CLEAVER);
        itemGroup.add(CARRION_SCYTHE);
        itemGroup.add(CARRION_INGOT);
        itemGroup.add(CARRION_BONE);

        itemGroup.add(CARRION_BONE_BLOCK);
        itemGroup.add(CARRION_FLESH);

        itemGroup.add(CARRION_LANTERN);
    }
}
