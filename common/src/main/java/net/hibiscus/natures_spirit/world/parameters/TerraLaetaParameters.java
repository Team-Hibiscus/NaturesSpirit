package net.hibiscus.natures_spirit.world.parameters;

import com.mojang.datafixers.util.Pair;
import net.hibiscus.natures_spirit.NSConfig;
import net.hibiscus.natures_spirit.registration.NSBiomes;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.biome.Climate;

import java.util.function.Consumer;

public class TerraLaetaParameters extends Parameters {
  ResourceKey<Biome> commonBiomeDesertHot = NSConfig.hasXericPlains && NSConfig.hasDrylands ? NSBiomes.DRYLANDS : Biomes.DESERT;
  ResourceKey<Biome> commonBiomeDesertHot2 = NSConfig.hasXericPlains ? NSBiomes.XERIC_PLAINS : Biomes.DESERT;
  ResourceKey<Biome> nearBiomeBadlandsHot = NSConfig.hasXericPlains && NSConfig.hasDrylands ? NSBiomes.DRYLANDS : Biomes.BADLANDS;
  ResourceKey<Biome> nearBiomeWoodedBadlandsHot = NSConfig.hasXericPlains && NSConfig.hasDrylands ? NSBiomes.DRYLANDS : Biomes.WOODED_BADLANDS;
  ResourceKey<Biome> specialBiomeErodedBadlandsHot = NSConfig.hasXericPlains ? null : Biomes.ERODED_BADLANDS;
  ResourceKey<Biome> commonBiomeSavannaWarm = NSConfig.hasXericPlains ? NSBiomes.XERIC_PLAINS : Biomes.SAVANNA;
  ResourceKey<Biome> uncommonBiomePlainsWarm = NSConfig.hasCypressFields ? null : Biomes.PLAINS;
  ResourceKey<Biome> commonBiomeForestWarm = NSConfig.hasCypressFields ? NSBiomes.CYPRESS_FIELDS : Biomes.FOREST;
  ResourceKey<Biome> commonBiomeJungleWarm = NSConfig.hasCypressFields ? NSBiomes.CYPRESS_FIELDS : Biomes.JUNGLE;
  ResourceKey<Biome> commonBiomeJungleWarm2 = NSConfig.hasLavenderFields ? NSBiomes.LAVENDER_FIELDS : (NSConfig.hasCypressFields ? NSBiomes.CYPRESS_FIELDS : Biomes.JUNGLE);
  ResourceKey<Biome> nearBiomeSavannaPlateauWarm = NSConfig.hasXericPlains ? NSBiomes.XERIC_PLAINS : Biomes.SAVANNA_PLATEAU;
  ResourceKey<Biome> nearBiomeForestWarm = NSConfig.hasCypressFields ? NSBiomes.CYPRESS_FIELDS : Biomes.FOREST;
  ResourceKey<Biome> nearBiomeForestWarm2 = NSConfig.hasCypressFields ? NSBiomes.CYPRESS_FIELDS : Biomes.FOREST;
  ResourceKey<Biome> nearBiomeJungleWarm = NSConfig.hasLavenderFields ? NSBiomes.LAVENDER_FIELDS : (NSConfig.hasCypressFields ? NSBiomes.CYPRESS_FIELDS : Biomes.JUNGLE);
  ResourceKey<Biome> uncommonSparseJungleWarm = NSConfig.hasCypressFields ? null : Biomes.SPARSE_JUNGLE;
  ResourceKey<Biome> uncommonBambooJungleWarm = NSConfig.hasCarnationFields ? NSBiomes.CARNATION_FIELDS : (NSConfig.hasCypressFields ? NSBiomes.CYPRESS_FIELDS : Biomes.BAMBOO_JUNGLE);
  ResourceKey<Biome> specialBiomeCedar = NSConfig.hasCedarThicket ? NSBiomes.CEDAR_THICKET : null;
  ResourceKey<Biome> specialBiomeNull = NSConfig.hasCypressFields ? NSBiomes.CARNATION_FIELDS : null;
  ResourceKey<Biome> commonBiomePlainsCold = NSConfig.hasAlpineClearings ? NSBiomes.ALPINE_CLEARINGS : Biomes.PLAINS;
  ResourceKey<Biome> uncommonBiomePlainsCold = NSConfig.hasHeatherFields ? NSBiomes.HEATHER_FIELDS : null;
  ResourceKey<Biome> commonBiomeForestCold = NSConfig.hasAlpineClearings ? NSBiomes.ALPINE_CLEARINGS : Biomes.FOREST;
  ResourceKey<Biome> specialBiomeMeadowCold = NSConfig.hasAlpineClearings ? null : Biomes.MEADOW;
  ResourceKey<Biome> commonBiomeSnowyPlainsFrozen = NSConfig.hasTundra && (NSConfig.hasAlpineHighlands || NSConfig.hasAlpineClearings) ? NSBiomes.TUNDRA : Biomes.SNOWY_PLAINS;
  ResourceKey<Biome> nearBiomeMeadowCold = NSConfig.hasAlpineHighlands ? NSBiomes.ALPINE_HIGHLANDS : Biomes.MEADOW;
  ResourceKey<Biome> nearBiomeForestCold = NSConfig.hasAlpineHighlands ? NSBiomes.ALPINE_HIGHLANDS : (NSConfig.hasAlpineClearings ? Biomes.MEADOW : Biomes.FOREST);
  ResourceKey<Biome> commonBiomeTaiga = NSConfig.hasConiferousCovert ? NSBiomes.CONIFEROUS_COVERT : Biomes.TAIGA;
  ResourceKey<Biome> commonBiomeOldTaiga = NSConfig.hasConiferousCovert ? NSBiomes.CONIFEROUS_COVERT : Biomes.OLD_GROWTH_SPRUCE_TAIGA;
  ResourceKey<Biome> uncommonBiomeOldTaiga = NSConfig.hasConiferousCovert ? NSBiomes.CONIFEROUS_COVERT : Biomes.OLD_GROWTH_PINE_TAIGA;
  ResourceKey<Biome> uncommonBiomeTaiga = NSConfig.hasConiferousCovert ? NSBiomes.CONIFEROUS_COVERT : Biomes.OLD_GROWTH_PINE_TAIGA;
  ResourceKey<Biome> specialNearBiomeCherryCold = NSConfig.hasHeatherFields ? NSBiomes.HEATHER_FIELDS : (NSConfig.hasAlpineClearings ? NSBiomes.ALPINE_CLEARINGS : Biomes.CHERRY_GROVE);
  ResourceKey<Biome> commonBiomeSnowyTaigaFrozen = NSConfig.hasBorealTaiga ? NSBiomes.BOREAL_TAIGA : Biomes.SNOWY_TAIGA;
  ResourceKey<Biome> uncommonBiomeSnowyTaigaFrozen = NSConfig.hasBorealTaiga ? NSBiomes.BOREAL_TAIGA : Biomes.SNOWY_TAIGA;
  ResourceKey<Biome> commonBiomeTaigaFrozen = NSConfig.hasBorealTaiga ? NSBiomes.BOREAL_TAIGA : Biomes.TAIGA;
  ResourceKey[] windsweptFrozen = NSConfig.hasTundra && NSConfig.hasAlpineClearings ? new ResourceKey[]{NSBiomes.TUNDRA, NSBiomes.TUNDRA, NSBiomes.TUNDRA, NSBiomes.TUNDRA, NSBiomes.TUNDRA} : new ResourceKey[]{Biomes.WINDSWEPT_GRAVELLY_HILLS, Biomes.WINDSWEPT_GRAVELLY_HILLS, Biomes.WINDSWEPT_HILLS, Biomes.WINDSWEPT_FOREST, Biomes.WINDSWEPT_FOREST};
  ResourceKey[] windsweptCold = NSConfig.hasAlpineHighlands ? new ResourceKey[]{NSBiomes.ALPINE_HIGHLANDS, NSBiomes.ALPINE_HIGHLANDS, NSBiomes.ALPINE_HIGHLANDS, NSBiomes.ALPINE_HIGHLANDS, NSBiomes.ALPINE_HIGHLANDS} : new ResourceKey[]{Biomes.WINDSWEPT_GRAVELLY_HILLS, Biomes.WINDSWEPT_GRAVELLY_HILLS, Biomes.WINDSWEPT_HILLS, Biomes.WINDSWEPT_FOREST, Biomes.WINDSWEPT_FOREST};

  public TerraLaetaParameters() {
    super();
    this.commonBiomes = new ResourceKey[][]{
        {commonBiomeSnowyPlainsFrozen, commonBiomeSnowyPlainsFrozen, commonBiomeSnowyPlainsFrozen, commonBiomeSnowyTaigaFrozen, commonBiomeTaigaFrozen},
        {commonBiomePlainsCold, commonBiomePlainsCold, commonBiomeForestCold, commonBiomeTaiga, commonBiomeOldTaiga},
        {Biomes.FLOWER_FOREST, Biomes.PLAINS, Biomes.FOREST, Biomes.BIRCH_FOREST, Biomes.DARK_FOREST},
        {commonBiomeSavannaWarm, commonBiomeSavannaWarm, commonBiomeForestWarm, commonBiomeJungleWarm, commonBiomeJungleWarm2},
        {commonBiomeDesertHot, commonBiomeDesertHot, commonBiomeDesertHot,
        commonBiomeDesertHot2, commonBiomeDesertHot2}};
    this.uncommonBiomes = new ResourceKey[][]{
        {Biomes.ICE_SPIKES, null, uncommonBiomeSnowyTaigaFrozen, null, null},
        {uncommonBiomePlainsCold, null, null, uncommonBiomeTaiga, uncommonBiomeOldTaiga},
        {Biomes.SUNFLOWER_PLAINS, null, null, Biomes.OLD_GROWTH_BIRCH_FOREST, null},
        {specialBiomeCedar, null, uncommonBiomePlainsWarm, uncommonSparseJungleWarm, uncommonBambooJungleWarm},
        {null, null, null, null, null}};
    this.nearMountainBiomes = new ResourceKey[][]{
        {commonBiomeSnowyPlainsFrozen, commonBiomeSnowyPlainsFrozen, commonBiomeSnowyPlainsFrozen, commonBiomeSnowyTaigaFrozen, commonBiomeSnowyTaigaFrozen},
        {nearBiomeMeadowCold, nearBiomeMeadowCold, nearBiomeForestCold, commonBiomeTaiga, commonBiomeOldTaiga},
        {Biomes.MEADOW, Biomes.MEADOW, Biomes.MEADOW, Biomes.MEADOW, Biomes.DARK_FOREST},
        {nearBiomeSavannaPlateauWarm, nearBiomeSavannaPlateauWarm, nearBiomeForestWarm, nearBiomeForestWarm2, nearBiomeJungleWarm},
        {nearBiomeBadlandsHot, nearBiomeBadlandsHot, nearBiomeBadlandsHot, nearBiomeWoodedBadlandsHot, nearBiomeWoodedBadlandsHot}};
    this.specialNearMountainBiomes = new ResourceKey[][]{
        {Biomes.ICE_SPIKES, null, null, null, null},
        {specialNearBiomeCherryCold, null, specialBiomeMeadowCold, null, uncommonBiomeOldTaiga},
        {Biomes.CHERRY_GROVE, Biomes.CHERRY_GROVE, Biomes.FOREST, Biomes.BIRCH_FOREST, null},
        {specialBiomeCedar, null, null, null, specialBiomeNull},
        {specialBiomeErodedBadlandsHot, specialBiomeErodedBadlandsHot, null, null, null}};
    this.windsweptBiomes = new ResourceKey[][]{
        windsweptFrozen,
        windsweptCold,
        {Biomes.WINDSWEPT_HILLS, Biomes.WINDSWEPT_HILLS, Biomes.WINDSWEPT_HILLS, Biomes.WINDSWEPT_FOREST, Biomes.WINDSWEPT_FOREST},
        {null, null, null, null, null},
        {null, null, null, null, null}};
  }

  @Override
  protected ResourceKey<Biome> pickMiddleBiomeOrBadlandsIfHot(int temperature, int humidity, Climate.Parameter weirdness) {
    return NSConfig.hasXericPlains && temperature == 4 ? NSBiomes.XERIC_PLAINS: super.pickMiddleBiomeOrBadlandsIfHot(temperature, humidity, weirdness);
  }

  @Override
  protected ResourceKey<Biome> getShoreCliffBiomeOrBiome(int temperature, int humidity, Climate.Parameter weirdness, ResourceKey<Biome> registryKey) {
    return NSConfig.hasWhiteCliffs && temperature > 1 && temperature < 4 && humidity < 4 && humidity > 0 && weirdness.max() >= 0L ? NSBiomes.WHITE_CLIFFS : super.getShoreCliffBiomeOrBiome(temperature, humidity, weirdness, registryKey);
  }

  @Override
  protected ResourceKey<Biome> extraHills(int temperature, int humidity, Climate.Parameter weirdness, ResourceKey<Biome> registryKey) {
    return NSConfig.hasXericPlains && temperature == 4 ? NSBiomes.XERIC_PLAINS : super.extraHills(temperature, humidity, weirdness, registryKey);
  }

  @Override
  protected ResourceKey<Biome> getWetlandType(int temperature, int humidity, Climate.Parameter weirdness) {
    if ((humidity <= 3 || temperature >= 3) && NSConfig.hasMarsh && NSConfig.hasCypressFields) {
      return NSBiomes.MARSH;
    }
    return super.getWetlandType(temperature, humidity, weirdness);
  }

  @Override
  protected ResourceKey<Biome> maybePickWindsweptSavannaBiome(int temperature, int humidity, Climate.Parameter weirdness, ResourceKey<Biome> biomeKey) {
    if (temperature > 1 && humidity < 4 && humidity > 0 && weirdness.max() >= 0L) {
      if (temperature < 4 && NSConfig.hasWhiteCliffs) {
        return NSBiomes.WHITE_CLIFFS;
      } else if (temperature == 4 && NSConfig.hasXericPlains) {
        return NSBiomes.XERIC_PLAINS;
      }
    }
    return super.maybePickWindsweptSavannaBiome(temperature, humidity, weirdness, biomeKey);
  }

  @Override
  protected ResourceKey<Biome> pickBeachBiome(int temperature, int humidity) {
    if (temperature == 4 && NSConfig.hasXericPlains && NSConfig.hasDrylands) {
      return NSBiomes.DRYLANDS;
    }
    return super.pickBeachBiome(temperature, humidity);
  }

  @Override
  protected ResourceKey<Biome> pickMiddleOrShoreCliffBiome(int temperature, int humidity, Climate.Parameter weirdness) {
    return temperature < 4 && temperature > 0 && NSConfig.hasWhiteCliffs ? NSBiomes.WHITE_CLIFFS : super.pickMiddleOrShoreCliffBiome(temperature, humidity, weirdness);
  }

  @Override
  protected ResourceKey<Biome> getShoreCliffBiome(int temperature, int humidity, Climate.Parameter weirdness) {
    return temperature < 4 && temperature > 0 ? NSBiomes.WHITE_CLIFFS : Biomes.STONY_SHORE;
  }

  @Override
  protected ResourceKey<Biome> pickPeakBiome(int temperature, int humidity, Climate.Parameter weirdness) {
    if (temperature <= 1 && (NSConfig.hasAlpineHighlands || NSConfig.hasAlpineClearings) && humidity <= 2 && weirdness.max() >= 0L) {
      return Biomes.STONY_PEAKS;
    }
    if (temperature <= 2) {
      return weirdness.max() < 0L ? Biomes.JAGGED_PEAKS : Biomes.FROZEN_PEAKS;
    } else {
      return temperature == 3 ? (NSConfig.hasRedPeaks && humidity < 3 ? NSBiomes.RED_PEAKS : Biomes.STONY_PEAKS) : (NSConfig.hasRedPeaks ? NSBiomes.RED_PEAKS : this.pickBadlandsBiome(humidity, weirdness));
    }
  }

  @Override
  protected ResourceKey<Biome> pickSlopeBiome(int temperature, int humidity, Climate.Parameter weirdness) {
    if (temperature == 4) {
      return NSConfig.hasDustySlopes ? NSBiomes.DUSTY_SLOPES : this.pickPlateauBiome(temperature, humidity, weirdness);
    } else if (temperature >= 3) {
      return this.pickPlateauBiome(temperature, humidity, weirdness);
    } else {
      if (NSConfig.hasTundra && (NSConfig.hasAlpineClearings || NSConfig.hasAlpineHighlands)) {
        return humidity <= 2 && temperature <= 1 && weirdness.max() >= 0L ? NSBiomes.TUNDRA : Biomes.GROVE;
      } else {
        return humidity <= 1 ? Biomes.SNOWY_SLOPES : Biomes.GROVE;
      }
    }
  }
}
