package net.acoyt.carrion.impl.index;

import net.acoyt.carrion.api.carrion.CarrionItem;
import net.acoyt.carrion.impl.Carrion;
import net.acoyt.carrion.impl.item.CarrionCleaverItem;
import net.acoyt.carrion.impl.item.CarrionScytheItem;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

import java.util.function.Function;

public interface CarrionItems {
    Item CARRION_CLEAVER = create("carrion_cleaver", CarrionCleaverItem::new, new Item.Settings()
            .attributeModifiers(AxeItem.createAttributeModifiers(ToolMaterials.NETHERITE, 3.0F, -2.6F)));

    Item CARRION_SCYTHE = create("carrion_scythe", CarrionScytheItem::new, new Item.Settings()
            .attributeModifiers(SwordItem.createAttributeModifiers(ToolMaterials.NETHERITE, 5, -3.0F))
            .fireproof()
            .maxCount(1));

    Item CARRION_INGOT = create("carrion_ingot", CarrionItem::new, new Item.Settings());
    Item CARRION_BONE = create("carrion_bone", CarrionItem::new, new Item.Settings());

    static Item create(String name, Function<Item.Settings, Item> factory, Item.Settings properties) {
        Item item = factory.apply(properties);
        if (item instanceof BlockItem blockItem) {
            blockItem.appendBlocks(Item.BLOCK_ITEMS, item);
        }

        return Registry.register(Registries.ITEM, Carrion.id(name), item);
    }

    static void init() {
        //
    }

    static void clientInit() {
        //
    }
}
