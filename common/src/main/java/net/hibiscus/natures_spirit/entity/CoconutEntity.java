package net.hibiscus.natures_spirit.entity;


import net.hibiscus.natures_spirit.registration.NSBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.Hopper;
import net.minecraft.world.level.block.entity.HopperBlockEntity;

import java.util.List;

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
        if(player.getItemInHand(hand).is(Items.BONE_MEAL) && this.level().getBlockState(BlockPos.containing(position())).is(BlockTags.REPLACEABLE)) {
            this.kill();
            this.level().setBlockAndUpdate(BlockPos.containing(this.position()), NSBlocks.COCONUT_TREE_SET.getSapling().get().defaultBlockState());
        } else if (player.isShiftKeyDown() && hand == InteractionHand.MAIN_HAND) {
            this.kill();
            if (!player.addItem(new ItemStack(NSBlocks.COCONUT_BLOCK.asItem(), 1))){
                player.drop(new ItemStack(NSBlocks.COCONUT_BLOCK.asItem(), 1), false);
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
                if(h != null && HopperBlockEntity.addItem(null, h, new ItemStack(NSBlocks.COCONUT_BLOCK.asItem()), null).isEmpty()) kill();
            }
        }

        super.tick();
    }
}
