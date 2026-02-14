package net.acoyt.carrion.impl;

import com.mojang.logging.LogUtils;
import net.acoyt.acornlib.api.ALib;
import net.acoyt.carrion.impl.index.*;
import net.acoyt.carrion.impl.world.gen.CarrionRegion;
import net.acoyt.carrion.impl.world.gen.CarrionSurfaceRuleData;
import net.fabricmc.api.ModInitializer;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import terrablender.api.Regions;
import terrablender.api.SurfaceRuleManager;
import terrablender.api.TerraBlenderApi;

public class Carrion implements ModInitializer, TerraBlenderApi {
    public static final String MOD_ID = "carrion";
    public static final Logger LOGGER = LogUtils.getLogger();

    public void onInitialize() {
        ALib.registerModMenu(MOD_ID, 0xFF5a1e2e);

        // Initialization
        CarrionBlockEntities.init();
        CarrionBlocks.init();
        CarrionDataComponents.init();
        CarrionEntities.init();
        CarrionItemGroup.init();
        CarrionItems.init();
    }

    public void onTerraBlenderInitialized() {
        Regions.register(new CarrionRegion(4));

        SurfaceRuleManager.addSurfaceRules(SurfaceRuleManager.RuleCategory.NETHER, MOD_ID, CarrionSurfaceRuleData.makeRules());
    }

    public static Identifier id(String path) {
        return Identifier.of(MOD_ID, path);
    }
}
