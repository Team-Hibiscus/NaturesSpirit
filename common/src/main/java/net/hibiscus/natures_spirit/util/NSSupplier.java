package net.hibiscus.natures_spirit.util;

import net.minecraft.resources.ResourceKey;

import java.util.function.Supplier;

public class NSSupplier<T> extends NSHolder<T, T> {
  public NSSupplier(ResourceKey<T> key, Supplier<T> factory) {
    super(key, factory);
  }
}
