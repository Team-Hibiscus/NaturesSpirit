package net.hibiscus.natures_spirit;

import net.hibiscus.natures_spirit.compat.lithostitched.LithostitchedSetup;
import net.hibiscus.natures_spirit.registration.*;
import net.hibiscus.natures_spirit.registration.sets.wood_sets.*;
import net.hibiscus.natures_spirit.util.NSBlockItemHolder;
import net.hibiscus.natures_spirit.util.NSColors;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.npc.VillagerTrades;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LeavesBlock;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.function.BiConsumer;

import static net.hibiscus.natures_spirit.platform.Services.registry;
import static net.hibiscus.natures_spirit.platform.services.IRegistryHelper.LEAVES;

public class NaturesSpirit {

  public static final String MOD_ID = "natures_spirit";
  public static final String MOD_NAME = "Nature's Spirit";
  public static final Logger LOG = LoggerFactory.getLogger(MOD_NAME);


  public static void init() {
    NSColors.init();
    NSBlocks.init();
    NSCriteria.init();
    NSDataComponents.init();
    NSEntityTypes.init();
    NSParticleTypes.init();
    NSSounds.init();
    NSStatTypes.init();
    NSVillagers.init();
    NSWorldGen.init();
  }

  private static void registerBlockItemAliases(BiConsumer<ResourceLocation, ResourceLocation> consumer) {
//    consumer.accept(NaturesSpirit.id("wisteria_door"), NaturesSpirit.id("elm_door"));
  }
  public static void registerBlockAliases(BiConsumer<ResourceLocation, ResourceLocation> consumer) {
    registerBlockItemAliases(consumer);
//    consumer.accept(NaturesSpirit.id("wisteria_door"), NaturesSpirit.id("fir_door"));
  }
  public static void registerItemAliases(BiConsumer<ResourceLocation, ResourceLocation> consumer) {
    registerBlockItemAliases(consumer);
//    consumer.accept(NaturesSpirit.id("wisteria_door"), NaturesSpirit.id("fir_door"));
  }

  public static void commonWork() {

    LithostitchedSetup.registerLithostitchedBiomes();

    HashMap<Block, Block> strippables = new HashMap<>(AxeItem.STRIPPABLES);
    strippables.put(NSBlocks.REDWOOD_WOOD_SET.getLog().get(), NSBlocks.REDWOOD_WOOD_SET.getStrippedLog().get());
    strippables.put(NSBlocks.SUGI_WOOD_SET.getLog().get(), NSBlocks.SUGI_WOOD_SET.getStrippedLog().get());
    strippables.put(NSBlocks.WISTERIA_WOOD_SET.getLog().get(), NSBlocks.WISTERIA_WOOD_SET.getStrippedLog().get());
    strippables.put(NSBlocks.FIR_WOOD_SET.getLog().get(), NSBlocks.FIR_WOOD_SET.getStrippedLog().get());
    strippables.put(NSBlocks.WILLOW_WOOD_SET.getLog().get(), NSBlocks.WILLOW_WOOD_SET.getStrippedLog().get());
    strippables.put(NSBlocks.ASPEN_WOOD_SET.getLog().get(), NSBlocks.ASPEN_WOOD_SET.getStrippedLog().get());
    strippables.put(NSBlocks.MAPLE_WOOD_SET.getLog().get(), NSBlocks.MAPLE_WOOD_SET.getStrippedLog().get());
    strippables.put(NSBlocks.CYPRESS_WOOD_SET.getLog().get(), NSBlocks.CYPRESS_WOOD_SET.getStrippedLog().get());
    strippables.put(NSBlocks.OLIVE_WOOD_SET.getLog().get(), NSBlocks.OLIVE_WOOD_SET.getStrippedLog().get());
    strippables.put(NSBlocks.GHAF_WOOD_SET.getLog().get(), NSBlocks.GHAF_WOOD_SET.getStrippedLog().get());
    strippables.put(NSBlocks.PALO_VERDE_WOOD_SET.getLog().get(), NSBlocks.PALO_VERDE_WOOD_SET.getStrippedLog().get());
    strippables.put(NSBlocks.CEDAR_WOOD_SET.getLog().get(), NSBlocks.CEDAR_WOOD_SET.getStrippedLog().get());
    strippables.put(NSBlocks.COCONUT_WOOD_SET.getLog().get(), NSBlocks.COCONUT_WOOD_SET.getStrippedLog().get());
    strippables.put(NSBlocks.LARCH_WOOD_SET.getLog().get(), NSBlocks.LARCH_WOOD_SET.getStrippedLog().get());
    strippables.put(NSBlocks.MAHOGANY_WOOD_SET.getLog().get(), NSBlocks.MAHOGANY_WOOD_SET.getStrippedLog().get());
    strippables.put(NSBlocks.SAXAUL_WOOD_SET.getLog().get(), NSBlocks.SAXAUL_WOOD_SET.getStrippedLog().get());
    strippables.put(NSBlocks.REDWOOD_WOOD_SET.getWood().get(), NSBlocks.REDWOOD_WOOD_SET.getStrippedWood().get());
    strippables.put(NSBlocks.SUGI_WOOD_SET.getWood().get(), NSBlocks.SUGI_WOOD_SET.getStrippedWood().get());
    strippables.put(NSBlocks.WISTERIA_WOOD_SET.getWood().get(), NSBlocks.WISTERIA_WOOD_SET.getStrippedWood().get());
    strippables.put(NSBlocks.FIR_WOOD_SET.getWood().get(), NSBlocks.FIR_WOOD_SET.getStrippedWood().get());
    strippables.put(NSBlocks.WILLOW_WOOD_SET.getWood().get(), NSBlocks.WILLOW_WOOD_SET.getStrippedWood().get());
    strippables.put(NSBlocks.ASPEN_WOOD_SET.getWood().get(), NSBlocks.ASPEN_WOOD_SET.getStrippedWood().get());
    strippables.put(NSBlocks.MAPLE_WOOD_SET.getWood().get(), NSBlocks.MAPLE_WOOD_SET.getStrippedWood().get());
    strippables.put(NSBlocks.CYPRESS_WOOD_SET.getWood().get(), NSBlocks.CYPRESS_WOOD_SET.getStrippedWood().get());
    strippables.put(NSBlocks.OLIVE_WOOD_SET.getWood().get(), NSBlocks.OLIVE_WOOD_SET.getStrippedWood().get());
    strippables.put(NSBlocks.GHAF_WOOD_SET.getWood().get(), NSBlocks.GHAF_WOOD_SET.getStrippedWood().get());
    strippables.put(NSBlocks.PALO_VERDE_WOOD_SET.getWood().get(), NSBlocks.PALO_VERDE_WOOD_SET.getStrippedWood().get());
    strippables.put(NSBlocks.CEDAR_WOOD_SET.getWood().get(), NSBlocks.CEDAR_WOOD_SET.getStrippedWood().get());
    strippables.put(NSBlocks.COCONUT_WOOD_SET.getWood().get(), NSBlocks.COCONUT_WOOD_SET.getStrippedWood().get());
    strippables.put(NSBlocks.LARCH_WOOD_SET.getWood().get(), NSBlocks.LARCH_WOOD_SET.getStrippedWood().get());
    strippables.put(NSBlocks.MAHOGANY_WOOD_SET.getWood().get(), NSBlocks.MAHOGANY_WOOD_SET.getStrippedWood().get());
    strippables.put(NSBlocks.SAXAUL_WOOD_SET.getWood().get(), NSBlocks.SAXAUL_WOOD_SET.getStrippedWood().get());
    strippables.put(NSBlocks.ALLUAUDIA_BUNDLE.get(), NSBlocks.STRIPPED_ALLUAUDIA_BUNDLE.get());
    strippables.put(NSBlocks.JOSHUA_WOOD_SET.getBundle().get(), NSBlocks.JOSHUA_WOOD_SET.getStrippedBundle().get());
    AxeItem.STRIPPABLES = strippables;

    registry().registerFlammableBlock(NSBlocks.OLIVE_BRANCH.get(), 5, 20);

    registry().registerFlammableBlock(NSBlocks.COCONUT_THATCH.get(), 5, 20);
    registry().registerFlammableBlock(NSBlocks.COCONUT_THATCH_STAIRS.get(), 5, 20);
    registry().registerFlammableBlock(NSBlocks.COCONUT_THATCH_SLAB.get(), 5, 20);
    registry().registerFlammableBlock(NSBlocks.COCONUT_THATCH_CARPET.get(), 5, 20);

    registry().registerFlammableBlock(NSBlocks.XERIC_THATCH.get(), 5, 20);
    registry().registerFlammableBlock(NSBlocks.XERIC_THATCH_STAIRS.get(), 5, 20);
    registry().registerFlammableBlock(NSBlocks.XERIC_THATCH_SLAB.get(), 5, 20);
    registry().registerFlammableBlock(NSBlocks.XERIC_THATCH_CARPET.get(), 5, 20);

    registry().registerFlammableBlock(NSBlocks.EVERGREEN_THATCH.get(), 5, 20);
    registry().registerFlammableBlock(NSBlocks.EVERGREEN_THATCH_STAIRS.get(), 5, 20);
    registry().registerFlammableBlock(NSBlocks.EVERGREEN_THATCH_SLAB.get(), 5, 20);
    registry().registerFlammableBlock(NSBlocks.EVERGREEN_THATCH_CARPET.get(), 5, 20);

    for(NSBlockItemHolder<? extends LeavesBlock> block: LEAVES) {
      registry().registerFlammableBlock(block.get(), 60, 30);
    }

    registry().registerFlammableBlock(NSBlocks.ALLUAUDIA.get(), 5, 5);
    registry().registerFlammableBlock(NSBlocks.ALLUAUDIA_BUNDLE.get(), 5, 5);
    registry().registerFlammableBlock(NSBlocks.STRIPPED_ALLUAUDIA.get(), 5, 5);
    registry().registerFlammableBlock(NSBlocks.STRIPPED_ALLUAUDIA_BUNDLE.get(), 5, 5);

    for (AWoodSet woodSet: NSBlocks.getWoodSets()) {
      registry().registerFlammableBlock(woodSet.getPlanks().get(), 5, 20);
      registry().registerFlammableBlock(woodSet.getStairs().get(), 5, 20);
      registry().registerFlammableBlock(woodSet.getSlab().get(), 5, 20);
      registry().registerFlammableBlock(woodSet.getFence().get(), 5, 20);
      registry().registerFlammableBlock(woodSet.getFenceGate().get(), 5, 20);

      if (woodSet instanceof Mosaic mosaic) {
        registry().registerFlammableBlock(mosaic.getMosaic().get(), 5, 20);
        registry().registerFlammableBlock(mosaic.getMosaicStairs().get(), 5, 20);
        registry().registerFlammableBlock(mosaic.getMosaicSlab().get(), 5, 20);
      }

      if (woodSet instanceof JoshuaWoodSet joshuaWoodSet) {
        registry().registerFlammableBlock(joshuaWoodSet.getBundle().get(), 5, 5);
        registry().registerFlammableBlock(joshuaWoodSet.getStrippedBundle().get(), 5, 5);
        registry().registerFlammableBlock(joshuaWoodSet.getJoshuaLog().get(), 5, 5);
        registry().registerFlammableBlock(joshuaWoodSet.getStrippedJoshuaLog().get(), 5, 5);
      }

      if (woodSet instanceof ALogWoodSet logWoodSet) {
        registry().registerFlammableBlock(logWoodSet.getLog().get(), 5, 5);
        registry().registerFlammableBlock(logWoodSet.getStrippedLog().get(), 5, 5);

        if (woodSet instanceof BarkWoodSet barkWoodSet) {
          registry().registerFlammableBlock(barkWoodSet.getWood().get(), 5, 5);
          registry().registerFlammableBlock(barkWoodSet.getStrippedWood().get(), 5, 5);
        }
      }
    }
  }

  public static List<VillagerTrades.ItemListing> wanderingTrader() {
    List<VillagerTrades.ItemListing> trades = new ArrayList<>();
    trades.add(new VillagerTrades.ItemsForEmeralds(new ItemStack(NSBlocks.RED_MOSS_BLOCK.get()), 1, 2,  5, 1, 0.5F));
    trades.add(new VillagerTrades.ItemsForEmeralds(new ItemStack(NSBlocks.HIBISCUS.getFlowerBlock().get()), 1, 2,  12, 1, 0.5F));
    trades.add(new VillagerTrades.ItemsForEmeralds(new ItemStack(NSBlocks.BLUE_IRIS.getFlowerBlock().get()), 1, 2,  12, 1, 0.5F));
    trades.add(new VillagerTrades.ItemsForEmeralds(new ItemStack(NSBlocks.BLACK_IRIS.getFlowerBlock().get()), 1, 2,  12, 1, 0.5F));
    trades.add(new VillagerTrades.ItemsForEmeralds(new ItemStack(NSBlocks.ANEMONE.getFlowerBlock().get()), 1, 2,  12, 1, 0.5F));
    trades.add(new VillagerTrades.ItemsForEmeralds(new ItemStack(NSBlocks.LOTUS_FLOWER_ITEM.get()), 1, 2,  12, 1, 0.5F));
    trades.add(new VillagerTrades.ItemsForEmeralds(new ItemStack(NSBlocks.REDWOOD_TREE_SET.getSapling().get()), 5, 5,  8, 1, 0.5F));
    trades.add(new VillagerTrades.ItemsForEmeralds(new ItemStack(NSBlocks.SUGI_TREE_SET.getSapling().get()), 5, 5,  8, 1, 0.5F));
    trades.add(new VillagerTrades.ItemsForEmeralds(new ItemStack(NSBlocks.PURPLE_WISTERIA_TREE_SET.getSapling().get()), 5, 5,  8, 1, 0.5F));
    trades.add(new VillagerTrades.ItemsForEmeralds(new ItemStack(NSBlocks.WHITE_WISTERIA_TREE_SET.getSapling().get()), 5, 5,  8, 1, 0.5F));
    trades.add(new VillagerTrades.ItemsForEmeralds(new ItemStack(NSBlocks.BLUE_WISTERIA_TREE_SET.getSapling().get()), 5, 5,  8, 1, 0.5F));
    trades.add(new VillagerTrades.ItemsForEmeralds(new ItemStack(NSBlocks.PINK_WISTERIA_TREE_SET.getSapling().get()), 5, 5,  8, 1, 0.5F));
    trades.add(new VillagerTrades.ItemsForEmeralds(new ItemStack(NSBlocks.FIR_TREE_SET.getSapling().get()), 5, 5,  8, 1, 0.5F));
    trades.add(new VillagerTrades.ItemsForEmeralds(new ItemStack(NSBlocks.WILLOW_TREE_SET.getSapling().get()), 5, 5,  8, 1, 0.5F));
    trades.add(new VillagerTrades.ItemsForEmeralds(new ItemStack(NSBlocks.ASPEN_TREE_SET.getSapling().get()), 5, 5,  8, 1, 0.5F));
    trades.add(new VillagerTrades.ItemsForEmeralds(new ItemStack(NSBlocks.RED_MAPLE_TREE_SET.getSapling().get()), 5, 5,  8, 1, 0.5F));
    trades.add(new VillagerTrades.ItemsForEmeralds(new ItemStack(NSBlocks.ORANGE_MAPLE_TREE_SET.getSapling().get()), 5, 5,  8, 1, 0.5F));
    trades.add(new VillagerTrades.ItemsForEmeralds(new ItemStack(NSBlocks.YELLOW_MAPLE_TREE_SET.getSapling().get()), 5, 5,  8, 1, 0.5F));
    trades.add(new VillagerTrades.ItemsForEmeralds(new ItemStack(NSBlocks.CYPRESS_TREE_SET.getSapling().get()), 5, 5,  8, 1, 0.5F));
    trades.add(new VillagerTrades.ItemsForEmeralds(new ItemStack(NSBlocks.OLIVE_TREE_SET.getSapling().get()), 5, 5,  8, 1, 0.5F));
    trades.add(new VillagerTrades.ItemsForEmeralds(new ItemStack(NSBlocks.JOSHUA_TREE_SET.getSapling().get()), 5, 5,  8, 1, 0.5F));
    trades.add(new VillagerTrades.ItemsForEmeralds(new ItemStack(NSBlocks.GHAF_TREE_SET.getSapling().get()), 5, 5,  8, 1, 0.5F));
    trades.add(new VillagerTrades.ItemsForEmeralds(new ItemStack(NSBlocks.PALO_VERDE_TREE_SET.getSapling().get()), 5, 5,  8, 1, 0.5F));
    trades.add(new VillagerTrades.ItemsForEmeralds(new ItemStack(NSBlocks.CEDAR_TREE_SET.getSapling().get()), 5, 5,  8, 1, 0.5F));
    trades.add(new VillagerTrades.ItemsForEmeralds(new ItemStack(NSBlocks.LARCH_TREE_SET.getSapling().get()), 5, 5,  8, 1, 0.5F));
    trades.add(new VillagerTrades.ItemsForEmeralds(new ItemStack(NSBlocks.MAHOGANY_TREE_SET.getSapling().get()), 5, 5,  8, 1, 0.5F));
    trades.add(new VillagerTrades.ItemsForEmeralds(new ItemStack(NSBlocks.SAXAUL_TREE_SET.getSapling().get()), 5, 5,  8, 1, 0.5F));
    return trades;
  }

  public static ResourceLocation id(String id) {
    return ResourceLocation.fromNamespaceAndPath(MOD_ID, id);
  }
  public static <T> ResourceKey<T> key(ResourceKey<Registry<T>> registry, String name) {
    return ResourceKey.create(registry, id(name));
  }
}
