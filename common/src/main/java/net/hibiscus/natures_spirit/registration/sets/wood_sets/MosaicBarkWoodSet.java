package net.hibiscus.natures_spirit.registration.sets.wood_sets;

import net.hibiscus.natures_spirit.entity.NSBoatEntity;
import net.hibiscus.natures_spirit.util.NSHolder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.material.MapColor;

import java.util.function.Supplier;


public class MosaicBarkWoodSet extends BarkWoodSet implements Mosaic {
  private NSHolder<Block, Block> mosaic;
  private NSHolder<Block, StairBlock> mosaicStairs;
  private NSHolder<Block, SlabBlock> mosaicSlab;

  public MosaicBarkWoodSet(String name, MapColor sideColor, MapColor topColor, Supplier<NSBoatEntity.Type> boatType) {
    super(name, sideColor, topColor, boatType);
  }

  @Override
  public void registerWood() {
    super.registerWood();
    mosaic = createMosaic();
    mosaicStairs = createMosaicStairs();
    mosaicSlab = createMosaicSlab();
  }

  @Override
  public NSHolder<Block, Block> getMosaic() {
    return mosaic;
  }

  @Override
  public NSHolder<Block, StairBlock> getMosaicStairs() {
    return mosaicStairs;
  }

  @Override
  public NSHolder<Block, SlabBlock> getMosaicSlab() {
    return mosaicSlab;
  }
}
