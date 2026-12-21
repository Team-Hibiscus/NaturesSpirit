package net.hibiscus.natures_spirit.registration.sets.wood_sets;

import net.hibiscus.natures_spirit.blocks.BranchingTrunkBlock;
import net.hibiscus.natures_spirit.entity.NSBoatEntity;
import net.hibiscus.natures_spirit.util.NSBlockItemHolder;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;

import java.util.List;
import java.util.function.Supplier;

import static net.hibiscus.natures_spirit.platform.Services.registry;

public class JoshuaWoodSet extends AWoodSet implements Mosaic {
  private NSBlockItemHolder<BranchingTrunkBlock> joshuaLog;
  private NSBlockItemHolder<BranchingTrunkBlock> strippedJoshuaLog;
  private NSBlockItemHolder<RotatedPillarBlock> bundle;
  private NSBlockItemHolder<RotatedPillarBlock> strippedBundle;

  private NSBlockItemHolder<Block> mosaic;
  private NSBlockItemHolder<StairBlock> mosaicStairs;
  private NSBlockItemHolder<SlabBlock> mosaicSlab;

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
    allBlocks.addAll(List.of(getJoshuaLog(), getStrippedJoshuaLog(), getBundle(), getStrippedBundle()));

    mosaic = createMosaic();
    mosaicStairs = createMosaicStairs();
    mosaicSlab = createMosaicSlab();
    allBlocks.addAll(List.of(getMosaic(), getMosaicStairs(), getMosaicSlab()));
  }

  private NSBlockItemHolder<BranchingTrunkBlock> createJoshuaLog() {
    return registry().registerBlockWithItem(getName() + "_log", () -> new BranchingTrunkBlock(BlockBehaviour.Properties.of().ignitedByLava().mapColor(MapColor.COLOR_GRAY).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD)));
  }

  private NSBlockItemHolder<BranchingTrunkBlock> createStrippedJoshuaLog() {
    return registry().registerBlockWithItem("stripped_" + getName() + "_log", () -> new BranchingTrunkBlock(BlockBehaviour.Properties.of().ignitedByLava().mapColor(MapColor.COLOR_GRAY).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD)));
  }

  private NSBlockItemHolder<RotatedPillarBlock> createBundle() {
    String blockID = getName() + "_bundle";
    return registry().registerBlockWithItem(blockID, () -> log(topColor, sideColor));
  }

  private NSBlockItemHolder<RotatedPillarBlock> createStrippedBundle() {
    String blockID = "stripped_" + getName() + "_bundle";
    return registry().registerBlockWithItem(blockID, () -> log(topColor, sideColor));
  }

  public NSBlockItemHolder<RotatedPillarBlock> getBundle() {
    return bundle;
  }

  public NSBlockItemHolder<RotatedPillarBlock> getStrippedBundle() {
    return strippedBundle;
  }

  public NSBlockItemHolder<BranchingTrunkBlock> getJoshuaLog() {
    return joshuaLog;
  }

  public NSBlockItemHolder<BranchingTrunkBlock> getStrippedJoshuaLog() {
    return strippedJoshuaLog;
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
