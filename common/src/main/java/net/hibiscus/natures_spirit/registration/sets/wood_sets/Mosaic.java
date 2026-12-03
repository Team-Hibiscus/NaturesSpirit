package net.hibiscus.natures_spirit.registration.sets.wood_sets;

import net.minecraft.world.level.block.Block;

import java.util.function.Supplier;


public interface Mosaic {
  Supplier<Block> getMosaic();

  Supplier<Block> getMosaicStairs();

  Supplier<Block> getMosaicSlab();
}
