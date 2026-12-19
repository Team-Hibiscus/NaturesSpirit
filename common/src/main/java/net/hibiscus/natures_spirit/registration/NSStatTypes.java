package net.hibiscus.natures_spirit.registration;


import net.hibiscus.natures_spirit.util.NSSupplier;
import net.minecraft.resources.ResourceLocation;

import java.util.function.Supplier;

import static net.hibiscus.natures_spirit.platform.Services.registry;

public class NSStatTypes {
  public static final NSSupplier<ResourceLocation> EAT_CHEESE = registry().registerStatType("eat_cheese");
  public static final NSSupplier<ResourceLocation> EAT_PIZZA_SLICE = registry().registerStatType("eat_pizza_slice");
  public static void init() {}
}
