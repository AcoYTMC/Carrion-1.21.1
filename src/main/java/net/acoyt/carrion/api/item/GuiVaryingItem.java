package net.acoyt.carrion.api.item;

import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;

import java.util.List;

public interface GuiVaryingItem {
    Identifier getModel(boolean isGui, ItemStack stack);
    List<Identifier> getModelsToLoad();
}
