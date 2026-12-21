package net.hibiscus.natures_spirit.platform.services;

import com.mojang.serialization.MapCodec;
import net.hibiscus.natures_spirit.util.NSBlockHolder;
import net.hibiscus.natures_spirit.util.NSBlockItemHolder;
import net.hibiscus.natures_spirit.util.NSHolder;
import net.hibiscus.natures_spirit.util.NSSupplier;
import net.minecraft.advancements.CriterionTrigger;
import net.minecraft.advancements.CriterionTriggerInstance;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.npc.VillagerType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.FlowerPotBlock;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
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

public interface IRegistryHelper {
   List<NSBlockHolder<? extends Block>> CUTOUTS = new ArrayList<>();
   List<NSBlockItemHolder<? extends LeavesBlock>> LEAVES = new ArrayList<>();
   List<NSBlockHolder<FlowerPotBlock>> FLOWER_POTS = new ArrayList<>();

   void registerFlammableBlock(Block block, int encouragement, int flammability);

   NSBlockHolder<FlowerPotBlock> registerFlowerPotBlock(String name, Supplier<FlowerPotBlock> block);
   <T extends Block> NSBlockHolder<T> registerTransparentBlock(String name, Supplier<T> block);
   <T extends Block> NSBlockItemHolder<T> registerTransparentBlockWithItem(String name, Supplier<T> block);
   <T extends LeavesBlock> NSBlockItemHolder<T> registerLeavesBlock(String name, Supplier<T> block);
   <T extends Block> NSBlockItemHolder<T> registerTallPlantBlock(String name, Supplier<T> block);
   <T extends Block> NSBlockHolder<T> registerBlock(String name, Supplier<T> block);
   <T extends Block> NSBlockItemHolder<T> registerBlockWithItem(String name, Supplier<T> block);

   <T extends BlockEntity> NSHolder<BlockEntityType<?>, BlockEntityType<T>> registerBlockEntity(String name, Supplier<BlockEntityType<T>> blockEntity);
   <T extends Item> NSHolder<Item, T> registerItem(String name, Supplier<T> item);

   <T extends Entity> NSHolder<EntityType<?>, EntityType<T>> registerEntity(String name, Supplier<EntityType<T>> entity);
   <U extends CriterionTriggerInstance, T extends CriterionTrigger<U>> NSHolder<CriterionTrigger<?>, T> registerCriterion(String name, Supplier<T> criterion);
   <T> NSHolder<DataComponentType<?>, DataComponentType<T>> registerDataComponent(String name, Supplier<DataComponentType<T>> dataComponent);
   <T extends ParticleType<?>> NSHolder<ParticleType<?>, T> registerParticleType(String name, Supplier<T> particleType);
   NSSupplier<SoundEvent> registerSoundEvent(String name);
   NSSupplier<ResourceLocation> registerStatType(String name);
   NSSupplier<VillagerType> registerVillager(String name);

  <T extends TrunkPlacer> NSHolder<TrunkPlacerType<?>, TrunkPlacerType<T>> registerTrunkPlacer(String name, Supplier<TrunkPlacerType<T>> trunkPlacer);
  <T extends TreeDecorator> NSHolder<TreeDecoratorType<?>, TreeDecoratorType<T>> registerTreeDecorator(String name, Supplier<TreeDecoratorType<T>> treeDecorator);
  <T extends FoliagePlacer> NSHolder<FoliagePlacerType<?>, FoliagePlacerType<T>> registerFoliagePlacer(String name, Supplier<FoliagePlacerType<T>> foliagePlacer);
  <T extends CarverConfiguration> NSHolder<WorldCarver<?>, WorldCarver<T>> registerCarver(String name, Supplier<WorldCarver<T>> carver);
  <T extends FeatureConfiguration> NSHolder<Feature<?>, Feature<T>> registerFeature(String name, Supplier<Feature<T>> feature);
  <T extends SurfaceRules.ConditionSource> NSHolder<MapCodec<? extends SurfaceRules.ConditionSource>, MapCodec<T>> registerSurfaceCondition(String name, Supplier<MapCodec<T>> surfaceCondition);

   static Boolean never(BlockState state, BlockGetter world, BlockPos pos, EntityType<?> type) {
     return false;
   }
   static Boolean never(BlockState state, BlockGetter world, BlockPos pos) {
     return false;
   }
   static boolean always(BlockState p_50775_, BlockGetter p_50776_, BlockPos p_50777_) {
     return true;
   }
   static Boolean ocelotOrParrot(BlockState p_50822_, BlockGetter p_50823_, BlockPos p_50824_, EntityType<?> p_50825_) {return p_50825_ == EntityType.OCELOT || p_50825_ == EntityType.PARROT;}

 }
