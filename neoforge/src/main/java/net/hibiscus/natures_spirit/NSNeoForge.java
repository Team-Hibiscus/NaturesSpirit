package net.hibiscus.natures_spirit;


import net.hibiscus.natures_spirit.blocks.block_entities.PizzaToppingVariant;
import net.hibiscus.natures_spirit.platform.NeoForgeRegistryHelper;
import net.hibiscus.natures_spirit.registration.NSBlocks;
import net.hibiscus.natures_spirit.registration.sets.wood_sets.AWoodSet;
import net.hibiscus.natures_spirit.util.NSBlockHolder;
import net.hibiscus.natures_spirit.util.NSBlockItemHolder;
import net.hibiscus.natures_spirit.util.NSCreativeTabs;
import net.hibiscus.natures_spirit.util.NSNeoItemGroups;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraft.world.entity.animal.CatVariant;
import net.minecraft.world.entity.npc.VillagerTrades;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FlowerPotBlock;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModLoadingContext;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.event.AddPackFindersEvent;
import net.neoforged.neoforge.event.BlockEntityTypeAddBlocksEvent;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.village.WandererTradesEvent;
import net.neoforged.neoforge.registries.DataPackRegistryEvent;

import java.util.function.BiConsumer;
import java.util.function.Supplier;

import static net.hibiscus.natures_spirit.NaturesSpirit.MOD_ID;
import static net.hibiscus.natures_spirit.registration.NSBlocks.PIZZA_TOPPING_VARIANT;

@Mod(NaturesSpirit.MOD_ID)
public class NSNeoForge {

  public static final Supplier<CatVariant> WISTERIA_CAT = NeoForgeRegistryHelper.CAT_VARIANTS.register("cat_trans", () -> new CatVariant(NaturesSpirit.id("cat_trans")));

  public NSNeoForge(IEventBus eventBus) {
    NaturesSpirit.init();
    NaturesSpirit.registerBlockAliases(BuiltInRegistries.BLOCK::addAlias);
    NaturesSpirit.registerItemAliases(BuiltInRegistries.ITEM::addAlias);
    NeoForgeRegistryHelper.BLOCKS.register(eventBus);
    NeoForgeRegistryHelper.ITEMS.register(eventBus);
    NeoForgeRegistryHelper.BLOCK_ENTITIES.register(eventBus);
    NeoForgeRegistryHelper.ENTITIES.register(eventBus);
    NeoForgeRegistryHelper.CRITERIA.register(eventBus);
    NeoForgeRegistryHelper.DATA_COMPONENTS.register(eventBus);
    NSNeoItemGroups.CREATIVE_MODE_TABS.register(eventBus);
    NeoForgeRegistryHelper.PARTICLES.register(eventBus);
    NeoForgeRegistryHelper.SOUND_EVENTS.register(eventBus);
    NeoForgeRegistryHelper.CUSTOM_STATS.register(eventBus);
    NeoForgeRegistryHelper.VILLAGER_TYPES.register(eventBus);
    NeoForgeRegistryHelper.TRUNK_PLACERS.register(eventBus);
    NeoForgeRegistryHelper.TREE_DECORATORS.register(eventBus);
    NeoForgeRegistryHelper.FOLIAGE_PLACERS.register(eventBus);
    NeoForgeRegistryHelper.CARVERS.register(eventBus);
    NeoForgeRegistryHelper.FEATURES.register(eventBus);
    NeoForgeRegistryHelper.SURFACE_CONDITIONS.register(eventBus);
    NeoForgeRegistryHelper.CAT_VARIANTS.register(eventBus);
    ModLoadingContext.get().getActiveContainer().registerConfig(ModConfig.Type.COMMON, NSNeoConfig.SPEC);

    eventBus.addListener(NSNeoForge::addPackFinders);
    eventBus.addListener(NSNeoForge::commonSetup);
    eventBus.addListener(NSNeoForge::blockTypes);
    eventBus.addListener(NSNeoForge::creativeInventory);
    eventBus.addListener(NSNeoForge::datapackRegistries);
  }

  public static void creativeInventory(BuildCreativeModeTabContentsEvent event) {
    var consumer = getVanillaCreativeModeTabAdder(event);
    if (event.getTabKey().equals(CreativeModeTabs.BUILDING_BLOCKS)) {
      NSCreativeTabs.buildingBlocks(consumer);
    } else if (event.getTabKey().equals(CreativeModeTabs.NATURAL_BLOCKS)) {
      NSCreativeTabs.naturalBlocks(consumer);
    } else if (event.getTabKey().equals(CreativeModeTabs.FUNCTIONAL_BLOCKS)) {
      NSCreativeTabs.functionalBlocks(consumer);
    } else if (event.getTabKey().equals(CreativeModeTabs.TOOLS_AND_UTILITIES)) {
      NSCreativeTabs.toolsAndUtilities(consumer);
    } else if (event.getTabKey().equals(CreativeModeTabs.COLORED_BLOCKS)) {
      NSCreativeTabs.coloredBlocks(consumer);
    } else if (event.getTabKey().equals(CreativeModeTabs.INGREDIENTS)) {
      NSCreativeTabs.ingredients(consumer);
    } else if (event.getTabKey().equals(CreativeModeTabs.COMBAT)) {
      NSCreativeTabs.combat(consumer);
    } else if (event.getTabKey().equals(CreativeModeTabs.FOOD_AND_DRINKS)) {
      NSCreativeTabs.foodAndDrinks(consumer);
    }
  }

  private static BiConsumer<ItemLike, ItemLike> getVanillaCreativeModeTabAdder(BuildCreativeModeTabContentsEvent event) {
    return (a, b) -> event.insertAfter(
        a.asItem().getDefaultInstance(),
        b.asItem().getDefaultInstance(),
        CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS
    );
  }

  public static void datapackRegistries(DataPackRegistryEvent.NewRegistry event) {
    event.dataPackRegistry(PIZZA_TOPPING_VARIANT, PizzaToppingVariant.CODEC, PizzaToppingVariant.CODEC, builder -> builder.maxId(256).sync(true));
  }

  public static void blockTypes(BlockEntityTypeAddBlocksEvent event) {
    for (AWoodSet woodSet: NSBlocks.getWoodSets()) {
      event.modify(BlockEntityType.SIGN, woodSet.getSign().get());
      event.modify(BlockEntityType.HANGING_SIGN, woodSet.getHangingSign().get());
    }
    event.modify(BlockEntityType.SIGN, NSBlocks.PAPER_SIGN.get());
    event.modify(BlockEntityType.HANGING_SIGN, NSBlocks.PAPER_HANGING_SIGN.get());
  }

  private static void commonSetup(final FMLCommonSetupEvent event) {
    event.enqueueWork(() -> {
      NaturesSpirit.commonWork();

      for (NSBlockHolder<FlowerPotBlock> block : NeoForgeRegistryHelper.FLOWER_POTS) {
        ((FlowerPotBlock) Blocks.FLOWER_POT).addPlant(block.getId(), block);
      }
    });
  }

  public static void addPackFinders(AddPackFindersEvent event) {
    event.addPackFinders(ResourceLocation.fromNamespaceAndPath(MOD_ID, "resourcepacks/ns_retexture"), PackType.CLIENT_RESOURCES, Component.translatable("pack.natures_spirit.ns_retexture"), PackSource.FEATURE, false, Pack.Position.TOP);
    event.addPackFinders(ResourceLocation.fromNamespaceAndPath(MOD_ID, "resourcepacks/plank_consistency"), PackType.CLIENT_RESOURCES, Component.translatable("pack.natures_spirit.plank_consistency"), PackSource.FEATURE, false, Pack.Position.TOP);
    event.addPackFinders(ResourceLocation.fromNamespaceAndPath(MOD_ID, "resourcepacks/emissive_ores_compatibility"), PackType.CLIENT_RESOURCES, Component.translatable("pack.natures_spirit.emissive_ores_compatibility"), PackSource.FEATURE, false, Pack.Position.TOP);
    if (NSConfig.badlandsToggle) {
      event.addPackFinders(ResourceLocation.fromNamespaceAndPath(MOD_ID, "resourcepacks/modified_badlands"), PackType.SERVER_DATA, Component.translatable("pack.natures_spirit.modified_badlands"), PackSource.BUILT_IN, true, Pack.Position.TOP);
    }
    if (NSConfig.birchForestToggle) {
      event.addPackFinders(ResourceLocation.fromNamespaceAndPath(MOD_ID, "resourcepacks/modified_birch_forest"), PackType.SERVER_DATA, Component.translatable("pack.natures_spirit.modified_birch_forest"), PackSource.BUILT_IN, true, Pack.Position.TOP);
    }
    if (NSConfig.darkForestToggle) {
      event.addPackFinders(ResourceLocation.fromNamespaceAndPath(MOD_ID, "resourcepacks/modified_dark_forest"), PackType.SERVER_DATA, Component.translatable("pack.natures_spirit.modified_dark_forest"), PackSource.BUILT_IN, true, Pack.Position.TOP);
    }
    if (NSConfig.desertToggle) {
      event.addPackFinders(ResourceLocation.fromNamespaceAndPath(MOD_ID, "resourcepacks/modified_desert"), PackType.SERVER_DATA, Component.translatable("pack.natures_spirit.modified_desert"), PackSource.BUILT_IN, true, Pack.Position.TOP);
    }
    if (NSConfig.flowerForestToggle) {
      event.addPackFinders(ResourceLocation.fromNamespaceAndPath(MOD_ID, "resourcepacks/modified_flower_forest"), PackType.SERVER_DATA, Component.translatable("pack.natures_spirit.modified_flower_forest"), PackSource.BUILT_IN, true, Pack.Position.TOP);
    }
    if (NSConfig.jungleToggle) {
      event.addPackFinders(ResourceLocation.fromNamespaceAndPath(MOD_ID, "resourcepacks/modified_jungle"), PackType.SERVER_DATA, Component.translatable("pack.natures_spirit.modified_jungle"), PackSource.BUILT_IN, true, Pack.Position.TOP);
    }
    if (NSConfig.mountainBiomesToggle) {
      event.addPackFinders(ResourceLocation.fromNamespaceAndPath(MOD_ID, "resourcepacks/modified_mountain_biomes"), PackType.SERVER_DATA, Component.translatable("pack.natures_spirit.modified_mountain_biomes"), PackSource.BUILT_IN, true, Pack.Position.TOP);
    }
    if (NSConfig.savannaToggle) {
      event.addPackFinders(ResourceLocation.fromNamespaceAndPath(MOD_ID, "resourcepacks/modified_savannas"), PackType.SERVER_DATA, Component.translatable("pack.natures_spirit.modified_savannas"), PackSource.BUILT_IN, true, Pack.Position.TOP);
    }
    if (NSConfig.swampToggle) {
      event.addPackFinders(ResourceLocation.fromNamespaceAndPath(MOD_ID, "resourcepacks/modified_swamp"), PackType.SERVER_DATA, Component.translatable("pack.natures_spirit.modified_swamp"), PackSource.BUILT_IN, true, Pack.Position.TOP);
    }
    if (NSConfig.vanillaTreesToggle) {
      event.addPackFinders(ResourceLocation.fromNamespaceAndPath(MOD_ID, "resourcepacks/modified_vanilla_trees"), PackType.SERVER_DATA, Component.translatable("pack.natures_spirit.modified_vanilla_trees"), PackSource.BUILT_IN, false, Pack.Position.TOP);
    }
    if (NSConfig.windsweptHillsToggle) {
      event.addPackFinders(ResourceLocation.fromNamespaceAndPath(MOD_ID, "resourcepacks/modified_windswept_hills"), PackType.SERVER_DATA, Component.translatable("pack.natures_spirit.modified_windswept_hills"), PackSource.BUILT_IN, true, Pack.Position.TOP);
    }
    if (NSConfig.taigaToggle) {
      event.addPackFinders(ResourceLocation.fromNamespaceAndPath(MOD_ID, "resourcepacks/modified_taiga"), PackType.SERVER_DATA, Component.translatable("pack.natures_spirit.modified_taiga"), PackSource.BUILT_IN, true, Pack.Position.TOP);
    }
    if (NSConfig.plainsToggle) {
      event.addPackFinders(ResourceLocation.fromNamespaceAndPath(MOD_ID, "resourcepacks/modified_plains"), PackType.SERVER_DATA, Component.translatable("pack.natures_spirit.modified_plains"), PackSource.BUILT_IN, true, Pack.Position.TOP);
    }

  }

  @SubscribeEvent
  public void wandererTrades(WandererTradesEvent event) {
    for (VillagerTrades.ItemListing trade: NaturesSpirit.wanderingTrader()) {
      event.getGenericTrades().add(trade);
    }
  }


}
