package net.hibiscus.natures_spirit.registration.sets.wood_sets;

import net.hibiscus.natures_spirit.entity.NSBoatEntity;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.MapColor;

import java.util.function.Supplier;

import static net.hibiscus.natures_spirit.platform.Services.registry;

public class BarkWoodSet extends LogWoodSet {

  private Supplier<Block> wood;
  private Supplier<Block> strippedWood;

  public BarkWoodSet(String name, MapColor sideColor, MapColor topColor, Supplier<NSBoatEntity.Type> boatType) {
    super(name, sideColor, topColor, boatType);
  }

  @Override
  public void registerWood() {
    wood = createWood();
    strippedWood = createStrippedWood();
    super.registerWood();
  }

  private Supplier<Block> createWood() {
    String blockID = getBarkName();
    return registry().registerBlock(blockID, () -> log(sideColor, sideColor));
  }

  private Supplier<Block> createStrippedWood() {
    String blockID = "stripped_" + getBarkName();
    return registry().registerBlock(blockID, () -> log(topColor, topColor));
  }

  protected String getBarkName() {
    return getName() + "_wood";
  }

  public Supplier<Block> getWood() {
    return wood;
  }

  public Supplier<Block> getStrippedWood() {
    return strippedWood;
  }
}
