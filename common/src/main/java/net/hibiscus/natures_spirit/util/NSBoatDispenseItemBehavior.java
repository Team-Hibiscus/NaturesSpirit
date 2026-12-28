package net.hibiscus.natures_spirit.util;

import net.hibiscus.natures_spirit.entity.NSBoatEntity;
import net.hibiscus.natures_spirit.entity.NSChestBoatEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DefaultDispenseItemBehavior;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.phys.Vec3;

public class NSBoatDispenseItemBehavior extends DefaultDispenseItemBehavior {

  private final NSBoatEntity.Type type;
  private final boolean isChestBoat;
  private final DefaultDispenseItemBehavior defaultDispenseItemBehavior;

  public NSBoatDispenseItemBehavior(NSBoatEntity.Type type) {
    this(type, false);
  }

  public NSBoatDispenseItemBehavior(NSBoatEntity.Type type, boolean isChestBoat) {
    this.defaultDispenseItemBehavior = new DefaultDispenseItemBehavior();
    this.type = type;
    this.isChestBoat = isChestBoat;
  }

  public ItemStack execute(BlockSource blockSource, ItemStack item) {
    Direction direction = (Direction)blockSource.state().getValue(DispenserBlock.FACING);
    ServerLevel serverLevel = blockSource.level();
    Vec3 vec3 = blockSource.center();
    double d = (double)0.5625F + (double)EntityType.BOAT.getWidth() / (double)2.0F;
    double e = vec3.x() + (double)direction.getStepX() * d;
    double f = vec3.y() + (double)((float)direction.getStepY() * 1.125F);
    double g = vec3.z() + (double)direction.getStepZ() * d;
    BlockPos blockPos = blockSource.pos().relative(direction);
    double h;
    if (serverLevel.getFluidState(blockPos).is(FluidTags.WATER)) {
      h = (double)1.0F;
    } else {
      if (!serverLevel.getBlockState(blockPos).isAir() || !serverLevel.getFluidState(blockPos.below()).is(FluidTags.WATER)) {
        return this.defaultDispenseItemBehavior.dispense(blockSource, item);
      }

      h = (double)0.0F;
    }

    Boat boat;

    if (this.isChestBoat) {
      NSChestBoatEntity nsBoatEntity = new NSChestBoatEntity(serverLevel, e, f + h, g);
      EntityType.createDefaultStackConfig(serverLevel, item, null).accept(nsBoatEntity);
      nsBoatEntity.setVariant(this.type);
      boat = nsBoatEntity;
    } else {
      NSBoatEntity nsBoatEntity = new NSBoatEntity(serverLevel, e, f + h, g);
      EntityType.createDefaultStackConfig(serverLevel, item, null).accept(nsBoatEntity);
      nsBoatEntity.setVariant(this.type);
      boat = nsBoatEntity;
    }

    boat.setYRot(direction.toYRot());
    serverLevel.addFreshEntity(boat);
    item.shrink(1);
    return item;
  }

  protected void playSound(BlockSource blockSource) {
    blockSource.level().levelEvent(1000, blockSource.pos(), 0);
  }



}
