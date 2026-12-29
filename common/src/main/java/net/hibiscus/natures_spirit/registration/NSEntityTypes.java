package net.hibiscus.natures_spirit.registration;


import net.hibiscus.natures_spirit.entity.*;
import net.hibiscus.natures_spirit.util.NSHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

import static net.hibiscus.natures_spirit.platform.Services.registry;


public class NSEntityTypes {

    public static final NSHolder<EntityType<?>, EntityType<NSBoatEntity>> NS_BOAT = registry().registerEntity("ns_boat", () -> EntityType.Builder.<NSBoatEntity>of(NSBoatEntity::new, MobCategory.MISC).sized(1.375f, 0.5625f).build("ns_boat"));
    public static final NSHolder<EntityType<?>, EntityType<NSChestBoatEntity>> NS_CHEST_BOAT = registry().registerEntity("ns_chest_boat", () -> EntityType.Builder.<NSChestBoatEntity>of(NSChestBoatEntity::new, MobCategory.MISC).sized(1.375f, 0.5625f).build("ns_chest_boat"));
    private static final EntityType.Builder<CheeseArrowEntity> CHEESE_ARROW_ENTITY_BUILDER = EntityType.Builder.of(CheeseArrowEntity::new, MobCategory.MISC);
    public static final NSHolder<EntityType<?>, EntityType<CheeseArrowEntity>> CHEESE_ARROW = registry().registerEntity("cheese_arrow", () -> CHEESE_ARROW_ENTITY_BUILDER.sized(0.5F, 0.5F).clientTrackingRange(4).updateInterval(20).build("cheese_arrow"));

    private static final EntityType.Builder<CoconutEntity> COCONUT_ENTITY_BUILDER = EntityType.Builder.of((entityType, level) -> new CoconutEntity(entityType, level), MobCategory.MISC);
    public static final NSHolder<EntityType<?>, EntityType<CoconutEntity>> COCONUT = registry().registerEntity("coconut", () -> COCONUT_ENTITY_BUILDER.sized(.625F,.625F).build("coconut"));
    private static final EntityType.Builder<PlatedCoconutEntity> PLATED_COCONUT_ENTITY_BUILDER = EntityType.Builder.of((entityType, level) -> new PlatedCoconutEntity(entityType, level), MobCategory.MISC);
    public static final NSHolder<EntityType<?>, EntityType<PlatedCoconutEntity>> PLATED_COCONUT = registry().registerEntity("plated_coconut", () -> PLATED_COCONUT_ENTITY_BUILDER.sized(.625F,.625F).build("plated_coconut"));


  public static void init() {}
}
