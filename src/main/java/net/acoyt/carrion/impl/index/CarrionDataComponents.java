package net.acoyt.carrion.impl.index;

import com.mojang.serialization.Codec;
import net.acoyt.carrion.impl.Carrion;
import net.minecraft.component.ComponentType;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

import java.util.function.UnaryOperator;

public interface CarrionDataComponents {
    ComponentType<Boolean> ABILITY = create("ability",
            builder -> builder.codec(Codec.BOOL).packetCodec(PacketCodecs.BOOL));

    static <T> ComponentType<T> create(String name, UnaryOperator<ComponentType.Builder<T>> builderOperator) {
        return Registry.register(Registries.DATA_COMPONENT_TYPE, Carrion.id(name), (builderOperator.apply(ComponentType.builder()).build()));
    }

    static void init() {
        // Components are Registered Statically
    }
}
