package net.hibiscus.natures_spirit.registration.sets.wood_sets;

import net.hibiscus.natures_spirit.blocks.BranchingTrunkBlock;
import net.hibiscus.natures_spirit.entity.NSBoatEntity;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;

import java.util.function.Supplier;

import static net.hibiscus.natures_spirit.platform.Services.registry;

public class JoshuaWoodSet extends WoodSet implements Mosaic {
  private Supplier<Block> joshuaLog;
  private Supplier<Block> strippedJoshuaLog;
  private Supplier<Block> bundle;
  private Supplier<Block> strippedBundle;

  private Supplier<Block> mosaic;
  private Supplier<Block> mosaicStairs;
  private Supplier<Block> mosaicSlab;

  public JoshuaWoodSet(String name, MapColor sideColor, MapColor topColor, Supplier<NSBoatEntity.Type> boatType) {
    super(name, sideColor, topColor, boatType);
  }

  @Override
  public void registerWood() {
    joshuaLog = createJoshuaLog();
    strippedJoshuaLog = createStrippedJoshuaLog();
    bundle = createBundle();
    strippedBundle = createStrippedBundle();

    mosaic = createMosaic();
    mosaicStairs = createMosaicStairs();
    mosaicSlab = createMosaicSlab();
    super.registerWood();
  }

  private Supplier<Block> createJoshuaLog() {
    return registry().registerBlock(getName() + "_log", () -> new BranchingTrunkBlock(BlockBehaviour.Properties.of().ignitedByLava().mapColor(MapColor.COLOR_GRAY).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD)));
  }

  private Supplier<Block> createStrippedJoshuaLog() {
    return registry().registerBlock("stripped_" + getName() + "_log", () -> new BranchingTrunkBlock(BlockBehaviour.Properties.of().ignitedByLava().mapColor(MapColor.COLOR_GRAY).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD)));
  }

  private Supplier<Block> createBundle() {
    String blockID = getName() + "_bundle";
    return registry().registerBlock(blockID, () -> log(topColor, sideColor));
  }

  private Supplier<Block> createStrippedBundle() {
    String blockID = "stripped_" + getName() + "_bundle";
    return registry().registerBlock(blockID, () -> log(topColor, sideColor));
  }

  public Supplier<Block> getBundle() {
    return bundle;
  }

  public Supplier<Block> getStrippedBundle() {
    return strippedBundle;
  }

  public Supplier<Block> getJoshuaLog() {
    return joshuaLog;
  }

  public Supplier<Block> getStrippedJoshuaLog() {
    return strippedJoshuaLog;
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
