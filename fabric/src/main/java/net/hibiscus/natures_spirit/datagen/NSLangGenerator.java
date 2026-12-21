package net.hibiscus.natures_spirit.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.hibiscus.natures_spirit.platform.FabricRegistryHelper;
import net.hibiscus.natures_spirit.registration.*;
import net.hibiscus.natures_spirit.registration.sets.colored_sets.ColoredSet;
import net.hibiscus.natures_spirit.registration.sets.plant_sets.FlowerSet;
import net.hibiscus.natures_spirit.registration.sets.StoneSet;
import net.hibiscus.natures_spirit.registration.sets.tree_sets.TreeSet;
import net.hibiscus.natures_spirit.registration.sets.wood_sets.AWoodSet;
import net.hibiscus.natures_spirit.util.NSBlockHolder;
import net.hibiscus.natures_spirit.util.NSBlockItemHolder;
import net.hibiscus.natures_spirit.util.NSColors;
import net.hibiscus.natures_spirit.util.NSHolder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.FlowerBlock;
import net.minecraft.world.level.block.FlowerPotBlock;

import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CompletableFuture;

import static net.hibiscus.natures_spirit.NaturesSpirit.MOD_ID;
import static net.hibiscus.natures_spirit.registration.NSBiomes.BIOMES;
import static net.hibiscus.natures_spirit.registration.NSBlocks.*;

class NSLangGenerator extends FabricLanguageProvider {

  protected NSLangGenerator(FabricDataOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
    super(dataOutput, registryLookup);
  }

  public static String capitalizeString(String string) {
    char[] chars = string.toLowerCase().toCharArray();
    boolean found = false;
    for (int i = 0; i < chars.length; i++) {
      if (!found && Character.isLetter(chars[i])) {
        chars[i] = Character.toUpperCase(chars[i]);
        found = true;
      } else if (Character.isWhitespace(chars[i]) || chars[i] == '.' || chars[i] == '\'') {
        found = false;
      }
    }
    return String.valueOf(chars);
  }

  private void generateBlockTranslations(Block block, TranslationBuilder translationBuilder) {
    String temp = capitalizeString(BuiltInRegistries.BLOCK.getKey(block).getPath().replace("_", " "));
    translationBuilder.add(block, temp);
  }

  private void generateItemTranslations(Item item, TranslationBuilder translationBuilder) {
    String temp = capitalizeString(BuiltInRegistries.ITEM.getKey(item).getPath().replace("_", " "));
    translationBuilder.add(item, temp);
  }

  private void generateItemTagTranslations(TagKey<Item> itemTag, TranslationBuilder translationBuilder) {
    String temp = capitalizeString(itemTag.location().getPath().replace("_", " "));
    translationBuilder.add(itemTag, temp);
  }
  private void generateBlockTagTranslations(TagKey<Block> blockTag, TranslationBuilder translationBuilder) {
    String temp = capitalizeString(blockTag.location().getPath().replace("_", " "));
    translationBuilder.add(blockTag, temp);
  }

  private void generateWoodTranslations(List<AWoodSet> woodSets, TranslationBuilder translationBuilder) {
    for (AWoodSet woodSet : woodSets) {
      for (NSBlockHolder<?> block : woodSet.getAllBlocks()) {
        generateBlockTranslations(block.get(), translationBuilder);
      }
      translationBuilder.add(woodSet.getBoatItem().get(), capitalizeString(woodSet.getName().replace("_", " ")) + " Boat");
      translationBuilder.add(woodSet.getChestBoatItem().get(), capitalizeString(woodSet.getName().replace("_", " ")) + " Boat with Chest");
    }
  }

  private void generateStoneTranslations(List<StoneSet> stones, TranslationBuilder translationBuilder) {
    for (StoneSet stoneSet : stones) {
      for (NSBlockItemHolder<?> block : stoneSet.getAllBlocks()) {
        generateBlockTranslations(block.get(), translationBuilder);
      }
    }
  }

  private void generateBiomeTranslations(TranslationBuilder translationBuilder) {
    for (ResourceKey<Biome> key : BIOMES) {
      ResourceLocation biome = key.location();
      translationBuilder.add("biome." + biome.getNamespace() + "." + biome.getPath(), capitalizeString(biome.getPath()).replace("_", " "));
    }
  }

  private void generateColoredTranslations(String group, TranslationBuilder translationBuilder) {
    translationBuilder.add("block." + MOD_ID + "." + group, capitalizeString(group.replace("_", " ")));
  }

  @Override
  public void generateTranslations(HolderLookup.Provider wrapperLookup, TranslationBuilder translationBuilder) {
    generateBiomeTranslations(translationBuilder);
    generateWoodTranslations(NSBlocks.getWoodSets(), translationBuilder);
    generateStoneTranslations(NSBlocks.getStoneSets(), translationBuilder);

    for (FlowerSet set: NSBlocks.getFlowerSets()) {
      generateBlockTranslations(set.getFlowerBlock().get(), translationBuilder);
    }

    for (NSBlockHolder<FlowerPotBlock> holder: FabricRegistryHelper.FLOWER_POTS) {
      generateBlockTranslations(holder.get(), translationBuilder);
    }

    for (TagKey<Item> tagKey: NSTags.Items.getAllTags()) {
      generateItemTagTranslations(tagKey, translationBuilder);
    }
    for (TagKey<Block> tagKey: NSTags.Blocks.getAllTags()) {
      generateBlockTagTranslations(tagKey, translationBuilder);
    }

    for (TreeSet treeSet: getTreeSets()) {
      for (NSBlockHolder<?> holder: treeSet.getAllBlocks()) {
        generateBlockTranslations(holder.get(), translationBuilder);
      }
    }

    generateBlockTranslations(YELLOW_ASPEN_LEAVES.get(), translationBuilder);
    generateBlockTranslations(WISTERIA_LEAVES.get(), translationBuilder);

    translationBuilder.add("itemGroup.natures_spirit.item_group", "Nature's Spirit");
    translationBuilder.add("stat.minecraft.eat_pizza_slice", "Pizza Slices Eaten");

    translationBuilder.add("advancements.adventure.kaolin_kill.description", "Kill a Zombie with a Kaolin block");
    translationBuilder.add("advancements.adventure.kaolin_kill.title", "You're Kaolin This!");
    translationBuilder.add("advancements.adventure.shoot_coconut.description", "Hit a Coconut with a projectile");
    translationBuilder.add("advancements.adventure.shoot_coconut.title", "Tropical Blast!");
    translationBuilder.add("advancements.adventure.collect_all_flowers.description", "Collect all flowers.");
    translationBuilder.add("advancements.adventure.collect_all_flowers.title", "Flower Power");
    translationBuilder.add("advancements.adventure.sandy_forage.description", "Follow the Roots of a Turnip to a Turnip block");
    translationBuilder.add("advancements.adventure.sandy_forage.title", "Sandy Forage");

    generateItemTranslations(CHALK_POWDER.get(), translationBuilder);
    generateItemTranslations(OLIVES.get(), translationBuilder);
    generateItemTranslations(DESERT_TURNIP.get(), translationBuilder);
    generateItemTranslations(CALCITE_SHARD.get(), translationBuilder);
    generateBlockTranslations(SMALL_CALCITE_BUD.get(),  translationBuilder);
    generateBlockTranslations(LARGE_CALCITE_BUD.get(),  translationBuilder);
    generateBlockTranslations(CALCITE_CLUSTER.get(), translationBuilder);
    generateBlockTranslations(OLIVE_BRANCH.get(), translationBuilder);
    generateBlockTranslations(TALL_SCORCHED_GRASS.get(), translationBuilder);
    generateBlockTranslations(PURPLE_BEARBERRIES.get(), translationBuilder);
    generateBlockTranslations(RED_BEARBERRIES.get(), translationBuilder);
    generateBlockTranslations(GREEN_BEARBERRIES.get(), translationBuilder);
    generateBlockTranslations(RED_BITTER_SPROUTS.get(), translationBuilder);
    generateBlockTranslations(PURPLE_BITTER_SPROUTS.get(), translationBuilder);
    generateBlockTranslations(GREEN_BITTER_SPROUTS.get(), translationBuilder);
    generateBlockTranslations(SCORCHED_GRASS.get(), translationBuilder);
    generateBlockTranslations(TALL_BEACH_GRASS.get(), translationBuilder);
    generateBlockTranslations(BEACH_GRASS.get(), translationBuilder);
    generateBlockTranslations(TALL_SEDGE_GRASS.get(), translationBuilder);
    generateBlockTranslations(SEDGE_GRASS.get(), translationBuilder);
    generateBlockTranslations(TALL_FRIGID_GRASS.get(), translationBuilder);
    generateBlockTranslations(FRIGID_GRASS.get(), translationBuilder);
    generateBlockTranslations(LARGE_FLAXEN_FERN.get(), translationBuilder);
    generateBlockTranslations(FLAXEN_FERN.get(), translationBuilder);
    generateBlockTranslations(TALL_OAT_GRASS.get(), translationBuilder);
    generateBlockTranslations(OAT_GRASS.get(), translationBuilder);
    generateBlockTranslations(LARGE_LUSH_FERN.get(), translationBuilder);
    generateBlockTranslations(LUSH_FERN.get(), translationBuilder);
    generateBlockTranslations(TALL_MELIC_GRASS.get(), translationBuilder);
    generateBlockTranslations(MELIC_GRASS.get(), translationBuilder);
    generateBlockTranslations(SHIITAKE_MUSHROOM.get(), translationBuilder);
    generateBlockTranslations(SHIITAKE_MUSHROOM_BLOCK.get(), translationBuilder);
    generateBlockTranslations(GRAY_POLYPORE.get(), translationBuilder);
    generateBlockTranslations(GRAY_POLYPORE_BLOCK.get(), translationBuilder);

    generateBlockTranslations(CATTAIL.get(), translationBuilder);
    generateBlockTranslations(DESERT_TURNIP_ROOT_BLOCK.get(), translationBuilder);
    generateBlockTranslations(DESERT_TURNIP_BLOCK.get(), translationBuilder);
    translationBuilder.add(HELVOLA_PAD_ITEM.get(), "Helvola Pad");
    generateItemTranslations(HELVOLA_FLOWER_ITEM.get(), translationBuilder);
    generateBlockTranslations(AZOLLA.get(), translationBuilder);
    generateBlockTranslations(LOTUS_FLOWER.get(), translationBuilder);
    generateBlockTranslations(LOTUS_STEM.get(), translationBuilder);
    generateBlockTranslations(RED_MOSS_BLOCK.get(), translationBuilder);
    generateBlockTranslations(RED_MOSS_CARPET.get(), translationBuilder);
    generateBlockTranslations(ALLUAUDIA.get(), translationBuilder);
    generateBlockTranslations(ALLUAUDIA_BUNDLE.get(), translationBuilder);
    generateBlockTranslations(STRIPPED_ALLUAUDIA.get(), translationBuilder);
    generateBlockTranslations(STRIPPED_ALLUAUDIA_BUNDLE.get(), translationBuilder);

    generateBlockTranslations(PAPER_BLOCK.get(), translationBuilder);
    generateBlockTranslations(FRAMED_PAPER_BLOCK.get(), translationBuilder);
    generateBlockTranslations(BLOOMING_PAPER_BLOCK.get(), translationBuilder);
    generateBlockTranslations(PAPER_DOOR.get(), translationBuilder);
    generateBlockTranslations(FRAMED_PAPER_DOOR.get(), translationBuilder);
    generateBlockTranslations(BLOOMING_PAPER_DOOR.get(), translationBuilder);
    generateBlockTranslations(PAPER_TRAPDOOR.get(), translationBuilder);
    generateBlockTranslations(BLOOMING_PAPER_TRAPDOOR.get(), translationBuilder);
    generateBlockTranslations(FRAMED_PAPER_TRAPDOOR.get(), translationBuilder);
    generateBlockTranslations(PAPER_SIGN.get(), translationBuilder);
    generateBlockTranslations(PAPER_HANGING_SIGN.get(), translationBuilder);
    generateBlockTranslations(PAPER_PANEL.get(), translationBuilder);
    generateBlockTranslations(FRAMED_PAPER_PANEL.get(), translationBuilder);
    generateBlockTranslations(BLOOMING_PAPER_PANEL.get(), translationBuilder);

    generateBlockTranslations(CHERT_COAL_ORE.get(), translationBuilder);
    generateBlockTranslations(CHERT_COPPER_ORE.get(), translationBuilder);
    generateBlockTranslations(CHERT_DIAMOND_ORE.get(), translationBuilder);
    generateBlockTranslations(CHERT_GOLD_ORE.get(), translationBuilder);
    generateBlockTranslations(CHERT_EMERALD_ORE.get(), translationBuilder);
    generateBlockTranslations(CHERT_IRON_ORE.get(), translationBuilder);
    generateBlockTranslations(CHERT_LAPIS_ORE.get(), translationBuilder);
    generateBlockTranslations(CHERT_REDSTONE_ORE.get(), translationBuilder);

    generateBlockTranslations(NSBlocks.COCONUT_BLOCK.get(), translationBuilder);
    generateItemTranslations(NSBlocks.COCONUT_SHELL.get(), translationBuilder);
    generateItemTranslations(NSBlocks.COCONUT_HALF.get(), translationBuilder);

    generateBlockTranslations(NSBlocks.COCONUT_THATCH.get(), translationBuilder);
    generateBlockTranslations(NSBlocks.COCONUT_THATCH_SLAB.get(), translationBuilder);
    generateBlockTranslations(NSBlocks.COCONUT_THATCH_STAIRS.get(), translationBuilder);
    generateBlockTranslations(NSBlocks.COCONUT_THATCH_CARPET.get(), translationBuilder);

    generateBlockTranslations(NSBlocks.EVERGREEN_THATCH.get(), translationBuilder);
    generateBlockTranslations(NSBlocks.EVERGREEN_THATCH_SLAB.get(), translationBuilder);
    generateBlockTranslations(NSBlocks.EVERGREEN_THATCH_STAIRS.get(), translationBuilder);
    generateBlockTranslations(NSBlocks.EVERGREEN_THATCH_CARPET.get(), translationBuilder);

    generateBlockTranslations(NSBlocks.XERIC_THATCH.get(), translationBuilder);
    generateBlockTranslations(NSBlocks.XERIC_THATCH_SLAB.get(), translationBuilder);
    generateBlockTranslations(NSBlocks.XERIC_THATCH_STAIRS.get(), translationBuilder);
    generateBlockTranslations(NSBlocks.XERIC_THATCH_CARPET.get(), translationBuilder);

    generateBlockTranslations(ORNATE_SUCCULENT.get(), translationBuilder);
    generateBlockTranslations(DROWSY_SUCCULENT.get(), translationBuilder);
    generateBlockTranslations(AUREATE_SUCCULENT.get(), translationBuilder);
    generateBlockTranslations(SAGE_SUCCULENT.get(), translationBuilder);
    generateBlockTranslations(FOAMY_SUCCULENT.get(), translationBuilder);
    generateBlockTranslations(IMPERIAL_SUCCULENT.get(), translationBuilder);
    generateBlockTranslations(REGAL_SUCCULENT.get(), translationBuilder);

    generateBlockTranslations(PINK_SAND.get(), translationBuilder);
    generateBlockTranslations(PINK_SANDSTONE.get(), translationBuilder);
    generateBlockTranslations(PINK_SANDSTONE_SLAB.get(), translationBuilder);
    generateBlockTranslations(PINK_SANDSTONE_STAIRS.get(), translationBuilder);
    generateBlockTranslations(PINK_SANDSTONE_WALL.get(), translationBuilder);
    generateBlockTranslations(SMOOTH_PINK_SANDSTONE.get(), translationBuilder);
    generateBlockTranslations(SMOOTH_PINK_SANDSTONE_STAIRS.get(), translationBuilder);
    generateBlockTranslations(SMOOTH_PINK_SANDSTONE_SLAB.get(), translationBuilder);
    generateBlockTranslations(CHISELED_PINK_SANDSTONE.get(), translationBuilder);
    generateBlockTranslations(CUT_PINK_SANDSTONE.get(), translationBuilder);
    generateBlockTranslations(CUT_PINK_SANDSTONE_SLAB.get(), translationBuilder);

    generateBlockTranslations(NSBlocks.SANDY_SOIL.get(), translationBuilder);

    generateBlockTranslations(CHEESE_BLOCK.get(), translationBuilder);
    generateBlockTranslations(CHEESE_CAULDRON.get(), translationBuilder);
    generateBlockTranslations(MILK_CAULDRON.get(), translationBuilder);
    translationBuilder.add(CHEESE_BUCKET.get(), "Cheese Bucket");
    translationBuilder.add(CHEESE_ARROW.get(), "Cheese Arrow");
    translationBuilder.add("block.natures_spirit.pizza.cooked_chicken", "With Cooked Chicken");
    translationBuilder.add("block.natures_spirit.pizza.olives", "With Olives");
    translationBuilder.add("block.natures_spirit.pizza.brown_mushroom", "With Mushrooms");
    translationBuilder.add("block.natures_spirit.pizza.beetroot", "With Beetroots");
    translationBuilder.add("block.natures_spirit.pizza.carrot", "With Carrots");
    translationBuilder.add("block.natures_spirit.pizza.cooked_cod", "With Cooked Cod");
    translationBuilder.add("block.natures_spirit.pizza.cooked_porkchop", "With Cooked Porkchop");
    translationBuilder.add("block.natures_spirit.pizza.cooked_rabbit", "With Cooked Rabbit");
    translationBuilder.add(NSBlocks.HALF_PIZZA.get(), "Half of a Pizza");
    translationBuilder.add(NSBlocks.THREE_QUARTERS_PIZZA.get(), "Three Quarters of a Pizza");
    translationBuilder.add(NSBlocks.QUARTER_PIZZA.get(), "Quarter of a Pizza");
    translationBuilder.add(NSBlocks.WHOLE_PIZZA.get(), "Pizza");

    translationBuilder.add("pack.natures_spirit.plank_consistency", "Plank Consistency");
    translationBuilder.add("pack.natures_spirit.emissive_ores_compatibility", "Emissive Ores Compat");
    translationBuilder.add("pack.natures_spirit.modified_swamp", "Modified Swamp");
    translationBuilder.add("pack.natures_spirit.modified_desert", "Modified Desert");
    translationBuilder.add("pack.natures_spirit.modified_birch_forest", "Modified Birch Forest");
    translationBuilder.add("pack.natures_spirit.modified_badlands", "Modified Badlands");
    translationBuilder.add("pack.natures_spirit.modified_savannas", "Modified Savannas");
    translationBuilder.add("pack.natures_spirit.modified_dark_forest", "Modified Dark Forests");
    translationBuilder.add("pack.natures_spirit.modified_mountain_biomes", "Modified Mountain Biomes");
    translationBuilder.add("pack.natures_spirit.modified_vanilla_trees", "Modified Vanilla Trees");
    translationBuilder.add("pack.natures_spirit.modified_windswept_hills", "Modified Windswept Hills");
    translationBuilder.add("pack.natures_spirit.modified_jungle", "Modified Jungles");
    translationBuilder.add("pack.natures_spirit.modified_flower_forest", "Modified Flower Forests");
    translationBuilder.add("pack.natures_spirit.modified_plains", "Modified Plains");
    translationBuilder.add("pack.natures_spirit.modified_taiga", "Modified Taiga");
    translationBuilder.add("pack.natures_spirit.ns_retexture", "Upcoming NS Retextures (WIP)");

    translationBuilder.add("painting.natures_spirit.redwood.title", "Woody Spires");
    translationBuilder.add("painting.natures_spirit.redwood.author", "Aeramisu");
    translationBuilder.add("painting.natures_spirit.lavender.title", "Happy Days");
    translationBuilder.add("painting.natures_spirit.lavender.author", "Aeramisu");
    translationBuilder.add("painting.natures_spirit.aspen.title", "Aureate");
    translationBuilder.add("painting.natures_spirit.aspen.author", "Aeramisu");
    translationBuilder.add("painting.natures_spirit.sandy_trees.title", "Lost");
    translationBuilder.add("painting.natures_spirit.sandy_trees.author", "Aeramisu");

    generateBlockTranslations(PAPER_LANTERN.get(), translationBuilder);
    generateBlockTranslations(KAOLIN.get(), translationBuilder);
    generateBlockTranslations(KAOLIN_BRICKS.get(), translationBuilder);
    generateBlockTranslations(KAOLIN_SLAB.get(), translationBuilder);
    generateBlockTranslations(KAOLIN_BRICK_SLAB.get(), translationBuilder);
    generateBlockTranslations(KAOLIN_STAIRS.get(), translationBuilder);
    generateBlockTranslations(KAOLIN_BRICK_STAIRS.get(), translationBuilder);

    for (ColoredSet<?> set: NSBlocks.getColoredSets()) {
      for (NSBlockItemHolder<?> holder: set.getAllBlocks().values()) {
        generateColoredTranslations(holder.getId().getPath(), translationBuilder);
      }
    }
  }
}
