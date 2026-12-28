package net.hibiscus.natures_spirit.items;

import net.hibiscus.natures_spirit.NSConfig;
import net.hibiscus.natures_spirit.entity.CoconutEntity;
import net.hibiscus.natures_spirit.registration.NSEntityTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.item.*;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

import java.util.Arrays;
import java.util.List;

public class CoconutItem extends BlockItem {


    public CoconutItem(Block block, Properties properties) {
        super(block, properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Direction dir = context.getClickedFace();
        Level level = context.getLevel();

        if(dir != Direction.UP){
            InteractionResult interactionresult = this.place(new BlockPlaceContext(context));
            if (!interactionresult.consumesAction()) {
                InteractionResult interactionresult1 = super.use(level, context.getPlayer(), context.getHand()).getResult();
                return interactionresult1 == InteractionResult.CONSUME ? InteractionResult.CONSUME_PARTIAL : interactionresult1;
            } else {
                return interactionresult;
            }
        } else{
            if(!level.isClientSide()) NSEntityTypes.COCONUT.get().spawn((ServerLevel) level, context.getClickedPos().above(), MobSpawnType.TRIGGERED);
            ItemStack itemstack = context.getItemInHand();
            itemstack.shrink(1);
            return InteractionResult.sidedSuccess(level.isClientSide);
        }
    }

    protected boolean canPlace(LevelReader level, BlockState state, BlockPos pos) {
        return state.canSurvive(level, pos);
    }

    @Override
    protected @Nullable BlockState getPlacementState(BlockPlaceContext context) {
        BlockState blockState = null;

        Direction[] directions = context.getNearestLookingDirections();
        for(Direction ignored : directions) {
            BlockState blockState2 = this.getBlock().getStateForPlacement(context);
            if (blockState2 != null && this.canPlace(context.getLevel(), blockState2, context.getClickedPos())) {
                blockState = blockState2;
                break;
            }
        }

        return blockState;
    }
}
