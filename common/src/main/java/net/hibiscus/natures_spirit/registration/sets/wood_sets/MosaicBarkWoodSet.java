package net.hibiscus.natures_spirit.registration.sets.wood_sets;

import net.hibiscus.natures_spirit.entity.NSBoatEntity;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.MapColor;

import java.util.function.Supplier;


public class MosaicBarkWoodSet extends BarkWoodSet implements Mosaic {
  private Supplier<Block> mosaic;
  private Supplier<Block> mosaicStairs;
  private Supplier<Block> mosaicSlab;

  public MosaicBarkWoodSet(String name, MapColor sideColor, MapColor topColor, Supplier<NSBoatEntity.Type> boatType) {
    super(name, sideColor, topColor, boatType);
  }

  @Override
  public void registerWood() {
    mosaic = createMosaic();
    mosaicStairs = createMosaicStairs();
    mosaicSlab = createMosaicSlab();
    super.registerWood();
  }

  @Override
  public Supplier<Block> getMosaic() {
    return mosaic;
  }

  @Override
  public Supplier<Block> getMosaicStairs() {
    return mosaicStairs;
  }

  @Override
  public Supplier<Block> getMosaicSlab() {
    return mosaicSlab;
  }
}
