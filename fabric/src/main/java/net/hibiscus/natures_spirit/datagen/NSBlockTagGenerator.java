package net.hibiscus.natures_spirit.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.hibiscus.natures_spirit.platform.services.IRegistryHelper;
import net.hibiscus.natures_spirit.registration.NSBlocks;
import net.hibiscus.natures_spirit.registration.NSTags;
import net.hibiscus.natures_spirit.registration.NSTags.Blocks;
import net.hibiscus.natures_spirit.registration.sets.StoneSet;
import net.hibiscus.natures_spirit.registration.sets.colored_sets.ColoredSet;
import net.hibiscus.natures_spirit.registration.sets.plant_sets.FlowerSet;
import net.hibiscus.natures_spirit.registration.sets.tree_sets.TreeSet;
import net.hibiscus.natures_spirit.registration.sets.tree_sets.VinesTreeSet;
import net.hibiscus.natures_spirit.registration.sets.wood_sets.*;
import net.hibiscus.natures_spirit.util.NSBlockItemHolder;
import net.hibiscus.natures_spirit.util.NSHolder;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LeavesBlock;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import static net.hibiscus.natures_spirit.registration.NSBlocks.*;

public class NSBlockTagGenerator extends FabricTagProvider.BlockTagProvider {

  public NSBlockTagGenerator(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
    super(output, registriesFuture);
  }

  private void addTreeTags(List<TreeSet> trees) {
    for(TreeSet treeSet: trees) {
      if (treeSet instanceof VinesTreeSet vinesTreeSet) {
        tag(BlockTags.CLIMBABLE).add(vinesTreeSet.getVinesPlant().getKey(), vinesTreeSet.getVines().getKey());
        tag(BlockTags.REPLACEABLE_BY_TREES).add(vinesTreeSet.getVinesPlant().getKey(), vinesTreeSet.getVines().getKey());
      }
      tag(BlockTags.SAPLINGS).add(treeSet.getSapling().getKey());
    }
    for (NSBlockItemHolder<? extends LeavesBlock> block : IRegistryHelper.LEAVES) {
      tag(BlockTags.MINEABLE_WITH_HOE).add(block.getKey());
      tag(BlockTags.LEAVES).add(block.getKey());
    }
  }

  private void addWoodTags(List<AWoodSet> woods) {
    for (AWoodSet woodSet : woods) {

      tag(BlockTags.PLANKS).add(woodSet.getPlanks().getKey());
      tag(BlockTags.WOODEN_BUTTONS).add(woodSet.getButton().getKey());
      tag(BlockTags.WOODEN_DOORS).add(woodSet.getDoor().getKey());
      tag(BlockTags.WOODEN_STAIRS).add(woodSet.getStairs().getKey());
      tag(BlockTags.WOODEN_SLABS).add(woodSet.getSlab().getKey());
      tag(BlockTags.WOODEN_FENCES).add(woodSet.getFence().getKey());

      if (woodSet instanceof ALogWoodSet logWoodSet) {
        tag(woodSet.getBlockLogsTag()).add(logWoodSet.getStrippedLog().getKey(), logWoodSet.getLog().getKey());
        tag(NSTags.Blocks.STRIPPED_LOGS).add(logWoodSet.getStrippedLog().getKey());
        tag(BlockTags.OVERWORLD_NATURAL_LOGS).add(logWoodSet.getLog().getKey());
        if (woodSet instanceof BarkWoodSet barkWoodSet) {
          tag(woodSet.getBlockLogsTag()).add(barkWoodSet.getStrippedWood().getKey(), barkWoodSet.getWood().getKey());
          tag(Blocks.STRIPPED_WOODS).add(barkWoodSet.getStrippedWood().getKey());
        }
      } else if (woodSet instanceof JoshuaWoodSet joshuaWoodSet) {
        tag(woodSet.getBlockLogsTag()).add(joshuaWoodSet.getStrippedJoshuaLog().getKey(), joshuaWoodSet.getJoshuaLog().getKey(), joshuaWoodSet.getStrippedBundle().getKey(), joshuaWoodSet.getBundle().getKey());
        tag(NSTags.Blocks.STRIPPED_LOGS).add(joshuaWoodSet.getStrippedJoshuaLog().getKey(), joshuaWoodSet.getStrippedBundle().getKey());
        tag(BlockTags.OVERWORLD_NATURAL_LOGS).add(joshuaWoodSet.getJoshuaLog().getKey());
      }
      if (!(woodSet instanceof NetherWoodSet)) {
        tag(BlockTags.LOGS_THAT_BURN).addTag(woodSet.getBlockLogsTag());
      }
      if (woodSet instanceof Mosaic mosaic) {
        tag(Blocks.MOSAICS).add(mosaic.getMosaicSlab().getKey());
        tag(Blocks.MOSAIC_SLABS).add(mosaic.getMosaicSlab().getKey());
        tag(Blocks.MOSAIC_STAIRS).add(mosaic.getMosaicStairs().getKey());
        tag(BlockTags.MINEABLE_WITH_AXE).add(mosaic.getMosaic().getKey());
        tag(BlockTags.WOODEN_SLABS).add(mosaic.getMosaicSlab().getKey());
        tag(BlockTags.WOODEN_STAIRS).add(mosaic.getMosaicStairs().getKey());
      }

      tag(BlockTags.WOODEN_TRAPDOORS).add(woodSet.getTrapDoor().getKey());
      tag(BlockTags.STANDING_SIGNS).add(woodSet.getSign().getKey());
      tag(BlockTags.WALL_SIGNS).add(woodSet.getWallSign().getKey());
      tag(BlockTags.WOODEN_PRESSURE_PLATES).add(woodSet.getPressurePlate().getKey());
      tag(BlockTags.FENCE_GATES).add(woodSet.getFenceGate().getKey());
      tag(BlockTags.CEILING_HANGING_SIGNS).add(woodSet.getHangingSign().getKey());
      tag(BlockTags.WALL_HANGING_SIGNS).add(woodSet.getHangingWallSign().getKey());
    }
  }

  private void addStoneTags(List<StoneSet> stones) {
    for (StoneSet stoneSet : stones) {
      tag(BlockTags.MINEABLE_WITH_PICKAXE).addAll(stoneSet.getAllBlocks().stream().map(NSHolder::getKey).toList());
      tag(NSTags.CommonBlocks.STONES).add(stoneSet.getBase().getKey());
      if (stoneSet.hasTiles()) {
        tag(BlockTags.SLABS).add(stoneSet.getTilesSlab().getKey());
        tag(BlockTags.STAIRS).add(stoneSet.getTilesStairs().getKey());
        tag(BlockTags.WALLS).add(stoneSet.getTilesWall().getKey());
      }
      if (stoneSet.hasCobbled()) {
        tag(NSTags.CommonBlocks.COBBLESTONES).add(stoneSet.getCobbled().getKey());
        tag(BlockTags.SLABS).add(stoneSet.getCobbledSlab().getKey());
        tag(BlockTags.STAIRS).add(stoneSet.getCobbledStairs().getKey());
        tag(BlockTags.WALLS).add(stoneSet.getCobbledWall().getKey());
        if (stoneSet.hasMossy()) {
          tag(BlockTags.SLABS).add(stoneSet.getMossyCobbledSlab().getKey());
          tag(BlockTags.STAIRS).add(stoneSet.getMossyCobbledStairs().getKey());
          tag(BlockTags.WALLS).add(stoneSet.getMossyCobbledWall().getKey());
        }
      }
      if (stoneSet.hasMossy()) {
        tag(BlockTags.SLABS).add(stoneSet.getMossyBricksSlab().getKey());
        tag(BlockTags.STAIRS).add(stoneSet.getMossyBricksStairs().getKey());
        tag(BlockTags.WALLS).add(stoneSet.getMossyBricksWall().getKey());
      }
      tag(BlockTags.SLABS).add(stoneSet.getPolishedSlab().getKey(), stoneSet.getBricksSlab().getKey(), stoneSet.getBaseSlab().getKey());
      tag(BlockTags.STAIRS).add(stoneSet.getPolishedStairs().getKey(), stoneSet.getBricksStairs().getKey(), stoneSet.getBaseStairs().getKey());
      tag(BlockTags.WALLS).add(stoneSet.getPolishedWall().getKey(), stoneSet.getBricksWall().getKey());
    }
  }

  @Override
  protected void addTags(HolderLookup.Provider arg) {

    addWoodTags(NSBlocks.getWoodSets());
    addStoneTags(NSBlocks.getStoneSets());
    addTreeTags(NSBlocks.getTreeSets());

    for (ColoredSet<? extends Block> coloredSet: NSBlocks.getColoredSets()) {
      tag(coloredSet.getBlockTag()).addAll(coloredSet.getAllBlocks().values().stream().map(NSHolder::getKey).toList());
      if (coloredSet.getBaseBlock() != null) {
        tag(coloredSet.getBlockTag()).add(coloredSet.getBaseBlock().getKey());
      }
    }

    tag(BlockTags.FLOWER_POTS).addAll(IRegistryHelper.FLOWER_POTS.stream().map(NSHolder::getKey).toList());

    for (FlowerSet flowerSet : NSBlocks.getFlowerSets()) {
      if (flowerSet.isTall()) {
        tag(BlockTags.TALL_FLOWERS).add(flowerSet.getFlowerBlock().getKey());
      } else {
        tag(BlockTags.SMALL_FLOWERS).add(flowerSet.getFlowerBlock().getKey());
      }
      tag(BlockTags.SWORD_EFFICIENT).add(flowerSet.getFlowerBlock().getKey());
      tag(BlockTags.REPLACEABLE_BY_TREES).add(flowerSet.getFlowerBlock().getKey());
    }

    tag(BlockTags.REPLACEABLE).add(AZOLLA.getKey());
    tag(BlockTags.TALL_FLOWERS).add(CATTAIL.getKey());
    tag(BlockTags.FLOWERS).add(
        LOTUS_FLOWER.getKey(),
        NSBlocks.BLUE_WISTERIA_TREE_SET.getVines().getKey(),
        NSBlocks.WHITE_WISTERIA_TREE_SET.getVines().getKey(),
        NSBlocks.PINK_WISTERIA_TREE_SET.getVines().getKey(),
        NSBlocks.PURPLE_WISTERIA_TREE_SET.getVines().getKey(),
        NSBlocks.BLUE_WISTERIA_TREE_SET.getVinesPlant().getKey(),
        NSBlocks.WHITE_WISTERIA_TREE_SET.getVinesPlant().getKey(),
        NSBlocks.PINK_WISTERIA_TREE_SET.getVinesPlant().getKey(),
        NSBlocks.PURPLE_WISTERIA_TREE_SET.getVinesPlant().getKey(),
        NSBlocks.BLUE_WISTERIA_TREE_SET.getLeaves().getKey(),
        NSBlocks.WHITE_WISTERIA_TREE_SET.getLeaves().getKey(),
        NSBlocks.PINK_WISTERIA_TREE_SET.getLeaves().getKey(),
        NSBlocks.PURPLE_WISTERIA_TREE_SET.getLeaves().getKey()
    );
    tag(Blocks.ALLUAUDIA_BLOCKS).add(STRIPPED_ALLUAUDIA_BUNDLE.getKey(), ALLUAUDIA_BUNDLE.getKey(), ALLUAUDIA.getKey(), STRIPPED_ALLUAUDIA.getKey());
    tag(BlockTags.CLIMBABLE).add(
        NSBlocks.BLUE_WISTERIA_TREE_SET.getVines().getKey(),
        NSBlocks.WHITE_WISTERIA_TREE_SET.getVines().getKey(),
        NSBlocks.PINK_WISTERIA_TREE_SET.getVines().getKey(),
        NSBlocks.PURPLE_WISTERIA_TREE_SET.getVines().getKey(),
        NSBlocks.BLUE_WISTERIA_TREE_SET.getVinesPlant().getKey(),
        NSBlocks.WHITE_WISTERIA_TREE_SET.getVinesPlant().getKey(),
        NSBlocks.PINK_WISTERIA_TREE_SET.getVinesPlant().getKey(),
        NSBlocks.PURPLE_WISTERIA_TREE_SET.getVinesPlant().getKey()
    );
    tag(BlockTags.BEE_GROWABLES).add(
        LOTUS_FLOWER.getKey(),
        NSBlocks.BLUE_WISTERIA_TREE_SET.getVines().getKey(),
        NSBlocks.WHITE_WISTERIA_TREE_SET.getVines().getKey(),
        NSBlocks.PINK_WISTERIA_TREE_SET.getVines().getKey(),
        NSBlocks.PURPLE_WISTERIA_TREE_SET.getVines().getKey(),
        NSBlocks.BLUE_WISTERIA_TREE_SET.getVinesPlant().getKey(),
        NSBlocks.WHITE_WISTERIA_TREE_SET.getVinesPlant().getKey(),
        NSBlocks.PINK_WISTERIA_TREE_SET.getVinesPlant().getKey(),
        NSBlocks.PURPLE_WISTERIA_TREE_SET.getVinesPlant().getKey()
    );
    tag(BlockTags.DEAD_BUSH_MAY_PLACE_ON).addTag(KAOLIN_COLORED_SET.getBlockTag());
    tag(BlockTags.DIRT).add(SANDY_SOIL.getKey(), CHERT.getBase().getKey(), RED_MOSS_BLOCK.getKey());
    tag(BlockTags.OVERWORLD_CARVER_REPLACEABLES).add(PINK_SANDSTONE.getKey(), RED_MOSS_BLOCK.getKey()).addTag(KAOLIN_COLORED_SET.getBlockTag());
    tag(BlockTags.CROPS).add(DESERT_TURNIP_STEM.getKey());
    tag(BlockTags.MAINTAINS_FARMLAND).add(DESERT_TURNIP_STEM.getKey());
    tag(BlockTags.MINEABLE_WITH_HOE).add(
        SCORCHED_GRASS.getKey(),
        TALL_SCORCHED_GRASS.getKey(),
        BEACH_GRASS.getKey(),
        TALL_BEACH_GRASS.getKey(),
        SEDGE_GRASS.getKey(),
        TALL_SEDGE_GRASS.getKey(),
        LARGE_FLAXEN_FERN.getKey(),
        FLAXEN_FERN.getKey(),
        LARGE_LUSH_FERN.getKey(),
        LUSH_FERN.getKey(),
        TALL_MELIC_GRASS.getKey(),
        MELIC_GRASS.getKey(),
        FRIGID_GRASS.getKey(),
        TALL_FRIGID_GRASS.getKey(),
        OAT_GRASS.getKey(),
        TALL_OAT_GRASS.getKey(),
        RED_BEARBERRIES.getKey(),
        GREEN_BEARBERRIES.getKey(),
        PURPLE_BEARBERRIES.getKey(),
        RED_BITTER_SPROUTS.getKey(),
        PURPLE_BITTER_SPROUTS.getKey(),
        GREEN_BITTER_SPROUTS.getKey(),
        NSBlocks.COCONUT_THATCH.getKey(),
        NSBlocks.COCONUT_THATCH_STAIRS.getKey(),
        NSBlocks.COCONUT_THATCH_CARPET.getKey(),
        NSBlocks.COCONUT_THATCH_SLAB.getKey(),
        NSBlocks.EVERGREEN_THATCH.getKey(),
        NSBlocks.EVERGREEN_THATCH_STAIRS.getKey(),
        NSBlocks.EVERGREEN_THATCH_CARPET.getKey(),
        NSBlocks.EVERGREEN_THATCH_SLAB.getKey(),
        NSBlocks.XERIC_THATCH.getKey(),
        NSBlocks.XERIC_THATCH_STAIRS.getKey(),
        NSBlocks.XERIC_THATCH_CARPET.getKey(),
        NSBlocks.XERIC_THATCH_SLAB.getKey(),
        RED_MOSS_BLOCK.getKey(),
        RED_MOSS_CARPET.getKey(), ORNATE_SUCCULENT.getKey(), AUREATE_SUCCULENT.getKey(), SAGE_SUCCULENT.getKey(), FOAMY_SUCCULENT.getKey(), IMPERIAL_SUCCULENT.getKey(), REGAL_SUCCULENT.getKey());
    tag(BlockTags.SWORD_EFFICIENT).add(
        SCORCHED_GRASS.getKey(),
        TALL_SCORCHED_GRASS.getKey(),
        BEACH_GRASS.getKey(),
        TALL_BEACH_GRASS.getKey(),
        SEDGE_GRASS.getKey(),
        TALL_SEDGE_GRASS.getKey(),
        LARGE_FLAXEN_FERN.getKey(),
        FLAXEN_FERN.getKey(),
        SHIITAKE_MUSHROOM.getKey(),
        GRAY_POLYPORE.getKey(),
        FRIGID_GRASS.getKey(),
        TALL_FRIGID_GRASS.getKey(),
        OAT_GRASS.getKey(),
        TALL_OAT_GRASS.getKey(),
        LARGE_LUSH_FERN.getKey(),
        LUSH_FERN.getKey(),
        TALL_MELIC_GRASS.getKey(),
        MELIC_GRASS.getKey(),
        RED_BEARBERRIES.getKey(),
        GREEN_BEARBERRIES.getKey(),
        PURPLE_BEARBERRIES.getKey(),
        RED_BITTER_SPROUTS.getKey(),
        PURPLE_BITTER_SPROUTS.getKey(),
        GREEN_BITTER_SPROUTS.getKey());
    tag(BlockTags.REPLACEABLE_BY_TREES).add(
        SCORCHED_GRASS.getKey(),
        TALL_SCORCHED_GRASS.getKey(),
        BEACH_GRASS.getKey(),
        TALL_BEACH_GRASS.getKey(),
        SEDGE_GRASS.getKey(),
        TALL_SEDGE_GRASS.getKey(),
        LARGE_FLAXEN_FERN.getKey(),
        FLAXEN_FERN.getKey(),
        FRIGID_GRASS.getKey(),
        TALL_FRIGID_GRASS.getKey(),
        OAT_GRASS.getKey(),
        TALL_OAT_GRASS.getKey(),
        LARGE_LUSH_FERN.getKey(),
        LUSH_FERN.getKey(),
        TALL_MELIC_GRASS.getKey(),
        MELIC_GRASS.getKey(),
        NSBlocks.BLUE_WISTERIA_TREE_SET.getVines().getKey(),
        NSBlocks.WHITE_WISTERIA_TREE_SET.getVines().getKey(),
        NSBlocks.PINK_WISTERIA_TREE_SET.getVines().getKey(),
        NSBlocks.PURPLE_WISTERIA_TREE_SET.getVines().getKey(),
        NSBlocks.BLUE_WISTERIA_TREE_SET.getVinesPlant().getKey(),
        NSBlocks.WHITE_WISTERIA_TREE_SET.getVinesPlant().getKey(),
        NSBlocks.PINK_WISTERIA_TREE_SET.getVinesPlant().getKey(),
        NSBlocks.PURPLE_WISTERIA_TREE_SET.getVinesPlant().getKey(),
        AUREATE_SUCCULENT.getKey(),
        SAGE_SUCCULENT.getKey(),
        FOAMY_SUCCULENT.getKey(),
        IMPERIAL_SUCCULENT.getKey(),
        REGAL_SUCCULENT.getKey());

    tag(BlockTags.SAND).add(PINK_SAND.getKey(), SANDY_SOIL.getKey());
    tag(NSTags.CommonBlocks.SANDSTONE_BLOCKS).add(PINK_SANDSTONE.getKey(), CHISELED_PINK_SANDSTONE.getKey(), CUT_PINK_SANDSTONE.getKey(), SMOOTH_PINK_SANDSTONE.getKey());
    tag(NSTags.CommonBlocks.SANDSTONE_SLABS).add(PINK_SANDSTONE_SLAB.getKey(), CUT_PINK_SANDSTONE_SLAB.getKey(), SMOOTH_PINK_SANDSTONE_SLAB.getKey());
    tag(NSTags.CommonBlocks.SANDSTONE_STAIRS).add(PINK_SANDSTONE_STAIRS.getKey(), SMOOTH_PINK_SANDSTONE_STAIRS.getKey());
    tag(NSTags.CommonBlocks.SANDSTONE_WALLS).add(PINK_SANDSTONE_WALL.getKey());

    tag(BlockTags.SMELTS_TO_GLASS).add(PINK_SAND.getKey());

    tag(BlockTags.MINEABLE_WITH_SHOVEL).add(PINK_SAND.getKey(), SANDY_SOIL.getKey());
    tag(BlockTags.MINEABLE_WITH_PICKAXE)
        .addTag(KAOLIN_COLORED_SET.getBlockTag())
        .addTag(KAOLIN_STAIRS_COLORED_SET.getBlockTag())
        .addTag(KAOLIN_SLAB_COLORED_SET.getBlockTag())
        .addTag(KAOLIN_BRICKS_COLORED_SET.getBlockTag())
        .addTag(KAOLIN_BRICK_STAIRS_COLORED_SET.getBlockTag())
        .addTag(KAOLIN_BRICK_SLAB_COLORED_SET.getBlockTag())
        .addTag(CHALK_COLORED_SET.getBlockTag())
        .addTag(CHALK_STAIRS_COLORED_SET.getBlockTag())
        .addTag(CHALK_SLAB_COLORED_SET.getBlockTag())
        .add(CHERT_COAL_ORE.getKey(), CHERT_COPPER_ORE.getKey(), CHERT_DIAMOND_ORE.getKey(), CHERT_GOLD_ORE.getKey(), CHERT_EMERALD_ORE.getKey(), CHERT_IRON_ORE.getKey(), CHERT_LAPIS_ORE.getKey(), CHERT_REDSTONE_ORE.getKey(), PINK_SANDSTONE.getKey(),
            SMOOTH_PINK_SANDSTONE.getKey(), CUT_PINK_SANDSTONE.getKey(), PINK_SANDSTONE_STAIRS.getKey(), SMOOTH_PINK_SANDSTONE_STAIRS.getKey(), PINK_SANDSTONE_SLAB.getKey(), SMOOTH_PINK_SANDSTONE_SLAB.getKey(),
            CUT_PINK_SANDSTONE_SLAB.getKey(), PINK_SANDSTONE_WALL.getKey(), CHISELED_PINK_SANDSTONE.getKey());

    tag(BlockTags.STAIRS).add(PINK_SANDSTONE_STAIRS.getKey(), SMOOTH_PINK_SANDSTONE_STAIRS.getKey(), NSBlocks.EVERGREEN_THATCH_STAIRS.getKey(), NSBlocks.COCONUT_THATCH_STAIRS.getKey());
    tag(BlockTags.SLABS).add(PINK_SANDSTONE_SLAB.getKey(), SMOOTH_PINK_SANDSTONE_SLAB.getKey(), CUT_PINK_SANDSTONE_SLAB.getKey(), NSBlocks.EVERGREEN_THATCH_SLAB.getKey(), NSBlocks.COCONUT_THATCH_SLAB.getKey());
    tag(BlockTags.WALLS).add(PINK_SANDSTONE_WALL.getKey());

    tag(BlockTags.CAULDRONS).add(CHEESE_CAULDRON.getKey(), MILK_CAULDRON.getKey());
    tag(BlockTags.ENDERMAN_HOLDABLE).add(SHIITAKE_MUSHROOM.getKey());
    tag(BlockTags.MINEABLE_WITH_AXE).add(SHIITAKE_MUSHROOM.getKey(), SHIITAKE_MUSHROOM_BLOCK.getKey(), GRAY_POLYPORE.getKey(), GRAY_POLYPORE_BLOCK.getKey(), DESERT_TURNIP_BLOCK.getKey(), DESERT_TURNIP_ROOT_BLOCK.getKey(), DESERT_TURNIP_STEM.getKey(), PAPER_BLOCK.getKey(), PAPER_PANEL.getKey(), PAPER_DOOR.getKey(), PAPER_SIGN.getKey(), PAPER_WALL_SIGN.getKey(), PAPER_HANGING_SIGN.getKey(), PAPER_WALL_HANGING_SIGN.getKey(), FRAMED_PAPER_BLOCK.getKey(), FRAMED_PAPER_PANEL.getKey(), FRAMED_PAPER_DOOR.getKey(), FRAMED_PAPER_TRAPDOOR.getKey(), BLOOMING_PAPER_BLOCK.getKey(), BLOOMING_PAPER_DOOR.getKey(), BLOOMING_PAPER_TRAPDOOR.getKey(), BLOOMING_PAPER_PANEL.getKey()).addTag(Blocks.ALLUAUDIA_BLOCKS);

    tag(BlockTags.WOODEN_DOORS).add(PAPER_DOOR.getKey(), FRAMED_PAPER_DOOR.getKey(), BLOOMING_PAPER_DOOR.getKey());
    tag(BlockTags.WOODEN_TRAPDOORS).add(PAPER_TRAPDOOR.getKey(), FRAMED_PAPER_TRAPDOOR.getKey(), BLOOMING_PAPER_TRAPDOOR.getKey());
    tag(BlockTags.CEILING_HANGING_SIGNS).add(PAPER_HANGING_SIGN.getKey());
    tag(BlockTags.WALL_HANGING_SIGNS).add(PAPER_WALL_HANGING_SIGN.getKey());
    tag(BlockTags.STANDING_SIGNS).add(PAPER_SIGN.getKey());
    tag(BlockTags.WALL_SIGNS).add(PAPER_WALL_SIGN.getKey());

    tag(BlockTags.COAL_ORES).add(CHERT_COAL_ORE.getKey());
    tag(BlockTags.COPPER_ORES).add(CHERT_COPPER_ORE.getKey());
    tag(BlockTags.DIAMOND_ORES).add(CHERT_DIAMOND_ORE.getKey());
    tag(BlockTags.GOLD_ORES).add(CHERT_GOLD_ORE.getKey());
    tag(BlockTags.EMERALD_ORES).add(CHERT_EMERALD_ORE.getKey());
    tag(BlockTags.IRON_ORES).add(CHERT_IRON_ORE.getKey());
    tag(BlockTags.LAPIS_ORES).add(CHERT_LAPIS_ORE.getKey());
    tag(BlockTags.REDSTONE_ORES).add(CHERT_REDSTONE_ORE.getKey());
    tag(BlockTags.NEEDS_IRON_TOOL).add(CHERT_EMERALD_ORE.getKey(), CHERT_DIAMOND_ORE.getKey(), CHERT_GOLD_ORE.getKey(), CHERT_REDSTONE_ORE.getKey());
    tag(BlockTags.NEEDS_STONE_TOOL).add(CHERT_COPPER_ORE.getKey(), CHERT_IRON_ORE.getKey(), CHERT_LAPIS_ORE.getKey());

    tag(Blocks.CHERT_ORE_REPLACEABLES).addTag(KAOLIN_COLORED_SET.getBlockTag()).add(CHERT.getBase().getKey());
    tag(Blocks.SHIITAKE_MUSHROOM_GROW_BLOCK).addOptionalTag(BlockTags.MUSHROOM_GROW_BLOCK.location()).add(SHIITAKE_MUSHROOM.getKey());
    tag(Blocks.SUCCULENT_HORIZONTAL_PLACEMENT_OVERRIDE).addTag(BlockTags.LEAVES);
    tag(Blocks.SUCCULENT_VERTICAL_PLACEMENT_OVERRIDE).addTag(BlockTags.LEAVES).add(ALLUAUDIA.getKey(), STRIPPED_ALLUAUDIA.getKey(), reverseLookup(net.minecraft.world.level.block.Blocks.CACTUS));
    tag(Blocks.SUCCULENTS).add(ORNATE_SUCCULENT.getKey(), DROWSY_SUCCULENT.getKey(), AUREATE_SUCCULENT.getKey(), SAGE_SUCCULENT.getKey(), FOAMY_SUCCULENT.getKey(), IMPERIAL_SUCCULENT.getKey(), REGAL_SUCCULENT.getKey());
    tag(Blocks.WALL_SUCCULENTS).add(ORNATE_WALL_SUCCULENT.getKey(), DROWSY_WALL_SUCCULENT.getKey(), AUREATE_WALL_SUCCULENT.getKey(), SAGE_WALL_SUCCULENT.getKey(), FOAMY_WALL_SUCCULENT.getKey(), IMPERIAL_WALL_SUCCULENT.getKey(), REGAL_WALL_SUCCULENT.getKey());

    tag(Blocks.TURNIP_ROOT_REPLACEABLE).addTag(BlockTags.BASE_STONE_OVERWORLD).addTag(BlockTags.DIRT).addOptionalTag(BlockTags.TERRACOTTA.location()).addTag(BlockTags.SAND).addTag(NSTags.CommonBlocks.SANDSTONE_BLOCKS).addTag(KAOLIN_COLORED_SET.getBlockTag()).add(reverseLookup(net.minecraft.world.level.block.Blocks.AIR));
    tag(Blocks.TURNIP_STEM_GROWS_ON).add(CHERT.getBase().getKey()).addTag(BlockTags.DIRT).addOptionalTag(BlockTags.TERRACOTTA.location()).addTag(BlockTags.SAND).addTag(KAOLIN_COLORED_SET.getBlockTag()).add(DESERT_TURNIP_BLOCK.getKey(), DESERT_TURNIP_ROOT_BLOCK.getKey());

    tag(BlockTags.STONE_ORE_REPLACEABLES).add(TRAVERTINE.getBase().getKey());
    tag(BlockTags.BASE_STONE_OVERWORLD).add(TRAVERTINE.getBase().getKey(), CHERT.getBase().getKey());
    tag(BlockTags.STAIRS).addTag(CHALK_STAIRS_COLORED_SET.getBlockTag()).addTag(KAOLIN_STAIRS_COLORED_SET.getBlockTag()).addTag(KAOLIN_BRICK_STAIRS_COLORED_SET.getBlockTag());
    tag(BlockTags.SLABS).addTag(CHALK_SLAB_COLORED_SET.getBlockTag()).addTag(KAOLIN_SLAB_COLORED_SET.getBlockTag()).addTag(KAOLIN_BRICK_SLAB_COLORED_SET.getBlockTag());
    tag(Blocks.STRIPPED_LOGS).add(STRIPPED_ALLUAUDIA_BUNDLE.getKey(), STRIPPED_ALLUAUDIA.getKey());
    tag(NSTags.CommonBlocks.STRIPPED_LOGS).addTag(Blocks.STRIPPED_LOGS);
    tag(NSTags.CommonBlocks.STRIPPED_WOODS).addTag(Blocks.STRIPPED_WOODS);
  }
}
