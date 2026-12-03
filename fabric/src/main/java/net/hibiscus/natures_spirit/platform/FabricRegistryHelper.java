package net.hibiscus.natures_spirit.platform;

import net.hibiscus.natures_spirit.platform.services.IRegistryHelper;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import java.util.function.Supplier;

public class FabricRegistryHelper implements IRegistryHelper {

  @Override
  public <T extends Block> Supplier<T> registerTransparentBlockWithoutItem(String name, Supplier<T> block) {
    return null;
  }

  @Override
  public <T extends Block> Supplier<T> registerTransparentBlock(String name, Supplier<T> block) {
    return null;
  }

  @Override
  public <T extends Block> Supplier<T> registerTallPlantBlock(String name, Supplier<T> block) {
    return null;
  }

  @Override
  public <T extends Block> Supplier<T> registerBlockWithoutItem(String name, Supplier<T> block) {
    return null;
  }

  @Override
  public <T extends Block> Supplier<T> registerBlock(String name, Supplier<T> block) {
    return null;
  }

  @Override
  public void registerFlammableBlock(Block block, int encouragement, int flammability) {

  }

  @Override
  public <T extends Item> Supplier<T> registerItem(String name, Supplier<T> item) {
    return null;
  }
}
