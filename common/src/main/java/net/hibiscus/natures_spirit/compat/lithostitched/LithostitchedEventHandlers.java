package net.hibiscus.natures_spirit.compat.lithostitched;

import com.mojang.datafixers.util.Pair;
import dev.worldgen.lithostitched.Lithostitched;
import dev.worldgen.lithostitched.api.event.AddBiomeInjectorsEvent;
import dev.worldgen.lithostitched.api.event.AddRegionsEvent;
import dev.worldgen.lithostitched.api.event.AddWorldgenModifiersEvent;
import dev.worldgen.lithostitched.api.registry.LithostitchedRegistries;
import dev.worldgen.lithostitched.api.util.InjectionType;
import dev.worldgen.lithostitched.api.worldgen.biomeinjector.BiomeInjector;
import dev.worldgen.lithostitched.api.worldgen.biomeinjector.ParameterBuilder;
import dev.worldgen.lithostitched.api.worldgen.modifier.WorldgenModifier;
import dev.worldgen.lithostitched.impl.worldgen.biomeinjector.region.Region;
import net.hibiscus.natures_spirit.NaturesSpirit;
import net.hibiscus.natures_spirit.NSConfig;
import net.hibiscus.natures_spirit.registration.NSBiomes;
import net.hibiscus.natures_spirit.world.NSSurfaceRules;
import net.hibiscus.natures_spirit.world.parameters.*;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.biome.Climate;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

public class LithostitchedEventHandlers {
  private static final ResourceKey<Region> TERRA_FERAX = ResourceKey.create(LithostitchedRegistries.REGION, NaturesSpirit.id( "terra_ferax"));
  private static final ResourceKey<Region> TERRA_FLAVA = ResourceKey.create(LithostitchedRegistries.REGION, NaturesSpirit.id( "terra_flava"));
  private static final ResourceKey<Region> TERRA_LAETA = ResourceKey.create(LithostitchedRegistries.REGION, NaturesSpirit.id( "terra_laeta"));
  private static final ResourceKey<Region> TERRA_MATER = ResourceKey.create(LithostitchedRegistries.REGION, NaturesSpirit.id( "terra_mater"));
  private static final ResourceKey<Region> TERRA_SOLARIS = ResourceKey.create(LithostitchedRegistries.REGION, NaturesSpirit.id( "terra_solaris"));

  public static void handleAddRegionsEvent() {
    AddRegionsEvent.EVENT.register((registries, consumer) -> {
      HolderSet<Biome> isOverworld = registries.lookupOrThrow(Registries.BIOME).getOrThrow(BiomeTags.IS_OVERWORLD);
      consumer.accept(TERRA_FERAX, Level.OVERWORLD, isOverworld, NSConfig.terraFeraxWeight);
      consumer.accept(TERRA_FLAVA, Level.OVERWORLD, isOverworld, NSConfig.terraFlavaWeight);
      consumer.accept(TERRA_LAETA, Level.OVERWORLD, isOverworld, NSConfig.terraLaetaWeight);
      consumer.accept(TERRA_MATER, Level.OVERWORLD, isOverworld, NSConfig.terraMaterWeight);
      consumer.accept(TERRA_SOLARIS, Level.OVERWORLD, isOverworld, NSConfig.terraSolarisWeight);
    });
  }

  public static void handleAddBiomeInjectorsEvent() {

    ResourceKey<Region> vanillaRegion = ResourceKey.create(LithostitchedRegistries.REGION, Lithostitched.id("overworld"));

    AddBiomeInjectorsEvent.EVENT.register((registries, consumer) -> {
      Registry<Biome> biomeAccess = registries.registryOrThrow(Registries.BIOME);
      addBiomeInjector(registries, consumer, "terra_ferax", new TerraFeraxParameters()::addBiomes, TERRA_FERAX);
      addBiomeInjector(registries, consumer, "terra_flava", new TerraFlavaParameters()::addBiomes, TERRA_FLAVA);
      addBiomeInjector(registries, consumer, "terra_laeta", new TerraLaetaParameters()::addBiomes, TERRA_LAETA);
      addBiomeInjector(registries, consumer, "terra_mater", new TerraMaterParameters()::addBiomes, TERRA_MATER);
      addBiomeInjector(registries, consumer, "terra_solaris", new TerraSolarisParameters()::addBiomes, TERRA_SOLARIS);

      if (NSConfig.hasMarsh) {
        consumer.accept(NaturesSpirit.id( "marsh_1"), BiomeInjector.builder(Level.OVERWORLD).replacePartially(biomeAccess.getHolderOrThrow(Biomes.SWAMP), biomeAccess.getHolderOrThrow(NSBiomes.MARSH), ParameterBuilder.create().climateMax(BiomeInjector.ClimateParameter.HUMIDITY, .1F)));
        consumer.accept(NaturesSpirit.id( "marsh_2"), BiomeInjector.builder(Level.OVERWORLD).replacePartially(biomeAccess.getHolderOrThrow(Biomes.SWAMP), biomeAccess.getHolderOrThrow(NSBiomes.MARSH), ParameterBuilder.create().climateRange(BiomeInjector.ClimateParameter.TEMPERATURE, .55F, 1.0F)));
      }

      if (NSConfig.hasAridRiver) {
        consumer.accept(NaturesSpirit.id( "arid_river_1"), BiomeInjector.builder(Level.OVERWORLD).priority(1700).replacePartially(biomeAccess.getHolderOrThrow(Biomes.RIVER), biomeAccess.getHolderOrThrow(NSBiomes.ARID_RIVER), ParameterBuilder.create().climateRange(BiomeInjector.ClimateParameter.TEMPERATURE, -.45F, -.15F).region(TERRA_SOLARIS)));
      }

      if (NSConfig.hasDunesRiver) {
        consumer.accept(NaturesSpirit.id( "dunes_river"), BiomeInjector.builder(Level.OVERWORLD).priority(1700).replacePartially(biomeAccess.getHolderOrThrow(Biomes.RIVER), biomeAccess.getHolderOrThrow(NSBiomes.DUNES_RIVER), ParameterBuilder.create().climateRange(BiomeInjector.ClimateParameter.TEMPERATURE, .55F, 1.0F).region(TERRA_FERAX)));
      }

      if (NSConfig.hasAutumnalRiver) {
        consumer.accept(NaturesSpirit.id( "autumnal_river"), BiomeInjector.builder(Level.OVERWORLD).replacePartially(biomeAccess.getHolderOrThrow(Biomes.RIVER), biomeAccess.getHolderOrThrow(NSBiomes.AUTUMNAL_RIVER), ParameterBuilder.create().climateRange(BiomeInjector.ClimateParameter.TEMPERATURE, -.45F, -.15F).region(TERRA_FLAVA)));
      }

      if (NSConfig.hasTundraRiver) {
        consumer.accept(NaturesSpirit.id( "tundra_river_1"), BiomeInjector.builder(Level.OVERWORLD).replacePartially(biomeAccess.getHolderOrThrow(Biomes.RIVER), biomeAccess.getHolderOrThrow(NSBiomes.TUNDRA_RIVER), ParameterBuilder.create().climateRange(BiomeInjector.ClimateParameter.TEMPERATURE, -1F, -.45F).region(TERRA_LAETA)));
        consumer.accept(NaturesSpirit.id( "tundra_river_2"), BiomeInjector.builder(Level.OVERWORLD).replacePartially(biomeAccess.getHolderOrThrow(Biomes.RIVER), biomeAccess.getHolderOrThrow(NSBiomes.TUNDRA_RIVER), ParameterBuilder.create().climateRange(BiomeInjector.ClimateParameter.TEMPERATURE, -1F, -.45F).climateRange(BiomeInjector.ClimateParameter.HUMIDITY, -1F, .1F).region(TERRA_FERAX)));
      }

      if (NSConfig.hasAlpineRiver) {
        consumer.accept(NaturesSpirit.id( "alpine_river"), BiomeInjector.builder(Level.OVERWORLD).replacePartially(biomeAccess.getHolderOrThrow(Biomes.RIVER), biomeAccess.getHolderOrThrow(NSBiomes.ALPINE_RIVER), ParameterBuilder.create().climateRange(BiomeInjector.ClimateParameter.TEMPERATURE, -.45F, -.15F).region(TERRA_LAETA)));
      }

      if (NSConfig.hasPrairieRiver) {
        consumer.accept(NaturesSpirit.id( "prairie_river"), BiomeInjector.builder(Level.OVERWORLD).replacePartially(biomeAccess.getHolderOrThrow(Biomes.RIVER), biomeAccess.getHolderOrThrow(NSBiomes.PRAIRIE_RIVER), ParameterBuilder.create().climateRange(BiomeInjector.ClimateParameter.TEMPERATURE, -.45F, -.15F).region(TERRA_FERAX)));
      }


      if (NSConfig.hasXericRiver) {
        consumer.accept(NaturesSpirit.id( "xeric_river_1"), BiomeInjector.builder(Level.OVERWORLD).priority(1700).replacePartially(biomeAccess.getHolderOrThrow(Biomes.RIVER), biomeAccess.getHolderOrThrow(NSBiomes.XERIC_RIVER), ParameterBuilder.create().climateRange(BiomeInjector.ClimateParameter.TEMPERATURE, .2F, 0.55F).climateRange(BiomeInjector.ClimateParameter.HUMIDITY, -1, -0.1F).region(TERRA_LAETA)));
        consumer.accept(NaturesSpirit.id( "xeric_river_2"), BiomeInjector.builder(Level.OVERWORLD).priority(1700).replacePartially(biomeAccess.getHolderOrThrow(Biomes.RIVER), biomeAccess.getHolderOrThrow(NSBiomes.XERIC_RIVER), ParameterBuilder.create().climateRange(BiomeInjector.ClimateParameter.TEMPERATURE, .55F, 1.0F).climateRange(BiomeInjector.ClimateParameter.EROSION, -.375F, .050F).climateRange(BiomeInjector.ClimateParameter.CONTINENTALNESS, .03F, 1F).region(TERRA_LAETA)));
        consumer.accept(NaturesSpirit.id( "xeric_river_3"), BiomeInjector.builder(Level.OVERWORLD).priority(1700).replacePartially(biomeAccess.getHolderOrThrow(Biomes.RIVER), biomeAccess.getHolderOrThrow(NSBiomes.XERIC_RIVER), ParameterBuilder.create().climateRange(BiomeInjector.ClimateParameter.TEMPERATURE, .55F, 1.0F).climateRange(BiomeInjector.ClimateParameter.EROSION, -1F, -.375F).climateRange(BiomeInjector.ClimateParameter.CONTINENTALNESS, -.110F, .03F).region(TERRA_LAETA)));
      }

      if (NSConfig.hasPinkSandyRiver) {
        consumer.accept(NaturesSpirit.id( "pink_sandy_river_1"), BiomeInjector.builder(Level.OVERWORLD).priority(1900).replacePartially(biomeAccess.getHolderOrThrow(Biomes.RIVER), biomeAccess.getHolderOrThrow(NSBiomes.PINK_SANDY_RIVER), ParameterBuilder.create().climateRange(BiomeInjector.ClimateParameter.TEMPERATURE, .55F, 1.0F).region(TERRA_LAETA)));
        consumer.accept(NaturesSpirit.id( "pink_sandy_river_2"), BiomeInjector.builder(Level.OVERWORLD).replacePartially(biomeAccess.getHolderOrThrow(Biomes.RIVER), biomeAccess.getHolderOrThrow(NSBiomes.PINK_SANDY_RIVER), ParameterBuilder.create().climateRange(BiomeInjector.ClimateParameter.TEMPERATURE, .55F, 1.0F).region(TERRA_FLAVA)));
        consumer.accept(NaturesSpirit.id( "pink_sandy_river_3"), BiomeInjector.builder(Level.OVERWORLD).replacePartially(biomeAccess.getHolderOrThrow(Biomes.RIVER), biomeAccess.getHolderOrThrow(NSBiomes.PINK_SANDY_RIVER), ParameterBuilder.create().climateRange(BiomeInjector.ClimateParameter.TEMPERATURE, .2F, 0.55F).climateRange(BiomeInjector.ClimateParameter.HUMIDITY, -1, 0.1F).region(TERRA_FLAVA)));
      }

      if (NSConfig.hasRedSandyRiver) {
        consumer.accept(NaturesSpirit.id( "scorched_dunes_river"), BiomeInjector.builder(Level.OVERWORLD).replacePartially(biomeAccess.getHolderOrThrow(Biomes.RIVER), biomeAccess.getHolderOrThrow(NSBiomes.RED_SANDY_RIVER), ParameterBuilder.create().climateRange(BiomeInjector.ClimateParameter.TEMPERATURE, .55F, 1.0F).region(TERRA_MATER)));
        consumer.accept(NaturesSpirit.id( "mesa_river_1"), BiomeInjector.builder(Level.OVERWORLD).priority(1800).replacePartially(biomeAccess.getHolderOrThrow(Biomes.RIVER), biomeAccess.getHolderOrThrow(NSBiomes.RED_SANDY_RIVER), ParameterBuilder.create().climateRange(BiomeInjector.ClimateParameter.TEMPERATURE, .55F, 1.0F).climateRange(BiomeInjector.ClimateParameter.EROSION, -.375F, .050F).climateRange(BiomeInjector.ClimateParameter.CONTINENTALNESS, .03F, 1F)));
        consumer.accept(NaturesSpirit.id( "mesa_river_2"), BiomeInjector.builder(Level.OVERWORLD).priority(1800).replacePartially(biomeAccess.getHolderOrThrow(Biomes.RIVER), biomeAccess.getHolderOrThrow(NSBiomes.RED_SANDY_RIVER), ParameterBuilder.create().climateRange(BiomeInjector.ClimateParameter.TEMPERATURE, .55F, 1.0F).climateRange(BiomeInjector.ClimateParameter.EROSION, -1F, -.375F).climateRange(BiomeInjector.ClimateParameter.CONTINENTALNESS, -.110F, .03F)));
      }

      if (NSConfig.hasSandyRiver) {
        consumer.accept(NaturesSpirit.id( "sandy_river"), BiomeInjector.builder(Level.OVERWORLD).priority(2000).replacePartially(biomeAccess.getHolderOrThrow(Biomes.RIVER), biomeAccess.getHolderOrThrow(NSBiomes.SANDY_RIVER), ParameterBuilder.create().climateRange(BiomeInjector.ClimateParameter.TEMPERATURE, .55F, 1.0F)));
      }

      if (NSConfig.hasLushRiver) {
        consumer.accept(NaturesSpirit.id( "lush_river"), BiomeInjector.builder(Level.OVERWORLD).priority(2500).replacePartially(biomeAccess.getHolderOrThrow(Biomes.RIVER), biomeAccess.getHolderOrThrow(NSBiomes.LUSH_RIVER), ParameterBuilder.create().climateRange(BiomeInjector.ClimateParameter.TEMPERATURE, .2F, 0.55F).climateRange(BiomeInjector.ClimateParameter.HUMIDITY, .1, 1F)));
        if (NSConfig.hasCypressFields) {
          consumer.accept(NaturesSpirit.id( "cypress_river"), BiomeInjector.builder(Level.OVERWORLD).priority(2000).replacePartially(biomeAccess.getHolderOrThrow(NSBiomes.LUSH_RIVER), biomeAccess.getHolderOrThrow(Biomes.RIVER), ParameterBuilder.create().climateRange(BiomeInjector.ClimateParameter.TEMPERATURE, .2F, 0.55F).climateRange(BiomeInjector.ClimateParameter.HUMIDITY, .1, 1F).region(TERRA_LAETA)));
        }
        if (NSConfig.hasChaparral) {
          consumer.accept(NaturesSpirit.id( "chaparral_river"), BiomeInjector.builder(Level.OVERWORLD).priority(2000).replacePartially(biomeAccess.getHolderOrThrow(NSBiomes.LUSH_RIVER), biomeAccess.getHolderOrThrow(Biomes.RIVER), ParameterBuilder.create().climateRange(BiomeInjector.ClimateParameter.TEMPERATURE, .2F, 0.55F).climateRange(BiomeInjector.ClimateParameter.HUMIDITY, .1, 1F).region(TERRA_FERAX)));
        }
        if (NSConfig.hasSparseTropicalWoods) {
          consumer.accept(NaturesSpirit.id( "sparse_tropical_woods_river"), BiomeInjector.builder(Level.OVERWORLD).priority(2000).replacePartially(biomeAccess.getHolderOrThrow(Biomes.RIVER), biomeAccess.getHolderOrThrow(NSBiomes.LUSH_RIVER), ParameterBuilder.create().climateRange(BiomeInjector.ClimateParameter.TEMPERATURE, .2F, 0.55F).climateRange(BiomeInjector.ClimateParameter.HUMIDITY, -.1, .1F).region(TERRA_MATER)));
        }
      }

      if (NSConfig.hasSavannaRiver) {
        consumer.accept(NaturesSpirit.id( "savanna_river"), BiomeInjector.builder(Level.OVERWORLD).priority(2000).replacePartially(biomeAccess.getHolderOrThrow(Biomes.RIVER), biomeAccess.getHolderOrThrow(NSBiomes.SAVANNA_RIVER), ParameterBuilder.create().climateRange(BiomeInjector.ClimateParameter.TEMPERATURE, .2F, 0.55F).climateRange(BiomeInjector.ClimateParameter.HUMIDITY, -1, -0.1F)));
      }

      if (NSConfig.hasBirchRiver) {
        consumer.accept(NaturesSpirit.id( "birch_river"), BiomeInjector.builder(Level.OVERWORLD).priority(2000).replacePartially(biomeAccess.getHolderOrThrow(Biomes.RIVER), biomeAccess.getHolderOrThrow(NSBiomes.BIRCH_RIVER), ParameterBuilder.create().climateRange(BiomeInjector.ClimateParameter.HUMIDITY, 0.1F, 0.3F).climateRange(BiomeInjector.ClimateParameter.TEMPERATURE, -0.15F, 0.2F)));
        if (NSConfig.hasSugiForest) {
          consumer.accept(NaturesSpirit.id( "sugi_river"), BiomeInjector.builder(Level.OVERWORLD).priority(1700).replacePartially(biomeAccess.getHolderOrThrow(NSBiomes.BIRCH_RIVER), biomeAccess.getHolderOrThrow(Biomes.RIVER), ParameterBuilder.create().climateRange(BiomeInjector.ClimateParameter.HUMIDITY, 0.1F, 0.3F).climateRange(BiomeInjector.ClimateParameter.TEMPERATURE, -0.15F, 0.2F).region(TERRA_SOLARIS)));
        }
      }

      if (NSConfig.hasTaigaRiver) {
        consumer.accept(NaturesSpirit.id( "taiga_river_1"), BiomeInjector.builder(Level.OVERWORLD).priority(2000).replacePartially(biomeAccess.getHolderOrThrow(Biomes.RIVER), biomeAccess.getHolderOrThrow(NSBiomes.TAIGA_RIVER), ParameterBuilder.create().climateRange(BiomeInjector.ClimateParameter.TEMPERATURE, -.45F, -.15F).climateRange(BiomeInjector.ClimateParameter.HUMIDITY, .1F, 1)));
        consumer.accept(NaturesSpirit.id( "taiga_river_2"), BiomeInjector.builder(Level.OVERWORLD).priority(2000).replacePartially(biomeAccess.getHolderOrThrow(Biomes.RIVER), biomeAccess.getHolderOrThrow(NSBiomes.TAIGA_RIVER), ParameterBuilder.create().climateRange(BiomeInjector.ClimateParameter.TEMPERATURE, -1F, -.45F).climateRange(BiomeInjector.ClimateParameter.HUMIDITY, .3F, 1)));
      }


      if (NSConfig.hasColdBeach) {
        consumer.accept(NaturesSpirit.id( "cold_beach"), BiomeInjector.builder(Level.OVERWORLD).replacePartially(biomeAccess.getHolderOrThrow(Biomes.BEACH), biomeAccess.getHolderOrThrow(NSBiomes.COLD_BEACH), ParameterBuilder.create().region(vanillaRegion).climateRange(BiomeInjector.ClimateParameter.TEMPERATURE, -.45F, -.15F)));
      }

      if (NSConfig.hasLukewarmBeach) {
        consumer.accept(NaturesSpirit.id( "lukewarm_beach"), BiomeInjector.builder(Level.OVERWORLD).replacePartially(biomeAccess.getHolderOrThrow(Biomes.BEACH), biomeAccess.getHolderOrThrow(NSBiomes.LUKEWARM_BEACH), ParameterBuilder.create().region(vanillaRegion).climateRange(BiomeInjector.ClimateParameter.TEMPERATURE, .2F, .55F).climateRange(BiomeInjector.ClimateParameter.HUMIDITY, -1, .1F)));
      }

      if (NSConfig.hasRedBeach) {
        consumer.accept(NaturesSpirit.id( "red_beach_1"), BiomeInjector.builder(Level.OVERWORLD).replacePartially(biomeAccess.getHolderOrThrow(Biomes.BEACH), biomeAccess.getHolderOrThrow(NSBiomes.RED_BEACH), ParameterBuilder.create().region(vanillaRegion).climateRange(BiomeInjector.ClimateParameter.TEMPERATURE, .2F, .55F).climateRange(BiomeInjector.ClimateParameter.HUMIDITY, .7F, 1)));
        consumer.accept(NaturesSpirit.id( "red_beach_2"), BiomeInjector.builder(Level.OVERWORLD).replacePartially(biomeAccess.getHolderOrThrow(NSBiomes.TROPICAL_SHORES), biomeAccess.getHolderOrThrow(NSBiomes.RED_BEACH), ParameterBuilder.create().region(vanillaRegion).climateRange(BiomeInjector.ClimateParameter.TEMPERATURE, .2F, .55F).climateRange(BiomeInjector.ClimateParameter.HUMIDITY, .7F, 1)));
      }

      if (NSConfig.hasTropicalShores) {
        consumer.accept(NaturesSpirit.id( "tropical_shores"), BiomeInjector.builder(Level.OVERWORLD).replacePartially(biomeAccess.getHolderOrThrow(Biomes.BEACH), biomeAccess.getHolderOrThrow(NSBiomes.TROPICAL_SHORES), ParameterBuilder.create().region(vanillaRegion).climateRange(BiomeInjector.ClimateParameter.TEMPERATURE, .2F, .55F).climateRange(BiomeInjector.ClimateParameter.HUMIDITY, .1F, .7F)));
      }

    });
  }

  private static void addBiomeInjector(RegistryAccess registries, BiConsumer<ResourceLocation, BiomeInjector> consumer, String name, BiomeParameterProvider parameterProvider, ResourceKey<Region> region) {
    List<Pair<Climate.ParameterPoint, Holder<Biome>>> regionPoints = new ArrayList<>();
    parameterProvider.addBiomes(point -> {
        Holder<Biome> holder = registries.lookupOrThrow(Registries.BIOME).getOrThrow(point.getSecond());
        regionPoints.add(Pair.of(point.getFirst(), holder));
    });

    Climate.ParameterList<Holder<Biome>> regionLayout = new Climate.ParameterList<>(regionPoints);
    consumer.accept(NaturesSpirit.id(name), BiomeInjector.builder(Level.OVERWORLD).priority(1).dispatchAlternateLayout(ParameterBuilder.create().climateMin(BiomeInjector.ClimateParameter.CONTINENTALNESS, -.19).region(region), regionLayout));
  }

  // Only used for surface rules
  public static void handleAddWorldgenModifiersEvent() {
    AddWorldgenModifiersEvent.EVENT.register((registries, consumer) -> {
      consumer.accept(NaturesSpirit.id( "surface_rules"), WorldgenModifier.builder().priority(3000)  // default is 1000; we set it at 3000 to let datapacks override our surface rules by default
          .addSurfaceRule(Level.OVERWORLD, InjectionType.PREPEND, NSSurfaceRules.makeRules())
      );
    });
  }

  // This is feels really hacky honestly
  @FunctionalInterface
  private interface BiomeParameterProvider {
    void addBiomes(Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> parameters);
  }
}
