package net.hibiscus.natures_spirit.util;

import net.minecraft.world.item.Items;
import net.minecraft.world.level.material.MapColor;

import java.util.ArrayList;
import java.util.List;

public class NSColors {
  public static final List<NSColor> COLORS = new ArrayList<>();
  public static final NSColor WHITE = new NSColor("white", MapColor.SNOW, MapColor.TERRACOTTA_WHITE, () -> Items.WHITE_DYE);
  public static final NSColor LIGHT_GRAY = new NSColor("light_gray", MapColor.COLOR_LIGHT_GRAY, MapColor.TERRACOTTA_LIGHT_GRAY, () -> Items.LIGHT_GRAY_DYE);
  public static final NSColor GRAY = new NSColor("gray", MapColor.COLOR_GRAY, MapColor.TERRACOTTA_GRAY, () -> Items.GRAY_DYE);
  public static final NSColor BLACK = new NSColor("black", MapColor.COLOR_BLACK, MapColor.TERRACOTTA_BLACK, () -> Items.BLACK_DYE);
  public static final NSColor BROWN = new NSColor("brown", MapColor.COLOR_BROWN, MapColor.TERRACOTTA_BROWN, () -> Items.BROWN_DYE);
  public static final NSColor RED = new NSColor("red", MapColor.COLOR_RED, MapColor.TERRACOTTA_RED, () -> Items.RED_DYE);
  public static final NSColor ORANGE = new NSColor("orange", MapColor.COLOR_ORANGE, MapColor.TERRACOTTA_ORANGE, () -> Items.ORANGE_DYE);
  public static final NSColor YELLOW = new NSColor("yellow", MapColor.COLOR_YELLOW, MapColor.TERRACOTTA_YELLOW, () -> Items.YELLOW_DYE);
  public static final NSColor LIME = new NSColor("lime", MapColor.COLOR_LIGHT_GREEN, MapColor.TERRACOTTA_LIGHT_GREEN, () -> Items.LIME_DYE);
  public static final NSColor GREEN = new NSColor("green", MapColor.COLOR_GREEN, MapColor.TERRACOTTA_GREEN, () -> Items.GREEN_DYE);
  public static final NSColor CYAN = new NSColor("cyan", MapColor.COLOR_CYAN, MapColor.TERRACOTTA_CYAN, () -> Items.CYAN_DYE);
  public static final NSColor LIGHT_BLUE = new NSColor("light_blue", MapColor.COLOR_LIGHT_BLUE, MapColor.TERRACOTTA_LIGHT_BLUE, () -> Items.LIGHT_BLUE_DYE);
  public static final NSColor BLUE = new NSColor("blue", MapColor.COLOR_BLUE, MapColor.TERRACOTTA_BLUE, () -> Items.BLUE_DYE);
  public static final NSColor PURPLE = new NSColor("purple", MapColor.COLOR_PURPLE, MapColor.TERRACOTTA_PURPLE, () -> Items.PURPLE_DYE);
  public static final NSColor MAGENTA = new NSColor("magenta", MapColor.COLOR_MAGENTA, MapColor.TERRACOTTA_MAGENTA, () -> Items.MAGENTA_DYE);
  public static final NSColor PINK = new NSColor("pink", MapColor.COLOR_PINK, MapColor.TERRACOTTA_PINK, () -> Items.PINK_DYE);

  public static void init() {}
}
