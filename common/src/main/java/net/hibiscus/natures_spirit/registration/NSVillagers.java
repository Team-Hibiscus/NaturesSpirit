package net.hibiscus.natures_spirit.registration;

import net.hibiscus.natures_spirit.util.NSSupplier;
import net.minecraft.world.entity.npc.VillagerType;

import static net.hibiscus.natures_spirit.platform.Services.registry;

public class NSVillagers {

  public static final NSSupplier<VillagerType> WISTERIA = registry().registerVillager("wisteria");
  public static final NSSupplier<VillagerType> CYPRESS = registry().registerVillager("cypress");
  public static final NSSupplier<VillagerType> ADOBE = registry().registerVillager("adobe");
  public static final NSSupplier<VillagerType> COCONUT = registry().registerVillager("coconut");
  public static void init() {}
}

