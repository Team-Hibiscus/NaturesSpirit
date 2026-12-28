package net.hibiscus.natures_spirit.util;

import com.mojang.datafixers.util.Function3;
import com.mojang.datafixers.util.Function4;
import com.mojang.datafixers.util.Function5;
import net.hibiscus.natures_spirit.entity.AbstractCoconutEntity;
import net.hibiscus.natures_spirit.entity.CoconutEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DefaultDispenseItemBehavior;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.phys.Vec3;

import java.util.function.BiFunction;
import java.util.function.Function;

public class NSCoconutDispensorBehaviour<T extends AbstractCoconutEntity> extends DefaultDispenseItemBehavior {

  private final DefaultDispenseItemBehavior defaultDispenseItemBehavior;
  private final BiFunction<EntityType<T>, Level, T> constructor;
  private final EntityType<T> entityType;

  public NSCoconutDispensorBehaviour(BiFunction<EntityType<T>, Level, T> constructor, EntityType<T> entityType) {
    this.defaultDispenseItemBehavior = new DefaultDispenseItemBehavior();
    this.constructor = constructor;
    this.entityType = entityType;
  }

  public ItemStack execute(BlockSource blockSource, ItemStack item) {
    Direction direction = blockSource.state().getValue(DispenserBlock.FACING);
    ServerLevel serverLevel = blockSource.level();
    Vec3 vec3 = blockSource.center();
    double e = vec3.x() + (double)direction.getStepX();
    double f = vec3.y() + (double)direction.getStepY();
    double g = vec3.z() + (double)direction.getStepZ();
    BlockPos blockPos = blockSource.pos().relative(direction);

    if (!serverLevel.getBlockState(blockPos).is(BlockTags.REPLACEABLE)) {
      return this.defaultDispenseItemBehavior.dispense(blockSource, item);
    }

    AbstractCoconutEntity coconutEntity = constructor.apply(entityType, serverLevel);
    coconutEntity.setPos(e, f, g);
    EntityType.createDefaultStackConfig(serverLevel, item, null).accept(coconutEntity);
    serverLevel.addFreshEntity(coconutEntity);
    item.shrink(1);
    return item;
  }

  protected void playSound(BlockSource blockSource) {
    blockSource.level().levelEvent(1000, blockSource.pos(), 0);
  }



}
