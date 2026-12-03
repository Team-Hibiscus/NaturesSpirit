package net.hibiscus.natures_spirit.registration;

import net.minecraft.world.entity.npc.VillagerType;

import java.util.function.Supplier;

import static net.hibiscus.natures_spirit.platform.Services.registry;

public class NSVillagers {

  public static final Supplier<VillagerType> WISTERIA = registry().registerVillager("wisteria");
  public static final Supplier<VillagerType> CYPRESS = registry().registerVillager("cypress");
  public static final Supplier<VillagerType> ADOBE = registry().registerVillager("adobe");
  public static final Supplier<VillagerType> COCONUT = registry().registerVillager("coconut");
  public static void init() {}
}

