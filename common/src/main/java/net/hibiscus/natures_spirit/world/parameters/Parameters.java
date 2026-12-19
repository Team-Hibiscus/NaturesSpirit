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

public abstract class Parameters extends OverworldBiomeBuilder {
  protected final Climate.Parameter defaultParameter = Climate.Parameter.span(-1.0F, 1.0F);
  protected final Climate.Parameter[] temperatureParameters = new Climate.Parameter[]{Climate.Parameter.span(-1.0F, -0.45F), Climate.Parameter.span(-0.45F, -0.15F), Climate.Parameter.span(-0.15F, 0.2F), Climate.Parameter.span(0.2F, 0.55F), Climate.Parameter.span(0.55F, 1.0F)};
  protected final Climate.Parameter[] humidityParameters = new Climate.Parameter[]{Climate.Parameter.span(-1.0F, -0.35F), Climate.Parameter.span(-0.35F, -0.1F), Climate.Parameter.span(-0.1F, 0.1F), Climate.Parameter.span(0.1F, 0.3F), Climate.Parameter.span(0.3F, 1.0F)};
  protected final Climate.Parameter[] erosionParameters = new Climate.Parameter[]{Climate.Parameter.span(-1.0F, -0.78F), Climate.Parameter.span(-0.78F, -0.375F), Climate.Parameter.span(-0.375F, -0.2225F), Climate.Parameter.span(-0.2225F, 0.05F), Climate.Parameter.span(0.05F, 0.45F), Climate.Parameter.span(0.45F, 0.55F), Climate.Parameter.span(0.55F, 1.0F)};

  protected final Climate.Parameter frozenTemperature;
  protected final Climate.Parameter nonFrozenTemperatureParameters;
  protected final Climate.Parameter mushroomFieldsContinentalness;
  protected final Climate.Parameter deepOceanContinentalness;
  protected final Climate.Parameter oceanContinentalness;
  protected final Climate.Parameter coastContinentalness;
  protected final Climate.Parameter riverContinentalness;
  protected final Climate.Parameter nearInlandContinentalness;
  protected final Climate.Parameter midInlandContinentalness;
  protected final Climate.Parameter farInlandContinentalness;

  protected ResourceKey<Biome>[][] oceanBiomes;
  protected ResourceKey<Biome>[][] commonBiomes;
  protected ResourceKey<Biome>[][] uncommonBiomes;
  protected ResourceKey<Biome>[][] nearMountainBiomes;
  protected ResourceKey<Biome>[][] specialNearMountainBiomes;
  protected ResourceKey<Biome>[][] windsweptBiomes;

  protected Parameters() {
    this.oceanBiomes = new ResourceKey[][]{
        {Biomes.DEEP_FROZEN_OCEAN, Biomes.DEEP_COLD_OCEAN, Biomes.DEEP_OCEAN, Biomes.DEEP_LUKEWARM_OCEAN, Biomes.WARM_OCEAN},
        {Biomes.FROZEN_OCEAN, Biomes.COLD_OCEAN, Biomes.OCEAN, Biomes.LUKEWARM_OCEAN, Biomes.WARM_OCEAN}};
    this.commonBiomes = new ResourceKey[][]{
        {Biomes.SNOWY_PLAINS, Biomes.SNOWY_PLAINS, Biomes.SNOWY_PLAINS, Biomes.SNOWY_TAIGA, Biomes.TAIGA},
        {Biomes.PLAINS, Biomes.PLAINS, Biomes.FOREST, Biomes.TAIGA, Biomes.OLD_GROWTH_SPRUCE_TAIGA},
        {Biomes.FLOWER_FOREST, Biomes.PLAINS, Biomes.FOREST, Biomes.BIRCH_FOREST, Biomes.DARK_FOREST},
        {Biomes.SAVANNA, Biomes.SAVANNA, Biomes.FOREST, Biomes.JUNGLE, Biomes.JUNGLE},
        {Biomes.DESERT, Biomes.DESERT, Biomes.DESERT, Biomes.DESERT, Biomes.DESERT}};
    this.uncommonBiomes = new ResourceKey[][]{
        {Biomes.ICE_SPIKES, null, Biomes.SNOWY_TAIGA, null, null},
        {null, null, null, null, Biomes.OLD_GROWTH_PINE_TAIGA},
        {Biomes.SUNFLOWER_PLAINS, null, null, Biomes.OLD_GROWTH_BIRCH_FOREST, null},
        {null, null, Biomes.PLAINS, Biomes.SPARSE_JUNGLE, Biomes.BAMBOO_JUNGLE},
        {null, null, null, null, null}};
    this.nearMountainBiomes = new ResourceKey[][]{
        {Biomes.SNOWY_PLAINS, Biomes.SNOWY_PLAINS, Biomes.SNOWY_PLAINS, Biomes.SNOWY_TAIGA, Biomes.SNOWY_TAIGA},
        {Biomes.MEADOW, Biomes.MEADOW, Biomes.FOREST, Biomes.TAIGA, Biomes.OLD_GROWTH_SPRUCE_TAIGA},
        {Biomes.MEADOW, Biomes.MEADOW, Biomes.MEADOW, Biomes.MEADOW, Biomes.DARK_FOREST},
        {Biomes.SAVANNA_PLATEAU, Biomes.SAVANNA_PLATEAU, Biomes.FOREST, Biomes.FOREST, Biomes.JUNGLE},
        {Biomes.BADLANDS, Biomes.BADLANDS, Biomes.BADLANDS, Biomes.WOODED_BADLANDS, Biomes.WOODED_BADLANDS}};
    this.specialNearMountainBiomes = new ResourceKey[][]{
        {Biomes.ICE_SPIKES, null, null, null, null},
        {Biomes.CHERRY_GROVE, null, Biomes.MEADOW, Biomes.MEADOW, Biomes.OLD_GROWTH_PINE_TAIGA},
        {Biomes.CHERRY_GROVE, Biomes.CHERRY_GROVE, Biomes.FOREST, Biomes.BIRCH_FOREST, null},
        {null, null, null, null, null},
        {Biomes.ERODED_BADLANDS, Biomes.ERODED_BADLANDS, null, null, null}};
    this.windsweptBiomes = new ResourceKey[][]{
        {Biomes.WINDSWEPT_GRAVELLY_HILLS, Biomes.WINDSWEPT_GRAVELLY_HILLS, Biomes.WINDSWEPT_HILLS, Biomes.WINDSWEPT_FOREST, Biomes.WINDSWEPT_FOREST},
        {Biomes.WINDSWEPT_GRAVELLY_HILLS, Biomes.WINDSWEPT_GRAVELLY_HILLS, Biomes.WINDSWEPT_HILLS, Biomes.WINDSWEPT_FOREST, Biomes.WINDSWEPT_FOREST},
        {Biomes.WINDSWEPT_HILLS, Biomes.WINDSWEPT_HILLS, Biomes.WINDSWEPT_HILLS, Biomes.WINDSWEPT_FOREST, Biomes.WINDSWEPT_FOREST},
        {null, null, null, null, null},
        {null, null, null, null, null}};
    this.frozenTemperature = this.temperatureParameters[0];
    this.nonFrozenTemperatureParameters = Climate.Parameter.span(this.temperatureParameters[1], this.temperatureParameters[4]);
    this.mushroomFieldsContinentalness = Climate.Parameter.span(-1.2F, -1.05F);
    this.deepOceanContinentalness = Climate.Parameter.span(-1.05F, -0.455F);
    this.oceanContinentalness = Climate.Parameter.span(-0.455F, -0.19F);
    this.coastContinentalness = Climate.Parameter.span(-0.19F, -0.11F);
    this.riverContinentalness = Climate.Parameter.span(-0.11F, 0.55F);
    this.nearInlandContinentalness = Climate.Parameter.span(-0.11F, 0.03F);
    this.midInlandContinentalness = Climate.Parameter.span(0.03F, 0.3F);
    this.farInlandContinentalness = Climate.Parameter.span(0.3F, 1.0F);
  }

  public void addBiomes(Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> parameters) {
//    this.addOffCoastBiomes(parameters);
    this.addUndergroundBiomes(parameters);
    this.addInlandBiomes(parameters);
  }

//  private void addOffCoastBiomes(Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> parameters) {
//    this.addSurfaceBiome(parameters, this.defaultParameter, this.defaultParameter, this.mushroomFieldsContinentalness, this.defaultParameter, this.defaultParameter, 0.0F, Biomes.MUSHROOM_FIELDS);
//
//    for (int i = 0; i < this.temperatureParameters.length; ++i) {
//      Climate.Parameter parameterRange = this.temperatureParameters[i];
//      this.addSurfaceBiome(parameters, parameterRange, this.defaultParameter, this.deepOceanContinentalness, this.defaultParameter, this.defaultParameter, 0.0F, this.oceanBiomes[0][i]);
//      this.addSurfaceBiome(parameters, parameterRange, this.defaultParameter, this.oceanContinentalness, this.defaultParameter, this.defaultParameter, 0.0F, this.oceanBiomes[1][i]);
//    }
//
//  }

  private void addInlandBiomes(Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> parameters) {
    this.addMidSlice(parameters, Climate.Parameter.span(-1.0F, -0.93333334F));
    this.addHighSlice(parameters, Climate.Parameter.span(-0.93333334F, -0.7666667F));
    this.addPeaks(parameters, Climate.Parameter.span(-0.7666667F, -0.56666666F));
    this.addHighSlice(parameters, Climate.Parameter.span(-0.56666666F, -0.4F));
    this.addMidSlice(parameters, Climate.Parameter.span(-0.4F, -0.26666668F));
    this.addLowSlice(parameters, Climate.Parameter.span(-0.26666668F, -0.05F));
    this.addValleys(parameters, Climate.Parameter.span(-0.05F, 0.05F));
    this.addLowSlice(parameters, Climate.Parameter.span(0.05F, 0.26666668F));
    this.addMidSlice(parameters, Climate.Parameter.span(0.26666668F, 0.4F));
    this.addHighSlice(parameters, Climate.Parameter.span(0.4F, 0.56666666F));
    this.addPeaks(parameters, Climate.Parameter.span(0.56666666F, 0.7666667F));
    this.addHighSlice(parameters, Climate.Parameter.span(0.7666667F, 0.93333334F));
    this.addMidSlice(parameters, Climate.Parameter.span(0.93333334F, 1.0F));
  }

  protected void addValleys(Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> parameters, Climate.Parameter weirdness) {

    this.addSurfaceBiome(parameters, this.frozenTemperature, this.defaultParameter, this.coastContinentalness, Climate.Parameter.span(this.erosionParameters[0], this.erosionParameters[1]), weirdness, 0.0F, weirdness.max() < 0L ? Biomes.STONY_SHORE : Biomes.FROZEN_RIVER);
    this.addSurfaceBiome(parameters, this.nonFrozenTemperatureParameters, this.defaultParameter, this.coastContinentalness, Climate.Parameter.span(this.erosionParameters[0], this.erosionParameters[1]), weirdness, 0.0F, weirdness.max() < 0L ? Biomes.STONY_SHORE : Biomes.RIVER);
    this.addSurfaceBiome(parameters, this.frozenTemperature, this.defaultParameter, this.nearInlandContinentalness, Climate.Parameter.span(this.erosionParameters[0], this.erosionParameters[1]), weirdness, 0.0F, Biomes.FROZEN_RIVER);
    this.addSurfaceBiome(parameters, this.nonFrozenTemperatureParameters, this.defaultParameter, this.nearInlandContinentalness, Climate.Parameter.span(this.erosionParameters[0], this.erosionParameters[1]), weirdness, 0.0F, Biomes.RIVER);
    this.addSurfaceBiome(parameters, this.frozenTemperature, this.defaultParameter, Climate.Parameter.span(this.coastContinentalness, this.farInlandContinentalness), Climate.Parameter.span(this.erosionParameters[2], this.erosionParameters[5]), weirdness, 0.0F, Biomes.FROZEN_RIVER);
    this.addSurfaceBiome(parameters, this.nonFrozenTemperatureParameters, this.defaultParameter, Climate.Parameter.span(this.coastContinentalness, this.farInlandContinentalness), Climate.Parameter.span(this.erosionParameters[2], this.erosionParameters[5]), weirdness, 0.0F, Biomes.RIVER);
    this.addSurfaceBiome(parameters, this.frozenTemperature, this.defaultParameter, this.coastContinentalness, this.erosionParameters[6], weirdness, 0.0F, Biomes.FROZEN_RIVER);
    this.addSurfaceBiome(parameters, this.nonFrozenTemperatureParameters, this.defaultParameter, this.coastContinentalness, this.erosionParameters[6], weirdness, 0.0F, Biomes.RIVER);

    for (int i = 0; i < this.temperatureParameters.length; ++i) {
      Climate.Parameter temperatureParameter = this.temperatureParameters[i];

      for (int j = 0; j < this.humidityParameters.length; ++j) {
        Climate.Parameter humidityParameter = this.humidityParameters[j];

        ResourceKey<Biome> registryKey = this.pickSpecialValleyBiome(i, j, weirdness);
        this.addSurfaceBiome(parameters, temperatureParameter, humidityParameter, Climate.Parameter.span(this.midInlandContinentalness, this.farInlandContinentalness), Climate.Parameter.span(this.erosionParameters[0], this.erosionParameters[1]), weirdness, 0.0F, registryKey);

        // replacement of basic wetland handling
        this.addSurfaceBiome(parameters, temperatureParameter, humidityParameter, Climate.Parameter.span(this.riverContinentalness, this.farInlandContinentalness), this.erosionParameters[6], weirdness, 0.0F, this.getWetlandType(i, j, weirdness));
      }
    }

  }

  protected void addLowSlice(Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> parameters, Climate.Parameter weirdness) {
    this.addSurfaceBiome(parameters, this.defaultParameter, this.defaultParameter, this.coastContinentalness, Climate.Parameter.span(this.erosionParameters[0], this.erosionParameters[2]), weirdness, 0.0F, Biomes.STONY_SHORE);

    for (int i = 0; i < this.temperatureParameters.length; ++i) {
      Climate.Parameter parameterRange = this.temperatureParameters[i];

      for (int j = 0; j < this.humidityParameters.length; ++j) {
        Climate.Parameter parameterRange2 = this.humidityParameters[j];
        ResourceKey<Biome> registryKey = this.pickMiddleBiome(i, j, weirdness);
        ResourceKey<Biome> registryKey2 = this.pickMiddleBiomeOrBadlandsIfHot(i, j, weirdness);
        ResourceKey<Biome> registryKey3 = this.pickMiddleBiomeOrBadlandsIfHotOrSlopeIfCold(i, j, weirdness);

        ResourceKey<Biome> beachBiome = this.pickBeachBiome(i, j);
        ResourceKey<Biome> shatteredNearInland = this.maybePickWindsweptSavannaBiome(i, j, weirdness, registryKey);
        ResourceKey<Biome> shatteredCoast = this.pickShatteredCoastBiome(i, j, weirdness);
        ResourceKey<Biome> lowShoreCliff = this.pickMiddleOrShoreCliffBiome(i, j, weirdness);

        Climate.Parameter nearInlandHalf = Climate.Parameter.span(-0.11F, -0.04F);
        Climate.Parameter nearInlandHalfEnd = Climate.Parameter.span(-0.04F, 0.03F);

        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, Climate.Parameter.span(nearInlandHalfEnd, this.farInlandContinentalness), this.erosionParameters[6], weirdness, 0.0F, this.getWetlandType(i, j, weirdness));

        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, this.nearInlandContinentalness, Climate.Parameter.span(this.erosionParameters[0], this.erosionParameters[1]), weirdness, 0.0F, registryKey);
        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, this.nearInlandContinentalness, Climate.Parameter.span(this.erosionParameters[2], this.erosionParameters[3]), weirdness, 0.0F, registryKey);
        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, this.nearInlandContinentalness, this.erosionParameters[5], weirdness, 0.0F, shatteredNearInland);

        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, Climate.Parameter.span(this.nearInlandContinentalness, this.farInlandContinentalness), this.erosionParameters[4], weirdness, 0.0F, registryKey);
        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, Climate.Parameter.span(this.midInlandContinentalness, this.farInlandContinentalness), Climate.Parameter.span(this.erosionParameters[0], this.erosionParameters[1]), weirdness, 0.0F, registryKey3);
        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, Climate.Parameter.span(this.midInlandContinentalness, this.farInlandContinentalness), Climate.Parameter.span(this.erosionParameters[2], this.erosionParameters[3]), weirdness, 0.0F, registryKey2);
        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, Climate.Parameter.span(this.midInlandContinentalness, this.farInlandContinentalness), this.erosionParameters[5], weirdness, 0.0F, registryKey);

        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, this.coastContinentalness, Climate.Parameter.span(this.erosionParameters[0], this.erosionParameters[2]), weirdness, 0.0F, lowShoreCliff);
        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, this.coastContinentalness, Climate.Parameter.span(this.erosionParameters[3], this.erosionParameters[4]), weirdness, 0.0F, beachBiome);
        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, this.coastContinentalness, this.erosionParameters[5], weirdness, 0.0F, shatteredCoast);

        if (NSConfig.swampToggle) {
          this.addSurfaceBiome(parameters, parameterRange, parameterRange2, nearInlandHalf, this.erosionParameters[6], weirdness, 0.0F, this.getCoastalMangroves(i, j, weirdness));
          this.addSurfaceBiome(parameters, parameterRange, parameterRange2, this.coastContinentalness, this.erosionParameters[6], weirdness, 0.0F, this.getCoastalMangroves(i, j, weirdness));
        } else {
          this.addSurfaceBiome(parameters, parameterRange, parameterRange2, nearInlandHalf, this.erosionParameters[6], weirdness, 0.0F, this.getWetlandType(i, j, weirdness));
          this.addSurfaceBiome(parameters, parameterRange, parameterRange2, this.coastContinentalness, this.erosionParameters[6], weirdness, 0.0F, this.pickBeachBiome(i, j));
        }
      }
    }
  }

  protected void addMidSlice(Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> parameters, Climate.Parameter weirdness) {

    for (int i = 0; i < this.temperatureParameters.length; ++i) {
      Climate.Parameter parameterRange = this.temperatureParameters[i];

      for (int j = 0; j < this.humidityParameters.length; ++j) {
        Climate.Parameter parameterRange2 = this.humidityParameters[j];
        ResourceKey<Biome> registryKey = this.pickMiddleBiome(i, j, weirdness);
        ResourceKey<Biome> registryKey2 = this.pickMiddleBiomeOrBadlandsIfHot(i, j, weirdness);
        ResourceKey<Biome> registryKey3 = this.pickMiddleBiomeOrBadlandsIfHotOrSlopeIfCold(i, j, weirdness);
        ResourceKey<Biome> registryKey4 = this.pickShatteredBiome(i, j, weirdness);
        ResourceKey<Biome> registryKey5 = this.pickPlateauBiome(i, j, weirdness);
        ResourceKey<Biome> registryKey6 = this.pickBeachBiome(i, j);
        ResourceKey<Biome> registryKey7 = this.maybePickWindsweptSavannaBiome(i, j, weirdness, registryKey);
        ResourceKey<Biome> registryKey8 = this.pickShatteredCoastBiome(i, j, weirdness);
        ResourceKey<Biome> registryKey9 = this.pickSlopeBiome(i, j, weirdness);
        ResourceKey<Biome> registryKey12 = this.getShoreCliffBiome(i, j, weirdness);

        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, Climate.Parameter.span(this.nearInlandContinentalness, this.farInlandContinentalness), this.erosionParameters[6], weirdness, 0.0F, this.getWetlandType(i, j, weirdness));

        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, this.coastContinentalness, Climate.Parameter.span(this.erosionParameters[0], this.erosionParameters[2]), weirdness, 0.0F, registryKey12);
        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, Climate.Parameter.span(this.nearInlandContinentalness, this.farInlandContinentalness), this.erosionParameters[0], weirdness, 0.0F, registryKey9);
        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, Climate.Parameter.span(this.nearInlandContinentalness, this.midInlandContinentalness), this.erosionParameters[1], weirdness, 0.0F, registryKey3);
        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, this.farInlandContinentalness, this.erosionParameters[1], weirdness, 0.0F, i == 0 ? registryKey9 : registryKey5);
        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, this.nearInlandContinentalness, this.erosionParameters[2], weirdness, 0.0F, registryKey);
        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, this.midInlandContinentalness, this.erosionParameters[2], weirdness, 0.0F, registryKey2);
        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, this.farInlandContinentalness, this.erosionParameters[2], weirdness, 0.0F, registryKey5);
        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, this.coastContinentalness, this.erosionParameters[3], weirdness, 0.0F, registryKey);
        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, this.nearInlandContinentalness, this.erosionParameters[3], weirdness, 0.0F, registryKey);
        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, Climate.Parameter.span(this.midInlandContinentalness, this.farInlandContinentalness), this.erosionParameters[3], weirdness, 0.0F, registryKey2);
        if (weirdness.max() < 0L) {
          this.addSurfaceBiome(parameters, parameterRange, parameterRange2, this.coastContinentalness, this.erosionParameters[4], weirdness, 0.0F, registryKey6);
          this.addSurfaceBiome(parameters, parameterRange, parameterRange2, this.nearInlandContinentalness, this.erosionParameters[4], weirdness, 0.0F, registryKey);
          this.addSurfaceBiome(parameters, parameterRange, parameterRange2, Climate.Parameter.span(this.midInlandContinentalness, this.farInlandContinentalness), this.erosionParameters[4], weirdness, 0.0F, registryKey);
        } else {
          this.addSurfaceBiome(parameters, parameterRange, parameterRange2, Climate.Parameter.span(this.coastContinentalness, this.nearInlandContinentalness), this.erosionParameters[4], weirdness, 0.0F, registryKey);
          this.addSurfaceBiome(parameters, parameterRange, parameterRange2, Climate.Parameter.span(this.midInlandContinentalness, this.farInlandContinentalness), this.erosionParameters[4], weirdness, 0.0F, registryKey);
        }

        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, this.coastContinentalness, this.erosionParameters[5], weirdness, 0.0F, registryKey8);
        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, this.nearInlandContinentalness, this.erosionParameters[5], weirdness, 0.0F, registryKey7);
        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, Climate.Parameter.span(this.midInlandContinentalness, this.farInlandContinentalness), this.erosionParameters[5], weirdness, 0.0F, registryKey4);
        if (weirdness.max() < 0L) {
          this.addSurfaceBiome(parameters, parameterRange, parameterRange2, this.coastContinentalness, this.erosionParameters[6], weirdness, 0.0F, registryKey6);
        } else {
          this.addSurfaceBiome(parameters, parameterRange, parameterRange2, this.coastContinentalness, this.erosionParameters[6], weirdness, 0.0F, registryKey);
        }

        if (i == 0) {
          this.addSurfaceBiome(parameters, parameterRange, parameterRange2, Climate.Parameter.span(this.nearInlandContinentalness, this.farInlandContinentalness), this.erosionParameters[6], weirdness, 0.0F, registryKey);
        }
      }
    }

  }

  protected void addHighSlice(Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> parameters, Climate.Parameter weirdness) {
    for (int i = 0; i < this.temperatureParameters.length; ++i) {
      Climate.Parameter parameterRange = this.temperatureParameters[i];

      for (int j = 0; j < this.humidityParameters.length; ++j) {
        Climate.Parameter parameterRange2 = this.humidityParameters[j];
        ResourceKey<Biome> registryKey = this.pickMiddleBiome(i, j, weirdness);
        ResourceKey<Biome> registryKey2 = this.pickMiddleBiomeOrBadlandsIfHot(i, j, weirdness);
        ResourceKey<Biome> registryKey3 = this.pickMiddleBiomeOrBadlandsIfHotOrSlopeIfCold(i, j, weirdness);
        ResourceKey<Biome> registryKey4 = this.pickPlateauBiome(i, j, weirdness);
        ResourceKey<Biome> registryKey5 = this.pickShatteredBiome(i, j, weirdness);
        ResourceKey<Biome> registryKey6 = this.maybePickWindsweptSavannaBiome(i, j, weirdness, registryKey);
        ResourceKey<Biome> registryKey7 = this.pickSlopeBiome(i, j, weirdness);
        ResourceKey<Biome> registryKey8 = this.pickPeakBiome(i, j, weirdness);
        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, this.coastContinentalness, Climate.Parameter.span(this.erosionParameters[0], this.erosionParameters[2]), weirdness, 0.0F, pickMiddleOrShoreCliffBiome(i, j, weirdness));
        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, this.nearInlandContinentalness, this.erosionParameters[0], weirdness, 0.0F, registryKey7);
        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, Climate.Parameter.span(this.midInlandContinentalness, this.farInlandContinentalness), this.erosionParameters[0], weirdness, 0.0F, registryKey8);
        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, this.nearInlandContinentalness, this.erosionParameters[1], weirdness, 0.0F, registryKey3);
        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, Climate.Parameter.span(this.midInlandContinentalness, this.farInlandContinentalness), this.erosionParameters[1], weirdness, 0.0F, registryKey7);
        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, Climate.Parameter.span(this.coastContinentalness, this.nearInlandContinentalness), this.erosionParameters[3], weirdness, 0.0F, pickExtraHigh(i, j, weirdness, registryKey));
        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, Climate.Parameter.span(this.riverContinentalness, this.nearInlandContinentalness), this.erosionParameters[2], weirdness, 0.0F, pickExtraHigh(i, j, weirdness, registryKey));
        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, Climate.Parameter.span(this.midInlandContinentalness, this.farInlandContinentalness), this.erosionParameters[2], weirdness, 0.0F, registryKey4);
        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, this.midInlandContinentalness, this.erosionParameters[3], weirdness, 0.0F, registryKey2);
        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, this.farInlandContinentalness, this.erosionParameters[3], weirdness, 0.0F, registryKey4);
        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, Climate.Parameter.span(this.coastContinentalness, this.nearInlandContinentalness), this.erosionParameters[4], weirdness, 0.0F, registryKey);
        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, Climate.Parameter.span(this.midInlandContinentalness, this.farInlandContinentalness), this.erosionParameters[4], weirdness, 0.0F, registryKey);
        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, Climate.Parameter.span(this.coastContinentalness, this.nearInlandContinentalness), this.erosionParameters[5], weirdness, 0.0F, pickExtraHigh(i, j, weirdness, registryKey6));
        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, Climate.Parameter.span(this.midInlandContinentalness, this.farInlandContinentalness), this.erosionParameters[5], weirdness, 0.0F, registryKey5);
        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, Climate.Parameter.span(this.coastContinentalness, this.farInlandContinentalness), this.erosionParameters[6], weirdness, 0.0F, registryKey);
      }
    }

  }

  protected void addPeaks(Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> parameters, Climate.Parameter weirdness) {
    for (int i = 0; i < this.temperatureParameters.length; ++i) {
      Climate.Parameter parameterRange = this.temperatureParameters[i];

      for (int j = 0; j < this.humidityParameters.length; ++j) {
        Climate.Parameter parameterRange2 = this.humidityParameters[j];
        ResourceKey<Biome> registryKey = this.pickMiddleBiome(i, j, weirdness);
        ResourceKey<Biome> registryKey2 = this.pickMiddleBiomeOrBadlandsIfHot(i, j, weirdness);
        ResourceKey<Biome> registryKey3 = this.pickMiddleBiomeOrBadlandsIfHotOrSlopeIfCold(i, j, weirdness);
        ResourceKey<Biome> registryKey4 = this.pickPlateauBiome(i, j, weirdness);
        ResourceKey<Biome> registryKey5 = this.pickShatteredBiome(i, j, weirdness);
        ResourceKey<Biome> registryKey6 = this.maybePickWindsweptSavannaBiome(i, j, weirdness, registryKey5);
        ResourceKey<Biome> registryKey7 = this.pickPeakBiome(i, j, weirdness);
        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, this.coastContinentalness, this.erosionParameters[0], weirdness, 0.0F, getShoreCliffBiomeOrBiome(i, j, weirdness, registryKey7));
        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, this.coastContinentalness, this.erosionParameters[1], weirdness, 0.0F, getShoreCliffBiomeOrBiome(i, j, weirdness, registryKey3));
        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, this.coastContinentalness, this.erosionParameters[2], weirdness, 0.0F, getShoreCliffBiomeOrBiome(i, j, weirdness, registryKey));
        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, Climate.Parameter.span(this.riverContinentalness, this.farInlandContinentalness), this.erosionParameters[0], weirdness, 0.0F, registryKey7);
        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, Climate.Parameter.span(this.riverContinentalness, this.nearInlandContinentalness), this.erosionParameters[1], weirdness, 0.0F, registryKey3);
        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, Climate.Parameter.span(this.midInlandContinentalness, this.farInlandContinentalness), this.erosionParameters[1], weirdness, 0.0F, registryKey7);

        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, Climate.Parameter.span(this.coastContinentalness, this.nearInlandContinentalness), this.erosionParameters[3], weirdness, 0.0F, registryKey3);
        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, Climate.Parameter.span(this.riverContinentalness, this.nearInlandContinentalness), this.erosionParameters[2], weirdness, 0.0F, registryKey);
        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, Climate.Parameter.span(this.midInlandContinentalness, this.farInlandContinentalness), this.erosionParameters[2], weirdness, 0.0F, registryKey4);
        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, this.midInlandContinentalness, this.erosionParameters[3], weirdness, 0.0F, registryKey2);
        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, this.farInlandContinentalness, this.erosionParameters[3], weirdness, 0.0F, registryKey4);
        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, Climate.Parameter.span(this.coastContinentalness, this.nearInlandContinentalness), this.erosionParameters[4], weirdness, 0.0F, extraHills(i, j, weirdness, registryKey));
        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, Climate.Parameter.span(this.midInlandContinentalness, this.farInlandContinentalness), this.erosionParameters[4], weirdness, 0.0F, extraHills(i, j, weirdness, registryKey));
        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, Climate.Parameter.span(this.coastContinentalness, this.nearInlandContinentalness), this.erosionParameters[5], weirdness, 0.0F, registryKey6);
        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, Climate.Parameter.span(this.midInlandContinentalness, this.farInlandContinentalness), this.erosionParameters[5], weirdness, 0.0F, registryKey5);
        this.addSurfaceBiome(parameters, parameterRange, parameterRange2, Climate.Parameter.span(this.coastContinentalness, this.farInlandContinentalness), this.erosionParameters[6], weirdness, 0.0F, registryKey);
      }
    }

  }


  // Handler for the Badlands valley area, ignored where drylands and xeric plains get placed, and places lively dunes
  protected ResourceKey<Biome> pickSpecialValleyBiome(int temperature, int humidity, Climate.Parameter weirdness) {
    return this.pickMiddleBiomeOrBadlandsIfHot(temperature, humidity, weirdness);
  }


  protected ResourceKey<Biome> pickMiddleBiomeOrBadlandsIfHot(int temperature, int humidity, Climate.Parameter weirdness) {
    return temperature == 4 ? this.pickBadlandsBiome(humidity, weirdness) : this.pickMiddleBiome(temperature, humidity, weirdness);
  }

  protected ResourceKey<Biome> pickBadlandsBiome(int humidity, Climate.Parameter weirdness) {
    if (humidity < 2) {
      return weirdness.max() < 0L ? Biomes.BADLANDS : Biomes.ERODED_BADLANDS;
    } else {
      return humidity < 3 ? Biomes.BADLANDS : Biomes.WOODED_BADLANDS;
    }
  }

  protected ResourceKey<Biome> pickPlateauBiome(int temperature, int humidity, Climate.Parameter weirdness) {
    if (weirdness.max() >= 0L) {
      ResourceKey<Biome> registryKey = this.specialNearMountainBiomes[temperature][humidity];
      if (registryKey != null) {
        return registryKey;
      }
    }

    return this.nearMountainBiomes[temperature][humidity];
  }

  // Adds Mangrove Forests as coasts for swampy areas
  protected ResourceKey<Biome> getCoastalMangroves(int temperature, int humidity, Climate.Parameter weirdness) {
    return temperature > 1 ? Biomes.MANGROVE_SWAMP : this.pickBeachBiome(temperature, humidity);
  }

  // Overriden for Chalk Cliffs & Stratified Desert
  protected ResourceKey<Biome> pickMiddleOrShoreCliffBiome(int temperature, int humidity, Climate.Parameter weirdness) {
    return pickMiddleBiome(temperature, humidity, weirdness);
  }

  protected ResourceKey<Biome> pickMiddleBiomeOrBadlandsIfHotOrSlopeIfCold(int temperature, int humidity, Climate.Parameter weirdness) {
    return temperature == 0 ? this.pickSlopeBiome(temperature, humidity, weirdness): this.pickMiddleBiomeOrBadlandsIfHot(temperature, humidity, weirdness);
  }

  protected ResourceKey<Biome> pickBeachBiome(int temperature, int humidity) {
    if (temperature == 0) {
      return Biomes.SNOWY_BEACH;
    }
    else if (temperature == 1 && NSConfig.hasColdBeach) {
      return NSBiomes.COLD_BEACH;
    }
    else if (temperature == 3 && humidity <= 3 && NSConfig.hasLukewarmBeach) {
      return NSBiomes.LUKEWARM_BEACH;
    }
    else if (temperature == 3 && humidity > 3 && NSConfig.hasTropicalShores) {
      return NSBiomes.TROPICAL_SHORES;
    } else {
      return temperature == 4 ? Biomes.DESERT : Biomes.BEACH;
    }
  }

  protected ResourceKey<Biome> maybePickWindsweptSavannaBiome(int temperature, int humidity, Climate.Parameter weirdness, ResourceKey<Biome> biomeKey) {
    return temperature > 1 && humidity < 4 && weirdness.max() >= 0L ? Biomes.WINDSWEPT_SAVANNA : biomeKey;
  }

  // Used for placing extra xeric highlands and wooded drylands
  protected ResourceKey<Biome> extraHills(int temperature, int humidity, Climate.Parameter weirdness, ResourceKey<Biome> registryKey) {
    return registryKey;
  }

  // Used for placing Chalk Cliffs, else functions as the other biome key.
  protected ResourceKey<Biome> getShoreCliffBiomeOrBiome(int temperature, int humidity, Climate.Parameter weirdness, ResourceKey<Biome> registryKey) {
    return registryKey;
  }

  protected ResourceKey<Biome> pickShatteredCoastBiome(int temperature, int humidity, Climate.Parameter weirdness) {
    ResourceKey<Biome> registryKey = weirdness.max() >= 0L ? this.pickMiddleBiome(temperature, humidity, weirdness) : this.pickBeachBiome(temperature, humidity);
    return this.maybePickWindsweptSavannaBiome(temperature, humidity, weirdness, registryKey);
  }

  protected ResourceKey<Biome> pickExtraHigh(int temperature, int humidity, Climate.Parameter weirdness, ResourceKey<Biome> registryKey) {
    return registryKey;
  }

  protected ResourceKey<Biome> getShoreCliffBiome(int temperature, int humidity, Climate.Parameter weirdness) {
    return Biomes.STONY_SHORE;
  }

  protected ResourceKey<Biome> getWetlandType(int temperature, int humidity, Climate.Parameter weirdness) {
    if (temperature == 0) {
      return this.pickMiddleBiome(temperature, humidity, weirdness);
    } else if ((temperature == 3 && humidity > 1) || (temperature == 4 && !NSConfig.swampToggle)) {
      return Biomes.MANGROVE_SWAMP;
    } else if ((humidity <= 3 || temperature == 4) && NSConfig.hasMarsh) {
      return NSBiomes.MARSH;
    } else {
      return Biomes.SWAMP;
    }
  }

  protected ResourceKey<Biome> pickMiddleBiome(int temperature, int humidity, Climate.Parameter weirdness) {
    if (weirdness.max() < 0L) {
      return this.commonBiomes[temperature][humidity];
    } else {
      ResourceKey<Biome> registryKey = this.uncommonBiomes[temperature][humidity];
      return registryKey == null ? this.commonBiomes[temperature][humidity] : registryKey;
    }
  }

  protected ResourceKey<Biome> pickShatteredBiome(int temperature, int humidity, Climate.Parameter weirdness) {
    ResourceKey<Biome> registryKey = this.windsweptBiomes[temperature][humidity];
    return registryKey == null ? this.pickMiddleBiome(temperature, humidity, weirdness) : registryKey;
  }



  protected ResourceKey<Biome> pickPeakBiome(int temperature, int humidity, Climate.Parameter weirdness) {
    if (temperature <= 2) {
      return weirdness.max() < 0L ? Biomes.JAGGED_PEAKS : Biomes.FROZEN_PEAKS;
    } else {
      return temperature == 3 ? Biomes.STONY_PEAKS : this.pickBadlandsBiome(humidity, weirdness);
    }
  }

  protected ResourceKey<Biome> pickSlopeBiome(int temperature, int humidity, Climate.Parameter weirdness) {
    if (temperature >= 3) {
      return this.pickPlateauBiome(temperature, humidity, weirdness);
    } else {
      return humidity <= 1 ? Biomes.SNOWY_SLOPES : Biomes.GROVE;
    }
  }


  protected void addSurfaceBiome(Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> parameters, Climate.Parameter temperature, Climate.Parameter humidity, Climate.Parameter continentalness, Climate.Parameter erosion, Climate.Parameter weirdness, float offset, ResourceKey<Biome> biome) {
    parameters.accept(Pair.of(Climate.parameters(temperature, humidity, continentalness, erosion, Climate.Parameter.point(0.0F), weirdness, offset), biome));
    parameters.accept(Pair.of(Climate.parameters(temperature, humidity, continentalness, erosion, Climate.Parameter.point(1.0F), weirdness, offset), biome));
  }

}
