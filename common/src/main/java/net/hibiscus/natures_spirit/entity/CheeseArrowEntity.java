package net.hibiscus.natures_spirit.entity;

import net.hibiscus.natures_spirit.registration.NSBlocks;
import net.hibiscus.natures_spirit.registration.NSEntityTypes;
import net.hibiscus.natures_spirit.registration.NSParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import java.util.ArrayList;
import java.util.List;

public class CheeseArrowEntity extends AbstractArrow {


  public CheeseArrowEntity(EntityType<? extends CheeseArrowEntity> entityType, Level world) {
    super(entityType, world);
  }

  public CheeseArrowEntity(Level world, LivingEntity owner, ItemStack stack, ItemStack weapon) {
    super(NSEntityTypes.CHEESE_ARROW.get(), owner, world, stack, weapon);
  }

  public CheeseArrowEntity(double x, double y, double z, Level world, ItemStack stack, ItemStack weapon) {
    super(NSEntityTypes.CHEESE_ARROW.get(), x, y, z, world, stack, weapon);
  }

  public void tick() {
    super.tick();
    if (this.level().isClientSide && !this.inGround) {
      this.level().addParticle(NSParticleTypes.MILK_PARTICLE.get(), this.getX(), this.getY(), this.getZ(), 0D, 0D, 0D);
    }

  }

  protected void doPostHurtEffects(LivingEntity target) {
    for (MobEffectInstance instance: target.getActiveEffects()) {
      target.removeEffect(instance.getEffect());
      if (instance.getDuration() - 300 > 0) {
        target.addEffect(new MobEffectInstance(instance.getEffect(), instance.getDuration() - 300, instance.getAmplifier()));
      }
    }
    super.doPostHurtEffects(target);
  }

  public void addAdditionalSaveData(CompoundTag nbt) {
    super.addAdditionalSaveData(nbt);
  }

  public void readAdditionalSaveData(CompoundTag nbt) {
    super.readAdditionalSaveData(nbt);
  }

  @Override
  protected ItemStack getDefaultPickupItem() {
    return new ItemStack(NSBlocks.CHEESE_ARROW.get());
  }
}
