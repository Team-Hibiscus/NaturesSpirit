package net.hibiscus.natures_spirit.util;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import java.util.function.Supplier;

public class NSBlockItemHolder<T extends Block> extends NSBlockHolder<T> {

  private final ResourceKey<Item> itemKey;

  public NSBlockItemHolder(NSBlockHolder<T> holder) {
    super(holder);
    itemKey = ResourceKey.create(Registries.ITEM, getId());
  }

  public NSBlockItemHolder(ResourceKey<Block> key, Supplier<T> factory) {
    super(key, factory);
    itemKey = ResourceKey.create(Registries.ITEM, getId());
  }

  public ResourceKey<Item> getItemKey() {
    return itemKey;
  }

  public Item asItem() {
    return get().asItem();
  }
}
