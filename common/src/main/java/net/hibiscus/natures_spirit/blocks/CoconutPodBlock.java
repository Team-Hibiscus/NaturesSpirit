package net.hibiscus.natures_spirit.blocks;

import com.mojang.serialization.MapCodec;
import net.hibiscus.natures_spirit.registration.NSBlocks;
import net.hibiscus.natures_spirit.registration.NSCriteria;
import net.hibiscus.natures_spirit.registration.NSEntityTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;


public class CoconutPodBlock extends HorizontalDirectionalBlock implements BonemealableBlock {
    public static final int MAX_AGE = 6;
    public static final IntegerProperty AGE;

  public static final VoxelShape SHAPE =  Block.box(0.0, 15.0, 0.0, 16.0, 16.0, 16.0);
  public static final VoxelShape EAST_SHAPE =  Block.box(2.0, 3.0, 3.0, 12.0, 13.0, 13.0);
  public static final VoxelShape INTERACTION_EAST_SHAPE =  Block.box(3.0, 4.0, 4.0, 11.0, 12.0, 12.0);
  public static final VoxelShape WEST_SHAPE =  Block.box(4.0, 3.0, 3.0, 14.0, 13.0, 13.0);
  public static final VoxelShape INTERACTION_WEST_SHAPE =  Block.box(5.0, 4.0, 4.0, 13.0, 12.0, 12.0);
  public static final VoxelShape NORTH_SHAPE =  Block.box(3.0, 3.0, 4.0, 13.0, 13.0, 14.0);
  public static final VoxelShape INTERACTION_NORTH_SHAPE =  Block.box(4.0, 4.0, 5.0, 12.0, 12.0, 13.0);
  public static final VoxelShape SOUTH_SHAPE =  Block.box(3.0, 3.0, 2.0, 13.0, 13.0, 12.0);
  public static final VoxelShape INTERACTION_SOUTH_SHAPE =  Block.box(4.0, 4.0, 3.0, 12.0, 12.0, 11.0);

  public static final VoxelShape MEDIUM_EAST_SHAPE = Block.box(3.0, 4.0, 4.0, 11.0, 12.0, 12.0);
  public static final VoxelShape MEDIUM_INTERACTION_EAST_SHAPE = Block.box(4.0, 5.0, 5.0, 10.0, 11.0, 11.0);
  public static final VoxelShape MEDIUM_WEST_SHAPE = Block.box(5.0, 4.0, 4.0, 13.0, 12.0, 12.0);
  public static final VoxelShape MEDIUM_INTERACTION_WEST_SHAPE = Block.box(6.0, 5.0, 5.0, 12.0, 11.0, 11.0);
  public static final VoxelShape MEDIUM_NORTH_SHAPE = Block.box(4.0, 4.0, 5.0, 12.0, 12.0, 13.0);
  public static final VoxelShape MEDIUM_INTERACTION_NORTH_SHAPE = Block.box(5.0, 5.0, 6.0, 11.0, 11.0, 12.0);
  public static final VoxelShape MEDIUM_SOUTH_SHAPE = Block.box(4.0, 4.0, 3.0, 12.0, 12.0, 11.0);
  public static final VoxelShape MEDIUM_INTERACTION_SOUTH_SHAPE = Block.box(5.0, 5.0, 4.0, 11.0, 11.0, 10.0);

    public CoconutPodBlock(Properties properties) {
        super(properties);
        this.registerDefaultState((BlockState)((BlockState)((BlockState)this.stateDefinition.any()).setValue(FACING, Direction.NORTH)).setValue(AGE, 0));
    }

    protected boolean isRandomlyTicking(BlockState state) {
        return (Integer)state.getValue(AGE) < MAX_AGE;
    }

    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (level.random.nextInt(5) == 0) {
            int i = (Integer)state.getValue(AGE);
            if (i < MAX_AGE) {
                level.setBlock(pos, (BlockState)state.setValue(AGE, i + 1), 2);
            }
        }
    }

  @Override
  protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {

    if (state.getValue(AGE) < 3) {
      return SHAPE;
    } else if (state.getValue(AGE) < 5) {
      return switch (state.getValue(FACING)) {
        case DOWN, UP -> SHAPE;
        case NORTH -> MEDIUM_INTERACTION_NORTH_SHAPE;
        case SOUTH -> MEDIUM_INTERACTION_SOUTH_SHAPE;
        case WEST -> MEDIUM_INTERACTION_WEST_SHAPE;
        case EAST -> MEDIUM_INTERACTION_EAST_SHAPE;
      };
    }

    return switch (state.getValue(FACING)) {
      case DOWN, UP -> SHAPE;
      case NORTH -> INTERACTION_NORTH_SHAPE;
      case SOUTH -> INTERACTION_SOUTH_SHAPE;
      case WEST -> INTERACTION_WEST_SHAPE;
      case EAST -> INTERACTION_EAST_SHAPE;
    };
  }
  @Override
  public VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {

    if (state.getValue(AGE) < 3) {
      return Block.box(0, 0, 0, 0, 0, 0);
    } else if (state.getValue(AGE) < 5) {
      return switch (state.getValue(FACING)) {
        case DOWN, UP -> SHAPE;
        case NORTH -> MEDIUM_NORTH_SHAPE;
        case SOUTH -> MEDIUM_SOUTH_SHAPE;
        case WEST -> MEDIUM_WEST_SHAPE;
        case EAST -> MEDIUM_EAST_SHAPE;
      };
    }

    return switch (state.getValue(FACING)) {
      case DOWN, UP -> SHAPE;
      case NORTH -> NORTH_SHAPE;
      case SOUTH -> SOUTH_SHAPE;
      case WEST -> WEST_SHAPE;
      case EAST -> EAST_SHAPE;
    };
  }

  protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        int i = (Integer)state.getValue(AGE);
        return !(i == MAX_AGE) && stack.is(Items.BONE_MEAL) ? ItemInteractionResult.SKIP_DEFAULT_BLOCK_INTERACTION : super.useItemOn(stack, state, level, pos, player, hand, hitResult);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (state.getValue(AGE) == MAX_AGE) {
            popResource(level, pos.below(), new ItemStack(NSBlocks.COCONUT.get(), 1));
            //level.playSound((Player)null, pos, SoundEvents.SWEET_BERRY_BUSH_PICK_BERRIES, SoundSource.BLOCKS, 1.0F, 0.8F + level.random.nextFloat() * 0.4F);
            BlockState blockstate = (BlockState)state.setValue(AGE, 0);
            level.setBlock(pos, blockstate, 2);
            level.gameEvent(GameEvent.BLOCK_CHANGE, pos, GameEvent.Context.of(player, blockstate));
            return InteractionResult.sidedSuccess(level.isClientSide);
        } else {
            return super.useWithoutItem(state, level, pos, player, hitResult);
        }
    }

    @Override
    protected void onProjectileHit(Level level, BlockState state, BlockHitResult hit, Projectile projectile) {
        Entity entity = projectile.getOwner();
        if (entity instanceof ServerPlayer serverPlayerEntity) {
            NSCriteria.COCONUT_HIT_CRITERION.get().trigger(serverPlayerEntity, projectile);
        }
        if(state.getValue(AGE) == MAX_AGE){
            if (!level.isClientSide) {
                NSEntityTypes.COCONUT.get().spawn((ServerLevel) level, hit.getBlockPos(), MobSpawnType.TRIGGERED);
            }
            level.setBlockAndUpdate(hit.getBlockPos(), state.setValue(AGE, 0));
        }
        super.onProjectileHit(level, state, hit, projectile);
    }

    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState blockstate = this.defaultBlockState();
        LevelReader levelreader = context.getLevel();
        BlockPos blockpos = context.getClickedPos();

        for(Direction direction : context.getNearestLookingDirections()) {
            if (direction.getAxis().isHorizontal()) {
                blockstate = (BlockState)blockstate.setValue(FACING, direction);
                if (blockstate.canSurvive(levelreader, blockpos)) {
                    return blockstate;
                }
            }
        }

        return null;
    }

    protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        BlockState blockstate = level.getBlockState(pos.relative((Direction)state.getValue(FACING)));
        return blockstate.is(NSBlocks.COCONUT_WOOD_SET.getBlockLogsTag());
    }

    protected BlockState updateShape(BlockState state, Direction facing, BlockState facingState, LevelAccessor level, BlockPos currentPos, BlockPos facingPos) {
        return facing == state.getValue(FACING) && !state.canSurvive(level, currentPos) ? Blocks.AIR.defaultBlockState() : super.updateShape(state, facing, facingState, level, currentPos, facingPos);
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{FACING, AGE});
    }


    @Override
    public boolean isValidBonemealTarget(LevelReader level, BlockPos pos, BlockState state) {
        return (Integer)state.getValue(AGE) < MAX_AGE;
    }

    public boolean isBonemealSuccess(Level level, RandomSource random, BlockPos pos, BlockState state) {
        return true;
    }

    public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state) {
        level.setBlock(pos, (BlockState)state.setValue(AGE, (Integer)state.getValue(AGE) + 1), 2);
    }

    @Override
    protected MapCodec<? extends HorizontalDirectionalBlock> codec() {
        return null;
    }

    protected boolean isPathfindable(@NotNull BlockState state, @NotNull PathComputationType pathComputationType) {return false;}

    static {
      AGE = IntegerProperty.create("age", 0, 6);
    }
}
