package net.acoyt.carrion.impl.item;

import com.nitron.nitrogen.util.interfaces.ColorableItem;
import net.acoyt.acornlib.api.item.ShieldBreaker;
import net.acoyt.carrion.api.item.CritEffectItem;
import net.acoyt.carrion.api.item.GuiVaryingItem;
import net.acoyt.carrion.compat.CarrionCompat;
import net.acoyt.carrion.impl.Carrion;
import net.acoyt.carrion.impl.entity.CleaverEntity;
import net.acoyt.carrion.impl.index.CarrionDataComponents;
import net.fabricmc.fabric.api.item.v1.EnchantingContext;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.inventory.StackReference;
import net.minecraft.item.*;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.screen.slot.Slot;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.*;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Position;
import net.minecraft.world.World;

import java.util.Arrays;
import java.util.List;

public class CarrionCleaverItem extends AxeItem implements ProjectileItem, ShieldBreaker, CritEffectItem, ColorableItem, GuiVaryingItem {
    public CarrionCleaverItem(Item.Settings settings) {
        super(ToolMaterials.NETHERITE, settings
                .component(CarrionDataComponents.ABILITY, true)
        );
    }

    public Text getName(ItemStack stack) {
        return super.getName(stack).copy().withColor(0xFFf3e2c1);
    }

    public int shieldCooldown(ItemStack itemStack) {
        return 28;
    }

    public int getMaxUseTime(ItemStack itemStack, LivingEntity living) {
        return 72000;
    }

    public TypedActionResult<ItemStack> use(World level, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        if (stack.getDamage() >= stack.getMaxDamage() - 1) {
            return TypedActionResult.fail(user.getStackInHand(hand));
        } else {
            user.setCurrentHand(hand);
            return TypedActionResult.consume(user.getStackInHand(hand));
        }
    }

    public UseAction getUseAction(ItemStack itemStack) {
        return UseAction.SPEAR;
    }

    public void onStoppedUsing(ItemStack stack, World level, LivingEntity user, int remainingUseTicks) {
        if (user instanceof PlayerEntity player) {
            int useTime = this.getMaxUseTime(stack, user) - remainingUseTicks;
            if (useTime == 12 && CarrionCompat.isEnchancement) {
                player.getWorld().playSound(null, player.getBlockPos(), SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP, player.getSoundCategory(), 1.0F, 1.0F);
            }

            if (useTime >= 12 && stack.getDamage() < stack.getMaxDamage()) {
                if (!level.isClient()) {
                    stack.damage(1, player, LivingEntity.getSlotForHand(user.getActiveHand()));
                    CleaverEntity cleaverEntity = new CleaverEntity(level, player, stack);
                    cleaverEntity.setBreakBlocks(stack.getOrDefault(CarrionDataComponents.ABILITY, true));
                    cleaverEntity.setVelocity(player, player.getPitch(), player.getYaw(), 0.0F, 2.5F * 0.5F, 1.0F);
                    if (player.isCreative()) {
                        cleaverEntity.pickupType = PersistentProjectileEntity.PickupPermission.CREATIVE_ONLY;
                    } else {
                        player.getInventory().removeOne(stack);
                    }

                    level.spawnEntity(cleaverEntity);
                    level.playSoundFromEntity(null, cleaverEntity, SoundEvents.BLOCK_BASALT_HIT, player.getSoundCategory(), 1.0F, 1.0F);
                }
            }
        }
    }

    public ProjectileEntity createEntity(World level, Position pos, ItemStack itemStack, Direction direction) {
        CleaverEntity cleaverEntity = new CleaverEntity(level, pos.getX(), pos.getY(), pos.getZ(), itemStack.copyWithCount(1));
        cleaverEntity.pickupType = PersistentProjectileEntity.PickupPermission.ALLOWED;
        return cleaverEntity;
    }

    public void critEffect(PlayerEntity player, ItemStack stack, Entity target) {
        player.getWorld().playSound(null, player.getPos().x, player.getPos().y, player.getPos().z, SoundEvents.BLOCK_NETHERRACK_BREAK, player.getSoundCategory(), 1.0F, (float) (1.0F + player.getRandom().nextGaussian() / 10.0F));
    }

    public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
        boolean ability = stack.getOrDefault(CarrionDataComponents.ABILITY, true);
        tooltip.add(Text.translatable(this.getTranslationKey() + ".ability." + ability).formatted(ability ? Formatting.DARK_GREEN : Formatting.DARK_RED));
    }

    public boolean onClicked(ItemStack stack, ItemStack otherStack, Slot slot, ClickType clickType, PlayerEntity player, StackReference cursorStackReference) {
        if (clickType == ClickType.RIGHT && stack.contains(CarrionDataComponents.ABILITY)) {
            boolean bl = stack.getOrDefault(CarrionDataComponents.ABILITY, true);
            stack.set(CarrionDataComponents.ABILITY, !bl);
            if (player.getWorld().isClient) {
                player.playSound(SoundEvents.UI_BUTTON_CLICK.value(), 1, 1);
            }

            return true;
        } else {
            if (player.getWorld().isClient) {
                //player.playSound(SoundEvents.BLOCK_ANVIL_BREAK, 1, 1);
            }

            return false;
        }
    }

    public boolean canBeEnchantedWith(ItemStack stack, RegistryEntry<Enchantment> enchantment, EnchantingContext context) {
        return super.canBeEnchantedWith(stack, enchantment, context) ||
                enchantment.value().isAcceptableItem(Items.NETHERITE_AXE.getDefaultStack());
    }

    // Nitrogen
    public int startColor(ItemStack itemStack) {
        return 0xFF2f0a16;
    }

    public int endColor(ItemStack itemStack) {
        return 0xFF7a1d32;
    }

    public int backgroundColor(ItemStack itemStack) {
        return 0xFF23111a;
    }

    // Gui
    @Override
    public Identifier getModel(boolean isGui, ItemStack stack) {
        return isGui ? Carrion.id("carrion_cleaver") : Carrion.id("carrion_cleaver_in_hand");
    }

    @Override
    public List<Identifier> getModelsToLoad() {
        return Arrays.asList(
                Carrion.id("carrion_cleaver"),
                Carrion.id("carrion_cleaver_in_hand")
        );
    }
}
