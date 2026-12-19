package net.hibiscus.natures_spirit.registration.sets.wood_sets;

import net.hibiscus.natures_spirit.entity.NSBoatEntity;
import net.hibiscus.natures_spirit.util.NSHolder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.material.MapColor;

import java.util.function.Supplier;

import static net.hibiscus.natures_spirit.platform.Services.registry;

public class BarkWoodSet extends ALogWoodSet {

  private NSHolder<Block, RotatedPillarBlock> wood;
  private NSHolder<Block, RotatedPillarBlock> strippedWood;

  public BarkWoodSet(String name, MapColor sideColor, MapColor topColor, Supplier<NSBoatEntity.Type> boatType) {
    super(name, sideColor, topColor, boatType);
  }

  @Override
  public void registerWood() {
    super.registerWood();
    wood = createWood();
    strippedWood = createStrippedWood();
  }

  private NSHolder<Block, RotatedPillarBlock> createWood() {
    String blockID = getBarkName();
    return registry().registerBlockWithItem(blockID, () -> log(sideColor, sideColor));
  }

  private NSHolder<Block, RotatedPillarBlock> createStrippedWood() {
    String blockID = "stripped_" + getBarkName();
    return registry().registerBlockWithItem(blockID, () -> log(topColor, topColor));
  }

  protected String getBarkName() {
    return getName() + "_wood";
  }

  public NSHolder<Block, RotatedPillarBlock> getWood() {
    return wood;
  }

  public NSHolder<Block, RotatedPillarBlock> getStrippedWood() {
    return strippedWood;
  }
}
