package net.acoyt.carrion.impl.index;

import net.acoyt.carrion.impl.Carrion;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

import java.util.LinkedHashMap;
import java.util.Map;

public interface CarrionBlockEntities {
    Map<BlockEntityType<?>, Identifier> BLOCK_ENTITIES = new LinkedHashMap<>();

    private static <T extends BlockEntity> BlockEntityType<T> create(String name, BlockEntityType<T> blockEntity) {
        BLOCK_ENTITIES.put(blockEntity, Carrion.id(name));
        return blockEntity;
    }

    private static void register(BlockEntityType<?> blockEntity, Identifier id) {
        Registry.register(Registries.BLOCK_ENTITY_TYPE, id, blockEntity);
    }

    static void init() {
        BLOCK_ENTITIES.forEach(CarrionBlockEntities::register);
    }

    static void clientInit() {
        //
    }
}
