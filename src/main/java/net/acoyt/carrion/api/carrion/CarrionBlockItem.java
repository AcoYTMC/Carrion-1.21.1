package net.acoyt.carrion.api.carrion;

import com.nitron.nitrogen.util.interfaces.ColorableItem;
import net.acoyt.acornlib.impl.item.TranslationBlockItem;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;

public class CarrionBlockItem extends TranslationBlockItem implements ColorableItem {
    public CarrionBlockItem(Block block, Settings settings) {
        super(block, settings);
    }

    public Text getName(ItemStack stack) {
        return super.getName(stack).copy().withColor(0xFFf3e2c1);
    }

    public int startColor(ItemStack itemStack) {
        return 0xFF2f0a16;
    }

    public int endColor(ItemStack itemStack) {
        return 0xFF7a1d32;
    }

    public int backgroundColor(ItemStack itemStack) {
        return 0xFF23111a;
    }
}
