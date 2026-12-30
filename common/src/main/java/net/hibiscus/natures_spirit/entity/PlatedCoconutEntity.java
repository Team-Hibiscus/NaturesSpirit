package net.hibiscus.natures_spirit.entity;


import net.hibiscus.natures_spirit.NaturesSpirit;
import net.hibiscus.natures_spirit.registration.NSBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.util.ParticleUtils;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageSources;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Arrow;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LevelEvent;
import net.minecraft.world.level.block.entity.HopperBlockEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

import java.util.List;

public class PlatedCoconutEntity extends AbstractCoconutEntity {

    public PlatedCoconutEntity(EntityType<?> entityType, Level level) {
        super(entityType, level, 0.5F);
    }

  @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
      super.readAdditionalSaveData(compound);
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag compound) {
      super.addAdditionalSaveData(compound);
    }


    @Override
    public InteractionResult interact(Player player, InteractionHand hand) {
        if(player.getItemInHand(hand).is(Items.BONE_MEAL) && this.level().getBlockState(blockPosition()).is(BlockTags.REPLACEABLE) || this.level().getBlockState(blockPosition()).is(NSBlocks.COCONUT_TREE_SET.getSapling().get())) {
          ParticleUtils.spawnParticles(this.level(), this.blockPosition(), 6, 0.5F, 0.5F, false, ParticleTypes.HAPPY_VILLAGER);
          this.level().levelEvent(player, LevelEvent.PARTICLES_AND_SOUND_PLANT_GROWTH, this.blockPosition(), 5);
          player.getItemInHand(hand).consume(1, player);
          if (this.random.nextInt(5) == 1) {
            this.kill();
            this.level().setBlockAndUpdate(BlockPos.containing(this.position()), NSBlocks.COCONUT_TREE_SET.getSapling().get().defaultBlockState());
          }
        } else if (player.isShiftKeyDown() && hand == InteractionHand.MAIN_HAND) {
            this.kill();
            RandomSource random = this.level().getRandom();
            this.level().playLocalSound(player.blockPosition(), SoundEvents.ITEM_PICKUP, SoundSource.PLAYERS,
              0.2F,
              ((random.nextFloat() - random.nextFloat()) * 0.7F + 1.0F) * 2.0F,
              false);
            if (!player.addItem(new ItemStack(NSBlocks.COCONUT.get(), 1))){
                player.drop(new ItemStack(NSBlocks.COCONUT.get(), 1), false);
            }
        }

        return super.interact(player, hand);
    }



    @Override
    protected void pushFunction() {

      Vec3 velocity = this.getDeltaMovement();

      if (!this.level().isClientSide()) {
        AABB search = this.getBoundingBox().expandTowards(velocity).inflate(1.0);
        EntityHitResult hit = ProjectileUtil.getEntityHitResult(this.level(), this, this.position(), this.position().add(velocity), search, Entity::canBeHitByProjectile);
        Entity target = hit != null ? hit.getEntity() : null;

        if (target != null) {
          Vec3 toTarget = target.getBoundingBox().getCenter().subtract(this.getBoundingBox().getCenter());
          float dmg = Mth.ceil(Mth.clamp( NaturesSpirit.clampDown((float) this.getDeltaMovement().length(), 0.375F) * 6.0F, (double)0.0F, (double)Integer.MAX_VALUE));

          if (dmg > 0 && velocity.dot(toTarget) > 0) {
            target.hurt(this.damageSources().anvil(this), dmg);
            return;
          }
        }
      }


        double friction = this.onGround() ? Math.pow(getBlockStateOn().getBlock().getFriction(), 0.5F) : 0.98;
        this.setDeltaMovement(this.getDeltaMovement().multiply(friction, 0.98, friction));

        List<Entity> nearby = this.level().getEntities(this, this.getBoundingBox().inflate(0.2, 0.2, 0.2), EntitySelector.pushableBy(this));
        for (Entity entity : nearby) {
            if (!this.level().isClientSide()) this.push(entity);
        }

    }

    @Override
    public void tick() {
        if (!level().isClientSide) {
            BlockPos feet = blockPosition();
            BlockPos below = BlockPos.containing(getX(), getY() - 0.125, getZ());
            BlockPos hopper = level().getBlockState(feet).is(Blocks.HOPPER) ? feet : level().getBlockState(below).is(Blocks.HOPPER) ? below : null;

            if(hopper != null){
                HopperBlockEntity h = (HopperBlockEntity) this.level().getBlockEntity(hopper);
                if(h != null && HopperBlockEntity.addItem(null, h, new ItemStack(NSBlocks.COCONUT.get()), null).isEmpty()) kill();
            }
        }

        super.tick();
    }
}
