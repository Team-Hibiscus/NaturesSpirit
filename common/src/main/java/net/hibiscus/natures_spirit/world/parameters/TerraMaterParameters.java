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


public class TerraMaterParameters extends Parameters {
  ResourceKey<Biome> commonBiomeJungleWarm = NSConfig.hasTropicalWoods ? NSBiomes.TROPICAL_WOODS : Biomes.JUNGLE;
  ResourceKey<Biome> nearBiomeJungleWarm = NSConfig.hasSparseTropicalWoods ? NSBiomes.SPARSE_TROPICAL_WOODS : Biomes.JUNGLE;
  ResourceKey<Biome> commonBiomeForestWarm = NSConfig.hasSparseTropicalWoods ? NSBiomes.SPARSE_TROPICAL_WOODS : Biomes.FOREST;
  ResourceKey<Biome> uncommonBiomeBambooJungleWarm = NSConfig.hasTropicalWoods ? null : Biomes.BAMBOO_JUNGLE;
  ResourceKey<Biome> uncommonBiomeSparseJungleWarm = NSConfig.hasTropicalWoods ? null : Biomes.SPARSE_JUNGLE;
  ResourceKey<Biome> uncommonBiomePlainsWarm = NSConfig.hasSparseTropicalWoods ? null : Biomes.PLAINS;
  ResourceKey<Biome> commonBiomeDesertHot = NSConfig.hasAridSavanna ? NSBiomes.ARID_SAVANNA : Biomes.DESERT;
  ResourceKey<Biome> nearBiomeWoodedBadlandsHot = NSConfig.hasAridSavanna ? NSBiomes.ARID_SAVANNA : Biomes.WOODED_BADLANDS;
  ResourceKey<Biome> nearBiomeBadlandsHot = NSConfig.hasAridSavanna ? NSBiomes.ARID_SAVANNA : Biomes.BADLANDS;
  ResourceKey<Biome> commonBiomeDesertHot2 = NSConfig.hasScorchedDunes ? NSBiomes.SCORCHED_DUNES : Biomes.DESERT;
  ResourceKey<Biome> commonBiomeNullHot = NSConfig.hasScorchedDunes ? NSBiomes.SCORCHED_DUNES : null;
  ResourceKey<Biome> commonBiomeFlowerForestTemperate = NSConfig.hasFloweringShrubland ? NSBiomes.FLOWERING_SHRUBLAND : Biomes.FLOWER_FOREST;
  ResourceKey<Biome> uncommonBiomeSunflowerFieldTemperate = NSConfig.hasFloweringShrubland ? null : Biomes.SUNFLOWER_PLAINS;
  ResourceKey<Biome> commonBiomePlainsTemperate = NSConfig.hasShrubland ? NSBiomes.SHRUBLAND : Biomes.PLAINS;
  ResourceKey<Biome> nearBiomeMeadowTemperate = NSConfig.hasFloweringShrubland ? NSBiomes.FLOWERING_SHRUBLAND : Biomes.MEADOW;
  ResourceKey<Biome> nearBiomeMeadowTemperate2 = NSConfig.hasShrubland ? NSBiomes.SHRUBLAND : Biomes.MEADOW;
  ResourceKey<Biome> specialBiomeCherryTemperate = NSConfig.hasFloweringShrubland ? null : Biomes.CHERRY_GROVE;

  public TerraMaterParameters() {
    super();
    this.commonBiomes = new ResourceKey[][]{
        {Biomes.SNOWY_PLAINS, Biomes.SNOWY_PLAINS, Biomes.SNOWY_PLAINS, Biomes.SNOWY_TAIGA, Biomes.TAIGA},
        {Biomes.PLAINS, Biomes.PLAINS, Biomes.FOREST, Biomes.TAIGA, Biomes.OLD_GROWTH_SPRUCE_TAIGA},
        {commonBiomeFlowerForestTemperate, commonBiomePlainsTemperate, Biomes.FOREST, Biomes.BIRCH_FOREST, Biomes.DARK_FOREST},
        {Biomes.SAVANNA, Biomes.SAVANNA, commonBiomeForestWarm, commonBiomeJungleWarm, commonBiomeJungleWarm},
        {Biomes.DESERT, Biomes.DESERT, commonBiomeDesertHot2, commonBiomeDesertHot, commonBiomeDesertHot}};
    this.uncommonBiomes = new ResourceKey[][]{
        {Biomes.ICE_SPIKES, null, Biomes.SNOWY_TAIGA, null, null},
        {null, null, null, null, Biomes.OLD_GROWTH_PINE_TAIGA},
        {uncommonBiomeSunflowerFieldTemperate, null, null, Biomes.OLD_GROWTH_BIRCH_FOREST, null},
        {null, null, uncommonBiomePlainsWarm, uncommonBiomeSparseJungleWarm, uncommonBiomeBambooJungleWarm},
        {null, commonBiomeNullHot, null, null, null}};
    this.nearMountainBiomes = new ResourceKey[][]{
        {Biomes.SNOWY_PLAINS, Biomes.SNOWY_PLAINS, Biomes.SNOWY_PLAINS, Biomes.SNOWY_TAIGA, Biomes.SNOWY_TAIGA},
        {Biomes.MEADOW, Biomes.MEADOW, Biomes.FOREST, Biomes.TAIGA, Biomes.OLD_GROWTH_SPRUCE_TAIGA},
        {nearBiomeMeadowTemperate, nearBiomeMeadowTemperate2, nearBiomeMeadowTemperate2, nearBiomeMeadowTemperate2, Biomes.DARK_FOREST},
        {Biomes.SAVANNA_PLATEAU, Biomes.SAVANNA_PLATEAU, commonBiomeForestWarm, commonBiomeForestWarm, nearBiomeJungleWarm},
        {Biomes.BADLANDS, Biomes.BADLANDS, Biomes.BADLANDS, nearBiomeWoodedBadlandsHot, nearBiomeWoodedBadlandsHot}};
    this.specialNearMountainBiomes = new ResourceKey[][]{
        {Biomes.ICE_SPIKES, null, null, null, null},
        {Biomes.CHERRY_GROVE, null, Biomes.MEADOW, Biomes.MEADOW, Biomes.OLD_GROWTH_PINE_TAIGA},
        {specialBiomeCherryTemperate, specialBiomeCherryTemperate, Biomes.FOREST, Biomes.BIRCH_FOREST, null},
        {null, null, null, null, null}, {Biomes.ERODED_BADLANDS, Biomes.ERODED_BADLANDS, null, null, null}};
    this.windsweptBiomes = new ResourceKey[][]{
        {Biomes.WINDSWEPT_GRAVELLY_HILLS, Biomes.WINDSWEPT_GRAVELLY_HILLS, Biomes.WINDSWEPT_HILLS, Biomes.WINDSWEPT_FOREST, Biomes.WINDSWEPT_FOREST},
        {Biomes.WINDSWEPT_GRAVELLY_HILLS, Biomes.WINDSWEPT_GRAVELLY_HILLS, Biomes.WINDSWEPT_HILLS, Biomes.WINDSWEPT_FOREST, Biomes.WINDSWEPT_FOREST},
        {Biomes.WINDSWEPT_HILLS, Biomes.WINDSWEPT_HILLS, Biomes.WINDSWEPT_HILLS, Biomes.WINDSWEPT_FOREST, Biomes.WINDSWEPT_FOREST},
        {null, null, null, null, null},
        {null, null, null, null, null}};
  }

  @Override
  protected ResourceKey<Biome> getWetlandType(int temperature, int humidity, Climate.Parameter weirdness) {
    if (temperature == 3 && humidity > 1 && NSConfig.hasTropicalBasin) {
      return NSBiomes.TROPICAL_BASIN;
    }
    return super.getWetlandType(temperature, humidity, weirdness);
  }

  @Override
  protected ResourceKey<Biome> pickBadlandsBiome(int humidity, Climate.Parameter weirdness) {
    if (humidity < 2) {
      return weirdness.max() < 0L ? nearBiomeBadlandsHot : Biomes.ERODED_BADLANDS;
    } else {
      return humidity < 3 ? nearBiomeBadlandsHot : nearBiomeWoodedBadlandsHot;
    }
  }
}
