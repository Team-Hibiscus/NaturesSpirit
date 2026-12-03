package net.hibiscus.natures_spirit.world.parameters;

import com.mojang.datafixers.util.Pair;
import net.hibiscus.natures_spirit.NSConfig;
import net.hibiscus.natures_spirit.registration.NSBiomes;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.biome.Climate;

import java.util.function.Consumer;


public class TerraFeraxParameters extends Parameters{

  ResourceKey<Biome> commonBiomeSnowyPlainsFrozen = NSConfig.hasTundra ? NSBiomes.TUNDRA : Biomes.SNOWY_PLAINS;
  ResourceKey<Biome> commonBiomeSnowyTaigaFrozen = NSConfig.hasSnowyFirForest ? NSBiomes.SNOWY_FIR_FOREST : Biomes.SNOWY_TAIGA;
  ResourceKey<Biome> commonBiomePlainsCold = NSConfig.hasPrairie ? NSBiomes.PRAIRIE : Biomes.PLAINS;
  ResourceKey<Biome> commonBiomeForestCold = NSConfig.hasPrairie ? NSBiomes.PRAIRIE : Biomes.FOREST;
  ResourceKey<Biome> mountainBiomeMeadowCold = NSConfig.hasPrairie ? NSBiomes.PRAIRIE : Biomes.MEADOW;
  ResourceKey<Biome> commonBiomeTaigaCold = NSConfig.hasFirForest ? NSBiomes.FIR_FOREST : Biomes.TAIGA;
  ResourceKey<Biome> commonBiomeOldSpruceCold = NSConfig.hasRedwoodForest ? NSBiomes.REDWOOD_FOREST : Biomes.OLD_GROWTH_SPRUCE_TAIGA;
  ResourceKey<Biome> uncommonBiomeOldPineCold = NSConfig.hasRedwoodForest ? null : Biomes.OLD_GROWTH_PINE_TAIGA;
  ResourceKey<Biome> commonBiomeSnowyTaigaFrozen2 = NSConfig.hasSnowyRedwoodForest ? NSBiomes.SNOWY_REDWOOD_FOREST : Biomes.SNOWY_TAIGA;
  ResourceKey<Biome> specialBiomeCherryGrove = NSConfig.hasHeatherFields ? NSBiomes.HEATHER_FIELDS : Biomes.CHERRY_GROVE;
  ResourceKey<Biome> commonBiomeDesert = NSConfig.hasLivelyDunes ? NSBiomes.LIVELY_DUNES : Biomes.DESERT;
  ResourceKey<Biome> commonBiomeDesert2 = NSConfig.hasBloomingDunes ? NSBiomes.BLOOMING_DUNES : Biomes.DESERT;
  ResourceKey<Biome> commonBiomeDesert3 = NSConfig.hasChaparral ? NSBiomes.CHAPARRAL : Biomes.DESERT;
  ResourceKey<Biome> uncommonBiomePlainsWarm = NSConfig.hasChaparral ? NSBiomes.CHAPARRAL : Biomes.PLAINS;
  ResourceKey<Biome> uncommonBiomeDesert = NSConfig.hasBloomingDunes ? NSBiomes.BLOOMING_DUNES : null;
  ResourceKey<Biome> nearBiomeBadlands = NSConfig.hasStratifiedDesert ? NSBiomes.STRATIFIED_DESERT : Biomes.BADLANDS;
  ResourceKey<Biome> nearBiomeWoodedBadlands = NSConfig.hasChaparral ? NSBiomes.CHAPARRAL : Biomes.WOODED_BADLANDS;
  ResourceKey<Biome> specialBiomeErodedBadlands = NSConfig.hasStratifiedDesert ? null : Biomes.ERODED_BADLANDS;
  ResourceKey<Biome> specialBiomeWoodedBadlands = NSConfig.hasChaparral ? NSBiomes.CHAPARRAL : null;
  ResourceKey<Biome> uncommonBiomePlainsCold = NSConfig.hasHeatherFields ? NSBiomes.HEATHER_FIELDS : null;
  ResourceKey<Biome> commonBiomeFlowerForestTemperate = NSConfig.hasOakSavanna ? NSBiomes.OAK_SAVANNA : Biomes.FLOWER_FOREST;
  ResourceKey<Biome> commonBiomeSavannaWarm = NSConfig.hasOakSavanna ? NSBiomes.OAK_SAVANNA : Biomes.SAVANNA;
  ResourceKey<Biome> commonBiomePlainsTemperate = NSConfig.hasOakSavanna ? NSBiomes.OAK_SAVANNA : Biomes.PLAINS;
  ResourceKey<Biome> nearBiomeMeadowTemperate = NSConfig.hasOakSavanna ? NSBiomes.OAK_SAVANNA : Biomes.MEADOW;
  ResourceKey<Biome> nearBiomeSavannaPlateauTemperate = NSConfig.hasOakSavanna ? NSBiomes.OAK_SAVANNA : Biomes.SAVANNA_PLATEAU;
  ResourceKey<Biome> specialBiomeCherryGroveTemperate = NSConfig.hasOakSavanna ? NSBiomes.OAK_SAVANNA : Biomes.CHERRY_GROVE;
  ResourceKey<Biome> windsweptBiomeWindsweptHillsTemperate = NSConfig.hasOakSavanna ? null : Biomes.WINDSWEPT_HILLS;
  ResourceKey<Biome> commonBiomeJungleWarm = NSConfig.hasChaparral ? NSBiomes.CHAPARRAL : Biomes.JUNGLE;
  ResourceKey<Biome> nearBiomeForestWarm = NSConfig.hasChaparral ? NSBiomes.CHAPARRAL : Biomes.FOREST;
  ResourceKey<Biome> uncommonBiomeSparseJungleWarm = NSConfig.hasChaparral ? NSBiomes.CHAPARRAL : Biomes.SPARSE_JUNGLE;
  ResourceKey[] windsweptFrozen = NSConfig.hasTundra ? new ResourceKey[]{NSBiomes.TUNDRA, NSBiomes.TUNDRA, NSBiomes.TUNDRA, NSBiomes.TUNDRA, NSBiomes.TUNDRA} : new ResourceKey[]{Biomes.WINDSWEPT_GRAVELLY_HILLS, Biomes.WINDSWEPT_GRAVELLY_HILLS, Biomes.WINDSWEPT_HILLS, Biomes.WINDSWEPT_FOREST, Biomes.WINDSWEPT_FOREST};
  ResourceKey[] windsweptCold = NSConfig.hasPrairie ? new ResourceKey[]{NSBiomes.PRAIRIE, NSBiomes.PRAIRIE, NSBiomes.PRAIRIE, NSBiomes.PRAIRIE, NSBiomes.PRAIRIE} : new ResourceKey[]{Biomes.WINDSWEPT_GRAVELLY_HILLS, Biomes.WINDSWEPT_GRAVELLY_HILLS, Biomes.WINDSWEPT_HILLS, Biomes.WINDSWEPT_FOREST, Biomes.WINDSWEPT_FOREST};

  public TerraFeraxParameters() {
    super();
    this.commonBiomes = new ResourceKey[][]{
        {commonBiomeSnowyPlainsFrozen, commonBiomeSnowyPlainsFrozen, commonBiomeSnowyPlainsFrozen, commonBiomeSnowyTaigaFrozen, commonBiomeSnowyTaigaFrozen2},
        {commonBiomePlainsCold, commonBiomePlainsCold, commonBiomeForestCold, commonBiomeTaigaCold, commonBiomeOldSpruceCold},
        {commonBiomeFlowerForestTemperate, commonBiomePlainsTemperate, Biomes.FOREST, Biomes.BIRCH_FOREST, Biomes.DARK_FOREST},
        {commonBiomeSavannaWarm, commonBiomeSavannaWarm, Biomes.FOREST, commonBiomeJungleWarm, commonBiomeJungleWarm},
        {commonBiomeDesert, commonBiomeDesert, commonBiomeDesert, commonBiomeDesert2, commonBiomeDesert3}};
    this.uncommonBiomes = new ResourceKey[][]{
        {Biomes.ICE_SPIKES, null, commonBiomeSnowyTaigaFrozen, null, null},
        {uncommonBiomePlainsCold, null, null, null, uncommonBiomeOldPineCold},
        {Biomes.SUNFLOWER_PLAINS, null, null, Biomes.OLD_GROWTH_BIRCH_FOREST, null},
        {null, null, uncommonBiomePlainsWarm, uncommonBiomeSparseJungleWarm, NSConfig.hasChaparral ? null : Biomes.BAMBOO_JUNGLE},
        {null, null, uncommonBiomeDesert, null, null}};
    this.nearMountainBiomes = new ResourceKey[][]{
        {commonBiomeSnowyPlainsFrozen, commonBiomeSnowyPlainsFrozen, commonBiomeSnowyPlainsFrozen, commonBiomeSnowyTaigaFrozen, commonBiomeSnowyTaigaFrozen2},
        {Biomes.MEADOW, mountainBiomeMeadowCold, commonBiomeForestCold, commonBiomeTaigaCold, commonBiomeOldSpruceCold},
        {nearBiomeMeadowTemperate, nearBiomeMeadowTemperate, Biomes.MEADOW, Biomes.MEADOW, Biomes.DARK_FOREST},
        {nearBiomeSavannaPlateauTemperate, nearBiomeSavannaPlateauTemperate, nearBiomeForestWarm, nearBiomeForestWarm, commonBiomeJungleWarm},
        {nearBiomeBadlands, nearBiomeBadlands, nearBiomeBadlands, nearBiomeWoodedBadlands, nearBiomeWoodedBadlands}};
    this.specialNearMountainBiomes = new ResourceKey[][]{
        {Biomes.ICE_SPIKES, null, null, null, null},
        {specialBiomeCherryGrove, null, mountainBiomeMeadowCold, mountainBiomeMeadowCold, uncommonBiomeOldPineCold},
        {specialBiomeCherryGroveTemperate, specialBiomeCherryGroveTemperate, Biomes.FOREST, Biomes.BIRCH_FOREST, null},
        {null, null, null, null, null},
        {specialBiomeErodedBadlands, specialBiomeErodedBadlands, null, null, specialBiomeWoodedBadlands}};
    this.windsweptBiomes = new ResourceKey[][]{
        windsweptFrozen,
        windsweptCold,
        {windsweptBiomeWindsweptHillsTemperate, windsweptBiomeWindsweptHillsTemperate, Biomes.WINDSWEPT_HILLS, Biomes.WINDSWEPT_FOREST, Biomes.WINDSWEPT_FOREST},
        {null, null, null, null, null},
        {null, null, null, null, null}};
  }

  @Override
  protected ResourceKey<Biome> pickSpecialValleyBiome(int temperature, int humidity, Climate.Parameter weirdness) {
    return temperature == 4 && NSConfig.hasLivelyDunes ? NSBiomes.LIVELY_DUNES : super.pickSpecialValleyBiome(temperature, humidity, weirdness);
  }

  @Override
  protected ResourceKey<Biome> pickMiddleBiomeOrBadlandsIfHot(int temperature, int humidity, Climate.Parameter weirdness) {
    return temperature == 4 && NSConfig.hasStratifiedDesert ? NSBiomes.STRATIFIED_DESERT : super.pickMiddleBiomeOrBadlandsIfHot(temperature, humidity, weirdness);
  }

  @Override
  protected ResourceKey<Biome> extraHills(int temperature, int humidity, Climate.Parameter weirdness, ResourceKey<Biome> registryKey) {
    return temperature == 4 && NSConfig.hasStratifiedDesert ? NSBiomes.STRATIFIED_DESERT : super.extraHills(temperature, humidity, weirdness, registryKey);
  }

  @Override
  protected ResourceKey<Biome> pickExtraHigh(int temperature, int humidity, Climate.Parameter weirdness, ResourceKey<Biome> registryKey) {
    return temperature == 4 && NSConfig.hasStratifiedDesert ? NSBiomes.STRATIFIED_DESERT : super.pickExtraHigh(temperature, humidity, weirdness, registryKey);
  }

  @Override
  protected ResourceKey<Biome> pickBeachBiome(int temperature, int humidity) {
    if (temperature == 4 && NSConfig.hasLivelyDunes) {
      return NSBiomes.LIVELY_DUNES;
    }
    return super.pickBeachBiome(temperature, humidity);
  }

  @Override
  protected ResourceKey<Biome> pickPeakBiome(int temperature, int humidity, Climate.Parameter weirdness) {
      return NSConfig.hasStratifiedDesert && temperature == 4 ? NSBiomes.STRATIFIED_DESERT : super.pickPeakBiome(temperature, humidity, weirdness);
  }

  protected ResourceKey<Biome> getWetlandType(int temperature, int humidity, Climate.Parameter weirdness) {
    if ((NSConfig.hasLivelyDunes && temperature == 4)) {
      return this.pickMiddleBiome(temperature, humidity, weirdness);
    }
    return super.getWetlandType(temperature, humidity, weirdness);
  }
}
