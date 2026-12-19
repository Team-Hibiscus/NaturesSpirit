package net.hibiscus.natures_spirit.util;


import net.minecraft.world.item.Item;
import net.minecraft.world.level.material.MapColor;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public record NSColor(String name, MapColor mapColor, MapColor terracottaColor, Supplier<Item> dyeItem) {
  public static final List<NSColor> COLORS = new ArrayList<>();
  public NSColor{
    COLORS.add(this);
  }
}
