package net.hibiscus.natures_spirit.registration.sets.wood_sets;

import net.hibiscus.natures_spirit.entity.NSBoatEntity;
import net.hibiscus.natures_spirit.util.NSHolder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.material.MapColor;

import java.util.function.Supplier;

import static net.hibiscus.natures_spirit.platform.Services.registry;

public abstract class ALogWoodSet extends AWoodSet {
  protected NSHolder<Block, RotatedPillarBlock> log;
  protected NSHolder<Block, RotatedPillarBlock> strippedLog;

  public ALogWoodSet(String name, MapColor sideColor, MapColor topColor, Supplier<NSBoatEntity.Type> boatType) {
    super(name, sideColor, topColor, boatType);
  }

  @Override
  public void registerWood() {
    super.registerWood();
    log = createLog();
    strippedLog = createStrippedLog();
  }

  protected NSHolder<Block, RotatedPillarBlock> createLog() {
    String blockID = getLogName();
    return registry().registerBlockWithItem(blockID, () -> log(topColor, sideColor));
  }

  protected NSHolder<Block, RotatedPillarBlock> createStrippedLog() {
    String blockID = "stripped_" + getLogName();
    return registry().registerBlockWithItem(blockID, () -> log(topColor, sideColor));
  }

  protected String getLogName() {
    return getName() + "_log";
  }

  public NSHolder<Block, RotatedPillarBlock> getLog() {return log;}

  public NSHolder<Block, RotatedPillarBlock> getStrippedLog() {return strippedLog;}
}
