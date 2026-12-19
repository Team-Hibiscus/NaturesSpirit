package net.hibiscus.natures_spirit.registration;


import net.hibiscus.natures_spirit.blocks.block_entities.PizzaToppingVariant;
import net.hibiscus.natures_spirit.util.NSHolder;
import net.minecraft.core.component.DataComponentType;

import java.util.List;
import java.util.function.Supplier;

import static net.hibiscus.natures_spirit.platform.Services.registry;

public class NSDataComponents {
  public static final NSHolder<DataComponentType<?>, DataComponentType<List<PizzaToppingVariant>>> TOPPINGS = registry().registerDataComponent("toppings", () -> DataComponentType.<List<PizzaToppingVariant>>builder().persistent(PizzaToppingVariant.CODEC.listOf()).cacheEncoding().build());
  public static void init() {}
}
