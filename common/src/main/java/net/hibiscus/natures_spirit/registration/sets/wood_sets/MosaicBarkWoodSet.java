package net.hibiscus.natures_spirit.registration.sets.wood_sets;

import net.hibiscus.natures_spirit.entity.NSBoatEntity;
import net.hibiscus.natures_spirit.util.NSBlockItemHolder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.material.MapColor;

import java.util.List;
import java.util.function.Supplier;


public class MosaicBarkWoodSet extends BarkWoodSet implements Mosaic {
  private NSBlockItemHolder<Block> mosaic;
  private NSBlockItemHolder<StairBlock> mosaicStairs;
  private NSBlockItemHolder<SlabBlock> mosaicSlab;

  public MosaicBarkWoodSet(String name, MapColor sideColor, MapColor topColor, Supplier<NSBoatEntity.Type> boatType) {
    super(name, sideColor, topColor, boatType);
  }

  @Override
  public void registerWood() {
    super.registerWood();
    mosaic = createMosaic();
    mosaicStairs = createMosaicStairs();
    mosaicSlab = createMosaicSlab();
    allBlocks.addAll(List.of(getMosaic(), getMosaicStairs(), getMosaicSlab()));
  }

  @Override
  public NSBlockItemHolder<Block> getMosaic() {
    return mosaic;
  }

  @Override
  public NSBlockItemHolder<StairBlock> getMosaicStairs() {
    return mosaicStairs;
  }

  @Override
  public NSBlockItemHolder<SlabBlock> getMosaicSlab() {
    return mosaicSlab;
  }
}
