package net.hibiscus.natures_spirit.util;

import java.util.function.Supplier;

import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;

public class NSHolder<T, U extends T> implements Supplier<U> {

  protected final ResourceKey<T> key;
  protected final Supplier<U> factory;

  public NSHolder(ResourceKey<T> key, Supplier<U> factory) {
    this.key = key;
    this.factory = factory;
  }

  public NSHolder(NSHolder<T, U> holder) {
    this.key = holder.key;
    this.factory = holder.factory;
  }

  @Override
  public U get() {return factory.get();}
  public ResourceKey<T> getKey() {return key;}
  public ResourceLocation getId() {return key.location();}
}