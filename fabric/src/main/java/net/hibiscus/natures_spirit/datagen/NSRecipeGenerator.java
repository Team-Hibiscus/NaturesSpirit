package net.hibiscus.natures_spirit.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.hibiscus.natures_spirit.NaturesSpirit;
import net.hibiscus.natures_spirit.registration.*;
import net.hibiscus.natures_spirit.registration.sets.plant_sets.FlowerSet;
import net.hibiscus.natures_spirit.registration.sets.StoneSet;
import net.hibiscus.natures_spirit.registration.sets.wood_sets.*;
import net.hibiscus.natures_spirit.util.NSBlockItemHolder;
import net.hibiscus.natures_spirit.util.NSColors;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.BlockFamily;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.data.recipes.SingleItemRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CompletableFuture;

import static net.hibiscus.natures_spirit.NaturesSpirit.MOD_ID;
import static net.hibiscus.natures_spirit.registration.NSBlocks.*;
import static net.minecraft.data.BlockFamilies.familyBuilder;

public class NSRecipeGenerator extends FabricRecipeProvider {

  public NSRecipeGenerator(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registryLookup) {
    super(output, registryLookup);
  }

  public static final BlockFamily PINK_SANDSTONE_FAMILY = familyBuilder(NSBlocks.PINK_SANDSTONE.get()).wall(PINK_SANDSTONE_WALL.get()).stairs(PINK_SANDSTONE_STAIRS.get()).slab(PINK_SANDSTONE_SLAB.get()).chiseled(CHISELED_PINK_SANDSTONE.get()).cut(CUT_PINK_SANDSTONE.get()).dontGenerateModel().dontGenerateRecipe().getFamily();
  public static final BlockFamily CUT_PINK_SANDSTONE_FAMILY = familyBuilder(NSBlocks.CUT_PINK_SANDSTONE.get()).slab(CUT_PINK_SANDSTONE_SLAB.get()).dontGenerateModel().getFamily();
  public static final BlockFamily SMOOTH_PINK_SANDSTONE_FAMILY = familyBuilder(NSBlocks.SMOOTH_PINK_SANDSTONE.get()).slab(SMOOTH_PINK_SANDSTONE_SLAB.get()).stairs(SMOOTH_PINK_SANDSTONE_STAIRS.get()).dontGenerateModel().getFamily();


  public static void oneToOneConversionRecipe(RecipeOutput exporter, ItemLike output, ItemLike input, String group, int outputCount) {
    ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, output, outputCount).requires(input).group(group).unlockedBy(RecipeProvider.getHasName(input), RecipeProvider.has(input)).save(exporter, ResourceLocation.fromNamespaceAndPath(MOD_ID, RecipeProvider.getConversionRecipeName(output, input)));
  }

  public static void stonecutterResultFromBase(RecipeOutput exporter, RecipeCategory category, ItemLike output, ItemLike input) {
    stonecutterResultFromBase(exporter, category, output, input, 1);
  }

  public static void stonecutterResultFromBase(RecipeOutput exporter, RecipeCategory category, ItemLike output, ItemLike input, int count) {
    SingleItemRecipeBuilder.stonecutting(Ingredient.of(input), category, output, count).unlockedBy(RecipeProvider.getHasName(input), RecipeProvider.has(input)).save(exporter, ResourceLocation.fromNamespaceAndPath(MOD_ID, RecipeProvider.getConversionRecipeName(output, input) + "_stonecutting"));
  }

  private void generateWoodRecipes(List<AWoodSet> woods, RecipeOutput consumer) {
    for (AWoodSet woodSet : woods) {
      if (woodSet instanceof ALogWoodSet logWoodSet) {
        hangingSign(consumer, woodSet.getHangingSign().get(), logWoodSet.getStrippedLog().get());
        planksFromLogs(consumer, woodSet.getPlanks().get(), woodSet.getItemLogsTag(), 4);
        if (woodSet instanceof BarkWoodSet barkWoodSet) {
          woodFromLogs(consumer, barkWoodSet.getWood().get(), barkWoodSet.getLog().get());
          woodFromLogs(consumer, barkWoodSet.getStrippedWood().get(), barkWoodSet.getStrippedLog().get());
        }
      }
      if (woodSet instanceof JoshuaWoodSet joshuaWoodSet) {
        twoByTwoPacker(consumer, RecipeCategory.BUILDING_BLOCKS, joshuaWoodSet.getBundle().get(), joshuaWoodSet.getJoshuaLog().get());
        twoByTwoPacker(consumer, RecipeCategory.BUILDING_BLOCKS, joshuaWoodSet.getStrippedBundle().get(), joshuaWoodSet.getStrippedJoshuaLog().get());
        oneToOneConversionRecipe(consumer, woodSet.getPlanks().get(), joshuaWoodSet.getBundle().get(), "planks", 4);
        oneToOneConversionRecipe(consumer, woodSet.getPlanks().get(), joshuaWoodSet.getStrippedBundle().get(), "planks", 4);
        oneToOneConversionRecipe(consumer, woodSet.getPlanks().get(), joshuaWoodSet.getJoshuaLog().get(), "planks", 1);
        oneToOneConversionRecipe(consumer, woodSet.getPlanks().get(), joshuaWoodSet.getStrippedJoshuaLog().get(), "planks", 1);
        hangingSign(consumer, woodSet.getHangingSign().get(), joshuaWoodSet.getStrippedBundle().get());
      }
      if (woodSet instanceof Mosaic mosaic) {
        mosaicBuilder(consumer, RecipeCategory.BUILDING_BLOCKS, mosaic.getMosaic().get(), woodSet.getSlab().get());
        BlockFamily mosaicFamily = familyBuilder(mosaic.getMosaic().get()).stairs(mosaic.getMosaicStairs().get()).slab(mosaic.getMosaicSlab().get()).getFamily();
        generateRecipes(consumer, mosaicFamily, FeatureFlagSet.of(FeatureFlags.VANILLA));
      }
      woodenBoat(consumer, woodSet.getBoatItem().get(), woodSet.getPlanks().get());
      chestBoat(consumer, woodSet.getChestBoatItem().get(), woodSet.getBoatItem().get());
      BlockFamily family = familyBuilder(woodSet.getPlanks().get()).button(woodSet.getButton().get()).fence(woodSet.getFence().get()).fenceGate(woodSet.getFenceGate().get()).pressurePlate(woodSet.getPressurePlate().get()).sign(woodSet.getSign().get(), woodSet.getWallSign().get()).slab(woodSet.getSlab().get()).stairs(woodSet.getStairs().get()).door(woodSet.getDoor().get()).trapdoor(woodSet.getTrapDoor().get()).recipeGroupPrefix("wooden").recipeUnlockedBy("has_planks").getFamily();
      generateRecipes(consumer, family, FeatureFlagSet.of(FeatureFlags.VANILLA));
    }
  }

  private void generateFlowerRecipes(List<FlowerSet> flowers, RecipeOutput consumer) {
    for (FlowerSet flowerSet : flowers) {
      if (flowerSet.getDyeColor() != null) {
        oneToOneConversionRecipe(consumer, flowerSet.getDyeColor(), flowerSet.getFlowerBlock().get(), flowerSet.getDyeColor().toString(), flowerSet.getDyeNumber());
      }
    }
  }

  private void generateStoneRecipes(List<StoneSet> stones, RecipeOutput exporter) {
    for (StoneSet stoneSet : stones) {

      BlockFamily.Builder baseFamily = familyBuilder(stoneSet.getBase().get()).slab(stoneSet.getBaseSlab().get()).stairs(stoneSet.getBaseStairs().get());
      BlockFamily.Builder brickFamily = familyBuilder(stoneSet.getBricks().get()).slab(stoneSet.getBricksSlab().get()).stairs(stoneSet.getBricksStairs().get()).wall(stoneSet.getBricksWall().get());
      BlockFamily.Builder polishedFamily = familyBuilder(stoneSet.getPolished().get()).slab(stoneSet.getPolishedSlab().get()).stairs(stoneSet.getPolishedStairs().get()).wall(stoneSet.getPolishedWall().get());

      if (stoneSet.hasCracked()) {
        brickFamily.cracked(stoneSet.getCrackedBricks().get());
      }
      if (!stoneSet.hasCobbled()) {
        baseFamily.chiseled(stoneSet.getChiseled().get());
      }

      generateRecipes(exporter, baseFamily.getFamily(), FeatureFlagSet.of(FeatureFlags.VANILLA));
      generateRecipes(exporter, brickFamily.getFamily(), FeatureFlagSet.of(FeatureFlags.VANILLA));
      generateRecipes(exporter, polishedFamily.getFamily(), FeatureFlagSet.of(FeatureFlags.VANILLA));
      ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, stoneSet.getBricks().get(), 4).define('S', stoneSet.getPolished().get()).pattern("SS").pattern("SS").unlockedBy("has_polished_" + stoneSet.getName(), has(stoneSet.getPolished().get())).save(exporter);

      if (stoneSet.hasTiles()) {
        BlockFamily.Builder tilesFamily = familyBuilder(stoneSet.getTiles().get()).slab(stoneSet.getTilesSlab().get()).stairs(stoneSet.getTilesStairs().get()).wall(stoneSet.getTilesWall().get());
        if (stoneSet.hasCracked()) tilesFamily.cracked(stoneSet.getCrackedTiles().get());
        generateRecipes(exporter, tilesFamily.getFamily(), FeatureFlagSet.of(FeatureFlags.VANILLA));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, stoneSet.getTiles().get(), 4).define('S', stoneSet.getBricks().get()).pattern("SS").pattern("SS").unlockedBy("has_" + stoneSet.getName() + "_bricks", has(stoneSet.getBricks().get())).save(exporter);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, stoneSet.getTiles().get(), stoneSet.getPolished().get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, stoneSet.getTilesSlab().get(), stoneSet.getPolished().get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, stoneSet.getTilesStairs().get(), stoneSet.getPolished().get());
        stonecutterResultFromBase(exporter, RecipeCategory.DECORATIONS, stoneSet.getTilesWall().get(), stoneSet.getPolished().get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, stoneSet.getTiles().get(), stoneSet.getBricks().get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, stoneSet.getTilesSlab().get(), stoneSet.getBricks().get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, stoneSet.getTilesStairs().get(), stoneSet.getBricks().get());
        stonecutterResultFromBase(exporter, RecipeCategory.DECORATIONS, stoneSet.getTilesWall().get(), stoneSet.getBricks().get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, stoneSet.getTilesSlab().get(), stoneSet.getTiles().get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, stoneSet.getTilesStairs().get(), stoneSet.getTiles().get());
        stonecutterResultFromBase(exporter, RecipeCategory.DECORATIONS, stoneSet.getTilesWall().get(), stoneSet.getTiles().get());
      }
      if (stoneSet.hasCobbled()) {
        BlockFamily.Builder cobbledFamily = familyBuilder(stoneSet.getCobbled().get()).slab(stoneSet.getCobbledSlab().get()).stairs(stoneSet.getCobbledStairs().get()).wall(stoneSet.getCobbledWall().get()).chiseled(stoneSet.getChiseled().get());
        generateRecipes(exporter, cobbledFamily.getFamily(), FeatureFlagSet.of(FeatureFlags.VANILLA));
        if (stoneSet.hasMossy()) {
          BlockFamily.Builder mossyCobbledFamily = familyBuilder(stoneSet.getMossyCobbled().get()).slab(stoneSet.getMossyCobbledSlab().get()).stairs(stoneSet.getMossyCobbledStairs().get()).wall(stoneSet.getMossyCobbledWall().get());
          generateRecipes(exporter, mossyCobbledFamily.getFamily(), FeatureFlagSet.of(FeatureFlags.VANILLA));
          ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, stoneSet.getMossyCobbled().get()).requires(stoneSet.getCobbled().get()).requires(Blocks.MOSS_BLOCK).group("mossy_cobblestone").unlockedBy("has_moss_block", has(Blocks.MOSS_BLOCK)).save(exporter, ResourceLocation.fromNamespaceAndPath(MOD_ID, getConversionRecipeName(stoneSet.getMossyCobbled().get(), Blocks.MOSS_BLOCK)));
          ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, stoneSet.getMossyCobbled().get()).requires(stoneSet.getCobbled().get()).requires(Blocks.VINE).group("mossy_cobblestone").unlockedBy("has_vine", has(Blocks.VINE)).save(exporter, ResourceLocation.fromNamespaceAndPath(MOD_ID, getConversionRecipeName(stoneSet.getMossyCobbled().get(), Blocks.VINE)));
          stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, stoneSet.getMossyCobbledSlab().get(), stoneSet.getMossyCobbled().get(), 2);
          stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, stoneSet.getMossyCobbledStairs().get(), stoneSet.getMossyCobbled().get());
          stonecutterResultFromBase(exporter, RecipeCategory.DECORATIONS, stoneSet.getMossyCobbledWall().get(), stoneSet.getMossyCobbled().get());
        }
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(stoneSet.getCobbled().get()), RecipeCategory.BUILDING_BLOCKS, stoneSet.getBase().get(), 0.1F, 200).unlockedBy("has_cobbled_" + stoneSet.getName(), has(stoneSet.getCobbled().get())).save(exporter);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, stoneSet.getCobbledSlab().get(), stoneSet.getCobbled().get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, stoneSet.getCobbledStairs().get(), stoneSet.getCobbled().get());
        stonecutterResultFromBase(exporter, RecipeCategory.DECORATIONS, stoneSet.getCobbledWall().get(), stoneSet.getCobbled().get());
      }
      if (stoneSet.hasMossy()) {
        BlockFamily.Builder mossyBricksFamily = familyBuilder(stoneSet.getMossyBricks().get()).slab(stoneSet.getMossyBricksSlab().get()).stairs(stoneSet.getMossyBricksStairs().get()).wall(stoneSet.getMossyBricksWall().get());
        generateRecipes(exporter, mossyBricksFamily.getFamily(), FeatureFlagSet.of(FeatureFlags.VANILLA));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, stoneSet.getMossyBricks().get()).requires(stoneSet.getBricks().get()).requires(Blocks.VINE).group("mossy_stone_bricks").unlockedBy("has_vine", has(Blocks.VINE)).save(exporter, ResourceLocation.fromNamespaceAndPath(MOD_ID, getConversionRecipeName(stoneSet.getMossyBricks().get(), Blocks.VINE)));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, stoneSet.getMossyBricks().get()).requires(stoneSet.getBricks().get()).requires(Blocks.MOSS_BLOCK).group("mossy_stone_bricks").unlockedBy("has_moss_block", has(Blocks.MOSS_BLOCK)).save(exporter, ResourceLocation.fromNamespaceAndPath(MOD_ID, getConversionRecipeName(stoneSet.getMossyBricks().get(), Blocks.MOSS_BLOCK)));
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, stoneSet.getMossyBricksSlab().get(), stoneSet.getMossyBricks().get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, stoneSet.getMossyBricksStairs().get(), stoneSet.getMossyBricks().get());
        stonecutterResultFromBase(exporter, RecipeCategory.DECORATIONS, stoneSet.getMossyBricksWall().get(), stoneSet.getMossyBricks().get());
      }
      stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, stoneSet.getBaseSlab().get(), stoneSet.getBase().get(), 2);
      stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, stoneSet.getBaseStairs().get(), stoneSet.getBase().get());
      stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, stoneSet.getChiseled().get(), stoneSet.getBase().get());
      stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, stoneSet.getPolished().get(), stoneSet.getBase().get());
      stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, stoneSet.getPolishedSlab().get(), stoneSet.getBase().get(), 2);
      stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, stoneSet.getPolishedStairs().get(), stoneSet.getBase().get());
      stonecutterResultFromBase(exporter, RecipeCategory.DECORATIONS, stoneSet.getPolishedWall().get(), stoneSet.getBase().get());
      stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, stoneSet.getBricks().get(), stoneSet.getBase().get());
      stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, stoneSet.getBricksSlab().get(), stoneSet.getBase().get(), 2);
      stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, stoneSet.getBricksStairs().get(), stoneSet.getBase().get());
      stonecutterResultFromBase(exporter, RecipeCategory.DECORATIONS, stoneSet.getBricksWall().get(), stoneSet.getBase().get());
      if (stoneSet.hasTiles()) {
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, stoneSet.getTiles().get(), stoneSet.getBase().get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, stoneSet.getTilesSlab().get(), stoneSet.getBase().get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, stoneSet.getTilesStairs().get(), stoneSet.getBase().get());
        stonecutterResultFromBase(exporter, RecipeCategory.DECORATIONS, stoneSet.getTilesWall().get(), stoneSet.getBase().get());
      }
      stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, stoneSet.getPolishedSlab().get(), stoneSet.getPolished().get(), 2);
      stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, stoneSet.getPolishedStairs().get(), stoneSet.getPolished().get());
      stonecutterResultFromBase(exporter, RecipeCategory.DECORATIONS, stoneSet.getPolishedWall().get(), stoneSet.getPolished().get());
      stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, stoneSet.getBricks().get(), stoneSet.getPolished().get());
      stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, stoneSet.getBricksSlab().get(), stoneSet.getPolished().get(), 2);
      stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, stoneSet.getBricksStairs().get(), stoneSet.getPolished().get());
      stonecutterResultFromBase(exporter, RecipeCategory.DECORATIONS, stoneSet.getBricksWall().get(), stoneSet.getPolished().get());
      stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, stoneSet.getBricksSlab().get(), stoneSet.getBricks().get(), 2);
      stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, stoneSet.getBricksStairs().get(), stoneSet.getBricks().get());
      stonecutterResultFromBase(exporter, RecipeCategory.DECORATIONS, stoneSet.getBricksWall().get(), stoneSet.getBricks().get());
    }
  }

  public static void offer2x2CompactingTagRecipe(RecipeOutput exporter, RecipeCategory category, ItemLike output, TagKey<Item> input) {
    ShapedRecipeBuilder.shaped(category, output, 1).define('#', input).pattern("##").pattern("##").unlockedBy("has_evergreen_leaves", has(input)).save(exporter);
  }

  @Override
  protected ResourceLocation getRecipeIdentifier(ResourceLocation identifier) {
    return NaturesSpirit.id(identifier.getPath());
  }

  @Override
  public void buildRecipes(RecipeOutput exporter) {
    twoByTwoPacker(exporter, RecipeCategory.BUILDING_BLOCKS, ALLUAUDIA_BUNDLE.get(), ALLUAUDIA.get());
    twoByTwoPacker(exporter, RecipeCategory.BUILDING_BLOCKS, STRIPPED_ALLUAUDIA_BUNDLE.get(), STRIPPED_ALLUAUDIA.get());

    chiseledBuilder(RecipeCategory.BUILDING_BLOCKS, NSBlocks.CHISELED_PINK_SANDSTONE.get(), Ingredient.of(PINK_SANDSTONE_SLAB.get())).unlockedBy("has_pink_sandstone", has(NSBlocks.PINK_SANDSTONE.get())).unlockedBy("has_chiseled_pink_sandstone", has(CHISELED_PINK_SANDSTONE.get())).unlockedBy("has_cut_pink_sandstone", has(NSBlocks.CUT_PINK_SANDSTONE.get())).save(exporter);
    ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, NSBlocks.PINK_SANDSTONE.get()).define('#', PINK_SAND.get()).pattern("##").pattern("##").unlockedBy("has_sand", has(NSBlocks.PINK_SAND.get())).save(exporter);
    slabBuilder(RecipeCategory.BUILDING_BLOCKS, NSBlocks.PINK_SANDSTONE_SLAB.get(), Ingredient.of(NSBlocks.PINK_SANDSTONE.get(), NSBlocks.CHISELED_PINK_SANDSTONE.get())).unlockedBy("has_pink_sandstone", has(NSBlocks.PINK_SANDSTONE.get())).unlockedBy("has_chiseled_pink_sandstone", has(NSBlocks.CHISELED_PINK_SANDSTONE.get())).save(exporter);
    stairBuilder(NSBlocks.PINK_SANDSTONE_STAIRS.get(), Ingredient.of(NSBlocks.PINK_SANDSTONE.get(), NSBlocks.CHISELED_PINK_SANDSTONE.get(), NSBlocks.CUT_PINK_SANDSTONE.get())).unlockedBy("has_pink_sandstone", has(NSBlocks.PINK_SANDSTONE.get())).unlockedBy("has_chiseled_pink_sandstone", has(NSBlocks.CHISELED_PINK_SANDSTONE.get())).unlockedBy("has_cut_pink_sandstone", has(NSBlocks.CUT_PINK_SANDSTONE.get())).save(exporter);
    cut(exporter, RecipeCategory.BUILDING_BLOCKS, NSBlocks.CUT_PINK_SANDSTONE.get(), NSBlocks.PINK_SANDSTONE.get());
    wall(exporter, RecipeCategory.DECORATIONS, NSBlocks.PINK_SANDSTONE_WALL.get(), NSBlocks.PINK_SANDSTONE.get());
    SimpleCookingRecipeBuilder.smelting(Ingredient.of(NSBlocks.PINK_SANDSTONE.get()), RecipeCategory.BUILDING_BLOCKS, NSBlocks.SMOOTH_PINK_SANDSTONE.get().asItem(), 0.1F, 200).unlockedBy("has_pink_sandstone", has(NSBlocks.PINK_SANDSTONE.get())).save(exporter);
    stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, NSBlocks.CUT_PINK_SANDSTONE.get(), NSBlocks.PINK_SANDSTONE.get());
    stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, NSBlocks.PINK_SANDSTONE_SLAB.get(), NSBlocks.PINK_SANDSTONE.get(), 2);
    stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, NSBlocks.CUT_PINK_SANDSTONE_SLAB.get(), NSBlocks.PINK_SANDSTONE.get(), 2);
    stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, NSBlocks.CUT_PINK_SANDSTONE_SLAB.get(), NSBlocks.CUT_PINK_SANDSTONE.get(), 2);
    stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, NSBlocks.PINK_SANDSTONE_STAIRS.get(), NSBlocks.PINK_SANDSTONE.get());
    stonecutterResultFromBase(exporter, RecipeCategory.DECORATIONS, NSBlocks.PINK_SANDSTONE_WALL.get(), NSBlocks.PINK_SANDSTONE.get());
    stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, NSBlocks.CHISELED_PINK_SANDSTONE.get(), NSBlocks.PINK_SANDSTONE.get());
    stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, NSBlocks.SMOOTH_PINK_SANDSTONE_SLAB.get(), NSBlocks.SMOOTH_PINK_SANDSTONE.get(), 2);
    stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, NSBlocks.SMOOTH_PINK_SANDSTONE_STAIRS.get(), NSBlocks.SMOOTH_PINK_SANDSTONE.get());

    carpet(exporter, NSBlocks.COCONUT_THATCH_CARPET.get(), NSBlocks.COCONUT_THATCH.get());
    slab(exporter, RecipeCategory.BUILDING_BLOCKS, NSBlocks.COCONUT_THATCH_SLAB.get(), NSBlocks.COCONUT_THATCH.get());
    stairBuilder(NSBlocks.COCONUT_THATCH_STAIRS.get(), Ingredient.of(NSBlocks.COCONUT_THATCH.get())).unlockedBy(getHasName(NSBlocks.COCONUT_THATCH.get()), has(NSBlocks.COCONUT_THATCH.get())).save(exporter);
    twoByTwoPacker(exporter, RecipeCategory.BUILDING_BLOCKS, NSBlocks.COCONUT_THATCH.get(), COCONUT_TREE_SET.getLeaves().get());

    carpet(exporter, NSBlocks.EVERGREEN_THATCH_CARPET.get(), NSBlocks.EVERGREEN_THATCH.get());
    slab(exporter, RecipeCategory.BUILDING_BLOCKS, NSBlocks.EVERGREEN_THATCH_SLAB.get(), NSBlocks.EVERGREEN_THATCH.get());
    stairBuilder(NSBlocks.EVERGREEN_THATCH_STAIRS.get(), Ingredient.of(NSBlocks.EVERGREEN_THATCH.get())).unlockedBy(getHasName(NSBlocks.EVERGREEN_THATCH.get()), has(NSBlocks.EVERGREEN_THATCH.get())).save(exporter);
    offer2x2CompactingTagRecipe(exporter, RecipeCategory.BUILDING_BLOCKS, NSBlocks.EVERGREEN_THATCH.get(), NSTags.Items.EVERGREEN_LEAVES);

    carpet(exporter, NSBlocks.XERIC_THATCH_CARPET.get(), NSBlocks.XERIC_THATCH.get());
    slab(exporter, RecipeCategory.BUILDING_BLOCKS, NSBlocks.XERIC_THATCH_SLAB.get(), NSBlocks.XERIC_THATCH.get());
    stairBuilder(NSBlocks.XERIC_THATCH_STAIRS.get(), Ingredient.of(NSBlocks.XERIC_THATCH.get())).unlockedBy(getHasName(NSBlocks.XERIC_THATCH.get()), has(NSBlocks.XERIC_THATCH.get())).save(exporter);
    offer2x2CompactingTagRecipe(exporter, RecipeCategory.BUILDING_BLOCKS, NSBlocks.XERIC_THATCH.get(), NSTags.Items.XERIC_LEAVES);

    ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, NSBlocks.KAOLIN_BRICKS.get(), 4).define('S', NSBlocks.KAOLIN.get()).pattern("SS").pattern("SS").unlockedBy("has_kaolin", has(NSBlocks.KAOLIN.get())).save(exporter);
    
    for (NSColors.Color color: NSColors.COLORS) {
      NSBlockItemHolder<Block> brick = KAOLIN_BRICKS_COLORED_SET.getAllBlocks().get(color);
      NSBlockItemHolder<Block> kaolin = KAOLIN_COLORED_SET.getAllBlocks().get(color);
      ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, brick.get(), 4).define('S', kaolin.get()).pattern("SS").pattern("SS").unlockedBy("has_" + color.name() + "_kaolin", has(kaolin.get())).save(exporter); 
    }

    carpet(exporter, RED_MOSS_CARPET.get(), RED_MOSS_BLOCK.get());

    generateFlowerRecipes(NSBlocks.getFlowerSets(), exporter);
    generateWoodRecipes(NSBlocks.getWoodSets(), exporter);
    generateStoneRecipes(NSBlocks.getStoneSets(), exporter);

    oneToOneConversionRecipe(exporter, Items.BROWN_DYE, CATTAIL.get(), "brown_dye", 2);
    oneToOneConversionRecipe(exporter, Items.PINK_DYE, LOTUS_FLOWER.get(), "pink_dye", 1);
    oneToOneConversionRecipe(exporter, Items.WHITE_DYE, HELVOLA_FLOWER_ITEM.get(), "white_dye", 1);
    oneToOneConversionRecipe(exporter, Items.RED_DYE, ORNATE_SUCCULENT.get(), "red_dye", 1);
    oneToOneConversionRecipe(exporter, Items.LIME_DYE, DROWSY_SUCCULENT.get(), "lime_dye", 1);
    oneToOneConversionRecipe(exporter, Items.YELLOW_DYE, AUREATE_SUCCULENT.get(), "yellow_dye", 1);
    oneToOneConversionRecipe(exporter, Items.GREEN_DYE, SAGE_SUCCULENT.get(), "green_dye", 1);
    oneToOneConversionRecipe(exporter, Items.LIGHT_BLUE_DYE, FOAMY_SUCCULENT.get(), "light_blue_dye", 1);
    oneToOneConversionRecipe(exporter, Items.PURPLE_DYE, IMPERIAL_SUCCULENT.get(), "purple_dye", 1);
    oneToOneConversionRecipe(exporter, Items.PINK_DYE, REGAL_SUCCULENT.get(), "pink_dye", 1);
    
    threeByThreePacker(exporter, RecipeCategory.FOOD, NSBlocks.DESERT_TURNIP_BLOCK.get(), NSBlocks.DESERT_TURNIP.get(), "desert_turnip");
    twoByTwoPacker(exporter, RecipeCategory.BUILDING_BLOCKS, CHALK_COLORED_SET.getAllBlocks().get(NSColors.WHITE).get(), NSBlocks.CHALK_POWDER.get());

    oneToOneConversionRecipe(exporter, NSBlocks.COCONUT_HALF.get(), NSBlocks.COCONUT_BLOCK.get(), "coconut_half", 2);
    oneToOneConversionRecipe(exporter, Items.BOWL, NSBlocks.COCONUT_SHELL.get(), "bowl", 1);
    SimpleCookingRecipeBuilder.smelting(Ingredient.of(NSTags.Items.COCONUT_ITEMS), RecipeCategory.MISC, Items.CHARCOAL, 0.15F, 125).unlockedBy("has_coconut", has(NSTags.Items.COCONUT_ITEMS)).save(exporter, ResourceLocation.fromNamespaceAndPath(MOD_ID, "charcoal_from_coconuts"));

    generateRecipes(exporter, CUT_PINK_SANDSTONE_FAMILY, FeatureFlagSet.of(FeatureFlags.VANILLA));
    generateRecipes(exporter, SMOOTH_PINK_SANDSTONE_FAMILY, FeatureFlagSet.of(FeatureFlags.VANILLA));

  }
}
