package net.hibiscus.natures_spirit.registration.sets.wood_sets;

import net.hibiscus.natures_spirit.entity.NSBoatEntity;
import net.hibiscus.natures_spirit.util.NSBlockItemHolder;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.material.MapColor;

import java.util.List;
import java.util.function.Supplier;

import static net.hibiscus.natures_spirit.platform.Services.registry;

public class BarkWoodSet extends ALogWoodSet {

  private NSBlockItemHolder<RotatedPillarBlock> wood;
  private NSBlockItemHolder<RotatedPillarBlock> strippedWood;

  public BarkWoodSet(String name, MapColor sideColor, MapColor topColor, Supplier<NSBoatEntity.Type> boatType) {
    super(name, sideColor, topColor, boatType);
  }

  @Override
  public void registerWood() {
    super.registerWood();
    wood = createWood();
    strippedWood = createStrippedWood();
    allBlocks.addAll(List.of(getWood(), getStrippedWood()));
  }

  private NSBlockItemHolder<RotatedPillarBlock> createWood() {
    String blockID = getBarkName();
    return registry().registerBlockWithItem(blockID, () -> log(sideColor, sideColor));
  }

  private NSBlockItemHolder<RotatedPillarBlock> createStrippedWood() {
    String blockID = "stripped_" + getBarkName();
    return registry().registerBlockWithItem(blockID, () -> log(topColor, topColor));
  }

  protected String getBarkName() {
    return getName() + "_wood";
  }

  public NSBlockItemHolder<RotatedPillarBlock> getWood() {
    return wood;
  }

  public NSBlockItemHolder<RotatedPillarBlock> getStrippedWood() {
    return strippedWood;
  }
}
