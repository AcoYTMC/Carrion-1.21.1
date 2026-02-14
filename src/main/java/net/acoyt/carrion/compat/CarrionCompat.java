package net.acoyt.carrion.compat;

import net.fabricmc.loader.api.FabricLoader;

public class CarrionCompat {
    public static final boolean isEnchancement = FabricLoader.getInstance().isModLoaded("enchancement");
}
