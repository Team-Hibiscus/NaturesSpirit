package net.hibiscus.natures_spirit.registration;


import net.hibiscus.natures_spirit.NaturesSpirit;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import java.util.ArrayList;
import java.util.List;

public class NSTags {

  public static class Items {

    private static final List<TagKey<Item>> ALL_TAGS = new ArrayList<>();

    public static final TagKey<Item> DISABLED_PIZZA_TOPPINGS = createTag("disabled_pizza_toppings");
    public static final TagKey<Item> CHEESE_MAKER = createTag("cheese_maker");
    public static final TagKey<Item> EVERGREEN_LEAVES = createTag("evergreen_leaves");
    public static final TagKey<Item> XERIC_LEAVES = createTag("xeric_leaves");
    public static final TagKey<Item> COCONUT_ITEMS = createTag("coconut_items");
    public static final TagKey<Item> SUCCULENTS = createTag("succulents");
    public static final TagKey<Item> STRIPPED_LOGS = createTag("stripped_logs");
    public static final TagKey<Item> STRIPPED_WOODS = createTag("stripped_woods");
    public static final TagKey<Item> ALLUAUDIA_BLOCKS = createTag("alluaudia_blocks");
    public static final TagKey<Item> COCONUT_HALVES = createTag("coconut_halves");
    public static final TagKey<Item> OLIVES = createTag("olives");
    public static final TagKey<Item> MOSAICS = createTag("mosaics");
    public static final TagKey<Item> MOSAIC_STAIRS = createTag("mosaic_stairs");
    public static final TagKey<Item> MOSAIC_SLABS = createTag("mosaic_slabs");

    public static TagKey<Item> createTag(String name) {
      TagKey<Item> key = TagKey.create(Registries.ITEM, NaturesSpirit.id( name));
      ALL_TAGS.add(key);
      return key;
    }

    public static List<TagKey<Item>> getAllTags() {
      return ALL_TAGS;
    }
  }

  public static class EntityTypes {

    public static final TagKey<EntityType<?>> CANT_SUCCULENT_SLOWED = createTag("cant_succulent_slowed");
    public static final TagKey<EntityType<?>> IMPERMEABLE_TO_AZOLLA = createTag("impermeable_to_azolla");

    public static TagKey<EntityType<?>> createTag(String name) {
      return TagKey.create(Registries.ENTITY_TYPE, NaturesSpirit.id(name));
    }
  }

  public static class Blocks {

    private static final List<TagKey<Block>> ALL_TAGS = new ArrayList<>();

    public static final TagKey<Block> TURNIP_STEM_GROWS_ON = createTag("turnip_stem_grows_on");
    public static final TagKey<Block> TURNIP_ROOT_REPLACEABLE = createTag("turnip_root_replaceable");
    public static final TagKey<Block> SHIITAKE_MUSHROOM_GROW_BLOCK = createTag("shiitake_mushroom_grow_block");
    public static final TagKey<Block> STRIPPED_LOGS = createTag("stripped_logs");
    public static final TagKey<Block> STRIPPED_WOODS = createTag("stripped_woods");
    public static final TagKey<Block> ALLUAUDIA_BLOCKS = createTag("alluaudia_blocks");
    public static final TagKey<Block> SUCCULENTS = createTag("succulents");
    public static final TagKey<Block> WALL_SUCCULENTS = createTag("wall_succulents");
    public static final TagKey<Block> SUCCULENT_VERTICAL_PLACEMENT_OVERRIDE = createTag("succulent_vertical_placement_override");
    public static final TagKey<Block> SUCCULENT_HORIZONTAL_PLACEMENT_OVERRIDE = createTag("succulent_horizontal_placement_override");
    public static final TagKey<Block> MOSAICS = createTag("mosaics");
    public static final TagKey<Block> MOSAIC_STAIRS = createTag("mosaic_stairs");
    public static final TagKey<Block> MOSAIC_SLABS = createTag("mosaic_slabs");
    public static final TagKey<Block> CHERT_ORE_REPLACEABLES = createTag("chert_ore_replaceables");

    public static TagKey<Block> createTag(String name) {
      TagKey<Block> key = TagKey.create(Registries.BLOCK, NaturesSpirit.id( name));
      ALL_TAGS.add(key);
      return key;
    }

    public static List<TagKey<Block>> getAllTags() {
      return ALL_TAGS;
    }
  }
  public static class CommonBlocks {

    public static final TagKey<Block> COBBLESTONES = createTag("cobblestones");
    public static final TagKey<Block> SANDSTONE_BLOCKS = createTag("sandstone/blocks");
    public static final TagKey<Block> SANDSTONE_SLABS = createTag("sandstone/slabs");
    public static final TagKey<Block> SANDSTONE_STAIRS = createTag("sandstone/stairs");
    public static final TagKey<Block> SANDSTONE_WALLS = createTag("sandstone/walls");
    public static final TagKey<Block> STONES = createTag("stones");
    public static final TagKey<Block> STRIPPED_LOGS = createTag("stripped_logs");
    public static final TagKey<Block> STRIPPED_WOODS = createTag("stripped_woods");

    public static TagKey<Block> createTag(String name) {
      return TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath("c", name));
    }
  }

  public static class CommonItems {

    public static final TagKey<Item> COBBLESTONES = createTag("cobblestones");
    public static final TagKey<Item> SANDS = createTag("sands");
    public static final TagKey<Item> SANDSTONE_BLOCKS = createTag("sandstone/blocks");
    public static final TagKey<Item> SANDSTONE_SLABS = createTag("sandstone/slabs");
    public static final TagKey<Item> SANDSTONE_STAIRS = createTag("sandstone/stairs");
    public static final TagKey<Item> SANDSTONE_WALLS = createTag("sandstone/walls");
    public static final TagKey<Item> STONES = createTag("stones");
    public static final TagKey<Item> STRIPPED_LOGS = createTag("stripped_logs");
    public static final TagKey<Item> AXES = createTag("axes");

    public static TagKey<Item> createTag(String name) {
      return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", name));
    }
  }
}
