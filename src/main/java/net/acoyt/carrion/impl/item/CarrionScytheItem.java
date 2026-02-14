package net.acoyt.carrion.impl.item;

import net.acoyt.acornlib.api.item.CustomHitParticleItem;
import net.acoyt.acornlib.api.item.CustomHitSoundItem;
import net.acoyt.acornlib.api.item.ShieldBreaker;
import net.acoyt.acornlib.api.util.ParticleUtils;
import net.acoyt.acornlib.impl.client.particle.SweepParticleEffect;
import net.acoyt.carrion.api.carrion.CarrionItem;
import net.acoyt.carrion.api.item.CritEffectItem;
import net.acoyt.carrion.api.item.GuiVaryingItem;
import net.acoyt.carrion.impl.Carrion;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;

import java.util.Arrays;
import java.util.List;

public class CarrionScytheItem extends CarrionItem implements CustomHitParticleItem, CustomHitSoundItem, ShieldBreaker, CritEffectItem, GuiVaryingItem {
    public CarrionScytheItem(Settings settings) {
        super(settings);
    }

    public void spawnHitParticles(PlayerEntity player, Entity target) {
        ParticleUtils.spawnSweepParticles(new SweepParticleEffect(0xFFE9DFB8, 0xFF9D806E), player);
    }

    public void playHitSound(PlayerEntity player, Entity target) {
        player.playSound(SoundEvents.ENTITY_ZOMBIE_ATTACK_IRON_DOOR, 1.0F, (float) (1.0F + player.getRandom().nextGaussian() / 10.0F)); // 0.8-1.2
    }

    public int shieldCooldown(ItemStack stack) {
        return 106;
    }

    public void critEffect(PlayerEntity player, ItemStack stack, Entity target) {
        float strength = 1.0F;
        if (target instanceof LivingEntity living) {
            strength = (float)(0.25f * (1.0 - living.getAttributeValue(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE)));
        }

        target.setVelocity(player.getPos().subtract(target.getPos()).multiply(strength));
        target.velocityModified = true;
    }
    
    // Gui
    @Override
    public Identifier getModel(boolean isGui, ItemStack stack) {
        return isGui ? Carrion.id("carrion_scythe") : Carrion.id("carrion_scythe_in_hand");
    }

    @Override
    public List<Identifier> getModelsToLoad() {
        return Arrays.asList(
                Carrion.id("carrion_scythe"),
                Carrion.id("carrion_scythe_in_hand")
        );
    }
}
