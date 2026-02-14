package net.acoyt.carrion.impl.index.tag;

import net.acoyt.carrion.impl.Carrion;
import net.minecraft.block.Block;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;

public interface CarrionBlockTags {
    TagKey<Block> WOOD_BASED = create("wood_based");
    TagKey<Block> WOODEN_FUNCTIONAL = create("wooden_functional");

    private static TagKey<Block> create(String id) {
        return TagKey.of(RegistryKeys.BLOCK, Carrion.id(id));
    }
}
