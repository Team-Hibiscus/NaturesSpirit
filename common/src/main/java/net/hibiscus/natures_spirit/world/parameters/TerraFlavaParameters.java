package net.hibiscus.natures_spirit.world.parameters;

import com.mojang.datafixers.util.Pair;
import net.hibiscus.natures_spirit.NSConfig;
import net.hibiscus.natures_spirit.registration.NSBiomes;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.biome.Climate;
import net.minecraft.world.level.biome.OverworldBiomeBuilder;

import java.util.function.Consumer;


public class TerraFlavaParameters extends Parameters {

  ResourceKey<Biome> commonBiomePlainsCold = NSConfig.hasGoldenWilds ? NSBiomes.GOLDEN_WILDS : Biomes.PLAINS;
  ResourceKey<Biome> mountainBiomeMeadowCold = NSConfig.hasGoldenWilds ? NSBiomes.GOLDEN_WILDS : Biomes.MEADOW;
  ResourceKey<Biome> mountainBiomeForestCold = NSConfig.hasGoldenWilds ? NSBiomes.GOLDEN_WILDS : Biomes.FOREST;
  ResourceKey<Biome> mountainBiomeMeadowCold2 = NSConfig.hasMarigoldMeadows ? NSBiomes.MARIGOLD_MEADOWS : (NSConfig.hasGoldenWilds ? NSBiomes.GOLDEN_WILDS : Biomes.MEADOW);
  ResourceKey<Biome> uncommonBiomeCold = NSConfig.hasMarigoldMeadows ? NSBiomes.MARIGOLD_MEADOWS : null;
  ResourceKey<Biome> commonBiomeForestCold = NSConfig.hasMapleWoodlands ? NSBiomes.MAPLE_WOODLANDS : Biomes.FOREST;
  ResourceKey<Biome> commonBiomeTaigaCold = NSConfig.hasAspenForest ? NSBiomes.ASPEN_FOREST : Biomes.TAIGA;
  ResourceKey<Biome> commonBiomeOldSpruceCold = NSConfig.hasAspenForest ? NSBiomes.ASPEN_FOREST : Biomes.OLD_GROWTH_SPRUCE_TAIGA;
  ResourceKey<Biome> uncommonBiomeOldPineCold = NSConfig.hasAspenForest ? null : Biomes.OLD_GROWTH_PINE_TAIGA;
  ResourceKey<Biome> commonBiomeDesertHot = NSConfig.hasDrylands ? NSBiomes.DRYLANDS : Biomes.DESERT;
  ResourceKey<Biome> commonBiomeDesertHot2 = NSConfig.hasWoodedDrylands ? NSBiomes.WOODED_DRYLANDS : Biomes.DESERT;
  ResourceKey<Biome> commonBiomeSavannaWarm = NSConfig.hasWoodedDrylands ? NSBiomes.WOODED_DRYLANDS : Biomes.SAVANNA;
  ResourceKey<Biome> commonBiomeForestWarm = NSConfig.hasWoodedDrylands ? NSBiomes.WOODED_DRYLANDS : Biomes.FOREST;
  ResourceKey<Biome> nearBiomeSavannaPlateauWarm = NSConfig.hasWoodedDrylands ? NSBiomes.WOODED_DRYLANDS : Biomes.SAVANNA_PLATEAU;
  ResourceKey<Biome> nearBiomeBadlandsHot = NSConfig.hasDrylands ? NSBiomes.DRYLANDS : Biomes.BADLANDS;
  ResourceKey<Biome> nearBiomeWoodedBadlandsHot = NSConfig.hasWoodedDrylands ? NSBiomes.WOODED_DRYLANDS : Biomes.WOODED_BADLANDS;
  ResourceKey<Biome> nearBiomeBadlandsHot2 = NSConfig.hasWoodedDrylands ? NSBiomes.WOODED_DRYLANDS : Biomes.BADLANDS;
  ResourceKey<Biome> specialBiomeErodedBadlandsHot = NSConfig.hasDrylands ? null : Biomes.ERODED_BADLANDS;

  public TerraFlavaParameters() {
    super();
    this.commonBiomes = new ResourceKey[][]{
        {Biomes.SNOWY_PLAINS, Biomes.SNOWY_PLAINS, Biomes.SNOWY_PLAINS, Biomes.SNOWY_TAIGA, Biomes.TAIGA},
        {commonBiomePlainsCold, commonBiomePlainsCold, commonBiomeForestCold, commonBiomeTaigaCold, commonBiomeOldSpruceCold},
        {Biomes.FLOWER_FOREST, Biomes.PLAINS, Biomes.FOREST, Biomes.BIRCH_FOREST, Biomes.DARK_FOREST},
        {commonBiomeSavannaWarm, commonBiomeSavannaWarm, commonBiomeForestWarm, Biomes.JUNGLE, Biomes.JUNGLE},
        {commonBiomeDesertHot, commonBiomeDesertHot, commonBiomeDesertHot, commonBiomeDesertHot, commonBiomeDesertHot2}};
    this.uncommonBiomes = new ResourceKey[][]{
        {Biomes.ICE_SPIKES, null, Biomes.SNOWY_TAIGA, null, null},
        {uncommonBiomeCold, null, null, null, uncommonBiomeOldPineCold},
        {Biomes.SUNFLOWER_PLAINS, null, null, Biomes.OLD_GROWTH_BIRCH_FOREST, null},
        {null, null, null, Biomes.SPARSE_JUNGLE, null}, {null, null, null, null, null}};
    this.nearMountainBiomes = new ResourceKey[][]{
        {Biomes.SNOWY_PLAINS, Biomes.SNOWY_PLAINS, Biomes.SNOWY_PLAINS, Biomes.SNOWY_TAIGA, Biomes.SNOWY_TAIGA},
        {mountainBiomeMeadowCold2, mountainBiomeMeadowCold, mountainBiomeForestCold, commonBiomeTaigaCold, commonBiomeOldSpruceCold},
        {Biomes.MEADOW, Biomes.MEADOW, Biomes.MEADOW, Biomes.MEADOW, Biomes.DARK_FOREST},
        {nearBiomeSavannaPlateauWarm, nearBiomeSavannaPlateauWarm, commonBiomeForestWarm, Biomes.FOREST, Biomes.JUNGLE},
        {nearBiomeBadlandsHot, nearBiomeBadlandsHot, nearBiomeBadlandsHot2, nearBiomeWoodedBadlandsHot, nearBiomeWoodedBadlandsHot}};
    this.specialNearMountainBiomes = new ResourceKey[][]{
        {Biomes.ICE_SPIKES, null, null, null, null},
        {null, uncommonBiomeCold, null, null, uncommonBiomeOldPineCold},
        {Biomes.CHERRY_GROVE, Biomes.CHERRY_GROVE, Biomes.FOREST, Biomes.BIRCH_FOREST, null},
        {null, null, null, null, null},
        {specialBiomeErodedBadlandsHot, specialBiomeErodedBadlandsHot, null, null, null}};
    this.windsweptBiomes = new ResourceKey[][]{
        {Biomes.WINDSWEPT_GRAVELLY_HILLS, Biomes.WINDSWEPT_GRAVELLY_HILLS, Biomes.WINDSWEPT_HILLS, Biomes.WINDSWEPT_FOREST, Biomes.WINDSWEPT_FOREST},
        {Biomes.WINDSWEPT_GRAVELLY_HILLS, Biomes.WINDSWEPT_GRAVELLY_HILLS, Biomes.WINDSWEPT_HILLS, Biomes.WINDSWEPT_FOREST, Biomes.WINDSWEPT_FOREST},
        {Biomes.WINDSWEPT_HILLS, Biomes.WINDSWEPT_HILLS, Biomes.WINDSWEPT_HILLS, Biomes.WINDSWEPT_FOREST, Biomes.WINDSWEPT_FOREST},
        {null, null, null, null, null},
        {null, null, null, null, null}};
  }

  @Override
  protected ResourceKey<Biome> pickSpecialValleyBiome(int temperature, int humidity, Climate.Parameter weirdness) {
    return NSConfig.hasDrylands ? this.pickMiddleBiome(temperature, humidity, weirdness) : super.pickSpecialValleyBiome(temperature, humidity, weirdness);
  }

  @Override
  protected ResourceKey<Biome> pickMiddleBiomeOrBadlandsIfHot(int temperature, int humidity, Climate.Parameter weirdness) {
    return NSConfig.hasDrylands ? this.pickMiddleBiome(temperature, humidity, weirdness) : super.pickMiddleBiomeOrBadlandsIfHot(temperature, humidity, weirdness);
  }

  @Override
  protected ResourceKey<Biome> extraHills(int temperature, int humidity, Climate.Parameter weirdness, ResourceKey<Biome> registryKey) {
    return NSConfig.hasWoodedDrylands && NSConfig.hasDrylands && temperature == 4 ? NSBiomes.WOODED_DRYLANDS : super.extraHills(temperature, humidity, weirdness, registryKey);
  }

  @Override
  protected ResourceKey<Biome> pickBeachBiome(int temperature, int humidity) {
    if (temperature == 4 && NSConfig.hasDrylands) {
      return NSBiomes.DRYLANDS;
    }
    return super.pickBeachBiome(temperature, humidity);
  }
}
