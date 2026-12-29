package net.hibiscus.natures_spirit.blocks;

import com.mojang.serialization.MapCodec;
import net.hibiscus.natures_spirit.registration.NSBlocks;
import net.hibiscus.natures_spirit.registration.NSCriteria;
import net.hibiscus.natures_spirit.registration.NSEntityTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class CoconutBlock extends Block implements SimpleWaterloggedBlock {

  public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;
  public static final DirectionProperty FACING = BlockStateProperties.FACING_HOPPER;
  public static final VoxelShape SHAPE =  Block.box(3.0, 0.0, 3.0, 13.0, 10.0, 13.0);
  public static final VoxelShape INTERACTION_SHAPE =  Block.box(4.0, 1.0, 4.0, 12.0, 9.0, 12.0);
  public static final VoxelShape EAST_SHAPE =  Block.box(2.0, 3.0, 3.0, 12.0, 13.0, 13.0);
  public static final VoxelShape INTERACTION_EAST_SHAPE =  Block.box(3.0, 4.0, 4.0, 11.0, 12.0, 12.0);
  public static final VoxelShape WEST_SHAPE =  Block.box(4.0, 3.0, 3.0, 14.0, 13.0, 13.0);
  public static final VoxelShape INTERACTION_WEST_SHAPE =  Block.box(5.0, 4.0, 4.0, 13.0, 12.0, 12.0);
  public static final VoxelShape NORTH_SHAPE =  Block.box(3.0, 3.0, 4.0, 13.0, 13.0, 14.0);
  public static final VoxelShape INTERACTION_NORTH_SHAPE =  Block.box(4.0, 4.0, 5.0, 12.0, 12.0, 13.0);
  public static final VoxelShape SOUTH_SHAPE =  Block.box(3.0, 3.0, 2.0, 13.0, 13.0, 12.0);
  public static final VoxelShape INTERACTION_SOUTH_SHAPE =  Block.box(4.0, 4.0, 3.0, 12.0, 12.0, 11.0);
  public static final VoxelShape CEILING_SHAPE =  Block.box(3.0, 3.0, 3.0, 13.0, 13.0, 13.0);
  public static final VoxelShape INTERACTION_CEILING_SHAPE =  Block.box(4.0, 4.0, 4.0, 12.0, 12.0, 12.0);


  public CoconutBlock(Properties settings) {
    super(settings);
    this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH).setValue(WATERLOGGED, false));
  }

  @Override
  protected MapCodec<? extends FallingBlock> codec() {
    return null;
  }

  @Override
  protected BlockState updateShape(BlockState state, Direction direction, BlockState neighborState, LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
    if (pos.getY() >= level.getMinBuildHeight() && level.getBlockState(pos.relative(state.getValue(FACING).getOpposite())).isAir()) {
      NSEntityTypes.COCONUT.get().spawn((ServerLevel) level, pos, MobSpawnType.TRIGGERED);
      level.removeBlock(pos, false);
    }
    return super.updateShape(state, direction, neighborState, level, pos, neighborPos);
  }

  @Override
  public BlockState getStateForPlacement(BlockPlaceContext ctx) {
    Direction direction = ctx.getClickedFace();
    FluidState fluidState = ctx.getLevel().getFluidState(ctx.getClickedPos());
    return this.defaultBlockState().setValue(FACING, direction).setValue(WATERLOGGED, fluidState.is(FluidTags.WATER) && fluidState.getAmount() == 8);
  }

  @Override
  protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
    builder.add(FACING, WATERLOGGED);
  }

  @Override
  public InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
    if (!player.addItem(new ItemStack(NSBlocks.COCONUT.get(), 1))){
      player.drop(new ItemStack(NSBlocks.COCONUT.get(), 1), false);
    }
    level.removeBlock(pos, false);

    RandomSource random = level.getRandom();

    level.playLocalSound(pos, SoundEvents.ITEM_PICKUP, SoundSource.PLAYERS,
        0.2F,
        ((random.nextFloat() - random.nextFloat()) * 0.7F + 1.0F) * 2.0F,
        false);

    return super.useWithoutItem(state, level, pos, player, hit);
  }


  @Override
  protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
    return switch (state.getValue(FACING)) {
      case DOWN -> INTERACTION_CEILING_SHAPE;
      case UP -> INTERACTION_SHAPE;
      case NORTH -> INTERACTION_NORTH_SHAPE;
      case SOUTH -> INTERACTION_SOUTH_SHAPE;
      case WEST -> INTERACTION_WEST_SHAPE;
      case EAST -> INTERACTION_EAST_SHAPE;
    };
  }

  @Override
  public FluidState getFluidState(BlockState state) {
    return state.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
  }

  @Override
  public BlockState rotate(BlockState state, Rotation rotation) {
    return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
  }

  @Override
  public BlockState mirror(BlockState state, Mirror mirror) {
    return state.setValue(FACING, mirror.mirror(state.getValue(FACING)));
  }

  @Override
  public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
    return level.getBlockState(pos.relative(state.getValue(FACING).getOpposite())).isFaceSturdy(level, pos.relative(state.getValue(FACING).getOpposite()), state.getValue(FACING));
  }

  @Override
  public VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
    return switch (state.getValue(FACING)) {
      case DOWN -> CEILING_SHAPE;
      case UP -> SHAPE;
      case NORTH -> NORTH_SHAPE;
      case SOUTH -> SOUTH_SHAPE;
      case WEST -> WEST_SHAPE;
      case EAST -> EAST_SHAPE;
    };
  }

  @Override
  public void onProjectileHit(Level level, BlockState state, BlockHitResult hit, Projectile projectile) {
    Entity entity = projectile.getOwner();
    if (entity instanceof ServerPlayer serverPlayerEntity) {
      NSCriteria.COCONUT_HIT_CRITERION.get().trigger(serverPlayerEntity, projectile);
    }
    if (!state.getValue(WATERLOGGED)) {
      if (!level.isClientSide()) {
        NSEntityTypes.COCONUT.get().spawn((ServerLevel) level, hit.getBlockPos(), MobSpawnType.TRIGGERED);
      }
      level.removeBlock(hit.getBlockPos(), false);
    } else {
      level.destroyBlock(hit.getBlockPos(), true);
    }
  }
}
