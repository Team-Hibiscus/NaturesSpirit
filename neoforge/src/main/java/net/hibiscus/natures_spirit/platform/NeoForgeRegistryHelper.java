package net.hibiscus.natures_spirit.platform;

import com.mojang.serialization.MapCodec;
import net.hibiscus.natures_spirit.NaturesSpirit;
import net.hibiscus.natures_spirit.platform.services.IRegistryHelper;
import net.hibiscus.natures_spirit.util.NSBlockHolder;
import net.hibiscus.natures_spirit.util.NSBlockItemHolder;
import net.hibiscus.natures_spirit.util.NSHolder;
import net.hibiscus.natures_spirit.util.NSSupplier;
import net.minecraft.advancements.CriterionTrigger;
import net.minecraft.advancements.CriterionTriggerInstance;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.CatVariant;
import net.minecraft.world.entity.npc.VillagerType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DoubleHighBlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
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
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

import static net.hibiscus.natures_spirit.NaturesSpirit.MOD_ID;

public class NeoForgeRegistryHelper implements IRegistryHelper {

  public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MOD_ID);
  public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MOD_ID);
  public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, MOD_ID);
  public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(BuiltInRegistries.ENTITY_TYPE, MOD_ID);
  public static final DeferredRegister<CriterionTrigger<?>> CRITERIA = DeferredRegister.create(BuiltInRegistries.TRIGGER_TYPES, MOD_ID);
  public static final DeferredRegister<DataComponentType<?>> DATA_COMPONENTS = DeferredRegister.create(Registries.DATA_COMPONENT_TYPE, MOD_ID);
  public static final DeferredRegister<ParticleType<?>> PARTICLES = DeferredRegister.create(BuiltInRegistries.PARTICLE_TYPE, MOD_ID);
  public static final DeferredRegister<SoundEvent> SOUND_EVENTS = DeferredRegister.create(Registries.SOUND_EVENT, MOD_ID);
  public static final DeferredRegister<ResourceLocation> CUSTOM_STATS = DeferredRegister.create(Registries.CUSTOM_STAT, MOD_ID);
  public static final DeferredRegister<VillagerType> VILLAGER_TYPES = DeferredRegister.create(Registries.VILLAGER_TYPE, MOD_ID);
  public static final DeferredRegister<TrunkPlacerType<?>> TRUNK_PLACERS = DeferredRegister.create(Registries.TRUNK_PLACER_TYPE, MOD_ID);
  public static final DeferredRegister<TreeDecoratorType<?>> TREE_DECORATORS = DeferredRegister.create(Registries.TREE_DECORATOR_TYPE, MOD_ID);
  public static final DeferredRegister<FoliagePlacerType<?>> FOLIAGE_PLACERS = DeferredRegister.create(Registries.FOLIAGE_PLACER_TYPE, MOD_ID);
  public static final DeferredRegister<WorldCarver<?>> CARVERS = DeferredRegister.create(Registries.CARVER, MOD_ID);
  public static final DeferredRegister<Feature<?>> FEATURES = DeferredRegister.create(Registries.FEATURE, MOD_ID);
  public static final DeferredRegister<MapCodec<? extends SurfaceRules.ConditionSource>> SURFACE_CONDITIONS = DeferredRegister.create(BuiltInRegistries.MATERIAL_CONDITION, MOD_ID);
  public static final DeferredRegister<CatVariant> CAT_VARIANTS = DeferredRegister.create(Registries.CAT_VARIANT, MOD_ID);
  //  public static final DeferredRegister<Bandlands> BANDLANDS = DeferredRegister.create(LithostitchedRegistries.BANDLANDS, MOD_ID);


  @Override
  public void registerFlammableBlock(Block block, int encouragement, int flammability) {
    ((FireBlock) Blocks.FIRE).setFlammable(block, encouragement, flammability);
  }
  
  
  @Override
  public NSBlockHolder<FlowerPotBlock> registerFlowerPotBlock(String name, Supplier<FlowerPotBlock> block) {
    NSBlockHolder<FlowerPotBlock> block1 = registerTransparentBlock("potted_" + name, block);
    FLOWER_POTS.add(block1);
    return block1;
  }

  @Override
  public <T extends Block> NSBlockHolder<T>  registerTransparentBlock(String name, Supplier<T> block) {
    NSBlockHolder<T> block1 = registerBlock(name, block);
    CUTOUTS.add(block1);
    return block1;
  }

  @Override
  public <T extends Block> NSBlockItemHolder<T>  registerTransparentBlockWithItem(String name, Supplier<T> block) {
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
  public <T extends Block> NSBlockItemHolder<T>  registerTallPlantBlock(String name, Supplier<T> block) {
    NSBlockHolder<T> plant = registerBlock(name, block);
    registerItem(name, () -> new DoubleHighBlockItem(plant.get(), new Item.Properties()));
    CUTOUTS.add(plant);
    return new NSBlockItemHolder<>(plant);
  }

  @Override
  public <T extends Block> NSBlockItemHolder<T>  registerBlockWithItem(String name, Supplier<T> block) {
    NSBlockHolder<T> block1 = registerBlock(name, block);
    registerItem(name, () -> new BlockItem(block1.get(), new Item.Properties()));
    return new NSBlockItemHolder<>(block1);
  }



  @Override
  public <T extends Item> NSHolder<Item, T> registerItem(String name, Supplier<T> item) {
    return deferredToHolder(ITEMS.register(name, item));
  }

  @Override
  public <T extends Block> NSBlockHolder<T> registerBlock(String name, Supplier<T> block) {
    return deferredToBlockHolder(BLOCKS.register(name, block));
  }

  @Override
  public NSSupplier<SoundEvent> registerSoundEvent(String name) {
    return deferredToSupplier(SOUND_EVENTS.register(name, () -> SoundEvent.createVariableRangeEvent(NaturesSpirit.id(name))));
  }

  @Override
  public NSSupplier<ResourceLocation> registerStatType(String name) {
    return deferredToSupplier(CUSTOM_STATS.register(name, () -> NaturesSpirit.id(name)));
  }

  @Override
  public NSSupplier<VillagerType> registerVillager(String name) {
    return deferredToSupplier(VILLAGER_TYPES.register(name, () -> new VillagerType(name)));
  }

  @Override
  public <T extends BlockEntity> NSHolder<BlockEntityType<?>, BlockEntityType<T>> registerBlockEntity(String name, Supplier<BlockEntityType<T>> blockEntity) {
    return deferredToHolder(BLOCK_ENTITIES.register(name, blockEntity));
  }

  @Override
  public <T extends Entity> NSHolder<EntityType<?>, EntityType<T>> registerEntity(String name, Supplier<EntityType<T>> entity) {
    return deferredToHolder(ENTITIES.register(name, entity));
  }

  @Override
  public <U extends CriterionTriggerInstance, T extends CriterionTrigger<U>> NSHolder<CriterionTrigger<?>,T> registerCriterion(String name, Supplier<T> criterion) {
    return deferredToHolder(CRITERIA.register(name, criterion));
  }

  @Override
  public <T> NSHolder<DataComponentType<?>, DataComponentType<T>> registerDataComponent(String name, Supplier<DataComponentType<T>> dataComponent) {
    return deferredToHolder(DATA_COMPONENTS.register(name, dataComponent));
  }

  @Override
  public <T extends ParticleType<?>> NSHolder<ParticleType<?>,T> registerParticleType(String name, Supplier<T> particleType) {
    return deferredToHolder(PARTICLES.register(name, particleType));
  }

  @Override
  public <T extends TrunkPlacer> NSHolder<TrunkPlacerType<?>, TrunkPlacerType<T>> registerTrunkPlacer(String name, Supplier<TrunkPlacerType<T>> trunkPlacer) {
    return deferredToHolder(TRUNK_PLACERS.register(name, trunkPlacer));
  }

  @Override
  public <T extends TreeDecorator> NSHolder<TreeDecoratorType<?>, TreeDecoratorType<T>> registerTreeDecorator(String name, Supplier<TreeDecoratorType<T>> treeDecorator) {
    return deferredToHolder(TREE_DECORATORS.register(name, treeDecorator));
  }

  @Override
  public <T extends FoliagePlacer> NSHolder<FoliagePlacerType<?>, FoliagePlacerType<T>> registerFoliagePlacer(String name, Supplier<FoliagePlacerType<T>> foliagePlacer) {
    return deferredToHolder(FOLIAGE_PLACERS.register(name, foliagePlacer));
  }

  @Override
  public <T extends CarverConfiguration> NSHolder<WorldCarver<?>, WorldCarver<T>> registerCarver(String name, Supplier<WorldCarver<T>> carver) {
    return deferredToHolder(CARVERS.register(name, carver));
  }

  @Override
  public <T extends FeatureConfiguration> NSHolder<Feature<?>, Feature<T>> registerFeature(String name, Supplier<Feature<T>> feature) {
    return deferredToHolder(FEATURES.register(name, feature));
  }

  @Override
  public <T extends SurfaceRules.ConditionSource> NSHolder<MapCodec<? extends SurfaceRules.ConditionSource>, MapCodec<T>> registerSurfaceCondition(String name, Supplier<MapCodec<T>> surfaceCondition) {
    DeferredHolder<MapCodec<? extends SurfaceRules.ConditionSource>, MapCodec<T>> holder = SURFACE_CONDITIONS.register(name, surfaceCondition);
    return deferredToHolder(holder);
  }
  
  public <T, U extends T> NSHolder<T, U> deferredToHolder(DeferredHolder<T, U> holder) {
    return new NSHolder<>(holder.getKey(), holder);
  }
  public <U extends Block> NSBlockHolder<U> deferredToBlockHolder(DeferredBlock<U> holder) {
    return new NSBlockHolder<>(holder.getKey(), holder);
  }
  public <T> NSSupplier<T> deferredToSupplier(DeferredHolder<T, T> holder) {
    return new NSSupplier<>(holder.getKey(), holder);
  }
}
