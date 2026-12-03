package net.hibiscus.natures_spirit.events;

import net.hibiscus.natures_spirit.NaturesSpirit;
import net.hibiscus.natures_spirit.blocks.BranchingTrunkBlock;
import net.hibiscus.natures_spirit.registration.NSBlocks;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.util.TriState;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

@EventBusSubscriber(modid = NaturesSpirit.MOD_ID)
public class NSNeoEvents {
  @SubscribeEvent
  public static void interactEvent(PlayerInteractEvent.RightClickBlock event) {
    BlockPos blockPos = event.getPos();
    BlockState blockState = event.getLevel().getBlockState(blockPos);
    Level world = event.getLevel();
    Player player = event.getEntity();
    InteractionHand hand = event.getHand();

    if ((blockState.is(NSBlocks.JOSHUA_WOOD_SET.getJoshuaLog().get()) || blockState.is(NSBlocks.ALLUAUDIA.get())) && player.getItemInHand(hand).is(ItemTags.AXES)) {
      Block block = blockState.is(NSBlocks.JOSHUA_WOOD_SET.getJoshuaLog().get()) ? NSBlocks.JOSHUA_WOOD_SET.getStrippedJoshuaLog().get() : NSBlocks.STRIPPED_ALLUAUDIA.get();
      BlockState blockState2 = block.defaultBlockState().setValue(BranchingTrunkBlock.DOWN, blockState.getValue(BranchingTrunkBlock.DOWN)).setValue(
          BranchingTrunkBlock.UP,
          blockState.getValue(BranchingTrunkBlock.UP)
      ).setValue(BranchingTrunkBlock.NORTH, blockState.getValue(BranchingTrunkBlock.NORTH)).setValue(
          BranchingTrunkBlock.SOUTH,
          blockState.getValue(BranchingTrunkBlock.SOUTH)
      ).setValue(BranchingTrunkBlock.EAST, blockState.getValue(BranchingTrunkBlock.EAST)).setValue(BranchingTrunkBlock.WEST, blockState.getValue(BranchingTrunkBlock.WEST)).setValue(
          BranchingTrunkBlock.WATERLOGGED,
          blockState.getValue(BranchingTrunkBlock.WATERLOGGED)
      ).setValue(BranchingTrunkBlock.SHEARED, blockState.getValue(BranchingTrunkBlock.SHEARED));
      world.playSound(player, blockPos, SoundEvents.AXE_STRIP, SoundSource.BLOCKS, 1.0F, 1.0F);

      if (player instanceof ServerPlayer) {
        CriteriaTriggers.ITEM_USED_ON_BLOCK.trigger((ServerPlayer) player, blockPos, player.getItemInHand(hand));
      }

      world.setBlock(blockPos, blockState2, 11);
      world.gameEvent(GameEvent.BLOCK_CHANGE, blockPos, GameEvent.Context.of(player, blockState2));
      if (player != null) {
        player.getItemInHand(hand).setDamageValue(player.getItemInHand(hand).getDamageValue() + 1);
      }

      event.setCancellationResult(InteractionResult.sidedSuccess(world.isClientSide));
      event.setCanceled(true);
    }
    
    if (blockState.is(BlockTags.CAULDRONS) && event.getItemStack().is(Items.MILK_BUCKET) && !blockState.is(NSBlocks.MILK_CAULDRON.get())) {
      event.setUseItem(TriState.FALSE);
      world.playSound(player, blockPos, SoundEvents.BUCKET_EMPTY, SoundSource.BLOCKS, 1.0F, 1.0F);
      if (player instanceof ServerPlayer) {
        CriteriaTriggers.ITEM_USED_ON_BLOCK.trigger((ServerPlayer) player, blockPos, event.getItemStack());
      }
      world.setBlock(blockPos, NSBlocks.MILK_CAULDRON.get().defaultBlockState(), 11);
      world.gameEvent(GameEvent.BLOCK_CHANGE, blockPos, GameEvent.Context.of(player, NSBlocks.MILK_CAULDRON.get().defaultBlockState()));
      if (!player.isCreative() && !player.isSpectator()) {
        player.setItemInHand(hand, new ItemStack(Items.BUCKET));
      }
      event.setCancellationResult(InteractionResult.sidedSuccess(world.isClientSide));
      event.setCanceled(true);
    }
    if (blockState.is(BlockTags.CAULDRONS) && event.getItemStack().is(NSBlocks.CHEESE_BUCKET.get()) && !blockState.is(NSBlocks.CHEESE_CAULDRON.get())) {
      world.playSound(player, blockPos, SoundEvents.BUCKET_EMPTY, SoundSource.BLOCKS, 1.0F, 1.0F);
      if (player instanceof ServerPlayer) {
        CriteriaTriggers.ITEM_USED_ON_BLOCK.trigger((ServerPlayer) player, blockPos, event.getItemStack());
      }
      world.setBlock(blockPos, NSBlocks.CHEESE_CAULDRON.get().defaultBlockState(), 11);
      world.gameEvent(GameEvent.BLOCK_CHANGE, blockPos, GameEvent.Context.of(player, NSBlocks.CHEESE_CAULDRON.get().defaultBlockState()));
      if (!player.isCreative() && !player.isSpectator()) {
        player.setItemInHand(hand, new ItemStack(Items.BUCKET));
      }
      event.setCancellationResult(InteractionResult.sidedSuccess(world.isClientSide));
      event.setCanceled(true);
    }
  }
}
