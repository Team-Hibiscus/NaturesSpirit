package net.hibiscus.natures_spirit.platform;

import com.mojang.serialization.MapCodec;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.hibiscus.natures_spirit.NaturesSpirit;
import net.hibiscus.natures_spirit.platform.services.IRegistryHelper;
import net.hibiscus.natures_spirit.util.NSBlockHolder;
import net.hibiscus.natures_spirit.util.NSBlockItemHolder;
import net.hibiscus.natures_spirit.util.NSHolder;
import net.hibiscus.natures_spirit.util.NSSupplier;
import net.minecraft.advancements.CriterionTrigger;
import net.minecraft.advancements.CriterionTriggerInstance;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.npc.VillagerType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DoubleHighBlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.FlowerPotBlock;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.levelgen.SurfaceRules;
import net.minecraft.world.level.levelgen.carver.CarverConfiguration;
import net.minecraft.world.level.levelgen.carver.WorldCarver;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecoratorType;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class FabricRegistryHelper implements IRegistryHelper {

  public static final List<NSHolder<Item, ? extends Item>> ITEMS = new ArrayList<>();
  
  @Override
  public void registerFlammableBlock(Block block, int encouragement, int flammability) {
    FlammableBlockRegistry.getDefaultInstance().add(block, encouragement, flammability);
  }
  
  @Override
  public NSBlockHolder<FlowerPotBlock> registerFlowerPotBlock(String name, Supplier<FlowerPotBlock> block) {
    NSBlockHolder<FlowerPotBlock> block1 = registerTransparentBlock("potted_" + name, block);
    FLOWER_POTS.add(block1);
    return block1;
  }

  @Override
  public <T extends Block> NSBlockHolder<T> registerTransparentBlock(String name, Supplier<T> block) {
    NSBlockHolder<T> block1 = registerBlock(name, block);
    CUTOUTS.add(block1);
    return block1;
  }

  @Override
  public <T extends Block> NSBlockItemHolder<T>registerTransparentBlockWithItem(String name, Supplier<T> block) {
    NSBlockItemHolder<T> block1 = registerBlockWithItem(name, block);
    CUTOUTS.add(block1);
    return block1;
  }

  @Override
  public <T extends LeavesBlock> NSBlockItemHolder<T> registerLeavesBlock(String name, Supplier<T> block) {
    NSBlockItemHolder<T> block1 = registerTransparentBlockWithItem(name, block);
    LEAVES.add(block1);
    return block1;
  }

  @Override
  public <T extends Block> NSBlockItemHolder<T>registerTallPlantBlock(String name, Supplier<T> block) {
    NSBlockHolder<T> plant = registerBlock(name, block);
    registerItem(name, () -> new DoubleHighBlockItem(plant.get(), new Item.Properties()));
    CUTOUTS.add(plant);
    return new NSBlockItemHolder<>(plant);
  }

  @Override
  public <T extends Block> NSBlockItemHolder<T>registerBlockWithItem(String name, Supplier<T> block) {
    NSBlockHolder<T> block1 = registerBlock(name, block);
    registerItem(name, () -> new BlockItem(block1.get(), new Item.Properties()));
    return new NSBlockItemHolder<>(block1);
  }

  @Override
  public <T extends Block> NSBlockHolder<T> registerBlock(String name, Supplier<T> block) {
    ResourceKey<Block> resourceKey = NaturesSpirit.key(Registries.BLOCK, name);
    T registered = Registry.register(BuiltInRegistries.BLOCK, resourceKey, block.get());
    return new NSBlockHolder<>(resourceKey, () -> registered);
  }

  @Override
  public <T extends Item> NSHolder<Item, T> registerItem(String name, Supplier<T> item) {
    ResourceKey<Item> resourceKey = NaturesSpirit.key(Registries.ITEM, name);
    T registered = Registry.register(BuiltInRegistries.ITEM, resourceKey, item.get());
    
    NSHolder<Item, T> item1 = new NSHolder<>(resourceKey, () -> registered);
    ITEMS.add(item1);
    return item1;
  }

  @Override
  public <T extends BlockEntity> NSHolder<BlockEntityType<?>, BlockEntityType<T>> registerBlockEntity(String name, Supplier<BlockEntityType<T>> blockEntity) {
    ResourceKey<BlockEntityType<?>> resourceKey = NaturesSpirit.key(Registries.BLOCK_ENTITY_TYPE, name);
    BlockEntityType<T> registered = Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, resourceKey, blockEntity.get());
    return new NSHolder<>(resourceKey, () -> registered);
  }

  @Override
  public <T extends Entity> NSHolder<EntityType<?>, EntityType<T>> registerEntity(String name, Supplier<EntityType<T>> entity) {
    ResourceKey<EntityType<?>> resourceKey = NaturesSpirit.key(Registries.ENTITY_TYPE, name);
    EntityType<T> registered = Registry.register(BuiltInRegistries.ENTITY_TYPE, resourceKey, entity.get());
    return new NSHolder<>(resourceKey, () -> registered);
  }

  @Override
  public <U extends CriterionTriggerInstance, T extends CriterionTrigger<U>> NSHolder<CriterionTrigger<?>, T> registerCriterion(String name, Supplier<T> criterion) {
    ResourceKey<CriterionTrigger<?>> resourceKey = NaturesSpirit.key(Registries.TRIGGER_TYPE, name);
    T registered = Registry.register(BuiltInRegistries.TRIGGER_TYPES, resourceKey, criterion.get());
    return new NSHolder<>(resourceKey, () -> registered);
  }

  @Override
  public <T> NSHolder<DataComponentType<?>, DataComponentType<T>> registerDataComponent(String name, Supplier<DataComponentType<T>> dataComponent) {
    ResourceKey<DataComponentType<?>> resourceKey = NaturesSpirit.key(Registries.DATA_COMPONENT_TYPE, name);
    DataComponentType<T> registered = Registry.register(BuiltInRegistries.DATA_COMPONENT_TYPE, resourceKey, dataComponent.get());
    return new NSHolder<>(resourceKey, () -> registered);
  }

  @Override
  public <T extends ParticleType<?>> NSHolder<ParticleType<?>, T> registerParticleType(String name, Supplier<T> particleType) {
    ResourceKey<ParticleType<?>> resourceKey = NaturesSpirit.key(Registries.PARTICLE_TYPE, name);
    T registered = Registry.register(BuiltInRegistries.PARTICLE_TYPE, resourceKey, particleType.get());
    return new NSHolder<>(resourceKey, () -> registered);
  }

  @Override
  public NSSupplier<SoundEvent> registerSoundEvent(String name) {
    ResourceKey<SoundEvent> resourceKey = NaturesSpirit.key(Registries.SOUND_EVENT, name);
    SoundEvent registered = Registry.register(BuiltInRegistries.SOUND_EVENT, resourceKey, SoundEvent.createVariableRangeEvent(NaturesSpirit.id(name)));
    return new NSSupplier<>(resourceKey, () -> registered);
  }

  @Override
  public NSSupplier<ResourceLocation> registerStatType(String name) {
    ResourceKey<ResourceLocation> resourceKey = NaturesSpirit.key(Registries.CUSTOM_STAT, name);
    ResourceLocation registered = Registry.register(BuiltInRegistries.CUSTOM_STAT, resourceKey, NaturesSpirit.id(name));
    return new NSSupplier<>(resourceKey, () -> registered);
  }

  @Override
  public NSSupplier<VillagerType> registerVillager(String name) {
    ResourceKey<VillagerType> resourceKey = NaturesSpirit.key(Registries.VILLAGER_TYPE, name);
    VillagerType registered = Registry.register(BuiltInRegistries.VILLAGER_TYPE, resourceKey, new VillagerType(name));
    return new NSSupplier<>(resourceKey, () -> registered);
  }

  @Override
  public <T extends TrunkPlacer> NSHolder<TrunkPlacerType<?>, TrunkPlacerType<T>> registerTrunkPlacer(String name, Supplier<TrunkPlacerType<T>> trunkPlacer) {
    ResourceKey<TrunkPlacerType<?>> resourceKey = NaturesSpirit.key(Registries.TRUNK_PLACER_TYPE, name);
    TrunkPlacerType<T> registered = Registry.register(BuiltInRegistries.TRUNK_PLACER_TYPE, resourceKey, trunkPlacer.get());
    return new NSHolder<>(resourceKey, () -> registered);
  }

  @Override
  public <T extends TreeDecorator> NSHolder<TreeDecoratorType<?>, TreeDecoratorType<T>> registerTreeDecorator(String name, Supplier<TreeDecoratorType<T>> treeDecorator) {
    ResourceKey<TreeDecoratorType<?>> resourceKey = NaturesSpirit.key(Registries.TREE_DECORATOR_TYPE, name);
    TreeDecoratorType<T> registered = Registry.register(BuiltInRegistries.TREE_DECORATOR_TYPE, resourceKey, treeDecorator.get());
    return new NSHolder<>(resourceKey, () -> registered);
  }

  @Override
  public <T extends FoliagePlacer> NSHolder<FoliagePlacerType<?>, FoliagePlacerType<T>> registerFoliagePlacer(String name, Supplier<FoliagePlacerType<T>> foliagePlacer) {
    ResourceKey<FoliagePlacerType<?>> resourceKey = NaturesSpirit.key(Registries.FOLIAGE_PLACER_TYPE, name);
    FoliagePlacerType<T> registered = Registry.register(BuiltInRegistries.FOLIAGE_PLACER_TYPE, resourceKey, foliagePlacer.get());
    return new NSHolder<>(resourceKey, () -> registered);
  }

  @Override
  public <T extends CarverConfiguration> NSHolder<WorldCarver<?>, WorldCarver<T>> registerCarver(String name, Supplier<WorldCarver<T>> carver) {
    ResourceKey<WorldCarver<?>> resourceKey = NaturesSpirit.key(Registries.CARVER, name);
    WorldCarver<T> registered = Registry.register(BuiltInRegistries.CARVER, resourceKey, carver.get());
    return new NSHolder<>(resourceKey, () -> registered);
  }

  @Override
  public <T extends FeatureConfiguration> NSHolder<Feature<?>, Feature<T>> registerFeature(String name, Supplier<Feature<T>> feature) {
    ResourceKey<Feature<?>> resourceKey = NaturesSpirit.key(Registries.FEATURE, name);
    Feature<T> registered = Registry.register(BuiltInRegistries.FEATURE, resourceKey, feature.get());
    return new NSHolder<>(resourceKey, () -> registered);
  }

  @Override
  public <T extends SurfaceRules.ConditionSource> NSHolder<MapCodec<? extends SurfaceRules.ConditionSource>, MapCodec<T>> registerSurfaceCondition(String name, Supplier<MapCodec<T>> surfaceCondition) {
    ResourceKey<MapCodec<? extends SurfaceRules.ConditionSource>> resourceKey = NaturesSpirit.key(Registries.MATERIAL_CONDITION, name);
    MapCodec<T> registered = Registry.register(BuiltInRegistries.MATERIAL_CONDITION, resourceKey, surfaceCondition.get());
    return new NSHolder<>(resourceKey, () -> registered);
  }
}
