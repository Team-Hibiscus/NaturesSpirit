package net.hibiscus.natures_spirit.world.parameters;

import com.mojang.datafixers.util.Pair;
import net.hibiscus.natures_spirit.NSConfig;
import net.hibiscus.natures_spirit.registration.NSBiomes;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.biome.Climate;

import javax.annotation.Nullable;
import java.util.function.Consumer;


public class TerraSolarisParameters extends Parameters {

  ResourceKey<Biome> commonBiomeForestCold = NSConfig.hasWoodyHighlands ? NSBiomes.WOODY_HIGHLANDS : Biomes.FOREST;
  ResourceKey<Biome> nearBiomeForestCold = NSConfig.hasBloomingHighlands ? NSBiomes.BLOOMING_HIGHLANDS : Biomes.FOREST;
  ResourceKey<Biome> commonBiomeTaigaCold = NSConfig.hasWoodyHighlands ? NSBiomes.WOODY_HIGHLANDS : Biomes.TAIGA;
  ResourceKey<Biome> commonBiomeOldSpruceCold = NSConfig.hasWoodyHighlands ? NSBiomes.WOODY_HIGHLANDS : Biomes.OLD_GROWTH_SPRUCE_TAIGA;
  ResourceKey<Biome> uncommonBiomeOldPineCold = NSConfig.hasWoodyHighlands ? null : Biomes.OLD_GROWTH_PINE_TAIGA;
  ResourceKey<Biome> commonPlains = NSConfig.hasSugiForest ? NSBiomes.SUGI_FOREST : Biomes.PLAINS;
  ResourceKey<Biome> commonForest = NSConfig.hasSugiForest ? NSBiomes.SUGI_FOREST : Biomes.FOREST;
  ResourceKey<Biome> uncommonNull = NSConfig.hasBloomingSugiForest ? NSBiomes.BLOOMING_SUGI_FOREST : null;
  ResourceKey<Biome> specialForest = NSConfig.hasBloomingSugiForest ? NSBiomes.BLOOMING_SUGI_FOREST : Biomes.FOREST;
  ResourceKey<Biome> commonBirchForest = NSConfig.hasSugiForest ? NSBiomes.SUGI_FOREST : Biomes.BIRCH_FOREST;
  ResourceKey<Biome> uncommonBirchForest = NSConfig.hasSugiForest ? NSBiomes.SUGI_FOREST : Biomes.OLD_GROWTH_BIRCH_FOREST;
  ResourceKey<Biome> mountainMeadow = NSConfig.hasSugiForest ? NSBiomes.SUGI_FOREST : Biomes.MEADOW;
  ResourceKey<Biome> windsweptHills = NSConfig.hasSugiForest ? NSBiomes.SUGI_FOREST : Biomes.WINDSWEPT_HILLS;
  ResourceKey<Biome> windsweptHills2 = NSConfig.hasFloralRidges ? NSBiomes.FLORAL_RIDGES : Biomes.WINDSWEPT_HILLS;
  ResourceKey<Biome> windsweptForest = NSConfig.hasSugiForest ? NSBiomes.SUGI_FOREST : Biomes.WINDSWEPT_FOREST;
  ResourceKey<Biome> plainsCold = NSConfig.hasShrubbyHighlands ? NSBiomes.SHRUBBY_HIGHLANDS : Biomes.PLAINS;
  ResourceKey<Biome> meadowCold = NSConfig.hasBloomingHighlands ? NSBiomes.BLOOMING_HIGHLANDS : Biomes.MEADOW;
  ResourceKey<Biome> nullCold = NSConfig.hasAridHighlands ? NSBiomes.ARID_HIGHLANDS : null;
  ResourceKey<Biome> cherryCold = NSConfig.hasAridHighlands ? NSBiomes.ARID_HIGHLANDS : Biomes.CHERRY_GROVE;
  ResourceKey<Biome> windsweptGravelyHillsCold = NSConfig.hasAridHighlands ? NSBiomes.ARID_HIGHLANDS : Biomes.WINDSWEPT_GRAVELLY_HILLS;
  ResourceKey<Biome> windsweptHillsCold = NSConfig.hasShrubbyHighlands ? NSBiomes.SHRUBBY_HIGHLANDS : Biomes.WINDSWEPT_HILLS;
  ResourceKey<Biome> windsweptForestCold = NSConfig.hasShrubbyHighlands ? NSBiomes.SHRUBBY_HIGHLANDS : Biomes.WINDSWEPT_FOREST;

  public TerraSolarisParameters() {
    super();
    this.commonBiomes = new ResourceKey[][]{
        {Biomes.SNOWY_PLAINS, Biomes.SNOWY_PLAINS, Biomes.SNOWY_PLAINS, Biomes.SNOWY_TAIGA, Biomes.TAIGA},
        {plainsCold, plainsCold, commonBiomeForestCold, commonBiomeTaigaCold, commonBiomeOldSpruceCold},
        {Biomes.FLOWER_FOREST, commonPlains, commonForest, commonBirchForest, Biomes.DARK_FOREST},
        {Biomes.SAVANNA, Biomes.SAVANNA, Biomes.FOREST, Biomes.JUNGLE, Biomes.JUNGLE},
        {Biomes.DESERT, Biomes.DESERT, Biomes.DESERT, Biomes.DESERT, Biomes.DESERT}};
    this.uncommonBiomes = new ResourceKey[][]{
        {Biomes.ICE_SPIKES, null, Biomes.SNOWY_TAIGA, null, null},
        {null, null, null, null, uncommonBiomeOldPineCold},
        {Biomes.SUNFLOWER_PLAINS, uncommonNull, uncommonNull, uncommonBirchForest, null},
        {null, null, Biomes.PLAINS, Biomes.SPARSE_JUNGLE, Biomes.BAMBOO_JUNGLE},
        {null, null, null, null, null}};
    this.nearMountainBiomes = new ResourceKey[][]{
        {Biomes.SNOWY_PLAINS, Biomes.SNOWY_PLAINS, Biomes.SNOWY_PLAINS, Biomes.SNOWY_TAIGA, Biomes.SNOWY_TAIGA},
        {meadowCold, meadowCold, nearBiomeForestCold, commonBiomeTaigaCold, commonBiomeOldSpruceCold},
        {Biomes.MEADOW, Biomes.MEADOW, mountainMeadow, mountainMeadow, Biomes.DARK_FOREST},
        {Biomes.SAVANNA_PLATEAU, Biomes.SAVANNA_PLATEAU, Biomes.FOREST, Biomes.FOREST, Biomes.JUNGLE},
        {Biomes.BADLANDS, Biomes.BADLANDS, Biomes.BADLANDS, Biomes.WOODED_BADLANDS, Biomes.WOODED_BADLANDS}};
    this.specialNearMountainBiomes = new ResourceKey[][]{
        {Biomes.ICE_SPIKES, null, null, null, null},
        {cherryCold, nullCold, meadowCold, meadowCold, uncommonBiomeOldPineCold},
        {Biomes.CHERRY_GROVE, Biomes.CHERRY_GROVE, specialForest, commonBirchForest, null},
        {null, null, null, null, null},
        {Biomes.ERODED_BADLANDS, Biomes.ERODED_BADLANDS, null, null, null}};
    this.windsweptBiomes = new ResourceKey[][]{
        {Biomes.WINDSWEPT_GRAVELLY_HILLS, Biomes.WINDSWEPT_GRAVELLY_HILLS, Biomes.WINDSWEPT_HILLS, Biomes.WINDSWEPT_FOREST, Biomes.WINDSWEPT_FOREST},
        {windsweptGravelyHillsCold, windsweptGravelyHillsCold, windsweptHillsCold, windsweptForestCold, windsweptForestCold},
        {windsweptHills2, windsweptHills2, windsweptHills, windsweptForest, windsweptForest},
        {null, null, null, null, null},
        {null, null, null, null, null}};
  }

  @Override
  protected ResourceKey<Biome> getWetlandType(int temperature, int humidity, Climate.Parameter weirdness) {
    if (temperature >= 2 && temperature <= 3 && humidity < 3 && NSConfig.hasWisteriaForest) {
      return NSBiomes.WISTERIA_FOREST;
    }
    if (temperature == 3 && humidity > 2 && NSConfig.hasBambooWetlands) {
      return NSBiomes.BAMBOO_WETLANDS;
    }
    return super.getWetlandType(temperature, humidity, weirdness);
  }

  // Basically places like badlands just at taiga temperature area
  @Override
  protected ResourceKey<Biome> pickMiddleBiomeOrBadlandsIfHot(int temperature, int humidity, Climate.Parameter weirdness) {
    ResourceKey<Biome> steppeBiome = this.getSteppeBiome(humidity);
    return temperature == 1 && steppeBiome != null ? steppeBiome: super.pickMiddleBiomeOrBadlandsIfHot(temperature, humidity, weirdness);
  }

  @Override
  protected ResourceKey<Biome> pickMiddleBiomeOrBadlandsIfHotOrSlopeIfCold(int temperature, int humidity, Climate.Parameter weirdness) {
    return temperature == 0 ? this.pickSlopeBiome(temperature, humidity, weirdness) : this.pickMiddleBiomeOrBadlandsIfHot(temperature, humidity, weirdness);
  }

  @Override
  protected ResourceKey<Biome> maybePickWindsweptSavannaBiome(int temperature, int humidity, Climate.Parameter weirdness, ResourceKey<Biome> biomeKey) {
    if (temperature == 2 && humidity < 4 && NSConfig.hasSugiForest) {
      return weirdness.max() >= 0L ? NSBiomes.WINDSWEPT_SUGI_FOREST : biomeKey;
    } else if (temperature == 3 && humidity < 4 && NSConfig.hasFloralRidges) {
      return weirdness.max() >= 0L ? NSBiomes.FLORAL_RIDGES : biomeKey;
    }
    return temperature > 1 && humidity < 4 && weirdness.max() >= 0L ? Biomes.WINDSWEPT_SAVANNA : biomeKey;
  }

  @Nullable
  private ResourceKey<Biome> getSteppeBiome(int humidity) {
    if (humidity < 3 && NSConfig.hasAridHighlands) {
      return NSBiomes.ARID_HIGHLANDS;
    } else {
      return humidity < 4 && NSConfig.hasShrubbyHighlands ? NSBiomes.SHRUBBY_HIGHLANDS : (NSConfig.hasWoodyHighlands ? NSBiomes.WOODY_HIGHLANDS : null);
    }
  }

  @Override
  protected ResourceKey<Biome> pickPeakBiome(int temperature, int humidity, Climate.Parameter weirdness) {
    if (temperature == 1 && NSConfig.hasSnowcappedRedPeaks) {
      return NSBiomes.SNOWCAPPED_RED_PEAKS;
    }
    return super.pickPeakBiome(temperature, humidity, weirdness);
  }

  @Override
  protected ResourceKey<Biome> pickSlopeBiome(int temperature, int humidity, Climate.Parameter weirdness) {
    if (temperature == 1 && NSConfig.hasSleetedSlopes) {
      return NSBiomes.SLEETED_SLOPES;
    }
    return super.pickSlopeBiome(temperature, humidity, weirdness);
  }

}