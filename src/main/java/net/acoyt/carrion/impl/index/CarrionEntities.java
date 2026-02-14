package net.acoyt.carrion.impl.index;

import net.acoyt.carrion.impl.Carrion;
import net.acoyt.carrion.impl.client.render.entity.CleaverEntityRenderer;
import net.acoyt.carrion.impl.entity.CleaverEntity;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;

public interface CarrionEntities {
    EntityType<CleaverEntity> CLEAVER = create("cleaver",
            EntityType.Builder.<CleaverEntity>create(CleaverEntity::new, SpawnGroup.MISC)
                    .dimensions(0.5f, 0.5f)
                    .maxTrackingRange(64)
                    .trackingTickInterval(20));

    private static <T extends Entity> EntityType<T> create(String name, EntityType.Builder<T> builder) {
        RegistryKey<EntityType<?>> key = RegistryKey.of(RegistryKeys.ENTITY_TYPE, Carrion.id(name));
        return Registry.register(Registries.ENTITY_TYPE, key.getValue(), builder.build());
    }

    static void init() {
        // Entities are Registered Statically
    }

    static void clientInit() {
        EntityRendererRegistry.register(CLEAVER, CleaverEntityRenderer::new);
    }
}
