package net.hibiscus.natures_spirit.util;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;

import java.util.function.Supplier;

public class NSBlockHolder<T extends Block> extends NSHolder<Block, T> {
  public NSBlockHolder(ResourceKey<Block> key, Supplier<T> factory) {
    super(key, factory);
  }

  public NSBlockHolder(NSBlockHolder<T> holder) {
    super(holder);
  }
}
