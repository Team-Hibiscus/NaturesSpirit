package net.hibiscus.natures_spirit.platform.services;

import com.mojang.serialization.MapCodec;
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
import java.util.HashMap;
import java.util.List;
import java.util.function.Supplier;

public interface IRegistryHelper {
   List<Supplier<? extends Block>> CutoutList = new ArrayList<>();
   HashMap<String, Supplier<? extends Block>> LeavesHashMap = new HashMap<>();
   HashMap<ResourceLocation, Supplier<? extends Block>> FlowerPotHashMap = new HashMap<>();

   Supplier<Block> registerFlowerPotBlock(String name, Supplier<Block> block);
   Supplier<Block> registerTransparentBlockWithoutItem(String name, Supplier<Block> block);
   Supplier<Block> registerTransparentBlock(String name, Supplier<Block> block);
   Supplier<Block> registerLeavesBlock(String name, Supplier<Block> block);
   Supplier<Block> registerTallPlantBlock(String name, Supplier<Block> block);
   Supplier<Block> registerBlockWithoutItem(String name, Supplier<Block> block);
   Supplier<Block> registerBlock(String name, Supplier<Block> block);

   <T extends BlockEntity> Supplier<BlockEntityType<T>> registerBlockEntity(String name, Supplier<BlockEntityType<T>> blockEntity);
   void registerFlammableBlock(Block block, int encouragement, int flammability);
   Supplier<Item> registerItem(String name, Supplier<Item> item);

   <T extends Entity> Supplier<EntityType<T>> registerEntity(String name, Supplier<EntityType<T>> entity);
   <U extends CriterionTriggerInstance, T extends CriterionTrigger<U>> Supplier<T> registerCriterion(String name, Supplier<T> criterion);
   <T> Supplier<DataComponentType<T>> registerDataComponent(String name, Supplier<DataComponentType<T>> dataComponent);
   <T extends ParticleType<?>> Supplier<T> registerParticleType(String name, Supplier<T> particleType);
   Supplier<SoundEvent> registerSoundEvent(String id);
   Supplier<ResourceLocation> registerStatType(String id);
   Supplier<VillagerType> registerVillager(String id);

  <T extends TrunkPlacer> Supplier<TrunkPlacerType<T>> registerTrunkPlacer(String id, Supplier<TrunkPlacerType<T>> trunkPlacer);
  <T extends TreeDecorator> Supplier<TreeDecoratorType<T>> registerTreeDecorator(String id, Supplier<TreeDecoratorType<T>> treeDecorator);
  <T extends FoliagePlacer> Supplier<FoliagePlacerType<T>> registerFoliagePlacer(String id, Supplier<FoliagePlacerType<T>> foliagePlacer);
  <T extends CarverConfiguration> Supplier<WorldCarver<T>> registerCarver(String id, Supplier<WorldCarver<T>> carver);
  <T extends FeatureConfiguration> Supplier<Feature<T>> registerFeature(String id, Supplier<Feature<T>> feature);
  <T extends SurfaceRules.ConditionSource> Supplier<MapCodec<T>> registerSurfaceCondition(String id, Supplier<MapCodec<T>> surfaceCondition);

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
