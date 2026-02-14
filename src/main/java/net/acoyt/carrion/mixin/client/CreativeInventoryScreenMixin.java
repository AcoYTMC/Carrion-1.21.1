package net.acoyt.carrion.mixin.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.CreativeInventoryScreen;
import net.minecraft.item.ItemGroup;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CreativeInventoryScreen.class)
public class CreativeInventoryScreenMixin {
    @Shadow private static ItemGroup selectedTab;

    @Inject(method = "drawForeground", at = @At("HEAD"), cancellable = true)
    private void drawTitle(DrawContext context, int mouseX, int mouseY, CallbackInfo ci) {
        //if (selectedTab.shouldRenderName() && selectedTab == CarrionItemGroup.ITEM_GROUP) {
        //    ci.cancel();
        //    CarrionClient.renderTitle(context, mouseX, mouseY, selectedTab);
        //}
    }
}
