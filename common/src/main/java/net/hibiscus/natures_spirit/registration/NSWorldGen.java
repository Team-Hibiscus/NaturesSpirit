package net.hibiscus.natures_spirit.registration;

import com.mojang.serialization.MapCodec;
import net.hibiscus.natures_spirit.NaturesSpirit;
import net.hibiscus.natures_spirit.util.NSHolder;
import net.hibiscus.natures_spirit.world.carver.ReplaceableCaveCarver;
import net.hibiscus.natures_spirit.world.carver.ReplaceableCaveCarverConfig;
import net.hibiscus.natures_spirit.world.carver.ReplaceableRavineCarver;
import net.hibiscus.natures_spirit.world.carver.ReplaceableRavineCarverConfig;
import net.hibiscus.natures_spirit.world.feature.*;
import net.hibiscus.natures_spirit.world.foliage_placer.*;
import net.hibiscus.natures_spirit.world.misc.Slope;
import net.hibiscus.natures_spirit.world.tree_decorator.*;
import net.hibiscus.natures_spirit.world.trunk.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.SurfaceRules;
import net.minecraft.world.level.levelgen.carver.WorldCarver;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.*;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecoratorType;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;
import net.minecraft.world.level.levelgen.synth.NormalNoise;

import static net.hibiscus.natures_spirit.platform.Services.registry;

public class NSWorldGen {

  public static final NSHolder<TrunkPlacerType<?>, TrunkPlacerType<WisteriaTrunkPlacer>> WISTERIA_TRUNK_PLACER = registry().registerTrunkPlacer("wisteria_trunk_placer", () -> new TrunkPlacerType(WisteriaTrunkPlacer.CODEC));
  public static final NSHolder<TrunkPlacerType<?>, TrunkPlacerType<BushTrunkPlacer>> BUSH_TRUNK_PLACER = registry().registerTrunkPlacer("bush_trunk_placer", () -> new TrunkPlacerType(BushTrunkPlacer.CODEC));
  public static final NSHolder<TrunkPlacerType<?>, TrunkPlacerType<SugiTrunkPlacer>> SUGI_TRUNK_PLACER = registry().registerTrunkPlacer("sugi_trunk_placer", () -> new TrunkPlacerType(SugiTrunkPlacer.CODEC));
  public static final NSHolder<TrunkPlacerType<?>, TrunkPlacerType<OliveTrunkPlacer>> OLIVE_TRUNK_PLACER = registry().registerTrunkPlacer("olive_trunk_placer", () -> new TrunkPlacerType(OliveTrunkPlacer.CODEC));
  public static final NSHolder<TrunkPlacerType<?>, TrunkPlacerType<PaloVerdeTrunkPlacer>> PALO_VERDE_TRUNK_PLACER = registry().registerTrunkPlacer("palo_verde_trunk_placer", () -> new TrunkPlacerType(PaloVerdeTrunkPlacer.CODEC));
  public static final NSHolder<TrunkPlacerType<?>, TrunkPlacerType<SaxaulTrunkPlacer>> SAXAUL_TRUNK_PLACER = registry().registerTrunkPlacer("saxaul_trunk_placer", () -> new TrunkPlacerType(SaxaulTrunkPlacer.CODEC));
  public static final NSHolder<TrunkPlacerType<?>, TrunkPlacerType<GhafTrunkPlacer>> GHAF_TRUNK_PLACER = registry().registerTrunkPlacer("ghaf_trunk_placer", () -> new TrunkPlacerType(GhafTrunkPlacer.CODEC));
  public static final NSHolder<TrunkPlacerType<?>, TrunkPlacerType<MapleTrunkPlacer>> MAPLE_TRUNK_PLACER = registry().registerTrunkPlacer("maple_trunk_placer", () -> new TrunkPlacerType(MapleTrunkPlacer.CODEC));
  public static final NSHolder<TrunkPlacerType<?>, TrunkPlacerType<DeodarTrunkPlacer>> DEORDAR_TRUNK_PLACER = registry().registerTrunkPlacer("deodar_trunk_placer", () -> new TrunkPlacerType(DeodarTrunkPlacer.CODEC));
  public static final NSHolder<TrunkPlacerType<?>, TrunkPlacerType<MahoganyTrunkPlacer>> MAHOGANY_TRUNK_PLACER = registry().registerTrunkPlacer("mahogany_trunk_placer", () -> new TrunkPlacerType(MahoganyTrunkPlacer.CODEC));
  public static final NSHolder<TrunkPlacerType<?>, TrunkPlacerType<CoconutTrunkPlacer>> COCONUT_TRUNK_PLACER = registry().registerTrunkPlacer("coconut_trunk_placer", () -> new TrunkPlacerType(CoconutTrunkPlacer.CODEC));
  public static final NSHolder<TrunkPlacerType<?>, TrunkPlacerType<RedwoodTrunkPlacer>> REDWOOD_TRUNK_PLACER = registry().registerTrunkPlacer("redwood_trunk_placer", () -> new TrunkPlacerType(RedwoodTrunkPlacer.CODEC));

  public static final NSHolder<TreeDecoratorType<?>, TreeDecoratorType<WisteriaVinesTreeDecorator>> WISTERIA_VINES_TREE_DECORATOR = registry().registerTreeDecorator("wisteria_vines_tree_decorator", () -> new TreeDecoratorType(WisteriaVinesTreeDecorator.CODEC));
  public static final NSHolder<TreeDecoratorType<?>, TreeDecoratorType<MapleGroundTreeDecorator>> MAPLE_GROUND_TREE_DECORATOR = registry().registerTreeDecorator("maple_ground_tree_decorator", () -> new TreeDecoratorType(MapleGroundTreeDecorator.CODEC));
  public static final NSHolder<TreeDecoratorType<?>, TreeDecoratorType<CoconutTreeDecorator>> COCONUT_TREE_DECORATOR = registry().registerTreeDecorator("coconut_tree_decorator", () -> new TreeDecoratorType(CoconutTreeDecorator.CODEC));
  public static final NSHolder<TreeDecoratorType<?>, TreeDecoratorType<RedwoodBranchTreeDecorator>> REDWOOD_BRANCH_DECORATOR = registry().registerTreeDecorator("redwood_branch_decorator", () -> new TreeDecoratorType(RedwoodBranchTreeDecorator.CODEC));
  public static final NSHolder<TreeDecoratorType<?>, TreeDecoratorType<OliveBranchTreeDecorator>> OLIVE_BRANCH_DECORATOR = registry().registerTreeDecorator("olive_branch_decorator", () -> new TreeDecoratorType(OliveBranchTreeDecorator.CODEC));
  public static final NSHolder<TreeDecoratorType<?>, TreeDecoratorType<SnowTreeDecorator>> SNOW_DECORATOR = registry().registerTreeDecorator("snow_decorator", () -> new TreeDecoratorType(SnowTreeDecorator.CODEC));
  public static final NSHolder<TreeDecoratorType<?>, TreeDecoratorType<PolyporeTreeDecorator>> POLYPORE_DECORATOR = registry().registerTreeDecorator("polypore_decorator", () -> new TreeDecoratorType(PolyporeTreeDecorator.CODEC));

  public static final NSHolder<FoliagePlacerType<?>, FoliagePlacerType<WisteriaFoliagePlacer>> WISTERIA_FOLIAGE_PLACER_TYPE = registry().registerFoliagePlacer("wisteria_foliage_placer", () -> new FoliagePlacerType(WisteriaFoliagePlacer.CODEC));
  public static final NSHolder<FoliagePlacerType<?>, FoliagePlacerType<SugiFoliagePlacer>> SUGI_FOLIAGE_PLACER_TYPE = registry().registerFoliagePlacer("sugi_foliage_placer", () -> new FoliagePlacerType(SugiFoliagePlacer.CODEC));
  public static final NSHolder<FoliagePlacerType<?>, FoliagePlacerType<AspenFoliagePlacer>> ASPEN_FOLIAGE_PLACER_TYPE = registry().registerFoliagePlacer("aspen_foliage_placer", () -> new FoliagePlacerType(AspenFoliagePlacer.CODEC));
  public static final NSHolder<FoliagePlacerType<?>, FoliagePlacerType<FirFoliagePlacer>> FIR_FOLIAGE_PLACER_TYPE = registry().registerFoliagePlacer("fir_foliage_placer", () -> new FoliagePlacerType(FirFoliagePlacer.CODEC));
  public static final NSHolder<FoliagePlacerType<?>, FoliagePlacerType<LarchFoliagePlacer>> LARCH_FOLIAGE_PLACER_TYPE = registry().registerFoliagePlacer("larch_foliage_placer", () -> new FoliagePlacerType(LarchFoliagePlacer.CODEC));
  public static final NSHolder<FoliagePlacerType<?>, FoliagePlacerType<RedwoodFoliagePlacer>> REDWOOD_FOLIAGE_PLACER_TYPE = registry().registerFoliagePlacer("redwood_foliage_placer", () -> new FoliagePlacerType(RedwoodFoliagePlacer.CODEC));
  public static final NSHolder<FoliagePlacerType<?>, FoliagePlacerType<CypressFoliagePlacer>> CYPRESS_FOLIAGE_PLACER_TYPE = registry().registerFoliagePlacer("cypress_foliage_placer", () -> new FoliagePlacerType(CypressFoliagePlacer.CODEC));
  public static final NSHolder<FoliagePlacerType<?>, FoliagePlacerType<MapleFoliagePlacer>> MAPLE_FOLIAGE_PLACER_TYPE = registry().registerFoliagePlacer("maple_foliage_placer", () -> new FoliagePlacerType(MapleFoliagePlacer.CODEC));
  public static final NSHolder<FoliagePlacerType<?>, FoliagePlacerType<CoconutFoliagePlacer>> COCONUT_FOLIAGE_PLACER_TYPE = registry().registerFoliagePlacer("coconut_foliage_placer", () -> new FoliagePlacerType(CoconutFoliagePlacer.CODEC));
  public static final NSHolder<FoliagePlacerType<?>, FoliagePlacerType<BirchFoliagePlacer>> BIRCH_FOLIAGE_PLACER_TYPE = registry().registerFoliagePlacer("birch_foliage_placer", () -> new FoliagePlacerType(BirchFoliagePlacer.CODEC));
  public static final NSHolder<FoliagePlacerType<?>, FoliagePlacerType<GroundedBushFoliagePlacer>> GROUNDED_BUSH_PLACER_TYPE = registry().registerFoliagePlacer("grounded_bush_foliage_placer", () -> new FoliagePlacerType(GroundedBushFoliagePlacer.CODEC));

  public static final NSHolder<WorldCarver<?>, WorldCarver<ReplaceableCaveCarverConfig>> REPLACEABLE_CAVE_CARVER = registry().registerCarver("replaceable_cave", () -> new ReplaceableCaveCarver(ReplaceableCaveCarverConfig.CAVE_CODEC));
  public static final NSHolder<WorldCarver<?>, WorldCarver<ReplaceableRavineCarverConfig>> REPLACEABLE_RAVINE_CARVER = registry().registerCarver("replaceable_canyon", () -> new ReplaceableRavineCarver(ReplaceableRavineCarverConfig.RAVINE_CODEC));

  public static final ResourceKey<NormalNoise.NoiseParameters> SUGI_PILLAR = NaturesSpirit.key(Registries.NOISE, ("sugi_pillar"));
  public static final ResourceKey<NormalNoise.NoiseParameters> SUGI_PILLAR_ROOF = NaturesSpirit.key(Registries.NOISE, "sugi_pillar_roof");
  public static final ResourceKey<NormalNoise.NoiseParameters> SUGI_SURFACE = NaturesSpirit.key(Registries.NOISE, "sugi_surface");
  public static final ResourceKey<NormalNoise.NoiseParameters> STRATIFIED_DESERT_PILLAR = NaturesSpirit.key(Registries.NOISE, "stratified_desert_pillar");
  public static final ResourceKey<NormalNoise.NoiseParameters> STRATIFIED_DESERT_PILLAR_ROOF = NaturesSpirit.key(Registries.NOISE, "stratified_desert_pillar_roof");
  public static final ResourceKey<NormalNoise.NoiseParameters> STRATIFIED_DESERT_SURFACE = NaturesSpirit.key(Registries.NOISE, "stratified_desert_surface");

  public static final NSHolder<Feature<?>, Feature<DeltaFeatureConfiguration>> HIBISCUS_DELTA_FEATURE = registry().registerFeature("water_delta_feature", () -> new NSDeltaFeature(DeltaFeatureConfiguration.CODEC));
  public static final NSHolder<Feature<?>, Feature<OreConfiguration>> HIBISCUS_PUMPKIN_PATCH_FEATURE = registry().registerFeature("pumpkin_patch_feature", () -> new PumpkinPatchFeature(OreConfiguration.CODEC));
  public static final NSHolder<Feature<?>, Feature<BlockPileConfiguration>> HIBISCUS_LARGE_PUMPKIN_FEATURE = registry().registerFeature("large_pumpkin_feature", () -> new LargePumpkinFeature(BlockPileConfiguration.CODEC));
  public static final NSHolder<Feature<?>, Feature<TurnipRootFeatureConfig>> HIBISCUS_TURNIP_ROOT_FEATURE = registry().registerFeature("turnip_root_feature", () -> new TurnipRootFeature(TurnipRootFeatureConfig.CODEC));
  public static final NSHolder<Feature<?>, Feature<NoneFeatureConfiguration>> JOSHUA_TREE_FEATURE = registry().registerFeature("joshua_tree_feature", () -> new JoshuaTreeFeature(NoneFeatureConfiguration.CODEC));
  public static final NSHolder<Feature<?>, Feature<NoneFeatureConfiguration>> ALLUAUDIA_FEATURE = registry().registerFeature("alluaudia_feature", () -> new AlluaudiaFeature(NoneFeatureConfiguration.CODEC));
  public static final NSHolder<Feature<?>, Feature<HugeMushroomFeatureConfiguration>> HUGE_SHIITAKE_MUSHROOM_FEATURE = registry().registerFeature("huge_shiitake_mushroom_feature", () -> new HugeShiitakeMushroomFeature(HugeMushroomFeatureConfiguration.CODEC));
  public static final NSHolder<Feature<?>, Feature<HugeMushroomFeatureConfig>> HUGE_RED_MUSHROOM_FEATURE = registry().registerFeature("huge_red_mushroom_feature", () -> new HugeRedMushroomFeature(HugeMushroomFeatureConfig.CODEC));
  public static final NSHolder<Feature<?>, Feature<HugeMushroomFeatureConfig>> HUGE_BROWN_MUSHROOM_FEATURE = registry().registerFeature("huge_brown_mushroom_feature", () -> new HugeBrownMushroomFeature(HugeMushroomFeatureConfig.CODEC));
  public static final NSHolder<Feature<?>, Feature<NoneFeatureConfiguration>> POLYPORE_FEATURE = registry().registerFeature("polypore_feature", () -> new PolyporeFeature(NoneFeatureConfiguration.CODEC));
  public static final NSHolder<Feature<?>, Feature<NoneFeatureConfiguration>> LOTUS_PLANT_FEATURE = registry().registerFeature("lotus_plant_feature", () -> new LotusPlantFeature(NoneFeatureConfiguration.CODEC));
  public static final NSHolder<Feature<?>, Feature<RandomPatchConfiguration>> LEVELED_RANDOM_PATCH_FEATURE = registry().registerFeature("leveled_random_patch_feature", () -> new LeveledRandomPatch(RandomPatchConfiguration.CODEC));

  public static final NSHolder<MapCodec<? extends SurfaceRules.ConditionSource>, MapCodec<Slope>> SLOPE = registry().registerSurfaceCondition("slope", Slope.CODEC::codec);

//  public static final DeferredHolder<Bandlands, Bandlands> STRATIFIED_DESERT_BANDLANDS = registry().registerBandlands("stratified_desert", () -> new Bandlands(NSBlocks.CHERT.getBase().get().defaultBlockState(), List.of()));
//  public static final DeferredHolder<Bandlands, Bandlands> STEPPE_BANDLANDS = registry().registerBandlands("steppe", () -> new Bandlands(NSBlocks.CHERT.getBase().get().defaultBlockState(), List.of()));

  public static void init() {}
}
