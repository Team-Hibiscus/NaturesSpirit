package net.hibiscus.natures_spirit.util;

import net.hibiscus.natures_spirit.registration.NSBlocks;
import net.hibiscus.natures_spirit.registration.sets.wood_sets.*;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;

public class NSCreativeTabs {
  public static void buildingBlocks(BiConsumer<ItemLike, ItemLike> consumer) {
    ArrayList<ItemLike> wood = new ArrayList<>();
    wood.add(Items.BAMBOO_BUTTON);
    for (AWoodSet woodset : NSBlocks.getWoodSets()) {
      if (woodset instanceof ALogWoodSet logWoodSet) {
        wood.add(logWoodSet.getLog().get());

        if (logWoodSet instanceof BarkWoodSet barkWoodSet) {
          wood.addAll(List.of(barkWoodSet.getWood().get(), barkWoodSet.getStrippedLog().get(), barkWoodSet.getStrippedWood().get()));
        } else {
          wood.add(logWoodSet.getStrippedLog().get());
        }

      } else if (woodset instanceof JoshuaWoodSet joshuaWoodSet) {
        wood.addAll(List.of(joshuaWoodSet.getJoshuaLog().get(), joshuaWoodSet.getBundle().get(), joshuaWoodSet.getStrippedJoshuaLog().get(), joshuaWoodSet.getStrippedBundle().get()));
      }

      wood.add(woodset.getPlanks().get());

      if (woodset instanceof Mosaic mosaic) {
        wood.addAll(List.of(mosaic.getMosaic().get(), woodset.getStairs().get(), mosaic.getMosaicStairs().get(), woodset.getSlab().get(), mosaic.getMosaicSlab().get()));
      } else {
        wood.addAll(List.of(woodset.getStairs().get(), woodset.getSlab().get()));
      }

      wood.addAll(List.of(woodset.getFence().get(), woodset.getFenceGate().get(), woodset.getDoor().get(), woodset.getTrapDoor().get(), woodset.getPressurePlate().get(), woodset.getButton().get()));
    }
    addAllAfterFirst(consumer, wood);
    addAllAfterFirst(consumer, new ArrayList<>(List.of(Items.WARPED_BUTTON, NSBlocks.PAPER_BLOCK.get(), NSBlocks.PAPER_PANEL.get(), NSBlocks.PAPER_DOOR.get(), NSBlocks.PAPER_TRAPDOOR.get(), NSBlocks.FRAMED_PAPER_BLOCK.get(), NSBlocks.FRAMED_PAPER_PANEL.get(), NSBlocks.FRAMED_PAPER_DOOR.get(), NSBlocks.FRAMED_PAPER_TRAPDOOR.get(), NSBlocks.BLOOMING_PAPER_BLOCK.get(), NSBlocks.BLOOMING_PAPER_PANEL.get(), NSBlocks.BLOOMING_PAPER_DOOR.get(), NSBlocks.BLOOMING_PAPER_TRAPDOOR.get(), NSBlocks.XERIC_THATCH.get(), NSBlocks.XERIC_THATCH_STAIRS.get(), NSBlocks.XERIC_THATCH_SLAB.get(), NSBlocks.XERIC_THATCH_CARPET.get(), NSBlocks.COCONUT_THATCH.get(), NSBlocks.COCONUT_THATCH_STAIRS.get(), NSBlocks.COCONUT_THATCH_SLAB.get(), NSBlocks.COCONUT_THATCH_CARPET.get(), NSBlocks.EVERGREEN_THATCH.get(), NSBlocks.EVERGREEN_THATCH_STAIRS.get(), NSBlocks.EVERGREEN_THATCH_SLAB.get(), NSBlocks.EVERGREEN_THATCH_CARPET.get())));
    consumer.accept(Items.POLISHED_ANDESITE_SLAB, NSBlocks.TRAVERTINE.getBase().get().asItem());
    consumer.accept(NSBlocks.TRAVERTINE.getBase().get().asItem(), NSBlocks.TRAVERTINE.getBaseStairs().get().asItem());
    consumer.accept(NSBlocks.TRAVERTINE.getBaseStairs().get().asItem(), NSBlocks.TRAVERTINE.getBaseSlab().get().asItem());
    consumer.accept(NSBlocks.TRAVERTINE.getBaseSlab().get().asItem(), NSBlocks.TRAVERTINE.getCobbled().get().asItem());
    consumer.accept(NSBlocks.TRAVERTINE.getCobbled().get().asItem(), NSBlocks.TRAVERTINE.getCobbledStairs().get().asItem());
    consumer.accept(NSBlocks.TRAVERTINE.getCobbledStairs().get().asItem(), NSBlocks.TRAVERTINE.getCobbledSlab().get().asItem());
    consumer.accept(NSBlocks.TRAVERTINE.getCobbledSlab().get().asItem(), NSBlocks.TRAVERTINE.getCobbledWall().get().asItem());
    consumer.accept(NSBlocks.TRAVERTINE.getCobbledWall().get().asItem(), NSBlocks.TRAVERTINE.getMossyCobbled().get().asItem());
    consumer.accept(NSBlocks.TRAVERTINE.getMossyCobbled().get().asItem(), NSBlocks.TRAVERTINE.getMossyCobbledStairs().get().asItem());
    consumer.accept(NSBlocks.TRAVERTINE.getMossyCobbledStairs().get().asItem(), NSBlocks.TRAVERTINE.getMossyCobbledSlab().get().asItem());
    consumer.accept(NSBlocks.TRAVERTINE.getMossyCobbledSlab().get().asItem(), NSBlocks.TRAVERTINE.getMossyCobbledWall().get().asItem());
    consumer.accept(NSBlocks.TRAVERTINE.getMossyCobbledWall().get().asItem(), NSBlocks.TRAVERTINE.getChiseled().get().asItem());
    consumer.accept(NSBlocks.TRAVERTINE.getChiseled().get().asItem(), NSBlocks.TRAVERTINE.getPolished().get().asItem());
    consumer.accept(NSBlocks.TRAVERTINE.getPolished().get().asItem(), NSBlocks.TRAVERTINE.getPolishedStairs().get().asItem());
    consumer.accept(NSBlocks.TRAVERTINE.getPolishedStairs().get().asItem(), NSBlocks.TRAVERTINE.getPolishedSlab().get().asItem());
    consumer.accept(NSBlocks.TRAVERTINE.getPolishedSlab().get().asItem(), NSBlocks.TRAVERTINE.getPolishedWall().get().asItem());
    consumer.accept(NSBlocks.TRAVERTINE.getPolishedWall().get().asItem(), NSBlocks.TRAVERTINE.getBricks().get().asItem());
    consumer.accept(NSBlocks.TRAVERTINE.getBricks().get().asItem(), NSBlocks.TRAVERTINE.getCrackedBricks().get().asItem());
    consumer.accept(NSBlocks.TRAVERTINE.getCrackedBricks().get().asItem(), NSBlocks.TRAVERTINE.getBricksStairs().get().asItem());
    consumer.accept(NSBlocks.TRAVERTINE.getBricksStairs().get().asItem(), NSBlocks.TRAVERTINE.getBricksSlab().get().asItem());
    consumer.accept(NSBlocks.TRAVERTINE.getBricksSlab().get().asItem(), NSBlocks.TRAVERTINE.getBricksWall().get().asItem());
    consumer.accept(NSBlocks.TRAVERTINE.getBricksWall().get().asItem(), NSBlocks.TRAVERTINE.getMossyBricks().get().asItem());
    consumer.accept(NSBlocks.TRAVERTINE.getMossyBricks().get().asItem(), NSBlocks.TRAVERTINE.getMossyBricksStairs().get().asItem());
    consumer.accept(NSBlocks.TRAVERTINE.getMossyBricksStairs().get().asItem(), NSBlocks.TRAVERTINE.getMossyBricksSlab().get().asItem());
    consumer.accept(NSBlocks.TRAVERTINE.getMossyBricksSlab().get().asItem(), NSBlocks.TRAVERTINE.getMossyBricksWall().get().asItem());
    consumer.accept(NSBlocks.TRAVERTINE.getMossyBricksWall().get().asItem(), NSBlocks.TRAVERTINE.getTiles().get().asItem());
    consumer.accept(NSBlocks.TRAVERTINE.getTiles().get().asItem(), NSBlocks.TRAVERTINE.getCrackedTiles().get().asItem());
    consumer.accept(NSBlocks.TRAVERTINE.getCrackedTiles().get().asItem(), NSBlocks.TRAVERTINE.getTilesStairs().get().asItem());
    consumer.accept(NSBlocks.TRAVERTINE.getTilesStairs().get().asItem(), NSBlocks.TRAVERTINE.getTilesSlab().get().asItem());
    consumer.accept(NSBlocks.TRAVERTINE.getTilesSlab().get().asItem(), NSBlocks.TRAVERTINE.getTilesWall().get().asItem());
    consumer.accept(NSBlocks.TRAVERTINE.getTilesWall().get().asItem(), NSBlocks.CHERT.getBase().get().asItem());
    consumer.accept(NSBlocks.CHERT.getBase().get().asItem(), NSBlocks.CHERT.getBaseStairs().get().asItem());
    consumer.accept(NSBlocks.CHERT.getBaseStairs().get().asItem(), NSBlocks.CHERT.getBaseSlab().get().asItem());
    consumer.accept(NSBlocks.CHERT.getBaseSlab().get().asItem(), NSBlocks.CHERT.getChiseled().get().asItem());
    consumer.accept(NSBlocks.CHERT.getChiseled().get().asItem(), NSBlocks.CHERT.getPolished().get().asItem());
    consumer.accept(NSBlocks.CHERT.getPolished().get().asItem(), NSBlocks.CHERT.getPolishedStairs().get().asItem());
    consumer.accept(NSBlocks.CHERT.getPolishedStairs().get().asItem(), NSBlocks.CHERT.getPolishedSlab().get().asItem());
    consumer.accept(NSBlocks.CHERT.getPolishedSlab().get().asItem(), NSBlocks.CHERT.getPolishedWall().get().asItem());
    consumer.accept(NSBlocks.CHERT.getPolishedWall().get().asItem(), NSBlocks.CHERT.getBricks().get().asItem());
    consumer.accept(NSBlocks.CHERT.getBricks().get().asItem(), NSBlocks.CHERT.getCrackedBricks().get().asItem());
    consumer.accept(NSBlocks.CHERT.getCrackedBricks().get().asItem(), NSBlocks.CHERT.getBricksStairs().get().asItem());
    consumer.accept(NSBlocks.CHERT.getBricksStairs().get().asItem(), NSBlocks.CHERT.getBricksSlab().get().asItem());
    consumer.accept(NSBlocks.CHERT.getBricksSlab().get().asItem(), NSBlocks.CHERT.getBricksWall().get().asItem());
    consumer.accept(NSBlocks.CHERT.getBricksWall().get().asItem(), NSBlocks.CHERT.getTiles().get().asItem());
    consumer.accept(NSBlocks.CHERT.getTiles().get().asItem(), NSBlocks.CHERT.getCrackedTiles().get().asItem());
    consumer.accept(NSBlocks.CHERT.getCrackedTiles().get().asItem(), NSBlocks.CHERT.getTilesStairs().get().asItem());
    consumer.accept(NSBlocks.CHERT.getTilesStairs().get().asItem(), NSBlocks.CHERT.getTilesSlab().get().asItem());
    consumer.accept(NSBlocks.CHERT.getTilesSlab().get().asItem(), NSBlocks.CHERT.getTilesWall().get().asItem());

    consumer.accept(Items.CUT_RED_SANDSTONE_SLAB, NSBlocks.PINK_SANDSTONE.get().asItem());
    consumer.accept(NSBlocks.PINK_SANDSTONE.get().asItem(), NSBlocks.PINK_SANDSTONE_STAIRS.get().asItem());
    consumer.accept(NSBlocks.PINK_SANDSTONE_STAIRS.get().asItem(), NSBlocks.PINK_SANDSTONE_SLAB.get().asItem());
    consumer.accept(NSBlocks.PINK_SANDSTONE_SLAB.get().asItem(), NSBlocks.PINK_SANDSTONE_WALL.get().asItem());
    consumer.accept(NSBlocks.PINK_SANDSTONE_WALL.get().asItem(), NSBlocks.CHISELED_PINK_SANDSTONE.get().asItem());
    consumer.accept(NSBlocks.CHISELED_PINK_SANDSTONE.get().asItem(), NSBlocks.SMOOTH_PINK_SANDSTONE.get().asItem());
    consumer.accept(NSBlocks.SMOOTH_PINK_SANDSTONE.get().asItem(), NSBlocks.SMOOTH_PINK_SANDSTONE_STAIRS.get().asItem());
    consumer.accept(NSBlocks.SMOOTH_PINK_SANDSTONE_STAIRS.get().asItem(), NSBlocks.SMOOTH_PINK_SANDSTONE_SLAB.get().asItem());
    consumer.accept(NSBlocks.SMOOTH_PINK_SANDSTONE_SLAB.get().asItem(), NSBlocks.CUT_PINK_SANDSTONE.get().asItem());
    consumer.accept(NSBlocks.CUT_PINK_SANDSTONE.get().asItem(), NSBlocks.CUT_PINK_SANDSTONE_SLAB.get().asItem());
  }
  public static void naturalBlocks(BiConsumer<ItemLike, ItemLike> consumer) {
    consumer.accept(Items.CHERRY_LOG, NSBlocks.REDWOOD_WOOD_SET.getLog().get().asItem());
    consumer.accept(NSBlocks.REDWOOD_WOOD_SET.getLog().get().asItem(), NSBlocks.SUGI_WOOD_SET.getLog().get().asItem());
    consumer.accept(NSBlocks.SUGI_WOOD_SET.getLog().get().asItem(), NSBlocks.WISTERIA_WOOD_SET.getLog().get().asItem());
    consumer.accept(NSBlocks.WISTERIA_WOOD_SET.getLog().get().asItem(), NSBlocks.FIR_WOOD_SET.getLog().get().asItem());
    consumer.accept(NSBlocks.FIR_WOOD_SET.getLog().get().asItem(), NSBlocks.WILLOW_WOOD_SET.getLog().get().asItem());
    consumer.accept(NSBlocks.WILLOW_WOOD_SET.getLog().get().asItem(), NSBlocks.ASPEN_WOOD_SET.getLog().get().asItem());
    consumer.accept(NSBlocks.ASPEN_WOOD_SET.getLog().get().asItem(), NSBlocks.MAPLE_WOOD_SET.getLog().get().asItem());
    consumer.accept(NSBlocks.MAPLE_WOOD_SET.getLog().get().asItem(), NSBlocks.CYPRESS_WOOD_SET.getLog().get().asItem());
    consumer.accept(NSBlocks.CYPRESS_WOOD_SET.getLog().get().asItem(), NSBlocks.OLIVE_WOOD_SET.getLog().get().asItem());
    consumer.accept(NSBlocks.OLIVE_WOOD_SET.getLog().get().asItem(), NSBlocks.JOSHUA_WOOD_SET.getJoshuaLog().get().asItem());
    consumer.accept(NSBlocks.JOSHUA_WOOD_SET.getJoshuaLog().get().asItem(), NSBlocks.GHAF_WOOD_SET.getLog().get().asItem());
    consumer.accept(NSBlocks.GHAF_WOOD_SET.getLog().get().asItem(), NSBlocks.PALO_VERDE_WOOD_SET.getLog().get().asItem());
    consumer.accept(NSBlocks.PALO_VERDE_WOOD_SET.getLog().get().asItem(), NSBlocks.COCONUT_WOOD_SET.getLog().get().asItem());
    consumer.accept(NSBlocks.COCONUT_WOOD_SET.getLog().get().asItem(), NSBlocks.CEDAR_WOOD_SET.getLog().get().asItem());
    consumer.accept(NSBlocks.CEDAR_WOOD_SET.getLog().get().asItem(), NSBlocks.LARCH_WOOD_SET.getLog().get().asItem());
    consumer.accept(NSBlocks.LARCH_WOOD_SET.getLog().get().asItem(), NSBlocks.MAHOGANY_WOOD_SET.getLog().get().asItem());
    consumer.accept(NSBlocks.MAHOGANY_WOOD_SET.getLog().get().asItem(), NSBlocks.SAXAUL_WOOD_SET.getLog().get().asItem());

    consumer.accept(Items.GOLD_ORE, NSBlocks.CHERT_GOLD_ORE.get().asItem());
    consumer.accept(Items.IRON_ORE, NSBlocks.CHERT_IRON_ORE.get().asItem());
    consumer.accept(Items.COAL_ORE, NSBlocks.CHERT_COAL_ORE.get().asItem());
    consumer.accept(Items.LAPIS_ORE, NSBlocks.CHERT_LAPIS_ORE.get().asItem());
    consumer.accept(Items.DIAMOND_ORE, NSBlocks.CHERT_DIAMOND_ORE.get().asItem());
    consumer.accept(Items.REDSTONE_ORE, NSBlocks.CHERT_REDSTONE_ORE.get().asItem());
    consumer.accept(Items.EMERALD_ORE, NSBlocks.CHERT_EMERALD_ORE.get().asItem());
    consumer.accept(Items.COPPER_ORE, NSBlocks.CHERT_COPPER_ORE.get().asItem());

    consumer.accept(Items.ANDESITE, NSBlocks.TRAVERTINE.getBase().get().asItem());
    consumer.accept(NSBlocks.TRAVERTINE.getBase().get().asItem(), NSBlocks.CHERT.getBase().get().asItem());

    consumer.accept(Items.RED_SANDSTONE, NSBlocks.PINK_SAND.get().asItem());
    consumer.accept(NSBlocks.PINK_SAND.get().asItem(), NSBlocks.PINK_SANDSTONE.get().asItem());

    consumer.accept(Items.BAMBOO, NSBlocks.OLIVE_BRANCH.get().asItem());
    consumer.accept(Items.SWEET_BERRIES, NSBlocks.COCONUT_BLOCK.get().asItem());

    consumer.accept(Items.RED_MUSHROOM, NSBlocks.SHIITAKE_MUSHROOM.get().asItem());
    consumer.accept(NSBlocks.SHIITAKE_MUSHROOM.get().asItem(), NSBlocks.GRAY_POLYPORE.get().asItem());

    consumer.accept(Items.RED_MUSHROOM_BLOCK, NSBlocks.SHIITAKE_MUSHROOM_BLOCK.get().asItem());
    consumer.accept(NSBlocks.SHIITAKE_MUSHROOM_BLOCK.get().asItem(), NSBlocks.GRAY_POLYPORE_BLOCK.get().asItem());

    consumer.accept(Items.SHROOMLIGHT, NSBlocks.DESERT_TURNIP_ROOT_BLOCK.get().asItem());
    consumer.accept(NSBlocks.DESERT_TURNIP_ROOT_BLOCK.get().asItem(), NSBlocks.DESERT_TURNIP_BLOCK.get().asItem());

    consumer.accept(Items.VINE, NSBlocks.WILLOW_TREE_SET.getVines().get().asItem());
    consumer.accept(NSBlocks.WILLOW_TREE_SET.getVines().get().asItem(), NSBlocks.WHITE_WISTERIA_TREE_SET.getVines().get().asItem());
    consumer.accept(NSBlocks.WHITE_WISTERIA_TREE_SET.getVines().get().asItem(), NSBlocks.BLUE_WISTERIA_TREE_SET.getVines().get().asItem());
    consumer.accept(NSBlocks.BLUE_WISTERIA_TREE_SET.getVines().get().asItem(), NSBlocks.PINK_WISTERIA_TREE_SET.getVines().get().asItem());
    consumer.accept(NSBlocks.PINK_WISTERIA_TREE_SET.getVines().get().asItem(), NSBlocks.PURPLE_WISTERIA_TREE_SET.getVines().get().asItem());

    consumer.accept(Items.CACTUS, NSBlocks.ALLUAUDIA.get().asItem());
    consumer.accept(NSBlocks.ALLUAUDIA.get().asItem(), NSBlocks.ALLUAUDIA_BUNDLE.get().asItem());
    consumer.accept(NSBlocks.ALLUAUDIA_BUNDLE.get().asItem(), NSBlocks.STRIPPED_ALLUAUDIA.get().asItem());
    consumer.accept(NSBlocks.STRIPPED_ALLUAUDIA.get().asItem(), NSBlocks.STRIPPED_ALLUAUDIA_BUNDLE.get().asItem());

    consumer.accept(Items.LILY_PAD, NSBlocks.HELVOLA_PAD_ITEM.get().asItem());
    consumer.accept(NSBlocks.HELVOLA_PAD_ITEM.get().asItem(), NSBlocks.HELVOLA_FLOWER_ITEM.get());
    consumer.accept(NSBlocks.HELVOLA_FLOWER_ITEM.get().asItem(), NSBlocks.LOTUS_FLOWER_ITEM.get());
    consumer.accept(NSBlocks.LOTUS_FLOWER_ITEM.get().asItem(), NSBlocks.LOTUS_STEM.get().asItem());
    consumer.accept(NSBlocks.LOTUS_STEM.get().asItem(), NSBlocks.AZOLLA_ITEM.get());

    consumer.accept(Items.FARMLAND, NSBlocks.SANDY_SOIL.get().asItem());
    consumer.accept(Items.MOSS_BLOCK, NSBlocks.RED_MOSS_BLOCK.get().asItem());
    consumer.accept(Items.MOSS_CARPET, NSBlocks.RED_MOSS_CARPET.get().asItem());

    consumer.accept(Items.PITCHER_PLANT, NSBlocks.ORNATE_SUCCULENT_ITEM.get());
    consumer.accept(NSBlocks.ORNATE_SUCCULENT_ITEM.get(), NSBlocks.DROWSY_SUCCULENT_ITEM.get());
    consumer.accept(NSBlocks.DROWSY_SUCCULENT_ITEM.get(), NSBlocks.AUREATE_SUCCULENT_ITEM.get());
    consumer.accept(NSBlocks.AUREATE_SUCCULENT_ITEM.get(), NSBlocks.SAGE_SUCCULENT_ITEM.get());
    consumer.accept(NSBlocks.SAGE_SUCCULENT_ITEM.get(), NSBlocks.FOAMY_SUCCULENT_ITEM.get());
    consumer.accept(NSBlocks.FOAMY_SUCCULENT_ITEM.get(), NSBlocks.IMPERIAL_SUCCULENT_ITEM.get());
    consumer.accept(NSBlocks.IMPERIAL_SUCCULENT_ITEM.get(), NSBlocks.REGAL_SUCCULENT_ITEM.get());

    consumer.accept(Items.PEONY, NSBlocks.LAVENDER.getFlowerBlock().get().asItem());
    consumer.accept(NSBlocks.LAVENDER.getFlowerBlock().get().asItem(), NSBlocks.BLEEDING_HEART.getFlowerBlock().get().asItem());
    consumer.accept(NSBlocks.BLEEDING_HEART.getFlowerBlock().get().asItem(), NSBlocks.BLUE_BULBS.getFlowerBlock().get().asItem());
    consumer.accept(NSBlocks.BLUE_BULBS.getFlowerBlock().get().asItem(), NSBlocks.CARNATION.getFlowerBlock().get().asItem());
    consumer.accept(NSBlocks.CARNATION.getFlowerBlock().get().asItem(), NSBlocks.GARDENIA.getFlowerBlock().get().asItem());
    consumer.accept(NSBlocks.GARDENIA.getFlowerBlock().get().asItem(), NSBlocks.SNAPDRAGON.getFlowerBlock().get().asItem());
    consumer.accept(NSBlocks.SNAPDRAGON.getFlowerBlock().get().asItem(), NSBlocks.FOXGLOVE.getFlowerBlock().get().asItem());
    consumer.accept(NSBlocks.FOXGLOVE.getFlowerBlock().get().asItem(), NSBlocks.BEGONIA.getFlowerBlock().get().asItem());

    consumer.accept(Items.LILY_OF_THE_VALLEY, NSBlocks.MARIGOLD.getFlowerBlock().get().asItem());
    consumer.accept(NSBlocks.MARIGOLD.getFlowerBlock().get().asItem(), NSBlocks.BLUEBELL.getFlowerBlock().get().asItem());
    consumer.accept(NSBlocks.BLUEBELL.getFlowerBlock().get().asItem(), NSBlocks.TIGER_LILY.getFlowerBlock().get().asItem());
    consumer.accept(NSBlocks.TIGER_LILY.getFlowerBlock().get().asItem(), NSBlocks.PURPLE_WILDFLOWER.getFlowerBlock().get().asItem());
    consumer.accept(NSBlocks.PURPLE_WILDFLOWER.getFlowerBlock().get().asItem(), NSBlocks.YELLOW_WILDFLOWER.getFlowerBlock().get().asItem());
    consumer.accept(NSBlocks.YELLOW_WILDFLOWER.getFlowerBlock().get().asItem(), NSBlocks.RED_HEATHER.getFlowerBlock().get().asItem());
    consumer.accept(NSBlocks.RED_HEATHER.getFlowerBlock().get().asItem(), NSBlocks.WHITE_HEATHER.getFlowerBlock().get().asItem());
    consumer.accept(NSBlocks.WHITE_HEATHER.getFlowerBlock().get().asItem(), NSBlocks.PURPLE_HEATHER.getFlowerBlock().get().asItem());
    consumer.accept(NSBlocks.PURPLE_HEATHER.getFlowerBlock().get().asItem(), NSBlocks.ANEMONE.getFlowerBlock().get().asItem());
    consumer.accept(NSBlocks.ANEMONE.getFlowerBlock().get().asItem(), NSBlocks.DWARF_BLOSSOMS.getFlowerBlock().get().asItem());
    consumer.accept(NSBlocks.DWARF_BLOSSOMS.getFlowerBlock().get().asItem(), NSBlocks.PROTEA.getFlowerBlock().get().asItem());
    consumer.accept(NSBlocks.PROTEA.getFlowerBlock().get().asItem(), NSBlocks.HIBISCUS.getFlowerBlock().get().asItem());
    consumer.accept(NSBlocks.HIBISCUS.getFlowerBlock().get().asItem(), NSBlocks.BLUE_IRIS.getFlowerBlock().get().asItem());
    consumer.accept(NSBlocks.BLUE_IRIS.getFlowerBlock().get().asItem(), NSBlocks.BLACK_IRIS.getFlowerBlock().get().asItem());
    consumer.accept(NSBlocks.BLACK_IRIS.getFlowerBlock().get().asItem(), NSBlocks.RUBY_BLOSSOMS.getFlowerBlock().get().asItem());
    consumer.accept(NSBlocks.RUBY_BLOSSOMS.getFlowerBlock().get().asItem(), NSBlocks.SILVERBUSH.getFlowerBlock().get().asItem());

    consumer.accept(Items.LARGE_FERN, NSBlocks.CATTAIL.get().asItem());
    consumer.accept(NSBlocks.CATTAIL.get().asItem(), NSBlocks.TALL_FRIGID_GRASS.get().asItem());
    consumer.accept(NSBlocks.TALL_FRIGID_GRASS.get().asItem(), NSBlocks.TALL_SCORCHED_GRASS.get().asItem());
    consumer.accept(NSBlocks.TALL_SCORCHED_GRASS.get().asItem(), NSBlocks.TALL_BEACH_GRASS.get().asItem());
    consumer.accept(NSBlocks.TALL_BEACH_GRASS.get().asItem(), NSBlocks.TALL_SEDGE_GRASS.get().asItem());
    consumer.accept(NSBlocks.TALL_SEDGE_GRASS.get().asItem(), NSBlocks.LARGE_FLAXEN_FERN.get().asItem());
    consumer.accept(NSBlocks.LARGE_FLAXEN_FERN.get().asItem(), NSBlocks.TALL_OAT_GRASS.get().asItem());
    consumer.accept(NSBlocks.TALL_OAT_GRASS.get().asItem(), NSBlocks.LARGE_LUSH_FERN.get().asItem());
    consumer.accept(NSBlocks.LARGE_LUSH_FERN.get().asItem(), NSBlocks.TALL_MELIC_GRASS.get().asItem());
    consumer.accept(NSBlocks.TALL_MELIC_GRASS.get().asItem(), NSBlocks.GREEN_BEARBERRIES.get().asItem());
    consumer.accept(NSBlocks.GREEN_BEARBERRIES.get().asItem(), NSBlocks.RED_BEARBERRIES.get().asItem());
    consumer.accept(NSBlocks.RED_BEARBERRIES.get().asItem(), NSBlocks.PURPLE_BEARBERRIES.get().asItem());
    consumer.accept(NSBlocks.PURPLE_BEARBERRIES.get().asItem(), NSBlocks.GREEN_BITTER_SPROUTS.get().asItem());
    consumer.accept(NSBlocks.GREEN_BITTER_SPROUTS.get().asItem(), NSBlocks.RED_BITTER_SPROUTS.get().asItem());
    consumer.accept(NSBlocks.RED_BITTER_SPROUTS.get().asItem(), NSBlocks.PURPLE_BITTER_SPROUTS.get().asItem());

    consumer.accept(Items.FERN, NSBlocks.BEACH_GRASS.get().asItem());
    consumer.accept(NSBlocks.BEACH_GRASS.get().asItem(), NSBlocks.SCORCHED_GRASS.get().asItem());
    consumer.accept(NSBlocks.SCORCHED_GRASS.get().asItem(), NSBlocks.SEDGE_GRASS.get().asItem());
    consumer.accept(NSBlocks.SEDGE_GRASS.get().asItem(), NSBlocks.FLAXEN_FERN.get().asItem());
    consumer.accept(NSBlocks.FLAXEN_FERN.get().asItem(), NSBlocks.OAT_GRASS.get().asItem());
    consumer.accept(NSBlocks.OAT_GRASS.get().asItem(), NSBlocks.LUSH_FERN.get().asItem());
    consumer.accept(NSBlocks.LUSH_FERN.get().asItem(), NSBlocks.MELIC_GRASS.get().asItem());
    consumer.accept(NSBlocks.MELIC_GRASS.get().asItem(), NSBlocks.FRIGID_GRASS.get().asItem());

    consumer.accept(Items.CHERRY_LEAVES, NSBlocks.REDWOOD_TREE_SET.getLeaves().get().asItem());
    consumer.accept(NSBlocks.REDWOOD_TREE_SET.getLeaves().get().asItem(), NSBlocks.REDWOOD_TREE_SET.getFrostyLeaves().get().asItem());
    consumer.accept(NSBlocks.REDWOOD_TREE_SET.getFrostyLeaves().get().asItem(), NSBlocks.SUGI_TREE_SET.getLeaves().get().asItem());
    consumer.accept(NSBlocks.SUGI_TREE_SET.getLeaves().get().asItem(), NSBlocks.WISTERIA_LEAVES.get().asItem());
    consumer.accept(NSBlocks.WISTERIA_LEAVES.get().asItem(), NSBlocks.PURPLE_WISTERIA_TREE_SET.getLeaves().get().asItem());
    consumer.accept(NSBlocks.PURPLE_WISTERIA_TREE_SET.getLeaves().get().asItem(), NSBlocks.WHITE_WISTERIA_TREE_SET.getLeaves().get().asItem());
    consumer.accept(NSBlocks.WHITE_WISTERIA_TREE_SET.getLeaves().get().asItem(), NSBlocks.BLUE_WISTERIA_TREE_SET.getLeaves().get().asItem());
    consumer.accept(NSBlocks.BLUE_WISTERIA_TREE_SET.getLeaves().get().asItem(), NSBlocks.PINK_WISTERIA_TREE_SET.getLeaves().get().asItem());
    consumer.accept(NSBlocks.PINK_WISTERIA_TREE_SET.getLeaves().get().asItem(), NSBlocks.PURPLE_WISTERIA_TREE_SET.getPartLeaves().get().asItem());
    consumer.accept(NSBlocks.PURPLE_WISTERIA_TREE_SET.getPartLeaves().get().asItem(), NSBlocks.WHITE_WISTERIA_TREE_SET.getPartLeaves().get().asItem());
    consumer.accept(NSBlocks.WHITE_WISTERIA_TREE_SET.getPartLeaves().get().asItem(), NSBlocks.BLUE_WISTERIA_TREE_SET.getPartLeaves().get().asItem());
    consumer.accept(NSBlocks.BLUE_WISTERIA_TREE_SET.getPartLeaves().get().asItem(), NSBlocks.PINK_WISTERIA_TREE_SET.getPartLeaves().get().asItem());
    consumer.accept(NSBlocks.PINK_WISTERIA_TREE_SET.getPartLeaves().get().asItem(), NSBlocks.FIR_TREE_SET.getLeaves().get().asItem());
    consumer.accept(NSBlocks.FIR_TREE_SET.getLeaves().get().asItem(), NSBlocks.FIR_TREE_SET.getFrostyLeaves().get().asItem());
    consumer.accept(NSBlocks.FIR_TREE_SET.getFrostyLeaves().get().asItem(), NSBlocks.WILLOW_TREE_SET.getLeaves().get().asItem());
    consumer.accept(NSBlocks.WILLOW_TREE_SET.getLeaves().get().asItem(), NSBlocks.ASPEN_TREE_SET.getLeaves().get().asItem());
    consumer.accept(NSBlocks.ASPEN_TREE_SET.getLeaves().get().asItem(), NSBlocks.YELLOW_ASPEN_LEAVES.get().asItem());
    consumer.accept(NSBlocks.YELLOW_ASPEN_LEAVES.get().asItem(), NSBlocks.RED_MAPLE_TREE_SET.getLeaves().get().asItem());
    consumer.accept(NSBlocks.RED_MAPLE_TREE_SET.getLeaves().get().asItem(), NSBlocks.ORANGE_MAPLE_TREE_SET.getLeaves().get().asItem());
    consumer.accept(NSBlocks.ORANGE_MAPLE_TREE_SET.getLeaves().get().asItem(), NSBlocks.YELLOW_MAPLE_TREE_SET.getLeaves().get().asItem());
    consumer.accept(NSBlocks.YELLOW_MAPLE_TREE_SET.getLeaves().get().asItem(), NSBlocks.CYPRESS_TREE_SET.getLeaves().get().asItem());
    consumer.accept(NSBlocks.CYPRESS_TREE_SET.getLeaves().get().asItem(), NSBlocks.OLIVE_TREE_SET.getLeaves().get().asItem());
    consumer.accept(NSBlocks.OLIVE_TREE_SET.getLeaves().get().asItem(), NSBlocks.JOSHUA_TREE_SET.getLeaves().get().asItem());
    consumer.accept(NSBlocks.JOSHUA_TREE_SET.getLeaves().get().asItem(), NSBlocks.GHAF_TREE_SET.getLeaves().get().asItem());
    consumer.accept(NSBlocks.GHAF_TREE_SET.getLeaves().get().asItem(), NSBlocks.PALO_VERDE_TREE_SET.getLeaves().get().asItem());
    consumer.accept(NSBlocks.PALO_VERDE_TREE_SET.getLeaves().get().asItem(), NSBlocks.CEDAR_TREE_SET.getLeaves().get().asItem());
    consumer.accept(NSBlocks.CEDAR_TREE_SET.getLeaves().get().asItem(), NSBlocks.COCONUT_TREE_SET.getLeaves().get().asItem());
    consumer.accept(NSBlocks.COCONUT_TREE_SET.getLeaves().get().asItem(), NSBlocks.LARCH_TREE_SET.getLeaves().get().asItem());
    consumer.accept(NSBlocks.LARCH_TREE_SET.getLeaves().get().asItem(), NSBlocks.MAHOGANY_TREE_SET.getLeaves().get().asItem());
    consumer.accept(NSBlocks.MAHOGANY_TREE_SET.getLeaves().get().asItem(), NSBlocks.SAXAUL_TREE_SET.getLeaves().get().asItem());

    consumer.accept(Items.CHERRY_SAPLING, NSBlocks.REDWOOD_TREE_SET.getSapling().get().asItem());
    consumer.accept(NSBlocks.REDWOOD_TREE_SET.getSapling().get().asItem(), NSBlocks.SUGI_TREE_SET.getSapling().get().asItem());
    consumer.accept(NSBlocks.SUGI_TREE_SET.getSapling().get().asItem(), NSBlocks.PURPLE_WISTERIA_TREE_SET.getSapling().get().asItem());
    consumer.accept(NSBlocks.PURPLE_WISTERIA_TREE_SET.getSapling().get().asItem(), NSBlocks.WHITE_WISTERIA_TREE_SET.getSapling().get().asItem());
    consumer.accept(NSBlocks.WHITE_WISTERIA_TREE_SET.getSapling().get().asItem(), NSBlocks.BLUE_WISTERIA_TREE_SET.getSapling().get().asItem());
    consumer.accept(NSBlocks.BLUE_WISTERIA_TREE_SET.getSapling().get().asItem(), NSBlocks.PINK_WISTERIA_TREE_SET.getSapling().get().asItem());
    consumer.accept(NSBlocks.PINK_WISTERIA_TREE_SET.getSapling().get().asItem(), NSBlocks.FIR_TREE_SET.getSapling().get().asItem());
    consumer.accept(NSBlocks.FIR_TREE_SET.getSapling().get().asItem(), NSBlocks.WILLOW_TREE_SET.getSapling().get().asItem());
    consumer.accept(NSBlocks.WILLOW_TREE_SET.getSapling().get().asItem(), NSBlocks.ASPEN_TREE_SET.getSapling().get().asItem());
    consumer.accept(NSBlocks.ASPEN_TREE_SET.getSapling().get().asItem(), NSBlocks.RED_MAPLE_TREE_SET.getSapling().get().asItem());
    consumer.accept(NSBlocks.RED_MAPLE_TREE_SET.getSapling().get().asItem(), NSBlocks.ORANGE_MAPLE_TREE_SET.getSapling().get().asItem());
    consumer.accept(NSBlocks.ORANGE_MAPLE_TREE_SET.getSapling().get().asItem(), NSBlocks.YELLOW_MAPLE_TREE_SET.getSapling().get().asItem());
    consumer.accept(NSBlocks.YELLOW_MAPLE_TREE_SET.getSapling().get().asItem(), NSBlocks.CYPRESS_TREE_SET.getSapling().get().asItem());
    consumer.accept(NSBlocks.CYPRESS_TREE_SET.getSapling().get().asItem(), NSBlocks.OLIVE_TREE_SET.getSapling().get().asItem());
    consumer.accept(NSBlocks.OLIVE_TREE_SET.getSapling().get().asItem(), NSBlocks.JOSHUA_TREE_SET.getSapling().get().asItem());
    consumer.accept(NSBlocks.JOSHUA_TREE_SET.getSapling().get().asItem(), NSBlocks.GHAF_TREE_SET.getSapling().get().asItem());
    consumer.accept(NSBlocks.GHAF_TREE_SET.getSapling().get().asItem(), NSBlocks.PALO_VERDE_TREE_SET.getSapling().get().asItem());
    consumer.accept(NSBlocks.PALO_VERDE_TREE_SET.getSapling().get().asItem(), NSBlocks.CEDAR_TREE_SET.getSapling().get().asItem());
    consumer.accept(NSBlocks.CEDAR_TREE_SET.getSapling().get().asItem(), NSBlocks.LARCH_TREE_SET.getSapling().get().asItem());
    consumer.accept(NSBlocks.LARCH_TREE_SET.getSapling().get().asItem(), NSBlocks.MAHOGANY_TREE_SET.getSapling().get().asItem());
    consumer.accept(NSBlocks.MAHOGANY_TREE_SET.getSapling().get().asItem(), NSBlocks.SAXAUL_TREE_SET.getSapling().get().asItem());
    consumer.accept(NSBlocks.SAXAUL_TREE_SET.getSapling().get().asItem(), NSBlocks.COCONUT_TREE_SET.getSapling().get().asItem());

    consumer.accept(Items.AMETHYST_CLUSTER, NSBlocks.SMALL_CALCITE_BUD.get().asItem());
    consumer.accept(NSBlocks.SMALL_CALCITE_BUD.get().asItem(), NSBlocks.LARGE_CALCITE_BUD.get().asItem());
    consumer.accept(NSBlocks.LARGE_CALCITE_BUD.get().asItem(), NSBlocks.CALCITE_CLUSTER.get().asItem());
  }
  public static void functionalBlocks(BiConsumer<ItemLike, ItemLike> consumer) {
    consumer.accept(Items.BAMBOO_HANGING_SIGN, NSBlocks.REDWOOD_WOOD_SET.getSignItem().get());
    consumer.accept(NSBlocks.REDWOOD_WOOD_SET.getSignItem().get(), NSBlocks.REDWOOD_WOOD_SET.getHangingSignItem().get());
    consumer.accept(NSBlocks.REDWOOD_WOOD_SET.getHangingSignItem().get(), NSBlocks.SUGI_WOOD_SET.getSignItem().get());
    consumer.accept(NSBlocks.SUGI_WOOD_SET.getSignItem().get(), NSBlocks.SUGI_WOOD_SET.getHangingSignItem().get());
    consumer.accept(NSBlocks.SUGI_WOOD_SET.getHangingSignItem().get(), NSBlocks.WISTERIA_WOOD_SET.getSignItem().get());
    consumer.accept(NSBlocks.WISTERIA_WOOD_SET.getSignItem().get(), NSBlocks.WISTERIA_WOOD_SET.getHangingSignItem().get());
    consumer.accept(NSBlocks.WISTERIA_WOOD_SET.getHangingSignItem().get(), NSBlocks.FIR_WOOD_SET.getSignItem().get());
    consumer.accept(NSBlocks.FIR_WOOD_SET.getSignItem().get(), NSBlocks.FIR_WOOD_SET.getHangingSignItem().get());
    consumer.accept(NSBlocks.FIR_WOOD_SET.getHangingSignItem().get(), NSBlocks.WILLOW_WOOD_SET.getSignItem().get());
    consumer.accept(NSBlocks.WILLOW_WOOD_SET.getSignItem().get(), NSBlocks.WILLOW_WOOD_SET.getHangingSignItem().get());
    consumer.accept(NSBlocks.WILLOW_WOOD_SET.getHangingSignItem().get(), NSBlocks.ASPEN_WOOD_SET.getSignItem().get());
    consumer.accept(NSBlocks.ASPEN_WOOD_SET.getSignItem().get(), NSBlocks.ASPEN_WOOD_SET.getHangingSignItem().get());
    consumer.accept(NSBlocks.ASPEN_WOOD_SET.getHangingSignItem().get(), NSBlocks.MAPLE_WOOD_SET.getSignItem().get());
    consumer.accept(NSBlocks.MAPLE_WOOD_SET.getSignItem().get(), NSBlocks.MAPLE_WOOD_SET.getHangingSignItem().get());
    consumer.accept(NSBlocks.MAPLE_WOOD_SET.getHangingSignItem().get(), NSBlocks.CYPRESS_WOOD_SET.getSignItem().get());
    consumer.accept(NSBlocks.CYPRESS_WOOD_SET.getSignItem().get(), NSBlocks.CYPRESS_WOOD_SET.getHangingSignItem().get());
    consumer.accept(NSBlocks.CYPRESS_WOOD_SET.getHangingSignItem().get(), NSBlocks.OLIVE_WOOD_SET.getSignItem().get());
    consumer.accept(NSBlocks.OLIVE_WOOD_SET.getSignItem().get(), NSBlocks.OLIVE_WOOD_SET.getHangingSignItem().get());
    consumer.accept(NSBlocks.OLIVE_WOOD_SET.getHangingSignItem().get(), NSBlocks.JOSHUA_WOOD_SET.getSignItem().get());
    consumer.accept(NSBlocks.JOSHUA_WOOD_SET.getSignItem().get(), NSBlocks.JOSHUA_WOOD_SET.getHangingSignItem().get());
    consumer.accept(NSBlocks.JOSHUA_WOOD_SET.getHangingSignItem().get(), NSBlocks.GHAF_WOOD_SET.getSignItem().get());
    consumer.accept(NSBlocks.GHAF_WOOD_SET.getSignItem().get(), NSBlocks.GHAF_WOOD_SET.getHangingSignItem().get());
    consumer.accept(NSBlocks.GHAF_WOOD_SET.getHangingSignItem().get(), NSBlocks.PALO_VERDE_WOOD_SET.getSignItem().get());
    consumer.accept(NSBlocks.PALO_VERDE_WOOD_SET.getSignItem().get(), NSBlocks.PALO_VERDE_WOOD_SET.getHangingSignItem().get());
    consumer.accept(NSBlocks.PALO_VERDE_WOOD_SET.getHangingSignItem().get(), NSBlocks.COCONUT_WOOD_SET.getSignItem().get());
    consumer.accept(NSBlocks.COCONUT_WOOD_SET.getSignItem().get(), NSBlocks.COCONUT_WOOD_SET.getHangingSignItem().get());
    consumer.accept(NSBlocks.COCONUT_WOOD_SET.getHangingSignItem().get(), NSBlocks.CEDAR_WOOD_SET.getSignItem().get());
    consumer.accept(NSBlocks.CEDAR_WOOD_SET.getSignItem().get(), NSBlocks.CEDAR_WOOD_SET.getHangingSignItem().get());
    consumer.accept(NSBlocks.CEDAR_WOOD_SET.getHangingSignItem().get(), NSBlocks.LARCH_WOOD_SET.getSignItem().get());
    consumer.accept(NSBlocks.LARCH_WOOD_SET.getSignItem().get(), NSBlocks.LARCH_WOOD_SET.getHangingSignItem().get());
    consumer.accept(NSBlocks.LARCH_WOOD_SET.getHangingSignItem().get(), NSBlocks.MAHOGANY_WOOD_SET.getSignItem().get());
    consumer.accept(NSBlocks.MAHOGANY_WOOD_SET.getSignItem().get(), NSBlocks.MAHOGANY_WOOD_SET.getHangingSignItem().get());
    consumer.accept(NSBlocks.MAHOGANY_WOOD_SET.getHangingSignItem().get(), NSBlocks.SAXAUL_WOOD_SET.getSignItem().get());
    consumer.accept(NSBlocks.SAXAUL_WOOD_SET.getSignItem().get(), NSBlocks.SAXAUL_WOOD_SET.getHangingSignItem().get());
    addAllAfterFirst(consumer, new ArrayList<>(List.of(Items.WARPED_HANGING_SIGN, NSBlocks.PAPER_SIGN_ITEM.get(), NSBlocks.PAPER_HANGING_SIGN_ITEM.get())));

    consumer.accept(Items.SOUL_LANTERN, NSBlocks.PAPER_LANTERN.get().asItem());
    consumer.accept(NSBlocks.PAPER_LANTERN.get().asItem(), NSBlocks.WHITE_PAPER_LANTERN.get().asItem());
    consumer.accept(NSBlocks.WHITE_PAPER_LANTERN.get().asItem(), NSBlocks.LIGHT_GRAY_PAPER_LANTERN.get().asItem());
    consumer.accept(NSBlocks.LIGHT_GRAY_PAPER_LANTERN.get().asItem(), NSBlocks.GRAY_PAPER_LANTERN.get().asItem());
    consumer.accept(NSBlocks.GRAY_PAPER_LANTERN.get().asItem(), NSBlocks.BLACK_PAPER_LANTERN.get().asItem());
    consumer.accept(NSBlocks.BLACK_PAPER_LANTERN.get().asItem(), NSBlocks.BROWN_PAPER_LANTERN.get().asItem());
    consumer.accept(NSBlocks.BROWN_PAPER_LANTERN.get().asItem(), NSBlocks.RED_PAPER_LANTERN.get().asItem());
    consumer.accept(NSBlocks.RED_PAPER_LANTERN.get().asItem(), NSBlocks.ORANGE_PAPER_LANTERN.get().asItem());
    consumer.accept(NSBlocks.ORANGE_PAPER_LANTERN.get().asItem(), NSBlocks.YELLOW_PAPER_LANTERN.get().asItem());
    consumer.accept(NSBlocks.YELLOW_PAPER_LANTERN.get().asItem(), NSBlocks.LIME_PAPER_LANTERN.get().asItem());
    consumer.accept(NSBlocks.LIME_PAPER_LANTERN.get().asItem(), NSBlocks.GREEN_PAPER_LANTERN.get().asItem());
    consumer.accept(NSBlocks.GREEN_PAPER_LANTERN.get().asItem(), NSBlocks.CYAN_PAPER_LANTERN.get().asItem());
    consumer.accept(NSBlocks.CYAN_PAPER_LANTERN.get().asItem(), NSBlocks.LIGHT_BLUE_PAPER_LANTERN.get().asItem());
    consumer.accept(NSBlocks.LIGHT_BLUE_PAPER_LANTERN.get().asItem(), NSBlocks.BLUE_PAPER_LANTERN.get().asItem());
    consumer.accept(NSBlocks.BLUE_PAPER_LANTERN.get().asItem(), NSBlocks.PURPLE_PAPER_LANTERN.get().asItem());
    consumer.accept(NSBlocks.PURPLE_PAPER_LANTERN.get().asItem(), NSBlocks.MAGENTA_PAPER_LANTERN.get().asItem());
    consumer.accept(NSBlocks.MAGENTA_PAPER_LANTERN.get().asItem(), NSBlocks.PINK_PAPER_LANTERN.get().asItem());
  }
  public static void toolsAndUtilities(BiConsumer<ItemLike, ItemLike> consumer) {
    consumer.accept(Items.BAMBOO_CHEST_RAFT, NSBlocks.REDWOOD_WOOD_SET.getBoatItem().get());
    consumer.accept(NSBlocks.REDWOOD_WOOD_SET.getBoatItem().get(), NSBlocks.REDWOOD_WOOD_SET.getChestBoatItem().get());
    consumer.accept(NSBlocks.REDWOOD_WOOD_SET.getChestBoatItem().get(), NSBlocks.SUGI_WOOD_SET.getBoatItem().get());
    consumer.accept(NSBlocks.SUGI_WOOD_SET.getBoatItem().get(), NSBlocks.SUGI_WOOD_SET.getChestBoatItem().get());
    consumer.accept(NSBlocks.SUGI_WOOD_SET.getChestBoatItem().get(), NSBlocks.WISTERIA_WOOD_SET.getBoatItem().get());
    consumer.accept(NSBlocks.WISTERIA_WOOD_SET.getBoatItem().get(), NSBlocks.WISTERIA_WOOD_SET.getChestBoatItem().get());
    consumer.accept(NSBlocks.WISTERIA_WOOD_SET.getChestBoatItem().get(), NSBlocks.FIR_WOOD_SET.getBoatItem().get());
    consumer.accept(NSBlocks.FIR_WOOD_SET.getBoatItem().get(), NSBlocks.FIR_WOOD_SET.getChestBoatItem().get());
    consumer.accept(NSBlocks.FIR_WOOD_SET.getChestBoatItem().get(), NSBlocks.WILLOW_WOOD_SET.getBoatItem().get());
    consumer.accept(NSBlocks.WILLOW_WOOD_SET.getBoatItem().get(), NSBlocks.WILLOW_WOOD_SET.getChestBoatItem().get());
    consumer.accept(NSBlocks.WILLOW_WOOD_SET.getChestBoatItem().get(), NSBlocks.ASPEN_WOOD_SET.getBoatItem().get());
    consumer.accept(NSBlocks.ASPEN_WOOD_SET.getBoatItem().get(), NSBlocks.ASPEN_WOOD_SET.getChestBoatItem().get());
    consumer.accept(NSBlocks.ASPEN_WOOD_SET.getChestBoatItem().get(), NSBlocks.MAPLE_WOOD_SET.getBoatItem().get());
    consumer.accept(NSBlocks.MAPLE_WOOD_SET.getBoatItem().get(), NSBlocks.MAPLE_WOOD_SET.getChestBoatItem().get());
    consumer.accept(NSBlocks.MAPLE_WOOD_SET.getChestBoatItem().get(), NSBlocks.CYPRESS_WOOD_SET.getBoatItem().get());
    consumer.accept(NSBlocks.CYPRESS_WOOD_SET.getBoatItem().get(), NSBlocks.CYPRESS_WOOD_SET.getChestBoatItem().get());
    consumer.accept(NSBlocks.CYPRESS_WOOD_SET.getChestBoatItem().get(), NSBlocks.OLIVE_WOOD_SET.getBoatItem().get());
    consumer.accept(NSBlocks.OLIVE_WOOD_SET.getBoatItem().get(), NSBlocks.OLIVE_WOOD_SET.getChestBoatItem().get());
    consumer.accept(NSBlocks.OLIVE_WOOD_SET.getChestBoatItem().get(), NSBlocks.JOSHUA_WOOD_SET.getBoatItem().get());
    consumer.accept(NSBlocks.JOSHUA_WOOD_SET.getBoatItem().get(), NSBlocks.JOSHUA_WOOD_SET.getChestBoatItem().get());
    consumer.accept(NSBlocks.JOSHUA_WOOD_SET.getChestBoatItem().get(), NSBlocks.GHAF_WOOD_SET.getBoatItem().get());
    consumer.accept(NSBlocks.GHAF_WOOD_SET.getBoatItem().get(), NSBlocks.GHAF_WOOD_SET.getChestBoatItem().get());
    consumer.accept(NSBlocks.GHAF_WOOD_SET.getChestBoatItem().get(), NSBlocks.PALO_VERDE_WOOD_SET.getBoatItem().get());
    consumer.accept(NSBlocks.PALO_VERDE_WOOD_SET.getBoatItem().get(), NSBlocks.PALO_VERDE_WOOD_SET.getChestBoatItem().get());
    consumer.accept(NSBlocks.PALO_VERDE_WOOD_SET.getChestBoatItem().get(), NSBlocks.COCONUT_WOOD_SET.getBoatItem().get());
    consumer.accept(NSBlocks.COCONUT_WOOD_SET.getBoatItem().get(), NSBlocks.COCONUT_WOOD_SET.getChestBoatItem().get());
    consumer.accept(NSBlocks.COCONUT_WOOD_SET.getChestBoatItem().get(), NSBlocks.CEDAR_WOOD_SET.getBoatItem().get());
    consumer.accept(NSBlocks.CEDAR_WOOD_SET.getBoatItem().get(), NSBlocks.CEDAR_WOOD_SET.getChestBoatItem().get());
    consumer.accept(NSBlocks.CEDAR_WOOD_SET.getChestBoatItem().get(), NSBlocks.LARCH_WOOD_SET.getBoatItem().get());
    consumer.accept(NSBlocks.LARCH_WOOD_SET.getBoatItem().get(), NSBlocks.LARCH_WOOD_SET.getChestBoatItem().get());
    consumer.accept(NSBlocks.LARCH_WOOD_SET.getChestBoatItem().get(), NSBlocks.MAHOGANY_WOOD_SET.getBoatItem().get());
    consumer.accept(NSBlocks.MAHOGANY_WOOD_SET.getBoatItem().get(), NSBlocks.MAHOGANY_WOOD_SET.getChestBoatItem().get());
    consumer.accept(NSBlocks.MAHOGANY_WOOD_SET.getChestBoatItem().get(), NSBlocks.SAXAUL_WOOD_SET.getBoatItem().get());
    consumer.accept(NSBlocks.SAXAUL_WOOD_SET.getBoatItem().get(), NSBlocks.SAXAUL_WOOD_SET.getChestBoatItem().get());
  }
  public static void coloredBlocks(BiConsumer<ItemLike, ItemLike> consumer) {
    consumer.accept(Items.PINK_TERRACOTTA, NSBlocks.KAOLIN.get().asItem());
    consumer.accept(NSBlocks.KAOLIN.get().asItem(), NSBlocks.WHITE_KAOLIN.get().asItem());
    consumer.accept(NSBlocks.WHITE_KAOLIN.get().asItem(), NSBlocks.LIGHT_GRAY_KAOLIN.get().asItem());
    consumer.accept(NSBlocks.LIGHT_GRAY_KAOLIN.get().asItem(), NSBlocks.GRAY_KAOLIN.get().asItem());
    consumer.accept(NSBlocks.GRAY_KAOLIN.get().asItem(), NSBlocks.BLACK_KAOLIN.get().asItem());
    consumer.accept(NSBlocks.BLACK_KAOLIN.get().asItem(), NSBlocks.BROWN_KAOLIN.get().asItem());
    consumer.accept(NSBlocks.BROWN_KAOLIN.get().asItem(), NSBlocks.RED_KAOLIN.get().asItem());
    consumer.accept(NSBlocks.RED_KAOLIN.get().asItem(), NSBlocks.ORANGE_KAOLIN.get().asItem());
    consumer.accept(NSBlocks.ORANGE_KAOLIN.get().asItem(), NSBlocks.YELLOW_KAOLIN.get().asItem());
    consumer.accept(NSBlocks.YELLOW_KAOLIN.get().asItem(), NSBlocks.LIME_KAOLIN.get().asItem());
    consumer.accept(NSBlocks.LIME_KAOLIN.get().asItem(), NSBlocks.GREEN_KAOLIN.get().asItem());
    consumer.accept(NSBlocks.GREEN_KAOLIN.get().asItem(), NSBlocks.CYAN_KAOLIN.get().asItem());
    consumer.accept(NSBlocks.CYAN_KAOLIN.get().asItem(), NSBlocks.LIGHT_BLUE_KAOLIN.get().asItem());
    consumer.accept(NSBlocks.LIGHT_BLUE_KAOLIN.get().asItem(), NSBlocks.BLUE_KAOLIN.get().asItem());
    consumer.accept(NSBlocks.BLUE_KAOLIN.get().asItem(), NSBlocks.PURPLE_KAOLIN.get().asItem());
    consumer.accept(NSBlocks.PURPLE_KAOLIN.get().asItem(), NSBlocks.MAGENTA_KAOLIN.get().asItem());
    consumer.accept(NSBlocks.MAGENTA_KAOLIN.get().asItem(), NSBlocks.PINK_KAOLIN.get().asItem());
    consumer.accept(NSBlocks.PINK_KAOLIN.get().asItem(), NSBlocks.KAOLIN_STAIRS.get().asItem());
    consumer.accept(NSBlocks.KAOLIN_STAIRS.get().asItem(), NSBlocks.WHITE_KAOLIN_STAIRS.get().asItem());
    consumer.accept(NSBlocks.WHITE_KAOLIN_STAIRS.get().asItem(), NSBlocks.LIGHT_GRAY_KAOLIN_STAIRS.get().asItem());
    consumer.accept(NSBlocks.LIGHT_GRAY_KAOLIN_STAIRS.get().asItem(), NSBlocks.GRAY_KAOLIN_STAIRS.get().asItem());
    consumer.accept(NSBlocks.GRAY_KAOLIN_STAIRS.get().asItem(), NSBlocks.BLACK_KAOLIN_STAIRS.get().asItem());
    consumer.accept(NSBlocks.BLACK_KAOLIN_STAIRS.get().asItem(), NSBlocks.BROWN_KAOLIN_STAIRS.get().asItem());
    consumer.accept(NSBlocks.BROWN_KAOLIN_STAIRS.get().asItem(), NSBlocks.RED_KAOLIN_STAIRS.get().asItem());
    consumer.accept(NSBlocks.RED_KAOLIN_STAIRS.get().asItem(), NSBlocks.ORANGE_KAOLIN_STAIRS.get().asItem());
    consumer.accept(NSBlocks.ORANGE_KAOLIN_STAIRS.get().asItem(), NSBlocks.YELLOW_KAOLIN_STAIRS.get().asItem());
    consumer.accept(NSBlocks.YELLOW_KAOLIN_STAIRS.get().asItem(), NSBlocks.LIME_KAOLIN_STAIRS.get().asItem());
    consumer.accept(NSBlocks.LIME_KAOLIN_STAIRS.get().asItem(), NSBlocks.GREEN_KAOLIN_STAIRS.get().asItem());
    consumer.accept(NSBlocks.GREEN_KAOLIN_STAIRS.get().asItem(), NSBlocks.CYAN_KAOLIN_STAIRS.get().asItem());
    consumer.accept(NSBlocks.CYAN_KAOLIN_STAIRS.get().asItem(), NSBlocks.LIGHT_BLUE_KAOLIN_STAIRS.get().asItem());
    consumer.accept(NSBlocks.LIGHT_BLUE_KAOLIN_STAIRS.get().asItem(), NSBlocks.BLUE_KAOLIN_STAIRS.get().asItem());
    consumer.accept(NSBlocks.BLUE_KAOLIN_STAIRS.get().asItem(), NSBlocks.PURPLE_KAOLIN_STAIRS.get().asItem());
    consumer.accept(NSBlocks.PURPLE_KAOLIN_STAIRS.get().asItem(), NSBlocks.MAGENTA_KAOLIN_STAIRS.get().asItem());
    consumer.accept(NSBlocks.MAGENTA_KAOLIN_STAIRS.get().asItem(), NSBlocks.PINK_KAOLIN_STAIRS.get().asItem());
    consumer.accept(NSBlocks.PINK_KAOLIN_STAIRS.get().asItem(), NSBlocks.KAOLIN_SLAB.get().asItem());
    consumer.accept(NSBlocks.KAOLIN_SLAB.get().asItem(), NSBlocks.WHITE_KAOLIN_SLAB.get().asItem());
    consumer.accept(NSBlocks.WHITE_KAOLIN_SLAB.get().asItem(), NSBlocks.LIGHT_GRAY_KAOLIN_SLAB.get().asItem());
    consumer.accept(NSBlocks.LIGHT_GRAY_KAOLIN_SLAB.get().asItem(), NSBlocks.GRAY_KAOLIN_SLAB.get().asItem());
    consumer.accept(NSBlocks.GRAY_KAOLIN_SLAB.get().asItem(), NSBlocks.BLACK_KAOLIN_SLAB.get().asItem());
    consumer.accept(NSBlocks.BLACK_KAOLIN_SLAB.get().asItem(), NSBlocks.BROWN_KAOLIN_SLAB.get().asItem());
    consumer.accept(NSBlocks.BROWN_KAOLIN_SLAB.get().asItem(), NSBlocks.RED_KAOLIN_SLAB.get().asItem());
    consumer.accept(NSBlocks.RED_KAOLIN_SLAB.get().asItem(), NSBlocks.ORANGE_KAOLIN_SLAB.get().asItem());
    consumer.accept(NSBlocks.ORANGE_KAOLIN_SLAB.get().asItem(), NSBlocks.YELLOW_KAOLIN_SLAB.get().asItem());
    consumer.accept(NSBlocks.YELLOW_KAOLIN_SLAB.get().asItem(), NSBlocks.LIME_KAOLIN_SLAB.get().asItem());
    consumer.accept(NSBlocks.LIME_KAOLIN_SLAB.get().asItem(), NSBlocks.GREEN_KAOLIN_SLAB.get().asItem());
    consumer.accept(NSBlocks.GREEN_KAOLIN_SLAB.get().asItem(), NSBlocks.CYAN_KAOLIN_SLAB.get().asItem());
    consumer.accept(NSBlocks.CYAN_KAOLIN_SLAB.get().asItem(), NSBlocks.LIGHT_BLUE_KAOLIN_SLAB.get().asItem());
    consumer.accept(NSBlocks.LIGHT_BLUE_KAOLIN_SLAB.get().asItem(), NSBlocks.BLUE_KAOLIN_SLAB.get().asItem());
    consumer.accept(NSBlocks.BLUE_KAOLIN_SLAB.get().asItem(), NSBlocks.PURPLE_KAOLIN_SLAB.get().asItem());
    consumer.accept(NSBlocks.PURPLE_KAOLIN_SLAB.get().asItem(), NSBlocks.MAGENTA_KAOLIN_SLAB.get().asItem());
    consumer.accept(NSBlocks.MAGENTA_KAOLIN_SLAB.get().asItem(), NSBlocks.PINK_KAOLIN_SLAB.get().asItem());
    consumer.accept(NSBlocks.PINK_KAOLIN_SLAB.get().asItem(), NSBlocks.KAOLIN_BRICKS.get().asItem());
    consumer.accept(NSBlocks.KAOLIN_BRICKS.get().asItem(), NSBlocks.WHITE_KAOLIN_BRICKS.get().asItem());
    consumer.accept(NSBlocks.WHITE_KAOLIN_BRICKS.get().asItem(), NSBlocks.LIGHT_GRAY_KAOLIN_BRICKS.get().asItem());
    consumer.accept(NSBlocks.LIGHT_GRAY_KAOLIN_BRICKS.get().asItem(), NSBlocks.GRAY_KAOLIN_BRICKS.get().asItem());
    consumer.accept(NSBlocks.GRAY_KAOLIN_BRICKS.get().asItem(), NSBlocks.BLACK_KAOLIN_BRICKS.get().asItem());
    consumer.accept(NSBlocks.BLACK_KAOLIN_BRICKS.get().asItem(), NSBlocks.BROWN_KAOLIN_BRICKS.get().asItem());
    consumer.accept(NSBlocks.BROWN_KAOLIN_BRICKS.get().asItem(), NSBlocks.RED_KAOLIN_BRICKS.get().asItem());
    consumer.accept(NSBlocks.RED_KAOLIN_BRICKS.get().asItem(), NSBlocks.ORANGE_KAOLIN_BRICKS.get().asItem());
    consumer.accept(NSBlocks.ORANGE_KAOLIN_BRICKS.get().asItem(), NSBlocks.YELLOW_KAOLIN_BRICKS.get().asItem());
    consumer.accept(NSBlocks.YELLOW_KAOLIN_BRICKS.get().asItem(), NSBlocks.LIME_KAOLIN_BRICKS.get().asItem());
    consumer.accept(NSBlocks.LIME_KAOLIN_BRICKS.get().asItem(), NSBlocks.GREEN_KAOLIN_BRICKS.get().asItem());
    consumer.accept(NSBlocks.GREEN_KAOLIN_BRICKS.get().asItem(), NSBlocks.CYAN_KAOLIN_BRICKS.get().asItem());
    consumer.accept(NSBlocks.CYAN_KAOLIN_BRICKS.get().asItem(), NSBlocks.LIGHT_BLUE_KAOLIN_BRICKS.get().asItem());
    consumer.accept(NSBlocks.LIGHT_BLUE_KAOLIN_BRICKS.get().asItem(), NSBlocks.BLUE_KAOLIN_BRICKS.get().asItem());
    consumer.accept(NSBlocks.BLUE_KAOLIN_BRICKS.get().asItem(), NSBlocks.PURPLE_KAOLIN_BRICKS.get().asItem());
    consumer.accept(NSBlocks.PURPLE_KAOLIN_BRICKS.get().asItem(), NSBlocks.MAGENTA_KAOLIN_BRICKS.get().asItem());
    consumer.accept(NSBlocks.MAGENTA_KAOLIN_BRICKS.get().asItem(), NSBlocks.PINK_KAOLIN_BRICKS.get().asItem());
    consumer.accept(NSBlocks.PINK_KAOLIN_BRICKS.get().asItem(), NSBlocks.KAOLIN_BRICK_STAIRS.get().asItem());
    consumer.accept(NSBlocks.KAOLIN_BRICK_STAIRS.get().asItem(), NSBlocks.WHITE_KAOLIN_BRICK_STAIRS.get().asItem());
    consumer.accept(NSBlocks.WHITE_KAOLIN_BRICK_STAIRS.get().asItem(), NSBlocks.LIGHT_GRAY_KAOLIN_BRICK_STAIRS.get().asItem());
    consumer.accept(NSBlocks.LIGHT_GRAY_KAOLIN_BRICK_STAIRS.get().asItem(), NSBlocks.GRAY_KAOLIN_BRICK_STAIRS.get().asItem());
    consumer.accept(NSBlocks.GRAY_KAOLIN_BRICK_STAIRS.get().asItem(), NSBlocks.BLACK_KAOLIN_BRICK_STAIRS.get().asItem());
    consumer.accept(NSBlocks.BLACK_KAOLIN_BRICK_STAIRS.get().asItem(), NSBlocks.BROWN_KAOLIN_BRICK_STAIRS.get().asItem());
    consumer.accept(NSBlocks.BROWN_KAOLIN_BRICK_STAIRS.get().asItem(), NSBlocks.RED_KAOLIN_BRICK_STAIRS.get().asItem());
    consumer.accept(NSBlocks.RED_KAOLIN_BRICK_STAIRS.get().asItem(), NSBlocks.ORANGE_KAOLIN_BRICK_STAIRS.get().asItem());
    consumer.accept(NSBlocks.ORANGE_KAOLIN_BRICK_STAIRS.get().asItem(), NSBlocks.YELLOW_KAOLIN_BRICK_STAIRS.get().asItem());
    consumer.accept(NSBlocks.YELLOW_KAOLIN_BRICK_STAIRS.get().asItem(), NSBlocks.LIME_KAOLIN_BRICK_STAIRS.get().asItem());
    consumer.accept(NSBlocks.LIME_KAOLIN_BRICK_STAIRS.get().asItem(), NSBlocks.GREEN_KAOLIN_BRICK_STAIRS.get().asItem());
    consumer.accept(NSBlocks.GREEN_KAOLIN_BRICK_STAIRS.get().asItem(), NSBlocks.CYAN_KAOLIN_BRICK_STAIRS.get().asItem());
    consumer.accept(NSBlocks.CYAN_KAOLIN_BRICK_STAIRS.get().asItem(), NSBlocks.LIGHT_BLUE_KAOLIN_BRICK_STAIRS.get().asItem());
    consumer.accept(NSBlocks.LIGHT_BLUE_KAOLIN_BRICK_STAIRS.get().asItem(), NSBlocks.BLUE_KAOLIN_BRICK_STAIRS.get().asItem());
    consumer.accept(NSBlocks.BLUE_KAOLIN_BRICK_STAIRS.get().asItem(), NSBlocks.PURPLE_KAOLIN_BRICK_STAIRS.get().asItem());
    consumer.accept(NSBlocks.PURPLE_KAOLIN_BRICK_STAIRS.get().asItem(), NSBlocks.MAGENTA_KAOLIN_BRICK_STAIRS.get().asItem());
    consumer.accept(NSBlocks.MAGENTA_KAOLIN_BRICK_STAIRS.get().asItem(), NSBlocks.PINK_KAOLIN_BRICK_STAIRS.get().asItem());
    consumer.accept(NSBlocks.PINK_KAOLIN_BRICK_STAIRS.get().asItem(), NSBlocks.KAOLIN_BRICK_SLAB.get().asItem());
    consumer.accept(NSBlocks.KAOLIN_BRICK_SLAB.get().asItem(), NSBlocks.WHITE_KAOLIN_BRICK_SLAB.get().asItem());
    consumer.accept(NSBlocks.WHITE_KAOLIN_BRICK_SLAB.get().asItem(), NSBlocks.LIGHT_GRAY_KAOLIN_BRICK_SLAB.get().asItem());
    consumer.accept(NSBlocks.LIGHT_GRAY_KAOLIN_BRICK_SLAB.get().asItem(), NSBlocks.GRAY_KAOLIN_BRICK_SLAB.get().asItem());
    consumer.accept(NSBlocks.GRAY_KAOLIN_BRICK_SLAB.get().asItem(), NSBlocks.BLACK_KAOLIN_BRICK_SLAB.get().asItem());
    consumer.accept(NSBlocks.BLACK_KAOLIN_BRICK_SLAB.get().asItem(), NSBlocks.BROWN_KAOLIN_BRICK_SLAB.get().asItem());
    consumer.accept(NSBlocks.BROWN_KAOLIN_BRICK_SLAB.get().asItem(), NSBlocks.RED_KAOLIN_BRICK_SLAB.get().asItem());
    consumer.accept(NSBlocks.RED_KAOLIN_BRICK_SLAB.get().asItem(), NSBlocks.ORANGE_KAOLIN_BRICK_SLAB.get().asItem());
    consumer.accept(NSBlocks.ORANGE_KAOLIN_BRICK_SLAB.get().asItem(), NSBlocks.YELLOW_KAOLIN_BRICK_SLAB.get().asItem());
    consumer.accept(NSBlocks.YELLOW_KAOLIN_BRICK_SLAB.get().asItem(), NSBlocks.LIME_KAOLIN_BRICK_SLAB.get().asItem());
    consumer.accept(NSBlocks.LIME_KAOLIN_BRICK_SLAB.get().asItem(), NSBlocks.GREEN_KAOLIN_BRICK_SLAB.get().asItem());
    consumer.accept(NSBlocks.GREEN_KAOLIN_BRICK_SLAB.get().asItem(), NSBlocks.CYAN_KAOLIN_BRICK_SLAB.get().asItem());
    consumer.accept(NSBlocks.CYAN_KAOLIN_BRICK_SLAB.get().asItem(), NSBlocks.LIGHT_BLUE_KAOLIN_BRICK_SLAB.get().asItem());
    consumer.accept(NSBlocks.LIGHT_BLUE_KAOLIN_BRICK_SLAB.get().asItem(), NSBlocks.BLUE_KAOLIN_BRICK_SLAB.get().asItem());
    consumer.accept(NSBlocks.BLUE_KAOLIN_BRICK_SLAB.get().asItem(), NSBlocks.PURPLE_KAOLIN_BRICK_SLAB.get().asItem());
    consumer.accept(NSBlocks.PURPLE_KAOLIN_BRICK_SLAB.get().asItem(), NSBlocks.MAGENTA_KAOLIN_BRICK_SLAB.get().asItem());
    consumer.accept(NSBlocks.MAGENTA_KAOLIN_BRICK_SLAB.get().asItem(), NSBlocks.PINK_KAOLIN_BRICK_SLAB.get().asItem());
    consumer.accept(NSBlocks.PINK_KAOLIN_BRICK_SLAB.get().asItem(), NSBlocks.WHITE_CHALK.get().asItem());
    consumer.accept(NSBlocks.WHITE_CHALK.get().asItem(), NSBlocks.LIGHT_GRAY_CHALK.get().asItem());
    consumer.accept(NSBlocks.LIGHT_GRAY_CHALK.get().asItem(), NSBlocks.GRAY_CHALK.get().asItem());
    consumer.accept(NSBlocks.GRAY_CHALK.get().asItem(), NSBlocks.BLACK_CHALK.get().asItem());
    consumer.accept(NSBlocks.BLACK_CHALK.get().asItem(), NSBlocks.BROWN_CHALK.get().asItem());
    consumer.accept(NSBlocks.BROWN_CHALK.get().asItem(), NSBlocks.RED_CHALK.get().asItem());
    consumer.accept(NSBlocks.RED_CHALK.get().asItem(), NSBlocks.ORANGE_CHALK.get().asItem());
    consumer.accept(NSBlocks.ORANGE_CHALK.get().asItem(), NSBlocks.YELLOW_CHALK.get().asItem());
    consumer.accept(NSBlocks.YELLOW_CHALK.get().asItem(), NSBlocks.LIME_CHALK.get().asItem());
    consumer.accept(NSBlocks.LIME_CHALK.get().asItem(), NSBlocks.GREEN_CHALK.get().asItem());
    consumer.accept(NSBlocks.GREEN_CHALK.get().asItem(), NSBlocks.CYAN_CHALK.get().asItem());
    consumer.accept(NSBlocks.CYAN_CHALK.get().asItem(), NSBlocks.LIGHT_BLUE_CHALK.get().asItem());
    consumer.accept(NSBlocks.LIGHT_BLUE_CHALK.get().asItem(), NSBlocks.BLUE_CHALK.get().asItem());
    consumer.accept(NSBlocks.BLUE_CHALK.get().asItem(), NSBlocks.PURPLE_CHALK.get().asItem());
    consumer.accept(NSBlocks.PURPLE_CHALK.get().asItem(), NSBlocks.MAGENTA_CHALK.get().asItem());
    consumer.accept(NSBlocks.MAGENTA_CHALK.get().asItem(), NSBlocks.PINK_CHALK.get().asItem());
    consumer.accept(NSBlocks.PINK_CHALK.get().asItem(), NSBlocks.WHITE_CHALK_STAIRS.get().asItem());
    consumer.accept(NSBlocks.WHITE_CHALK_STAIRS.get().asItem(), NSBlocks.LIGHT_GRAY_CHALK_STAIRS.get().asItem());
    consumer.accept(NSBlocks.LIGHT_GRAY_CHALK_STAIRS.get().asItem(), NSBlocks.GRAY_CHALK_STAIRS.get().asItem());
    consumer.accept(NSBlocks.GRAY_CHALK_STAIRS.get().asItem(), NSBlocks.BLACK_CHALK_STAIRS.get().asItem());
    consumer.accept(NSBlocks.BLACK_CHALK_STAIRS.get().asItem(), NSBlocks.BROWN_CHALK_STAIRS.get().asItem());
    consumer.accept(NSBlocks.BROWN_CHALK_STAIRS.get().asItem(), NSBlocks.RED_CHALK_STAIRS.get().asItem());
    consumer.accept(NSBlocks.RED_CHALK_STAIRS.get().asItem(), NSBlocks.ORANGE_CHALK_STAIRS.get().asItem());
    consumer.accept(NSBlocks.ORANGE_CHALK_STAIRS.get().asItem(), NSBlocks.YELLOW_CHALK_STAIRS.get().asItem());
    consumer.accept(NSBlocks.YELLOW_CHALK_STAIRS.get().asItem(), NSBlocks.LIME_CHALK_STAIRS.get().asItem());
    consumer.accept(NSBlocks.LIME_CHALK_STAIRS.get().asItem(), NSBlocks.GREEN_CHALK_STAIRS.get().asItem());
    consumer.accept(NSBlocks.GREEN_CHALK_STAIRS.get().asItem(), NSBlocks.CYAN_CHALK_STAIRS.get().asItem());
    consumer.accept(NSBlocks.CYAN_CHALK_STAIRS.get().asItem(), NSBlocks.LIGHT_BLUE_CHALK_STAIRS.get().asItem());
    consumer.accept(NSBlocks.LIGHT_BLUE_CHALK_STAIRS.get().asItem(), NSBlocks.BLUE_CHALK_STAIRS.get().asItem());
    consumer.accept(NSBlocks.BLUE_CHALK_STAIRS.get().asItem(), NSBlocks.PURPLE_CHALK_STAIRS.get().asItem());
    consumer.accept(NSBlocks.PURPLE_CHALK_STAIRS.get().asItem(), NSBlocks.MAGENTA_CHALK_STAIRS.get().asItem());
    consumer.accept(NSBlocks.MAGENTA_CHALK_STAIRS.get().asItem(), NSBlocks.PINK_CHALK_STAIRS.get().asItem());
    consumer.accept(NSBlocks.PINK_CHALK_STAIRS.get().asItem(), NSBlocks.WHITE_CHALK_SLAB.get().asItem());
    consumer.accept(NSBlocks.WHITE_CHALK_SLAB.get().asItem(), NSBlocks.LIGHT_GRAY_CHALK_SLAB.get().asItem());
    consumer.accept(NSBlocks.LIGHT_GRAY_CHALK_SLAB.get().asItem(), NSBlocks.GRAY_CHALK_SLAB.get().asItem());
    consumer.accept(NSBlocks.GRAY_CHALK_SLAB.get().asItem(), NSBlocks.BLACK_CHALK_SLAB.get().asItem());
    consumer.accept(NSBlocks.BLACK_CHALK_SLAB.get().asItem(), NSBlocks.BROWN_CHALK_SLAB.get().asItem());
    consumer.accept(NSBlocks.BROWN_CHALK_SLAB.get().asItem(), NSBlocks.RED_CHALK_SLAB.get().asItem());
    consumer.accept(NSBlocks.RED_CHALK_SLAB.get().asItem(), NSBlocks.ORANGE_CHALK_SLAB.get().asItem());
    consumer.accept(NSBlocks.ORANGE_CHALK_SLAB.get().asItem(), NSBlocks.YELLOW_CHALK_SLAB.get().asItem());
    consumer.accept(NSBlocks.YELLOW_CHALK_SLAB.get().asItem(), NSBlocks.LIME_CHALK_SLAB.get().asItem());
    consumer.accept(NSBlocks.LIME_CHALK_SLAB.get().asItem(), NSBlocks.GREEN_CHALK_SLAB.get().asItem());
    consumer.accept(NSBlocks.GREEN_CHALK_SLAB.get().asItem(), NSBlocks.CYAN_CHALK_SLAB.get().asItem());
    consumer.accept(NSBlocks.CYAN_CHALK_SLAB.get().asItem(), NSBlocks.LIGHT_BLUE_CHALK_SLAB.get().asItem());
    consumer.accept(NSBlocks.LIGHT_BLUE_CHALK_SLAB.get().asItem(), NSBlocks.BLUE_CHALK_SLAB.get().asItem());
    consumer.accept(NSBlocks.BLUE_CHALK_SLAB.get().asItem(), NSBlocks.PURPLE_CHALK_SLAB.get().asItem());
    consumer.accept(NSBlocks.PURPLE_CHALK_SLAB.get().asItem(), NSBlocks.MAGENTA_CHALK_SLAB.get().asItem());
    consumer.accept(NSBlocks.MAGENTA_CHALK_SLAB.get().asItem(), NSBlocks.PINK_CHALK_SLAB.get().asItem());

    consumer.accept(Items.PINK_CANDLE, NSBlocks.PAPER_LANTERN.get().asItem());
    consumer.accept(NSBlocks.PAPER_LANTERN.get().asItem(), NSBlocks.WHITE_PAPER_LANTERN.get().asItem());
    consumer.accept(NSBlocks.WHITE_PAPER_LANTERN.get().asItem(), NSBlocks.LIGHT_GRAY_PAPER_LANTERN.get().asItem());
    consumer.accept(NSBlocks.LIGHT_GRAY_PAPER_LANTERN.get().asItem(), NSBlocks.GRAY_PAPER_LANTERN.get().asItem());
    consumer.accept(NSBlocks.GRAY_PAPER_LANTERN.get().asItem(), NSBlocks.BLACK_PAPER_LANTERN.get().asItem());
    consumer.accept(NSBlocks.BLACK_PAPER_LANTERN.get().asItem(), NSBlocks.BROWN_PAPER_LANTERN.get().asItem());
    consumer.accept(NSBlocks.BROWN_PAPER_LANTERN.get().asItem(), NSBlocks.RED_PAPER_LANTERN.get().asItem());
    consumer.accept(NSBlocks.RED_PAPER_LANTERN.get().asItem(), NSBlocks.ORANGE_PAPER_LANTERN.get().asItem());
    consumer.accept(NSBlocks.ORANGE_PAPER_LANTERN.get().asItem(), NSBlocks.YELLOW_PAPER_LANTERN.get().asItem());
    consumer.accept(NSBlocks.YELLOW_PAPER_LANTERN.get().asItem(), NSBlocks.LIME_PAPER_LANTERN.get().asItem());
    consumer.accept(NSBlocks.LIME_PAPER_LANTERN.get().asItem(), NSBlocks.GREEN_PAPER_LANTERN.get().asItem());
    consumer.accept(NSBlocks.GREEN_PAPER_LANTERN.get().asItem(), NSBlocks.CYAN_PAPER_LANTERN.get().asItem());
    consumer.accept(NSBlocks.CYAN_PAPER_LANTERN.get().asItem(), NSBlocks.LIGHT_BLUE_PAPER_LANTERN.get().asItem());
    consumer.accept(NSBlocks.LIGHT_BLUE_PAPER_LANTERN.get().asItem(), NSBlocks.BLUE_PAPER_LANTERN.get().asItem());
    consumer.accept(NSBlocks.BLUE_PAPER_LANTERN.get().asItem(), NSBlocks.PURPLE_PAPER_LANTERN.get().asItem());
    consumer.accept(NSBlocks.PURPLE_PAPER_LANTERN.get().asItem(), NSBlocks.MAGENTA_PAPER_LANTERN.get().asItem());
    consumer.accept(NSBlocks.MAGENTA_PAPER_LANTERN.get().asItem(), NSBlocks.PINK_PAPER_LANTERN.get().asItem());
  }
  public static void ingredients(BiConsumer<ItemLike, ItemLike> consumer) {
    consumer.accept(Items.AMETHYST_SHARD, NSBlocks.CALCITE_SHARD.get());
    consumer.accept(Items.HONEYCOMB, NSBlocks.CHALK_POWDER.get());
    consumer.accept(Items.BOWL, NSBlocks.COCONUT_SHELL.get());
  }
  public static void combat(BiConsumer<ItemLike, ItemLike> consumer) {
    consumer.accept(Items.ARROW, NSBlocks.CHEESE_ARROW.get());
  }
  public static void foodAndDrinks(BiConsumer<ItemLike, ItemLike> consumer) {
    consumer.accept(Items.BEETROOT, NSBlocks.COCONUT_HALF.get());
    consumer.accept(NSBlocks.COCONUT_HALF.get(), NSBlocks.DESERT_TURNIP.get());
    consumer.accept(NSBlocks.DESERT_TURNIP.get(), NSBlocks.OLIVES.get());
    consumer.accept(Items.BREAD, NSBlocks.WHOLE_PIZZA.get());
    consumer.accept(NSBlocks.WHOLE_PIZZA.get(), NSBlocks.THREE_QUARTERS_PIZZA.get());
    consumer.accept(NSBlocks.THREE_QUARTERS_PIZZA.get(), NSBlocks.HALF_PIZZA.get());
    consumer.accept(NSBlocks.HALF_PIZZA.get(), NSBlocks.QUARTER_PIZZA.get());
    consumer.accept(Items.MILK_BUCKET, NSBlocks.CHEESE_BUCKET.get());
  }
  public static void addAllAfterFirst(BiConsumer<ItemLike, ItemLike> consumer, ArrayList<ItemLike> itemStacks) {
    for (int i = 1; i < itemStacks.size(); i++) {
      consumer.accept(itemStacks.get(i - 1).asItem(), itemStacks.get(i).asItem());
    }
  }

}
