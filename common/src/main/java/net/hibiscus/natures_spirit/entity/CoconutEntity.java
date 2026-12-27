package net.hibiscus.natures_spirit.entity;


import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundBlockUpdatePacket;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.Container;
import net.minecraft.world.Containers;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.DirectionalPlaceContext;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.DecoratedPotBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class CoconutEntity extends Entity implements Container, Leashable {


  private final SimpleContainer inv = new SimpleContainer(1);
  private Leashable.LeashData leashData;

    public CoconutEntity(EntityType<?> entityType, Level level) {
        super(entityType, level);
    }


    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {

    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
      this.leashData = this.readLeashData(compound);
    }


    @Override
    protected void addAdditionalSaveData(CompoundTag compound) {
      this.writeLeashData(compound, this.leashData);
    }


    public SimpleContainer getInv() {
        return this.inv;
    }

    @Override
    public int getContainerSize() {
        return this.inv.getContainerSize();
    }

    @Override
    public boolean isEmpty() {
        return this.inv.isEmpty();
    }

    @Override
    public ItemStack getItem(int i) {
        return this.inv.getItem(i);
    }

    @Override
    public ItemStack removeItem(int i, int amt) {
        return this.inv.removeItem(i,amt);
    }

    @Override
    public ItemStack removeItemNoUpdate(int i) {
        return this.inv.removeItemNoUpdate(i);
    }

    @Override
    public void setItem(int i, ItemStack itemStack) {
        this.inv.setItem(i, itemStack);
    }

    @Override
    public void setChanged() {
        this.inv.setChanged();
    }

    @Override
    public boolean stillValid(Player player) {
        return this.inv.stillValid(player);
    }

    @Override
    public void clearContent() {
        this.inv.clearContent();
    }


  public boolean canBeCollidedWith() {
    return true;
  }

  @Override
  public boolean isPushable() {
    return true;
  }

  @Override
  protected double getDefaultGravity() {
    return 0.08f;
  }

  @Override
  public boolean canBeHitByProjectile() {
    return true;
  }

  @Override
  public boolean isPickable() {
    return !this.isRemoved();
  }

  @Override
  public boolean isAlive() {
    return true;
  }

  @Override
  public boolean isPushedByFluid() {
    return true;
  }



  public void tick() {
    super.tick();
    this.noPhysics = false;
    if (this.isInWater() && this.getFluidHeight(FluidTags.WATER) > 0.1F) {
      this.setUnderwaterMovement();
    } else if (this.isInLava() && this.getFluidHeight(FluidTags.LAVA) > 0.1F) {
      this.setUnderLavaMovement();
    } else {
      this.applyGravity();
    }
    this.move(MoverType.SELF, this.getDeltaMovement());

    double friction = this.onGround() ? Math.min(.9f, getBlockStateOn().getBlock().getFriction() * 1.5) : 0.98;
    this.setDeltaMovement(this.getDeltaMovement().multiply(friction, 0.98, friction));

    // cuz of collision, need to inflate

    List<Entity> nearby = this.level().getEntities(this, this.getBoundingBox().inflate(0.2, 0.2, 0.2), EntitySelector.pushableBy(this));
    for (Entity entity : nearby) {
      this.push(entity);
    }

  }

  private void setUnderwaterMovement() {
    Vec3 vec3 = this.getDeltaMovement();
    this.setDeltaMovement(vec3.x * 0.99F, vec3.y + (double)(vec3.y < 0.08F ? 5.0E-4F : 0.0F), vec3.z * 0.99F);
  }

  private void setUnderLavaMovement() {
    Vec3 vec3 = this.getDeltaMovement();
    this.setDeltaMovement(vec3.x * 0.95F, vec3.y + (double)(vec3.y < 0.08F ? 5.0E-4F : 0.0F), vec3.z * 0.95F);
  }

  @Override
  public @Nullable LeashData getLeashData() {
    return leashData;
  }

  @Override
  public void setLeashData(@Nullable Leashable.LeashData leashData) {
    this.leashData = leashData;
  }

  @Override
  public void dropLeash(boolean broadcastPacket, boolean dropLeash) {
    Leashable.super.dropLeash(broadcastPacket, dropLeash);
  }

  @Override
  public void leashTooFarBehaviour() {
    Leashable.super.leashTooFarBehaviour();
  }


  @Override
  public void closeRangeLeashBehaviour(Entity entity) {
    Leashable.super.closeRangeLeashBehaviour(entity);
    double distance = this.distanceTo(entity);
    if (distance > 2.0) {
      Vec3 pull = entity.position().subtract(this.position()).normalize().multiply(0.03, 0.15, 0.03);
      this.setDeltaMovement(this.getDeltaMovement().add(pull.x, pull.y, pull.z));
    }
  }

  @Override
  public boolean handleLeashAtDistance(Entity leashHolder, float distance) {
    return true;
  }

  @Override
  public void onExplosionHit(@Nullable Entity entity) {
    if (entity != null) {
//      this.setDeltaMovement(this.getDeltaMovement().add(entity.getDeltaMovement().scale(1)));
    }
    super.onExplosionHit(entity);
  }
}
