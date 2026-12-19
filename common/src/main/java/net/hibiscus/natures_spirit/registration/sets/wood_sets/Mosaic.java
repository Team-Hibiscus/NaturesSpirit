package net.hibiscus.natures_spirit.registration.sets.wood_sets;

import net.hibiscus.natures_spirit.util.NSHolder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;

import java.util.function.Supplier;


public interface Mosaic {
  NSHolder<Block, Block> getMosaic();

  NSHolder<Block, StairBlock> getMosaicStairs();

  NSHolder<Block, SlabBlock> getMosaicSlab();
}
