package net.hibiscus.natures_spirit;

import net.hibiscus.natures_spirit.config.Config;

import java.nio.file.Path;

public class NSFabricConfig extends Config {

  public NSFabricConfig(Path path) {
    super(path);
  }

  @Override
  public void load() {

    NSConfig.terraFeraxWeight = addNumber("region.terra_ferax_frequency", 20, 0, Integer.MAX_VALUE, "");
    NSConfig.terraSolarisWeight = addNumber("region.terra_solaris_frequency", 20, 0, Integer.MAX_VALUE, "");
    NSConfig.terraFlavaWeight = addNumber("region.terra_flava_frequency", 20, 0, Integer.MAX_VALUE, "");
    NSConfig.terraLaetaWeight = addNumber("region.terra_laeta_frequency", 20, 0, Integer.MAX_VALUE, "");
    NSConfig.terraMaterWeight = addNumber("region.terra_mater_frequency", 20, 0, Integer.MAX_VALUE, "");

    NSConfig.calciteGenerator = add("misc.calcite_generator", true, "Calcite clusters from coral feature");
    NSConfig.deepslateGenerator = add("misc.deepslate_generator", true, "Toggle the Deepslate Generator");
    NSConfig.creativeTab = add("misc.creative_tab", true, "Toggle the additional creative inventory tab");
    NSConfig.sugiAndStratifiedPillars = add("misc.sugi_and_stratified_pillars", true, "Toggle the Pillar Generation (turn off for lower end devices)");

    NSConfig.vanillaTreesToggle = add("datapacks.vanilla_trees_toggle", false, "");
    NSConfig.birchForestToggle = add("datapacks.birch_forest_toggle", true, "");
    NSConfig.flowerForestToggle = add("datapacks.flower_forest_toggle", true, "");
    NSConfig.jungleToggle = add("datapacks.jungle_toggle", true, "");
    NSConfig.swampToggle = add("datapacks.swamp_toggle", true, "");
    NSConfig.desertToggle = add("datapacks.desert_toggle", true, "");
    NSConfig.badlandsToggle = add("datapacks.badlands_toggle", true, "");
    NSConfig.mountainBiomesToggle = add("datapacks.mountain_biomes_toggle", true, "");
    NSConfig.savannaToggle = add("datapacks.savanna_toggle", true, "");
    NSConfig.darkForestToggle = add("datapacks.dark_forest_toggle", true, "");
    NSConfig.taigaToggle = add("datapacks.taiga_toggle", true, "");
    NSConfig.plainsToggle = add("datapacks.plains_toggle", true, "");
    NSConfig.windsweptHillsToggle = add("datapacks.windswept_hills_toggle", true, "");

    NSConfig.hasSugiForest = add("biome.has_sugi_forest", true, "");
    NSConfig.hasWindsweptSugiForest = add("biome.has_windswept_sugi_forest", true, "");
    NSConfig.hasBloomingSugiForest = add("biome.has_blooming_sugi_forest", true, "");
    NSConfig.hasLavenderFields = add("biome.has_lavender_fields", true, "");
    NSConfig.hasMarsh = add("biome.has_marsh", true, "");
    NSConfig.hasBambooWetlands = add("biome.has_bamboo_wetlands", true, "");
    NSConfig.hasWisteriaForest = add("biome.has_wisteria_forest", true, "");
    NSConfig.hasRedwoodForest = add("biome.has_redwood_forest", true, "");
    NSConfig.hasSnowyRedwoodForest = add("biome.has_snowy_redwood_forest", true, "");
    NSConfig.hasAspenForest = add("biome.has_aspen_forest", true, "");
    NSConfig.hasMapleWoodlands = add("biome.has_maple_woodlands", true, "");
    NSConfig.hasGoldenWilds = add("biome.has_golden_wilds", true, "");
    NSConfig.hasMarigoldMeadows = add("biome.has_marigold_meadows", true, "");
    NSConfig.hasFirForest = add("biome.has_fir_forest", true, "");
    NSConfig.hasSnowyFirForest = add("biome.has_snowy_fir_forest", true, "");
    NSConfig.hasCypressFields = add("biome.has_cypress_fields", true, "");
    NSConfig.hasCedarThicket = add("biome.has_cedar_thicket", true, "");
    NSConfig.hasCarnationFields = add("biome.has_carnation_fields", true, "");
    NSConfig.hasStratifiedDesert = add("biome.has_stratified_desert", true, "");
    NSConfig.hasBloomingDunes = add("biome.has_blooming_dunes", true, "");
    NSConfig.hasLivelyDunes = add("biome.has_lively_dunes", true, "");
    NSConfig.hasDrylands = add("biome.has_drylands", true, "");
    NSConfig.hasWoodedDrylands = add("biome.has_wooded_drylands", true, "");
    NSConfig.hasXericPlains = add("biome.has_xeric_plains", true, "");
    NSConfig.hasWhiteCliffs = add("biome.has_white_cliffs", true, "");
    NSConfig.hasPrairie = add("biome.has_prairie", true, "");
    NSConfig.hasOakSavanna = add("biome.has_oak_savanna", true, "");
    NSConfig.hasHeatherFields = add("biome.has_heather_fields", true, "");
    NSConfig.hasTundra = add("biome.has_tundra", true, "");
    NSConfig.hasAlpineClearings = add("biome.has_alpine_clearings", true, "");
    NSConfig.hasAlpineHighlands = add("biome.has_alpine_highlands", true, "");
    NSConfig.hasConiferousCovert = add("biome.has_coniferous_covert", true, "");
    NSConfig.hasBorealTaiga = add("biome.has_boreal_taiga", true, "");
    NSConfig.hasTropicalShores = add("biome.has_tropical_shores", true, "");
    NSConfig.hasTropicalWoods = add("biome.has_tropical_woods", true, "");
    NSConfig.hasSparseTropicalWoods = add("biome.has_sparse_tropical_woods", true, "");
    NSConfig.hasTropicalBasin = add("biome.has_tropical_basin", true, "");
    NSConfig.hasAridSavanna = add("biome.has_arid_savanna", true, "");
    NSConfig.hasScorchedDunes = add("biome.has_scorched_dunes", true, "");
    NSConfig.hasFloweringShrubland = add("biome.has_flowering_shrubland", true, "");
    NSConfig.hasShrubland = add("biome.has_shrubland", true, "");
    NSConfig.hasAridHighlands = add("biome.has_arid_highlands", true, "");
    NSConfig.hasShrubbyHighlands = add("biome.has_shrubby_highlands", true, "");
    NSConfig.hasWoodyHighlands = add("biome.has_woody_highlands", true, "");
    NSConfig.hasRedPeaks = add("biome.has_red_peaks", true, "");
    NSConfig.hasDustySlopes = add("biome.has_dusty_slopes", true, "");
    NSConfig.hasSnowcappedRedPeaks = add("biome.has_snowcapped_red_peaks", true, "");
    NSConfig.hasSleetedSlopes = add("biome.has_sleeted_slopes", true, "");
    NSConfig.hasBloomingHighlands = add("biome.has_blooming_highlands", true, "");
    NSConfig.hasChaparral = add("biome.has_chaparral", true, "");
    NSConfig.hasFloralRidges = add("biome.has_floral_ridges", true, "");

    NSConfig.hasSandyRiver = add("biome.has_sandy_river", true, "");
    NSConfig.hasPinkSandyRiver = add("biome.has_pink_sandy_river", true, "");
    NSConfig.hasRedSandyRiver = add("biome.has_red_sandy_river", true, "");
    NSConfig.hasAridRiver = add("biome.has_arid_river", true, "");
    NSConfig.hasXericRiver = add("biome.has_xeric_river", true, "");
    NSConfig.hasTundraRiver = add("biome.has_tundra_river", true, "");
    NSConfig.hasLushRiver = add("biome.has_lush_river", true, "");
    NSConfig.hasSavannaRiver = add("biome.has_savanna_river", true, "");
    NSConfig.hasTaigaRiver = add("biome.has_taiga_river", true, "");
    NSConfig.hasAlpineRiver = add("biome.has_alpine_river", true, "");
    NSConfig.hasPrairieRiver = add("biome.has_prairie_river", true, "");
    NSConfig.hasAutumnalRiver = add("biome.has_autumnal_river", true, "");
    NSConfig.hasBirchRiver = add("biome.has_birch_river", true, "");
    NSConfig.hasDunesRiver = add("biome.has_dunes_river", true, "");

    NSConfig.hasColdBeach = add("biome.has_cold_beach", true, "");
    NSConfig.hasLukewarmBeach = add("biome.has_lukewarm_beach", true, "");
    NSConfig.hasRedBeach = add("biome.has_red_beach", true, "");

  }
}
