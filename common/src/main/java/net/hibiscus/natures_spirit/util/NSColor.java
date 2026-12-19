package net.hibiscus.natures_spirit.util;


import net.minecraft.world.item.Item;
import net.minecraft.world.level.material.MapColor;

import java.util.function.Supplier;

public record NSColor(String name, MapColor mapColor, MapColor terracottaColor, Supplier<Item> dyeItem) {
  public NSColor{
    NSColors.COLORS.add(this);
  }
}
