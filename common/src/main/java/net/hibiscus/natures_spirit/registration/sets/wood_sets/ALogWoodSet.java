package net.hibiscus.natures_spirit.registration.sets.wood_sets;

import net.hibiscus.natures_spirit.entity.NSBoatEntity;
import net.hibiscus.natures_spirit.util.NSBlockItemHolder;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.material.MapColor;

import java.util.List;
import java.util.function.Supplier;

import static net.hibiscus.natures_spirit.platform.Services.registry;

public abstract class ALogWoodSet extends AWoodSet {
  protected NSBlockItemHolder<RotatedPillarBlock> log;
  protected NSBlockItemHolder<RotatedPillarBlock> strippedLog;

  public ALogWoodSet(String name, MapColor sideColor, MapColor topColor, Supplier<NSBoatEntity.Type> boatType) {
    super(name, sideColor, topColor, boatType);
  }

  @Override
  public void registerWood() {
    super.registerWood();
    log = createLog();
    strippedLog = createStrippedLog();
    allBlocks.addAll(List.of(getLog(), getStrippedLog()));
  }

  protected NSBlockItemHolder<RotatedPillarBlock> createLog() {
    String blockID = getLogName();
    return registry().registerBlockWithItem(blockID, () -> log(topColor, sideColor));
  }

  protected NSBlockItemHolder<RotatedPillarBlock> createStrippedLog() {
    String blockID = "stripped_" + getLogName();
    return registry().registerBlockWithItem(blockID, () -> log(topColor, sideColor));
  }

  protected String getLogName() {
    return getName() + "_log";
  }

  public NSBlockItemHolder<RotatedPillarBlock> getLog() {return log;}

  public NSBlockItemHolder<RotatedPillarBlock> getStrippedLog() {return strippedLog;}
}
