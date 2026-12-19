package net.hibiscus.natures_spirit.registration.sets.wood_sets;

import net.hibiscus.natures_spirit.util.NSBlockItemHolder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;


public interface Mosaic {
  NSBlockItemHolder<Block> getMosaic();

  NSBlockItemHolder<StairBlock> getMosaicStairs();

  NSBlockItemHolder<SlabBlock> getMosaicSlab();
}
