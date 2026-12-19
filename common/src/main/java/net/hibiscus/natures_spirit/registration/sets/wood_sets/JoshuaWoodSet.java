package net.hibiscus.natures_spirit.registration.sets.wood_sets;

import net.hibiscus.natures_spirit.blocks.BranchingTrunkBlock;
import net.hibiscus.natures_spirit.entity.NSBoatEntity;
import net.hibiscus.natures_spirit.util.NSHolder;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;

import java.util.function.Supplier;

import static net.hibiscus.natures_spirit.platform.Services.registry;

public class JoshuaWoodSet extends AWoodSet implements Mosaic {
  private NSHolder<Block, BranchingTrunkBlock> joshuaLog;
  private NSHolder<Block, BranchingTrunkBlock> strippedJoshuaLog;
  private NSHolder<Block, RotatedPillarBlock> bundle;
  private NSHolder<Block, RotatedPillarBlock> strippedBundle;

  private NSHolder<Block, Block> mosaic;
  private NSHolder<Block, StairBlock> mosaicStairs;
  private NSHolder<Block, SlabBlock> mosaicSlab;

  public JoshuaWoodSet(String name, MapColor sideColor, MapColor topColor, Supplier<NSBoatEntity.Type> boatType) {
    super(name, sideColor, topColor, boatType);
  }

  @Override
  public void registerWood() {
    super.registerWood();
    joshuaLog = createJoshuaLog();
    strippedJoshuaLog = createStrippedJoshuaLog();
    bundle = createBundle();
    strippedBundle = createStrippedBundle();

    mosaic = createMosaic();
    mosaicStairs = createMosaicStairs();
    mosaicSlab = createMosaicSlab();
  }

  private NSHolder<Block, BranchingTrunkBlock> createJoshuaLog() {
    return registry().registerBlockWithItem(getName() + "_log", () -> new BranchingTrunkBlock(BlockBehaviour.Properties.of().ignitedByLava().mapColor(MapColor.COLOR_GRAY).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD)));
  }

  private NSHolder<Block, BranchingTrunkBlock> createStrippedJoshuaLog() {
    return registry().registerBlockWithItem("stripped_" + getName() + "_log", () -> new BranchingTrunkBlock(BlockBehaviour.Properties.of().ignitedByLava().mapColor(MapColor.COLOR_GRAY).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD)));
  }

  private NSHolder<Block, RotatedPillarBlock> createBundle() {
    String blockID = getName() + "_bundle";
    return registry().registerBlockWithItem(blockID, () -> log(topColor, sideColor));
  }

  private NSHolder<Block, RotatedPillarBlock> createStrippedBundle() {
    String blockID = "stripped_" + getName() + "_bundle";
    return registry().registerBlockWithItem(blockID, () -> log(topColor, sideColor));
  }

  public NSHolder<Block, RotatedPillarBlock> getBundle() {
    return bundle;
  }

  public NSHolder<Block, RotatedPillarBlock> getStrippedBundle() {
    return strippedBundle;
  }

  public NSHolder<Block, BranchingTrunkBlock> getJoshuaLog() {
    return joshuaLog;
  }

  public NSHolder<Block, BranchingTrunkBlock> getStrippedJoshuaLog() {
    return strippedJoshuaLog;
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
