package net.hibiscus.natures_spirit.platform;

import com.mojang.serialization.MapCodec;
import net.hibiscus.natures_spirit.NaturesSpirit;
import net.hibiscus.natures_spirit.platform.services.IRegistryHelper;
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
import net.minecraft.world.entity.npc.VillagerType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DoubleHighBlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FireBlock;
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
//  public static final DeferredRegister<Bandlands> BANDLANDS = DeferredRegister.create(LithostitchedRegistries.BANDLANDS, MOD_ID);

  @Override
  public Supplier<Block> registerFlowerPotBlock(String name, Supplier<Block> block) {
    Supplier<Block> block1 = registerTransparentBlockWithoutItem("potted_" + name, block);
    FlowerPotHashMap.put(NaturesSpirit.id(name), block1);
    return block1;
  }

  @Override
  public Supplier<Block> registerTransparentBlockWithoutItem(String name, Supplier<Block> block) {
    Supplier<Block> block1 = registerBlockWithoutItem(name, block);
    CutoutList.add(block1);
    return block1;
  }

  @Override
  public Supplier<Block> registerTransparentBlock(String name, Supplier<Block> block) {
    Supplier<Block> block1 = registerBlock(name, block);
    CutoutList.add(block1);
    return block1;
  }

  @Override
  public Supplier<Block> registerLeavesBlock(String name, Supplier<Block> block) {
    Supplier<Block> block1 = registerTransparentBlock(name, block);
    LeavesHashMap.put(name, block1);
    return block1;
  }

  @Override
  public Supplier<Block> registerTallPlantBlock(String name, Supplier<Block> block) {
    Supplier<Block> plant = registerBlockWithoutItem(name, block);
    registerItem(name, () -> new DoubleHighBlockItem(plant.get(), new Item.Properties()));
    CutoutList.add(plant);
    return plant;
  }

  @Override
  public Supplier<Block> registerBlockWithoutItem(String name, Supplier<Block> block) {
    return BLOCKS.register(name, block);
  }

  @Override
  public Supplier<Block> registerBlock(String name, Supplier<Block> block) {
    Supplier<Block> block1 = registerBlockWithoutItem(name, block);
    registerItem(name, () -> new BlockItem(block1.get(), new Item.Properties()));
    return block1;
  }

  @Override
  public <T extends BlockEntity> Supplier<BlockEntityType<T>> registerBlockEntity(String name, Supplier<BlockEntityType<T>> blockEntity) {
    return BLOCK_ENTITIES.register(name, blockEntity);
  }

  @Override
  public void registerFlammableBlock(Block block, int encouragement, int flammability) {
    ((FireBlock) Blocks.FIRE).setFlammable(block, encouragement, flammability);
  }

  @Override
  public Supplier<Item> registerItem(String name, Supplier<Item> item) {
    return ITEMS.register(name, item);
  }

  @Override
  public <T extends Entity> Supplier<EntityType<T>> registerEntity(String name, Supplier<EntityType<T>> entity) {
    return ENTITIES.register(name, entity);
  }

  @Override
  public <U extends CriterionTriggerInstance, T extends CriterionTrigger<U>> Supplier<T> registerCriterion(String name, Supplier<T> criterion) {
    return CRITERIA.register(name, criterion);
  }

  @Override
  public <T> Supplier<DataComponentType<T>> registerDataComponent(String name, Supplier<DataComponentType<T>> dataComponent) {
    return DATA_COMPONENTS.register(name, dataComponent);
  }

  @Override
  public <T extends ParticleType<?>> Supplier<T> registerParticleType(String name, Supplier<T> particleType) {
    return PARTICLES.register(name, particleType);
  }

  @Override
  public Supplier<SoundEvent> registerSoundEvent(String id) {
    return SOUND_EVENTS.register(id, () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(MOD_ID, id)));
  }

  @Override
  public Supplier<ResourceLocation> registerStatType(String id) {
    return CUSTOM_STATS.register(id, () -> NaturesSpirit.id(id));
  }

  @Override
  public Supplier<VillagerType> registerVillager(String id) {
    return VILLAGER_TYPES.register(id, () -> new VillagerType(id));
  }

  @Override
  public <T extends TrunkPlacer> Supplier<TrunkPlacerType<T>> registerTrunkPlacer(String id, Supplier<TrunkPlacerType<T>> trunkPlacer) {
    return TRUNK_PLACERS.register(id, trunkPlacer);
  }

  @Override
  public <T extends TreeDecorator> Supplier<TreeDecoratorType<T>> registerTreeDecorator(String id, Supplier<TreeDecoratorType<T>> treeDecorator) {
    return TREE_DECORATORS.register(id, treeDecorator);
  }

  @Override
  public <T extends FoliagePlacer> Supplier<FoliagePlacerType<T>> registerFoliagePlacer(String id, Supplier<FoliagePlacerType<T>> foliagePlacer) {
    return FOLIAGE_PLACERS.register(id, foliagePlacer);
  }

  @Override
  public <T extends CarverConfiguration> Supplier<WorldCarver<T>> registerCarver(String id, Supplier<WorldCarver<T>> carver) {
    return CARVERS.register(id, carver);
  }

  @Override
  public <T extends FeatureConfiguration> Supplier<Feature<T>> registerFeature(String id, Supplier<Feature<T>> feature) {
    return FEATURES.register(id, feature);
  }

  @Override
  public <T extends SurfaceRules.ConditionSource> Supplier<MapCodec<T>> registerSurfaceCondition(String id, Supplier<MapCodec<T>> surfaceCondition) {
    return SURFACE_CONDITIONS.register(id, surfaceCondition);
  }
}
