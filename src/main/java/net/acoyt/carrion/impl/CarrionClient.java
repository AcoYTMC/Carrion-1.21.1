package net.acoyt.carrion.impl;

import net.acoyt.carrion.impl.event.client.CleaverTrailEvent;
import net.acoyt.carrion.impl.index.CarrionBlockEntities;
import net.acoyt.carrion.impl.index.CarrionBlocks;
import net.acoyt.carrion.impl.index.CarrionEntities;
import net.acoyt.carrion.impl.index.CarrionItems;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.ItemGroup;

@Environment(EnvType.CLIENT)
public class CarrionClient implements ClientModInitializer {
	public void onInitializeClient() {
        CarrionBlockEntities.clientInit();
        CarrionBlocks.clientInit();
        CarrionEntities.clientInit();
        CarrionItems.clientInit();

        // Rendering Events
        WorldRenderEvents.AFTER_ENTITIES.register(new CleaverTrailEvent());
	}

    public static void renderTitle(DrawContext context, int mouseX, int mouseY, ItemGroup group) {
        context.drawGuiTexture(
                Carrion.id("container/creative_inventory/carrion_title"),
                0, 0,
                64, 16
        );
    }
}
