package net.acoyt.carrion.impl.index.data;

import net.acoyt.carrion.impl.Carrion;
import net.minecraft.entity.Entity;
import net.minecraft.entity.damage.DamageScaling;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.damage.DamageType;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;

public interface CarrionDamageTypes {
    RegistryKey<DamageType> FLAYED = register("flayed");

    static void bootstrap(Registerable<DamageType> registerable) {
        registerable.register(FLAYED, new DamageType("flayed", DamageScaling.NEVER, 0.1F));
    }

    private static RegistryKey<DamageType> register(String id) {
        return RegistryKey.of(RegistryKeys.DAMAGE_TYPE, Carrion.id(id));
    }

    static DamageSource flayed(Entity entity, Entity attacker) {
        return entity.getDamageSources().create(FLAYED, attacker);
    }
}
