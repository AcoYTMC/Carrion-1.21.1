package net.acoyt.carrion.api.carrion;

import com.nitron.nitrogen.util.interfaces.ColorableItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;

public class CarrionItem extends Item implements ColorableItem {
    public CarrionItem(Settings settings) {
        super(settings);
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
