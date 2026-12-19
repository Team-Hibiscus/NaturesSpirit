package net.hibiscus.natures_spirit.registration;


import net.hibiscus.natures_spirit.NaturesSpirit;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class NSTags {

  public static class Items {

    public static final TagKey<Item> PIZZA_TOPPINGS = createTag("pizza_toppings");
    public static final TagKey<Item> DISABLED_PIZZA_TOPPINGS = createTag("disabled_pizza_toppings");
    public static final TagKey<Item> CHEESE_MAKER = createTag("cheese_maker");
    public static final TagKey<Item> EVERGREEN_LEAVES = createTag("evergreen_leaves");
    public static final TagKey<Item> XERIC_LEAVES = createTag("xeric_leaves");
    public static final TagKey<Item> COCONUT_ITEMS = createTag("coconut_items");
    public static final TagKey<Item> SUCCULENTS = createTag("succulents");
    public static final TagKey<Item> STRIPPED_LOGS = createTag("stripped_logs");
    public static final TagKey<Item> ALLUAUDIA_BLOCKS = createTag("alluaudia_blocks");
    public static final TagKey<Item> KAOLIN = createTag("kaolin");
    public static final TagKey<Item> KAOLIN_STAIRS = createTag("kaolin_stairs");
    public static final TagKey<Item> KAOLIN_SLABS = createTag("kaolin_slabs");
    public static final TagKey<Item> KAOLIN_BRICKS = createTag("kaolin_bricks");
    public static final TagKey<Item> KAOLIN_BRICK_STAIRS = createTag("kaolin_brick_stairs");
    public static final TagKey<Item> KAOLIN_BRICK_SLABS = createTag("kaolin_brick_slabs");
    public static final TagKey<Item> CHALK = createTag("chalk");
    public static final TagKey<Item> CHALK_STAIRS = createTag("chalk_stairs");
    public static final TagKey<Item> CHALK_SLABS = createTag("chalk_slabs");
    public static final TagKey<Item> COCONUT_HALVES = createTag("coconut_halves");
    public static final TagKey<Item> OLIVES = createTag("olives");
    public static final TagKey<Item> MOSAICS = createTag("mosaics");
    public static final TagKey<Item> MOSAIC_STAIRS = createTag("mosaic_stairs");
    public static final TagKey<Item> MOSAIC_SLABS = createTag("mosaic_slabs");

    private static TagKey<Item> createTag(String name) {
      return TagKey.create(Registries.ITEM, NaturesSpirit.id( name));
    }
  }

  public static class EntityTypes {

    public static final TagKey<EntityType<?>> CANT_SUCCULENT_SLOWED = createTag("cant_succulent_slowed");
    public static final TagKey<EntityType<?>> IMPERMEABLE_TO_AZOLLA = createTag("impermeable_to_azolla");

    private static TagKey<EntityType<?>> createTag(String name) {
      return TagKey.create(Registries.ENTITY_TYPE, NaturesSpirit.id(name));
    }
  }

  public static class Blocks {

    public static final TagKey<Block> TURNIP_STEM_GROWS_ON = createTag("turnip_stem_grows_on");
    public static final TagKey<Block> TURNIP_ROOT_REPLACEABLE = createTag("turnip_root_replaceable");
    public static final TagKey<Block> SHIITAKE_MUSHROOM_GROW_BLOCK = createTag("shiitake_mushroom_grow_block");
    public static final TagKey<Block> KAOLIN = createTag("kaolin");
    public static final TagKey<Block> KAOLIN_STAIRS = createTag("kaolin_stairs");
    public static final TagKey<Block> KAOLIN_SLABS = createTag("kaolin_slabs");
    public static final TagKey<Block> KAOLIN_BRICKS = createTag("kaolin_bricks");
    public static final TagKey<Block> KAOLIN_BRICK_STAIRS = createTag("kaolin_brick_stairs");
    public static final TagKey<Block> KAOLIN_BRICK_SLABS = createTag("kaolin_brick_slabs");
    public static final TagKey<Block> CHALK = createTag("chalk");
    public static final TagKey<Block> CHALK_STAIRS = createTag("chalk_stairs");
    public static final TagKey<Block> CHALK_SLABS = createTag("chalk_slabs");
    public static final TagKey<Block> STRIPPED_LOGS = createTag("stripped_logs");
    public static final TagKey<Block> ALLUAUDIA_BLOCKS = createTag("alluaudia_blocks");
    public static final TagKey<Block> SUCCULENTS = createTag("succulents");
    public static final TagKey<Block> SUCCULENT_VERTICAL_PLACEMENT_OVERRIDE = createTag("succulent_vertical_placement_override");
    public static final TagKey<Block> SUCCULENT_HORIZONTAL_PLACEMENT_OVERRIDE = createTag("succulent_horizontal_placement_override");
    public static final TagKey<Block> MOSAICS = createTag("mosaics");
    public static final TagKey<Block> MOSAIC_STAIRS = createTag("mosaic_stairs");
    public static final TagKey<Block> MOSAIC_SLABS = createTag("mosaic_slabs");

    private static TagKey<Block> createTag(String name) {
      return TagKey.create(Registries.BLOCK, NaturesSpirit.id( name));
    }
  }
  public static class CommonBlocks {

    public static final TagKey<Block> COBBLESTONES = createTag("cobblestones");
    public static final TagKey<Block> SANDS = createTag("sands");
    public static final TagKey<Block> SANDSTONE_BLOCKS = createTag("sandstone/blocks");
    public static final TagKey<Block> SANDSTONE_SLABS = createTag("sandstone/slabs");
    public static final TagKey<Block> SANDSTONE_STAIRS = createTag("sandstone/stairs");
    public static final TagKey<Block> SANDSTONE_WALLS = createTag("sandstone/walls");
    public static final TagKey<Block> STONES = createTag("stones");
    public static final TagKey<Block> STRIPPED_WOODS = createTag("stripped_woods");

    private static TagKey<Block> createTag(String name) {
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
    public static final TagKey<Item> STRIPPED_WOODS = createTag("stripped_woods");
    public static final TagKey<Item> AXES = createTag("axes");

    private static TagKey<Item> createTag(String name) {
      return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", name));
    }
  }
}
