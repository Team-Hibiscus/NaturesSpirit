package net.hibiscus.natures_spirit.registration;



import net.hibiscus.natures_spirit.advancements.CoconutHitCriterion;
import net.minecraft.advancements.CriterionTrigger;
import net.minecraft.core.registries.BuiltInRegistries;

import java.util.function.Supplier;

import static net.hibiscus.natures_spirit.platform.Services.registry;

public class NSCriteria {

  public static final Supplier<CoconutHitCriterion> COCONUT_HIT_CRITERION = registry().registerCriterion("coconut_hit", CoconutHitCriterion::new);

  public static void init() {}
}