package net.hibiscus.natures_spirit.registration.sets.wood_sets;

import net.hibiscus.natures_spirit.entity.NSBoatEntity;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.material.MapColor;

import java.util.function.Supplier;

import static net.hibiscus.natures_spirit.platform.Services.registry;

public abstract class LogWoodSet extends WoodSet {
  protected Supplier<Block> log;
  protected Supplier<Block> strippedLog;

  public LogWoodSet(String name, MapColor sideColor, MapColor topColor, Supplier<NSBoatEntity.Type> boatType) {
    super(name, sideColor, topColor, boatType);
  }

  @Override
  public void registerWood() {
    log = createLog();
    strippedLog = createStrippedLog();
    super.registerWood();
  }

  protected Supplier<Block> createLog() {
    String blockID = getLogName();
    return registry().registerBlock(blockID, () -> log(topColor, sideColor));
  }

  protected Supplier<Block> createStrippedLog() {
    String blockID = "stripped_" + getLogName();
    return registry().registerBlock(blockID, () -> log(topColor, sideColor));
  }

  protected String getLogName() {
    return getName() + "_log";
  }

  public Supplier<? extends Block> getLog() {return log;}

  public Supplier<? extends Block> getStrippedLog() {return strippedLog;}
}
