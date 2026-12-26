package net.hibiscus.natures_spirit.mixin;

import net.hibiscus.natures_spirit.NSConfig;
import net.hibiscus.natures_spirit.registration.NSBlocks;
import net.hibiscus.natures_spirit.util.NSColors;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.AnvilBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AnvilBlock.class)
public class AnvilBlockMixin {

  @Inject(method = "onLand", at = @At("HEAD"))
  private void onLand(Level world, BlockPos pos, BlockState fallingBlockState, BlockState currentStateInPos, FallingBlockEntity fallingBlockEntity, CallbackInfo info) {
    if (NSConfig.deepslateGenerator) {
      if (world.getBlockState(pos.below()).is(Blocks.STONE) && world.getBlockState(pos.below(2)).is(Blocks.MAGMA_BLOCK)) {
        world.setBlock(pos.below(), Blocks.DEEPSLATE.defaultBlockState(), AnvilBlock.UPDATE_CLIENTS);
      } else
      if (world.getBlockState(pos.below()).is(Blocks.CALCITE)) {
        world.setBlock(pos.below(), NSBlocks.CHALK_COLORED_SET.getAllBlocks().get(NSColors.WHITE).get().defaultBlockState(), AnvilBlock.UPDATE_CLIENTS);
      } else
      if (world.getBlockState(pos.below()).is(Blocks.CALCITE)) {
        world.setBlock(pos.below(), Blocks.DEEPSLATE.defaultBlockState(), AnvilBlock.UPDATE_CLIENTS);
      }
    }
  }
}
