package net.hibiscus.natures_spirit.entity;


import net.hibiscus.natures_spirit.registration.NSBlocks;
import net.hibiscus.natures_spirit.registration.NSEntityTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.ParticleUtils;
import net.minecraft.util.RandomSource;
import net.minecraft.world.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BoneMealItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.HopperBlockEntity;

public class CoconutEntity extends AbstractCoconutEntity {

    public CoconutEntity(EntityType<?> entityType, Level level) {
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
