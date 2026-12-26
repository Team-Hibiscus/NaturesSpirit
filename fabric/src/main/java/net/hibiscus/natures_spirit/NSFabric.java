package net.hibiscus.natures_spirit;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.registry.DynamicRegistries;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityType;
import net.fabricmc.fabric.api.object.builder.v1.trade.TradeOfferHelper;
import net.fabricmc.fabric.api.registry.CompostingChanceRegistry;
import net.fabricmc.fabric.api.registry.FuelRegistry;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.ResourcePackActivationType;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.hibiscus.natures_spirit.blocks.block_entities.PizzaToppingVariant;
import net.hibiscus.natures_spirit.events.NSEvents;
import net.hibiscus.natures_spirit.registration.NSBiomes;
import net.hibiscus.natures_spirit.registration.NSBlocks;
import net.hibiscus.natures_spirit.registration.NSTags;
import net.hibiscus.natures_spirit.registration.NSVillagers;
import net.hibiscus.natures_spirit.registration.sets.tree_sets.FrostyTreeSet;
import net.hibiscus.natures_spirit.registration.sets.tree_sets.TreeSet;
import net.hibiscus.natures_spirit.registration.sets.tree_sets.VinesTreeSet;
import net.hibiscus.natures_spirit.registration.sets.tree_sets.WisteriaTreeSet;
import net.hibiscus.natures_spirit.registration.sets.wood_sets.AWoodSet;
import net.hibiscus.natures_spirit.util.NSCreativeTabs;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.animal.CatVariant;
import net.minecraft.world.entity.npc.VillagerType;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.level.block.entity.BlockEntityType;

import java.util.Optional;
import java.util.function.Supplier;

import static net.hibiscus.natures_spirit.NaturesSpirit.MOD_ID;
import static net.hibiscus.natures_spirit.registration.NSBlocks.PIZZA_TOPPING_VARIANT;

public class NSFabric implements ModInitializer {

  public static final Supplier<CatVariant> WISTERIA_CAT = () -> Registry.register(BuiltInRegistries.CAT_VARIANT, NaturesSpirit.id("cat_trans"), new CatVariant(NaturesSpirit.id("cat_trans")));
  public static final NSFabricConfig CONFIG = new NSFabricConfig(FabricLoader.getInstance().getConfigDir().resolve(MOD_ID + ".toml"));

  @Override
  public void onInitialize() {
    NaturesSpirit.registerBlockAliases(BuiltInRegistries.BLOCK::addAlias);
    NaturesSpirit.registerItemAliases(BuiltInRegistries.ITEM::addAlias);
    NaturesSpirit.init();
    CONFIG.load();
    packs();
    NaturesSpirit.commonWork();
    blockTypes();
    wandererTrades();
    datapackRegistries();
    creativeInventory();
    NSEvents.registerEvents();
    NSFabricItemGroups.registerItemGroup();

    // NeoForge Datamap Equivalents
    villagerBiomeType();
    furnaceFuel();
    compostable();
  }

  private void packs() {
    Optional<ModContainer> modContainer = FabricLoader.getInstance().getModContainer(MOD_ID);
    if (modContainer.isPresent()) {
      ResourceManagerHelper.registerBuiltinResourcePack(
          NaturesSpirit.id("modified_vanilla_trees"), modContainer.get(),
          Component.translatable("pack.natures_spirit.modified_vanilla_trees"),
          NSConfig.vanillaTreesToggle ? ResourcePackActivationType.DEFAULT_ENABLED : ResourcePackActivationType.NORMAL
      );
      ResourceManagerHelper.registerBuiltinResourcePack(
          NaturesSpirit.id("modified_flower_forest"), modContainer.get(),
          Component.translatable("pack.natures_spirit.modified_flower_forest"),
          NSConfig.flowerForestToggle ? ResourcePackActivationType.DEFAULT_ENABLED : ResourcePackActivationType.NORMAL
      );
      ResourceManagerHelper.registerBuiltinResourcePack(
          NaturesSpirit.id("modified_birch_forest"), modContainer.get(),
          Component.translatable("pack.natures_spirit.modified_birch_forest"),
          NSConfig.birchForestToggle ? ResourcePackActivationType.DEFAULT_ENABLED : ResourcePackActivationType.NORMAL
      );
      ResourceManagerHelper.registerBuiltinResourcePack(
          NaturesSpirit.id("modified_jungle"), modContainer.get(),
          Component.translatable("pack.natures_spirit.modified_jungle"),
          NSConfig.jungleToggle ? ResourcePackActivationType.DEFAULT_ENABLED : ResourcePackActivationType.NORMAL
      );
      ResourceManagerHelper.registerBuiltinResourcePack(
          NaturesSpirit.id("modified_swamp"), modContainer.get(),
          Component.translatable("pack.natures_spirit.modified_swamp"),
          NSConfig.swampToggle ? ResourcePackActivationType.DEFAULT_ENABLED : ResourcePackActivationType.NORMAL
      );
      ResourceManagerHelper.registerBuiltinResourcePack(
          NaturesSpirit.id("modified_badlands"), modContainer.get(),
          Component.translatable("pack.natures_spirit.modified_badlands"),
          NSConfig.badlandsToggle ? ResourcePackActivationType.DEFAULT_ENABLED : ResourcePackActivationType.NORMAL
      );
      ResourceManagerHelper.registerBuiltinResourcePack(
          NaturesSpirit.id("modified_mountain_biomes"), modContainer.get(),
          Component.translatable("pack.natures_spirit.modified_mountain_biomes"),
          NSConfig.mountainBiomesToggle ? ResourcePackActivationType.DEFAULT_ENABLED : ResourcePackActivationType.NORMAL
      );
      ResourceManagerHelper.registerBuiltinResourcePack(
          NaturesSpirit.id("modified_taiga"), modContainer.get(),
          Component.translatable("pack.natures_spirit.modified_taiga"),
          NSConfig.taigaToggle ? ResourcePackActivationType.DEFAULT_ENABLED : ResourcePackActivationType.NORMAL
      );
      ResourceManagerHelper.registerBuiltinResourcePack(
          NaturesSpirit.id("modified_desert"), modContainer.get(),
          Component.translatable("pack.natures_spirit.modified_desert"),
          NSConfig.desertToggle ? ResourcePackActivationType.DEFAULT_ENABLED : ResourcePackActivationType.NORMAL
      );
      ResourceManagerHelper.registerBuiltinResourcePack(
          NaturesSpirit.id("modified_plains"), modContainer.get(),
          Component.translatable("pack.natures_spirit.modified_plains"),
          NSConfig.plainsToggle ? ResourcePackActivationType.DEFAULT_ENABLED : ResourcePackActivationType.NORMAL
      );
      ResourceManagerHelper.registerBuiltinResourcePack(
          NaturesSpirit.id("modified_savannas"), modContainer.get(),
          Component.translatable("pack.natures_spirit.modified_savannas"),
          NSConfig.savannaToggle ? ResourcePackActivationType.DEFAULT_ENABLED : ResourcePackActivationType.NORMAL
      );
      ResourceManagerHelper.registerBuiltinResourcePack(
          NaturesSpirit.id("modified_dark_forest"), modContainer.get(),
          Component.translatable("pack.natures_spirit.modified_dark_forest"),
          NSConfig.darkForestToggle ? ResourcePackActivationType.DEFAULT_ENABLED : ResourcePackActivationType.NORMAL
      );
      ResourceManagerHelper.registerBuiltinResourcePack(
          NaturesSpirit.id("modified_windswept_hills"), modContainer.get(),
          Component.translatable("pack.natures_spirit.modified_windswept_hills"),
          NSConfig.windsweptHillsToggle ? ResourcePackActivationType.DEFAULT_ENABLED : ResourcePackActivationType.NORMAL
      );


      ResourceManagerHelper.registerBuiltinResourcePack(
          NaturesSpirit.id("plank_consistency"), modContainer.get(),
          Component.translatable("pack.natures_spirit.plank_consistency"),
          ResourcePackActivationType.NORMAL
      );

      ResourceManagerHelper.registerBuiltinResourcePack(
          NaturesSpirit.id("emissive_ores_compatibility"), modContainer.get(),
          Component.translatable("pack.natures_spirit.emissive_ores_compatibility"),
          ResourcePackActivationType.NORMAL
      );

      ResourceManagerHelper.registerBuiltinResourcePack(
          NaturesSpirit.id("ns_retexture"), modContainer.get(),
          Component.translatable("pack.natures_spirit.ns_retexture"),
          ResourcePackActivationType.NORMAL
      );
    }
  }

  private void creativeInventory() {
    ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.BUILDING_BLOCKS).register(entries -> {
      NSCreativeTabs.buildingBlocks(entries::addAfter);
    });
    ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.NATURAL_BLOCKS).register(entries -> {
      NSCreativeTabs.naturalBlocks(entries::addAfter);
    });
    ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS).register(entries -> {
      NSCreativeTabs.functionalBlocks(entries::addAfter);
    });
    ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(entries -> {
      NSCreativeTabs.toolsAndUtilities(entries::addAfter);
    });
    ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.COLORED_BLOCKS).register(entries -> {
      NSCreativeTabs.coloredBlocks(entries::addAfter);
    });
    ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.INGREDIENTS).register(entries -> {
      NSCreativeTabs.ingredients(entries::addAfter);
    });
    ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.COMBAT).register(entries -> {
      NSCreativeTabs.combat(entries::addAfter);
    });
    ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.FOOD_AND_DRINKS).register(entries -> {
      NSCreativeTabs.foodAndDrinks(entries::addAfter);
    });
  }

  private void wandererTrades() {
    TradeOfferHelper.registerWanderingTraderOffers(1,
        factories -> NaturesSpirit.wanderingTrader()
    );
  }

  private void blockTypes() {
    FabricBlockEntityType signEntity = BlockEntityType.SIGN;
    FabricBlockEntityType hangingSignEntity = BlockEntityType.HANGING_SIGN;
    for (AWoodSet woodSet: NSBlocks.getWoodSets()) {
      signEntity.addSupportedBlock(woodSet.getSign().get());
      signEntity.addSupportedBlock(woodSet.getWallSign().get());
      hangingSignEntity.addSupportedBlock(woodSet.getHangingSign().get());
      hangingSignEntity.addSupportedBlock(woodSet.getHangingWallSign().get());
    }
    signEntity.addSupportedBlock(NSBlocks.PAPER_SIGN.get());
    signEntity.addSupportedBlock(NSBlocks.PAPER_WALL_SIGN.get());
    hangingSignEntity.addSupportedBlock(NSBlocks.PAPER_HANGING_SIGN.get());
    hangingSignEntity.addSupportedBlock(NSBlocks.PAPER_WALL_HANGING_SIGN.get());
  }

  private void datapackRegistries() {
    DynamicRegistries.registerSynced(PIZZA_TOPPING_VARIANT, PizzaToppingVariant.CODEC);
  }

  private void compostable() {
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.RED_MOSS_BLOCK.get(), 0.65F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.RED_MOSS_CARPET.get(), 0.3F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.LOTUS_FLOWER_ITEM.get(), 0.65F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.LOTUS_STEM.get(), 0.2F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.AZOLLA_ITEM.get(), 0.3F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.HELVOLA_FLOWER_ITEM.get(), 0.3F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.HELVOLA_PAD_ITEM.get(), 0.3F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.DESERT_TURNIP.get(), 0.3F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.DESERT_TURNIP_BLOCK.get(), 0.65F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.DESERT_TURNIP_ROOT_BLOCK.get(), 0.5F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.WHOLE_PIZZA.get(), 1.0F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.THREE_QUARTERS_PIZZA.get(), .85F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.HALF_PIZZA.get(), .5F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.QUARTER_PIZZA.get(), .35F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.AUREATE_SUCCULENT_ITEM.get(), .65F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.DROWSY_SUCCULENT_ITEM.get(), .65F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.FOAMY_SUCCULENT_ITEM.get(), .65F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.SAGE_SUCCULENT_ITEM.get(), .65F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.IMPERIAL_SUCCULENT_ITEM.get(), .65F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.ORNATE_SUCCULENT_ITEM.get(), .65F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.REGAL_SUCCULENT_ITEM.get(), .65F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.COCONUT_THATCH.get(), 0.65F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.COCONUT_THATCH_CARPET.get(), 0.1F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.COCONUT_THATCH_STAIRS.get(), 0.5F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.COCONUT_THATCH_SLAB.get(), 0.3F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.XERIC_THATCH.get(), 0.65F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.XERIC_THATCH_CARPET.get(), 0.1F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.XERIC_THATCH_STAIRS.get(), 0.5F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.XERIC_THATCH_SLAB.get(), 0.3F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.EVERGREEN_THATCH.get(), 0.65F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.EVERGREEN_THATCH_CARPET.get(), 0.1F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.EVERGREEN_THATCH_STAIRS.get(), 0.5F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.EVERGREEN_THATCH_SLAB.get(), 0.3F);

    for (TreeSet treeSet: NSBlocks.getTreeSets()) {
      CompostingChanceRegistry.INSTANCE.add(treeSet.getSapling().get(), .3F);
      CompostingChanceRegistry.INSTANCE.add(treeSet.getLeaves().get(), .3F);
      if (treeSet instanceof VinesTreeSet vinesTreeSet) {
        CompostingChanceRegistry.INSTANCE.add(vinesTreeSet.getVines().get(), .3F);
        if (vinesTreeSet instanceof WisteriaTreeSet wisteriaTreeSet) {
          CompostingChanceRegistry.INSTANCE.add(wisteriaTreeSet.getPartLeaves().get(), .3F);
        }
      }
      if (treeSet instanceof FrostyTreeSet frostyTreeSet) {
        CompostingChanceRegistry.INSTANCE.add(frostyTreeSet.getFrostyLeaves().get(), .3F);
      }
    }

    CompostingChanceRegistry.INSTANCE.add(NSBlocks.LAVENDER.getFlowerBlock().get(), .4F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.BLEEDING_HEART.getFlowerBlock().get(), .4F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.BLUE_BULBS.getFlowerBlock().get(), .4F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.CARNATION.getFlowerBlock().get(), .4F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.GARDENIA.getFlowerBlock().get(), .4F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.SNAPDRAGON.getFlowerBlock().get(), .4F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.FOXGLOVE.getFlowerBlock().get(), .4F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.BEGONIA.getFlowerBlock().get(), .4F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.MARIGOLD.getFlowerBlock().get(), .4F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.BLUEBELL.getFlowerBlock().get(), .4F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.TIGER_LILY.getFlowerBlock().get(), .4F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.PURPLE_WILDFLOWER.getFlowerBlock().get(), .4F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.YELLOW_WILDFLOWER.getFlowerBlock().get(), .4F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.RED_HEATHER.getFlowerBlock().get(), .4F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.WHITE_HEATHER.getFlowerBlock().get(), .4F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.PURPLE_HEATHER.getFlowerBlock().get(), .4F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.ANEMONE.getFlowerBlock().get(), .3F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.DWARF_BLOSSOMS.getFlowerBlock().get(), .3F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.PROTEA.getFlowerBlock().get(), .3F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.HIBISCUS.getFlowerBlock().get(), .3F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.BLUE_IRIS.getFlowerBlock().get(), .3F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.BLACK_IRIS.getFlowerBlock().get(), .3F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.RUBY_BLOSSOMS.getFlowerBlock().get(), .4F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.SILVERBUSH.getFlowerBlock().get(), .4F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.CATTAIL.get(), .4F);

    CompostingChanceRegistry.INSTANCE.add(NSBlocks.TALL_FRIGID_GRASS.get(), .3F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.FRIGID_GRASS.get(), .3F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.TALL_SCORCHED_GRASS.get(), .3F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.SCORCHED_GRASS.get(), .3F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.TALL_BEACH_GRASS.get(), .3F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.BEACH_GRASS.get(), .3F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.TALL_SEDGE_GRASS.get(), .3F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.SEDGE_GRASS.get(), .3F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.LARGE_FLAXEN_FERN.get(), .3F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.FLAXEN_FERN.get(), .3F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.TALL_OAT_GRASS.get(), .3F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.OAT_GRASS.get(), .3F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.LARGE_LUSH_FERN.get(), .3F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.LUSH_FERN.get(), .3F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.TALL_MELIC_GRASS.get(), .3F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.MELIC_GRASS.get(), .3F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.GREEN_BEARBERRIES.get(), .3F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.RED_BEARBERRIES.get(), .3F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.PURPLE_BEARBERRIES.get(), .3F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.GREEN_BITTER_SPROUTS.get(), .3F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.RED_BITTER_SPROUTS.get(), .3F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.PURPLE_BITTER_SPROUTS.get(), .3F);

    CompostingChanceRegistry.INSTANCE.add(NSBlocks.OLIVES.get(), .3F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.OLIVE_BRANCH.get(), .5F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.COCONUT_BLOCK.get(), .2F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.COCONUT_SHELL.get(), .1F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.COCONUT_HALF.get(), .1F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.SHIITAKE_MUSHROOM.get(), .1F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.GRAY_POLYPORE.get(), .1F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.ALLUAUDIA.get(), .2F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.ALLUAUDIA_BUNDLE.get(), .2F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.STRIPPED_ALLUAUDIA.get(), .2F);
    CompostingChanceRegistry.INSTANCE.add(NSBlocks.STRIPPED_ALLUAUDIA_BUNDLE.get(), .2F);

  }

  private void furnaceFuel() {
    FuelRegistry.INSTANCE.add(NSTags.Items.MOSAICS, 300);
    FuelRegistry.INSTANCE.add(NSTags.Items.MOSAIC_STAIRS, 300);
    FuelRegistry.INSTANCE.add(NSTags.Items.MOSAIC_SLABS, 150);
  }

  private void villagerBiomeType() {
    VillagerType.BY_BIOME.put(NSBiomes.WISTERIA_FOREST, NSVillagers.WISTERIA.get());
    VillagerType.BY_BIOME.put(NSBiomes.CYPRESS_FIELDS, NSVillagers.CYPRESS.get());
    VillagerType.BY_BIOME.put(NSBiomes.CARNATION_FIELDS, NSVillagers.CYPRESS.get());
    VillagerType.BY_BIOME.put(NSBiomes.LAVENDER_FIELDS, NSVillagers.CYPRESS.get());
    VillagerType.BY_BIOME.put(NSBiomes.STRATIFIED_DESERT, NSVillagers.ADOBE.get());
    VillagerType.BY_BIOME.put(NSBiomes.LIVELY_DUNES, NSVillagers.ADOBE.get());
    VillagerType.BY_BIOME.put(NSBiomes.BLOOMING_DUNES, NSVillagers.ADOBE.get());
    VillagerType.BY_BIOME.put(NSBiomes.DRYLANDS, VillagerType.DESERT);
    VillagerType.BY_BIOME.put(NSBiomes.WOODED_DRYLANDS, VillagerType.DESERT);
    VillagerType.BY_BIOME.put(NSBiomes.TROPICAL_SHORES, NSVillagers.COCONUT.get());
  }
}
