package net.hibiscus.natures_spirit.util;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.material.MapColor;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class NSColors {
  public static final List<Color> COLORS = new ArrayList<>();
  public static final Color WHITE = new Color("white", 0, MapColor.SNOW, MapColor.TERRACOTTA_WHITE, () -> Items.WHITE_DYE);
  public static final Color LIGHT_GRAY = new Color("light_gray", 1, MapColor.COLOR_LIGHT_GRAY, MapColor.TERRACOTTA_LIGHT_GRAY, () -> Items.LIGHT_GRAY_DYE);
  public static final Color GRAY = new Color("gray", 2, MapColor.COLOR_GRAY, MapColor.TERRACOTTA_GRAY, () -> Items.GRAY_DYE);
  public static final Color BLACK = new Color("black", 3, MapColor.COLOR_BLACK, MapColor.TERRACOTTA_BLACK, () -> Items.BLACK_DYE);
  public static final Color BROWN = new Color("brown", 4, MapColor.COLOR_BROWN, MapColor.TERRACOTTA_BROWN, () -> Items.BROWN_DYE);
  public static final Color RED = new Color("red", 5, MapColor.COLOR_RED, MapColor.TERRACOTTA_RED, () -> Items.RED_DYE);
  public static final Color ORANGE = new Color("orange", 6, MapColor.COLOR_ORANGE, MapColor.TERRACOTTA_ORANGE, () -> Items.ORANGE_DYE);
  public static final Color YELLOW = new Color("yellow", 7, MapColor.COLOR_YELLOW, MapColor.TERRACOTTA_YELLOW, () -> Items.YELLOW_DYE);
  public static final Color LIME = new Color("lime", 8, MapColor.COLOR_LIGHT_GREEN, MapColor.TERRACOTTA_LIGHT_GREEN, () -> Items.LIME_DYE);
  public static final Color GREEN = new Color("green", 9, MapColor.COLOR_GREEN, MapColor.TERRACOTTA_GREEN, () -> Items.GREEN_DYE);
  public static final Color CYAN = new Color("cyan", 10, MapColor.COLOR_CYAN, MapColor.TERRACOTTA_CYAN, () -> Items.CYAN_DYE);
  public static final Color LIGHT_BLUE = new Color("light_blue", 11, MapColor.COLOR_LIGHT_BLUE, MapColor.TERRACOTTA_LIGHT_BLUE, () -> Items.LIGHT_BLUE_DYE);
  public static final Color BLUE = new Color("blue", 12, MapColor.COLOR_BLUE, MapColor.TERRACOTTA_BLUE, () -> Items.BLUE_DYE);
  public static final Color PURPLE = new Color("purple", 13, MapColor.COLOR_PURPLE, MapColor.TERRACOTTA_PURPLE, () -> Items.PURPLE_DYE);
  public static final Color MAGENTA = new Color("magenta", 14, MapColor.COLOR_MAGENTA, MapColor.TERRACOTTA_MAGENTA, () -> Items.MAGENTA_DYE);
  public static final Color PINK = new Color("pink", 15, MapColor.COLOR_PINK, MapColor.TERRACOTTA_PINK, () -> Items.PINK_DYE);

  public static void init() {}

  public record Color(String name, double order, MapColor mapColor, MapColor terracottaColor, Supplier<Item> dyeItem) {
    public Color {
      COLORS.add(this);
    }
  }
}
