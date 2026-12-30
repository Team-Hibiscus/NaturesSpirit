package net.hibiscus.natures_spirit.registration;

import com.google.common.base.Suppliers;
import com.google.common.collect.ImmutableList;
import net.hibiscus.natures_spirit.NaturesSpirit;
import net.hibiscus.natures_spirit.blocks.*;
import net.hibiscus.natures_spirit.blocks.block_entities.PizzaBlockEntity;
import net.hibiscus.natures_spirit.blocks.block_entities.PizzaToppingVariant;
import net.hibiscus.natures_spirit.entity.NSBoatEntity;
import net.hibiscus.natures_spirit.items.*;
import net.hibiscus.natures_spirit.platform.services.IRegistryHelper;
import net.hibiscus.natures_spirit.registration.sets.StoneSet;
import net.hibiscus.natures_spirit.registration.sets.colored_sets.ColoredSet;
import net.hibiscus.natures_spirit.registration.sets.colored_sets.ColoredStairsSet;
import net.hibiscus.natures_spirit.registration.sets.plant_sets.FlowerSet;
import net.hibiscus.natures_spirit.registration.sets.plant_sets.PottedBlockHolder;
import net.hibiscus.natures_spirit.registration.sets.plant_sets.PottedWithItemHolder;
import net.hibiscus.natures_spirit.registration.sets.tree_sets.*;
import net.hibiscus.natures_spirit.registration.sets.wood_sets.AWoodSet;
import net.hibiscus.natures_spirit.registration.sets.wood_sets.BarkWoodSet;
import net.hibiscus.natures_spirit.registration.sets.wood_sets.JoshuaWoodSet;
import net.hibiscus.natures_spirit.registration.sets.wood_sets.MosaicBarkWoodSet;
import net.hibiscus.natures_spirit.util.NSBlockHolder;
import net.hibiscus.natures_spirit.util.NSBlockItemHolder;
import net.hibiscus.natures_spirit.util.NSHolder;
import net.minecraft.core.Direction;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.ColorRGBA;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;

import static net.hibiscus.natures_spirit.platform.Services.registry;


@SuppressWarnings("unused")
public class NSBlocks {

  public static final NSBlockItemHolder<RedMossBlock> RED_MOSS_BLOCK = registry().registerBlockWithItem("red_moss_block", () -> new RedMossBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED).strength(0.1F).sound(SoundType.MOSS).pushReaction(PushReaction.DESTROY)));
  public static final NSBlockItemHolder<CarpetBlock> RED_MOSS_CARPET = registry().registerBlockWithItem("red_moss_carpet", () -> new CarpetBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED).strength(0.1F).sound(SoundType.MOSS_CARPET).pushReaction(PushReaction.DESTROY)));
  public static final NSBlockItemHolder<Block> SANDY_SOIL = registry().registerBlockWithItem("sandy_soil", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.DIRT).instrument(NoteBlockInstrument.BASEDRUM).strength(0.5F).sound(SoundType.GRAVEL)));
  public static final NSBlockItemHolder<ColoredFallingBlock> PINK_SAND = registry().registerBlockWithItem("pink_sand", () -> new ColoredFallingBlock(new ColorRGBA(14331784), BlockBehaviour.Properties.of().mapColor(MapColor.RAW_IRON).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND)));
  public static final NSBlockItemHolder<Block> PINK_SANDSTONE = registry().registerBlockWithItem("pink_sandstone", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.SAND).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(0.8F)));
  public static final NSBlockItemHolder<StairBlock> PINK_SANDSTONE_STAIRS = registry().registerBlockWithItem("pink_sandstone_stairs", () -> new StairBlock(PINK_SANDSTONE.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(PINK_SANDSTONE.get())));
  public static final NSBlockItemHolder<WallBlock> PINK_SANDSTONE_WALL = registry().registerBlockWithItem("pink_sandstone_wall", () -> new WallBlock(BlockBehaviour.Properties.ofFullCopy(PINK_SANDSTONE.get()).forceSolidOn()));
  public static final NSBlockItemHolder<SlabBlock> PINK_SANDSTONE_SLAB = registry().registerBlockWithItem("pink_sandstone_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.SAND).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2.0F, 6.0F)));
  public static final NSBlockItemHolder<Block> CHISELED_PINK_SANDSTONE = registry().registerBlockWithItem("chiseled_pink_sandstone", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.SAND).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(0.8F)));
  public static final NSBlockItemHolder<Block> SMOOTH_PINK_SANDSTONE = registry().registerBlockWithItem("smooth_pink_sandstone", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.SAND).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2.0F, 6.0F)));
  public static final NSBlockItemHolder<StairBlock> SMOOTH_PINK_SANDSTONE_STAIRS = registry().registerBlockWithItem("smooth_pink_sandstone_stairs", () -> new StairBlock(SMOOTH_PINK_SANDSTONE.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(SMOOTH_PINK_SANDSTONE.get())));
  public static final NSBlockItemHolder<SlabBlock> SMOOTH_PINK_SANDSTONE_SLAB = registry().registerBlockWithItem("smooth_pink_sandstone_slab", () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(SMOOTH_PINK_SANDSTONE.get())));
  public static final NSBlockItemHolder<Block> CUT_PINK_SANDSTONE = registry().registerBlockWithItem("cut_pink_sandstone", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.SAND).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(0.8F)));
  public static final NSBlockItemHolder<SlabBlock> CUT_PINK_SANDSTONE_SLAB = registry().registerBlockWithItem("cut_pink_sandstone_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.SAND).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2.0F, 6.0F)));

  // Grasses and Foliage

  public static final NSBlockItemHolder<SemiTallGrassBlock> TALL_FRIGID_GRASS = registry().registerTallPlantBlock("tall_frigid_grass", () -> new SemiTallGrassBlock(BlockBehaviour.Properties.of().mapColor(MapColor.GLOW_LICHEN).noCollission().replaceable().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)));
  public static final PottedWithItemHolder<NSFernBlock> FRIGID_GRASS = new PottedWithItemHolder<>("frigid_grass", () -> new NSFernBlock(BlockBehaviour.Properties.of().mapColor(MapColor.GLOW_LICHEN).noCollission().replaceable().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XYZ).pushReaction(PushReaction.DESTROY), TALL_FRIGID_GRASS));

  public static final NSBlockItemHolder<TallLargeDesertFernBlock> TALL_SCORCHED_GRASS = registry().registerTallPlantBlock("tall_scorched_grass", () -> new TallLargeDesertFernBlock(BlockBehaviour.Properties.of().mapColor(MapColor.GLOW_LICHEN).noCollission().replaceable().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)));
  public static final PottedWithItemHolder<LargeDesertFernBlock> SCORCHED_GRASS = new PottedWithItemHolder<>("scorched_grass", () -> new LargeDesertFernBlock(BlockBehaviour.Properties.of().mapColor(MapColor.GLOW_LICHEN).noCollission().replaceable().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XYZ).pushReaction(PushReaction.DESTROY), TALL_SCORCHED_GRASS));

  public static final NSBlockItemHolder<TallLargeDesertFernBlock> TALL_BEACH_GRASS = registry().registerTallPlantBlock("tall_beach_grass", () -> new TallLargeDesertFernBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_YELLOW).noCollission().replaceable().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)));
  public static final PottedWithItemHolder<LargeDesertFernBlock> BEACH_GRASS = new PottedWithItemHolder<>("beach_grass", () -> new LargeDesertFernBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_YELLOW).noCollission().replaceable().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XYZ).pushReaction(PushReaction.DESTROY), TALL_BEACH_GRASS));

  public static final NSBlockItemHolder<TallSedgeGrassBlock> TALL_SEDGE_GRASS = registry().registerTallPlantBlock("tall_sedge_grass", () -> new TallSedgeGrassBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollission().replaceable().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)));
  public static final PottedWithItemHolder<SedgeGrassBlock> SEDGE_GRASS = new PottedWithItemHolder<>("sedge_grass", () -> new SedgeGrassBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollission().replaceable().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XYZ).pushReaction(PushReaction.DESTROY)));

  public static final NSBlockItemHolder<DoublePlantBlock> LARGE_FLAXEN_FERN = registry().registerTallPlantBlock("large_flaxen_fern", () -> new DoublePlantBlock(BlockBehaviour.Properties.of().noCollission().replaceable().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)));
  public static final PottedWithItemHolder<NSFernBlock> FLAXEN_FERN = new PottedWithItemHolder<>("flaxen_fern", () -> new NSFernBlock(BlockBehaviour.Properties.of().noCollission().replaceable().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XYZ).pushReaction(PushReaction.DESTROY), LARGE_FLAXEN_FERN));

  public static final NSBlockItemHolder<DoublePlantBlock> TALL_OAT_GRASS = registry().registerTallPlantBlock("tall_oat_grass", () -> new SemiTallGrassBlock(BlockBehaviour.Properties.of().mapColor(MapColor.SAND).noCollission().replaceable().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)));
  public static final PottedWithItemHolder<NSFernBlock> OAT_GRASS = new PottedWithItemHolder<>("oat_grass", () -> new NSFernBlock(BlockBehaviour.Properties.of().mapColor(MapColor.SAND).noCollission().replaceable().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XYZ).pushReaction(PushReaction.DESTROY), TALL_OAT_GRASS));

  public static final NSBlockItemHolder<DoublePlantBlock> LARGE_LUSH_FERN = registry().registerTallPlantBlock("large_lush_fern", () -> new DoublePlantBlock(BlockBehaviour.Properties.of().noCollission().replaceable().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)));
  public static final PottedWithItemHolder<NSFernBlock> LUSH_FERN = new PottedWithItemHolder<>("lush_fern", () -> new NSFernBlock(BlockBehaviour.Properties.of().noCollission().replaceable().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XYZ).pushReaction(PushReaction.DESTROY), LARGE_LUSH_FERN));

  public static final NSBlockItemHolder<DoublePlantBlock> TALL_MELIC_GRASS = registry().registerTallPlantBlock("tall_melic_grass", () -> new DoublePlantBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GREEN).noCollission().replaceable().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)));
  public static final PottedWithItemHolder<NSFernBlock> MELIC_GRASS = new PottedWithItemHolder<>("melic_grass", () -> new NSFernBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GREEN).noCollission().replaceable().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XYZ).pushReaction(PushReaction.DESTROY), TALL_MELIC_GRASS));

  public static final PottedWithItemHolder<BearberryBlock> GREEN_BEARBERRIES = new PottedWithItemHolder<>("green_bearberries", () -> new BearberryBlock(BlockBehaviour.Properties.of().noCollission().replaceable().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XYZ).pushReaction(PushReaction.DESTROY)));
  public static final PottedWithItemHolder<BearberryBlock> RED_BEARBERRIES = new PottedWithItemHolder<>("red_bearberries", () -> new BearberryBlock(BlockBehaviour.Properties.of().noCollission().replaceable().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XYZ).pushReaction(PushReaction.DESTROY)));
  public static final PottedWithItemHolder<BearberryBlock> PURPLE_BEARBERRIES = new PottedWithItemHolder<>("purple_bearberries", () -> new BearberryBlock(BlockBehaviour.Properties.of().noCollission().replaceable().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XYZ).pushReaction(PushReaction.DESTROY)));

  public static final NSBlockItemHolder<LargeSproutsBlock> GREEN_BITTER_SPROUTS = registry().registerTransparentBlockWithItem("green_bitter_sprouts", () -> new LargeSproutsBlock(BlockBehaviour.Properties.of().noCollission().replaceable().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)));
  public static final NSBlockItemHolder<LargeSproutsBlock> RED_BITTER_SPROUTS = registry().registerTransparentBlockWithItem("red_bitter_sprouts", () -> new LargeSproutsBlock(BlockBehaviour.Properties.of().noCollission().replaceable().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)));
  public static final NSBlockItemHolder<LargeSproutsBlock> PURPLE_BITTER_SPROUTS = registry().registerTransparentBlockWithItem("purple_bitter_sprouts", () -> new LargeSproutsBlock(BlockBehaviour.Properties.of().noCollission().replaceable().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)));

  public static final NSBlockItemHolder<CattailBlock> CATTAIL = registry().registerTransparentBlockWithItem("cattail", () -> new CattailBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollission().instabreak().sound(SoundType.GRASS).ignitedByLava().pushReaction(PushReaction.DESTROY)));
  public static final NSBlockHolder<AzollaBlock> AZOLLA = registry().registerTransparentBlock("azolla", () -> new AzollaBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GREEN).pushReaction(PushReaction.DESTROY).randomTicks().noOcclusion().instabreak().noCollission().sound(SoundType.LILY_PAD)));
  public static final NSHolder<Item, AzollaItem> AZOLLA_ITEM = registry().registerItem("azolla", () -> new AzollaItem(AZOLLA.get(), new Item.Properties()));

  // Succulents

  public static final PottedBlockHolder<SucculentBlock> ORNATE_SUCCULENT = new PottedBlockHolder<>("ornate_succulent", () -> new SucculentBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED).sound(SoundType.GRASS).noCollission().instabreak()));
  public static final NSBlockHolder<SucculentWallBlock> ORNATE_WALL_SUCCULENT = registry().registerTransparentBlock("ornate_wall_succulent", () -> new SucculentWallBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED).sound(SoundType.GRASS).noCollission().instabreak().dropsLike(ORNATE_SUCCULENT.get())));
  public static final NSHolder<Item, StandingAndWallBlockItem> ORNATE_SUCCULENT_ITEM = registry().registerItem("ornate_succulent", () -> new StandingAndWallBlockItem(ORNATE_SUCCULENT.get(), ORNATE_WALL_SUCCULENT.get(), new Item.Properties(), Direction.DOWN));

  public static final PottedBlockHolder<SucculentBlock> DROWSY_SUCCULENT = new PottedBlockHolder<>("drowsy_succulent", () -> new SucculentBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GREEN).sound(SoundType.GRASS).noCollission().instabreak()));
  public static final NSBlockHolder<SucculentWallBlock> DROWSY_WALL_SUCCULENT = registry().registerTransparentBlock("drowsy_wall_succulent", () -> new SucculentWallBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GREEN).sound(SoundType.GRASS).noCollission().instabreak().dropsLike(DROWSY_SUCCULENT.get())));
  public static final NSHolder<Item, StandingAndWallBlockItem> DROWSY_SUCCULENT_ITEM = registry().registerItem("drowsy_succulent", () -> new StandingAndWallBlockItem(DROWSY_SUCCULENT.get(), DROWSY_WALL_SUCCULENT.get(), new Item.Properties(), Direction.DOWN));

  public static final PottedBlockHolder<SucculentBlock> AUREATE_SUCCULENT = new PottedBlockHolder<>("aureate_succulent", () -> new SucculentBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_YELLOW).sound(SoundType.GRASS).noCollission().instabreak()));
  public static final NSBlockHolder<SucculentWallBlock> AUREATE_WALL_SUCCULENT = registry().registerTransparentBlock("aureate_wall_succulent", () -> new SucculentWallBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_YELLOW).sound(SoundType.GRASS).noCollission().instabreak().dropsLike(AUREATE_SUCCULENT.get())));
  public static final NSHolder<Item, StandingAndWallBlockItem> AUREATE_SUCCULENT_ITEM = registry().registerItem("aureate_succulent", () -> new StandingAndWallBlockItem(AUREATE_SUCCULENT.get(), AUREATE_WALL_SUCCULENT.get(), new Item.Properties(), Direction.DOWN));

  public static final PottedBlockHolder<SucculentBlock> SAGE_SUCCULENT = new PottedBlockHolder<>("sage_succulent", () -> new SucculentBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).sound(SoundType.GRASS).noCollission().instabreak()));
  public static final NSBlockHolder<SucculentWallBlock> SAGE_WALL_SUCCULENT = registry().registerTransparentBlock("sage_wall_succulent", () -> new SucculentWallBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).sound(SoundType.GRASS).noCollission().instabreak().dropsLike(SAGE_SUCCULENT.get())));
  public static final NSHolder<Item, StandingAndWallBlockItem> SAGE_SUCCULENT_ITEM = registry().registerItem("sage_succulent", () -> new StandingAndWallBlockItem(SAGE_SUCCULENT.get(), SAGE_WALL_SUCCULENT.get(), new Item.Properties(), Direction.DOWN));

  public static final PottedBlockHolder<SucculentBlock> FOAMY_SUCCULENT = new PottedBlockHolder<>("foamy_succulent", () -> new SucculentBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_BLUE).sound(SoundType.GRASS).noCollission().instabreak()));
  public static final NSBlockHolder<SucculentWallBlock> FOAMY_WALL_SUCCULENT = registry().registerTransparentBlock("foamy_wall_succulent", () -> new SucculentWallBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_BLUE).sound(SoundType.GRASS).noCollission().instabreak().dropsLike(FOAMY_SUCCULENT.get())));
  public static final NSHolder<Item, StandingAndWallBlockItem> FOAMY_SUCCULENT_ITEM = registry().registerItem("foamy_succulent", () -> new StandingAndWallBlockItem(FOAMY_SUCCULENT.get(), FOAMY_WALL_SUCCULENT.get(), new Item.Properties(), Direction.DOWN));

  public static final PottedBlockHolder<SucculentBlock> IMPERIAL_SUCCULENT = new PottedBlockHolder<>("imperial_succulent", () -> new SucculentBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PURPLE).sound(SoundType.GRASS).noCollission().instabreak()));
  public static final NSBlockHolder<SucculentWallBlock> IMPERIAL_WALL_SUCCULENT = registry().registerTransparentBlock("imperial_wall_succulent", () -> new SucculentWallBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PURPLE).sound(SoundType.GRASS).noCollission().instabreak().dropsLike(IMPERIAL_SUCCULENT.get())));
  public static final NSHolder<Item, StandingAndWallBlockItem> IMPERIAL_SUCCULENT_ITEM = registry().registerItem("imperial_succulent", () -> new StandingAndWallBlockItem(IMPERIAL_SUCCULENT.get(), IMPERIAL_WALL_SUCCULENT.get(), new Item.Properties(), Direction.DOWN));

  public static final PottedBlockHolder<SucculentBlock> REGAL_SUCCULENT = new PottedBlockHolder<>("regal_succulent", () -> new SucculentBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PINK).sound(SoundType.GRASS).noCollission().instabreak()));
  public static final NSBlockHolder<SucculentWallBlock> REGAL_WALL_SUCCULENT = registry().registerTransparentBlock("regal_wall_succulent", () -> new SucculentWallBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PINK).sound(SoundType.GRASS).noCollission().instabreak().dropsLike(REGAL_SUCCULENT.get())));
  public static final NSHolder<Item, StandingAndWallBlockItem> REGAL_SUCCULENT_ITEM = registry().registerItem("regal_succulent", () -> new StandingAndWallBlockItem(REGAL_SUCCULENT.get(), REGAL_WALL_SUCCULENT.get(), new Item.Properties(), Direction.DOWN));

  public static final PottedWithItemHolder<ShiitakeMushroomPlantBlock> SHIITAKE_MUSHROOM = new PottedWithItemHolder<>("shiitake_mushroom", () -> new ShiitakeMushroomPlantBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BROWN).noCollission().randomTicks().instabreak().sound(SoundType.GRASS).lightLevel((state) -> 1).hasPostProcess(IRegistryHelper::always).pushReaction(PushReaction.DESTROY), NSFeatureKeys.HUGE_SHIITAKE_MUSHROOM));

  public static final NSBlockItemHolder<HugeMushroomBlock> SHIITAKE_MUSHROOM_BLOCK = registry().registerBlockWithItem("shiitake_mushroom_block", () -> new HugeMushroomBlock(BlockBehaviour.Properties.of().mapColor(MapColor.DIRT).instrument(NoteBlockInstrument.BASS).strength(0.2F).sound(SoundType.WOOD).ignitedByLava()));
  public static final NSBlockItemHolder<PolyporeBlock> GRAY_POLYPORE = registry().registerTransparentBlockWithItem("gray_polypore", () -> new PolyporeBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BROWN).noCollission().randomTicks().instabreak().sound(SoundType.GRASS).lightLevel((state) -> 1).hasPostProcess(IRegistryHelper::always).pushReaction(PushReaction.DESTROY), NSFeatureKeys.GRAY_POLYPORE));
  public static final NSBlockItemHolder<HugeMushroomBlock> GRAY_POLYPORE_BLOCK = registry().registerBlockWithItem("gray_polypore_block", () -> new HugeMushroomBlock(BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_LIGHT_GRAY).instrument(NoteBlockInstrument.BASS).strength(0.2F).sound(SoundType.WOOD).ignitedByLava()));

  // Flower Sets

  public static final FlowerSet LAVENDER = new FlowerSet("lavender", Items.PURPLE_DYE, FlowerSet.FlowerPreset.BIG_TALL);
  public static final FlowerSet BLEEDING_HEART = new FlowerSet("bleeding_heart", Items.PINK_DYE, FlowerSet.FlowerPreset.BIG_TALL);
  public static final FlowerSet BLUE_BULBS = new FlowerSet("blue_bulbs", Items.BLUE_DYE, FlowerSet.FlowerPreset.BIG_TALL);
  public static final FlowerSet CARNATION = new FlowerSet("carnation", Items.RED_DYE, FlowerSet.FlowerPreset.BIG_TALL);
  public static final FlowerSet GARDENIA = new FlowerSet("gardenia", Items.WHITE_DYE, FlowerSet.FlowerPreset.TALL);
  public static final FlowerSet SNAPDRAGON = new FlowerSet("snapdragon", Items.PINK_DYE, FlowerSet.FlowerPreset.TALL);
  public static final FlowerSet FOXGLOVE = new FlowerSet("foxglove", Items.PURPLE_DYE, FlowerSet.FlowerPreset.TALL);
  public static final FlowerSet BEGONIA = new FlowerSet("begonia", Items.ORANGE_DYE, FlowerSet.FlowerPreset.TALL);

  public static final FlowerSet MARIGOLD = new FlowerSet("marigold", Items.ORANGE_DYE, MobEffects.FIRE_RESISTANCE, FlowerSet.FlowerPreset.BIG_SMALL);
  public static final FlowerSet BLUEBELL = new FlowerSet("bluebell", Items.BLUE_DYE, MobEffects.DIG_SPEED, FlowerSet.FlowerPreset.BIG_SMALL);
  public static final FlowerSet TIGER_LILY = new FlowerSet("tiger_lily", Items.ORANGE_DYE, MobEffects.FIRE_RESISTANCE, FlowerSet.FlowerPreset.BIG_SMALL);
  public static final FlowerSet PURPLE_WILDFLOWER = new FlowerSet("purple_wildflower", Items.PURPLE_DYE, MobEffects.SLOW_FALLING, FlowerSet.FlowerPreset.BIG_SMALL);
  public static final FlowerSet YELLOW_WILDFLOWER = new FlowerSet("yellow_wildflower", Items.YELLOW_DYE, MobEffects.SLOW_FALLING, FlowerSet.FlowerPreset.BIG_SMALL);
  public static final FlowerSet RED_HEATHER = new FlowerSet("red_heather", Items.RED_DYE, MobEffects.FIRE_RESISTANCE, FlowerSet.FlowerPreset.BIG_SMALL);
  public static final FlowerSet WHITE_HEATHER = new FlowerSet("white_heather", Items.WHITE_DYE, MobEffects.FIRE_RESISTANCE, FlowerSet.FlowerPreset.BIG_SMALL);
  public static final FlowerSet PURPLE_HEATHER = new FlowerSet("purple_heather", Items.PURPLE_DYE, MobEffects.FIRE_RESISTANCE, FlowerSet.FlowerPreset.BIG_SMALL);
  public static final FlowerSet ANEMONE = new FlowerSet("anemone", Items.MAGENTA_DYE, MobEffects.DAMAGE_RESISTANCE, FlowerSet.FlowerPreset.MID_SMALL);
  public static final FlowerSet DWARF_BLOSSOMS = new FlowerSet("dwarf_blossoms", Items.PINK_DYE, MobEffects.DAMAGE_RESISTANCE, FlowerSet.FlowerPreset.MID_SMALL);
  public static final FlowerSet PROTEA = new FlowerSet("protea", Items.PINK_DYE, MobEffects.WATER_BREATHING, FlowerSet.FlowerPreset.MID_SMALL);
  public static final FlowerSet HIBISCUS = new FlowerSet("hibiscus", Items.RED_DYE, MobEffects.LUCK, FlowerSet.FlowerPreset.SMALL);
  public static final FlowerSet BLUE_IRIS = new FlowerSet("blue_iris", Items.LIGHT_BLUE_DYE, MobEffects.DAMAGE_BOOST, FlowerSet.FlowerPreset.SMALL);
  public static final FlowerSet BLACK_IRIS = new FlowerSet("black_iris", Items.BLACK_DYE, MobEffects.DAMAGE_BOOST, FlowerSet.FlowerPreset.SMALL);
  public static final FlowerSet RUBY_BLOSSOMS = new FlowerSet("ruby_blossoms", Items.RED_DYE, MobEffects.JUMP, FlowerSet.FlowerPreset.BIG_SMALL);
  public static final FlowerSet SILVERBUSH = new FlowerSet("silverbush", FlowerSet.FlowerPreset.BIG_TALL);

  // Misc

  public static final NSBlockHolder<WaterFlowerbedBlock> HELVOLA = registry().registerTransparentBlock("helvola", () -> new WaterFlowerbedBlock(BlockBehaviour.Properties.of().pushReaction(PushReaction.DESTROY).randomTicks().noOcclusion().instabreak().friction(0.8F).sound(SoundType.LILY_PAD)));
  public static final NSHolder<Item, PlaceOnWaterBlockItem> HELVOLA_PAD_ITEM = registry().registerItem("helvola_pad", () -> new PlaceOnWaterBlockItem(HELVOLA.get(), new Item.Properties()));
  public static final NSHolder<Item, Item> HELVOLA_FLOWER_ITEM = registry().registerItem("helvola_flower", () -> new Item(new Item.Properties()));
  public static final NSBlockHolder<LotusFlowerBlock> LOTUS_FLOWER = registry().registerTransparentBlock("lotus_flower", () -> new LotusFlowerBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PINK).pushReaction(PushReaction.DESTROY).randomTicks().noOcclusion().instabreak().sound(SoundType.LILY_PAD)));
  public static final NSHolder<Item, PlaceOnWaterBlockItem> LOTUS_FLOWER_ITEM = registry().registerItem("lotus_flower", () -> new PlaceOnWaterBlockItem(LOTUS_FLOWER.get(), new Item.Properties()));
  public static final NSBlockItemHolder<LotusStemBlock> LOTUS_STEM = registry().registerTransparentBlockWithItem("lotus_stem", () -> new LotusStemBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GREEN).pushReaction(PushReaction.DESTROY).noCollission().noOcclusion().instabreak().sound(SoundType.LILY_PAD), LOTUS_FLOWER.get()));
  public static final NSBlockItemHolder<GrowingBranchingTrunkBlock> ALLUAUDIA = registry().registerTransparentBlockWithItem("alluaudia", () -> new GrowingBranchingTrunkBlock(BlockBehaviour.Properties.of().pushReaction(PushReaction.DESTROY).mapColor(MapColor.COLOR_GREEN).noOcclusion().sound(SoundType.VINE).destroyTime(.5f).strength(.5f).forceSolidOff()));
  public static final NSBlockItemHolder<GrowingBranchingTrunkBlock> STRIPPED_ALLUAUDIA = registry().registerTransparentBlockWithItem("stripped_alluaudia", () -> new GrowingBranchingTrunkBlock(BlockBehaviour.Properties.of().pushReaction(PushReaction.DESTROY).mapColor(MapColor.WOOD).noOcclusion().sound(SoundType.VINE).destroyTime(.5f).strength(.5f).forceSolidOff()));
  public static final NSBlockItemHolder<RotatedPillarBlock> STRIPPED_ALLUAUDIA_BUNDLE = registry().registerTransparentBlockWithItem("stripped_alluaudia_bundle", () -> new RotatedPillarBlock(BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).noOcclusion().sound(SoundType.VINE).destroyTime(.6f).strength(.6f)));
  public static final NSBlockItemHolder<RotatedPillarBlock> ALLUAUDIA_BUNDLE = registry().registerTransparentBlockWithItem("alluaudia_bundle", () -> new RotatedPillarBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GREEN).noOcclusion().sound(SoundType.VINE).destroyTime(.6f).strength(.6f)));
  public static final FoodProperties OLIVE_COMPONENT = (new FoodProperties.Builder()).nutrition(2).saturationModifier(0.4F).build();
  public static final NSHolder<Item, Item> OLIVES = registry().registerItem("olives", () -> new Item(new Item.Properties().food(OLIVE_COMPONENT)));
  public static final NSBlockItemHolder<RotatedPillarBlock> DESERT_TURNIP_ROOT_BLOCK = registry().registerBlockWithItem("desert_turnip_root_block", () -> new RotatedPillarBlock(BlockBehaviour.Properties.of().ignitedByLava().instrument(NoteBlockInstrument.BASS).mapColor(MapColor.PODZOL).strength(1.0F).sound(SoundType.ROOTS)));
  public static final NSBlockItemHolder<DesertTurnipBlock> DESERT_TURNIP_BLOCK = registry().registerBlockWithItem("desert_turnip_block", () -> new DesertTurnipBlock(BlockBehaviour.Properties.of().ignitedByLava().instrument(NoteBlockInstrument.BASS).mapColor(MapColor.ICE).strength(1.0F).sound(SoundType.ROOTS)));
  public static final NSBlockHolder<DesertTurnipStemBlock> DESERT_TURNIP_STEM = registry().registerTransparentBlock("desert_turnip_stem", () -> new DesertTurnipStemBlock((DesertTurnipBlock) DESERT_TURNIP_BLOCK.get(), DESERT_TURNIP_ROOT_BLOCK.get(), BlockBehaviour.Properties.of().noCollission().instabreak().randomTicks().sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY)));
  public static final FoodProperties DESERT_TURNIP_FOOD_COMPONENT = (new FoodProperties.Builder()).nutrition(2).saturationModifier(0.3F).fast().build();
  public static final NSHolder<Item, DesertTurnipItem> DESERT_TURNIP = registry().registerItem("desert_turnip", () -> new DesertTurnipItem(DESERT_TURNIP_STEM.get(), (new Item.Properties()).food(DESERT_TURNIP_FOOD_COMPONENT)));
  public static final NSBlockHolder<CheeseBlock> CHEESE_BLOCK = registry().registerBlock("cheese_block", () -> new CheeseBlock(BlockBehaviour.Properties.of().mapColor(MapColor.SAND).strength(2.0F, 1.0F).sound(SoundType.AZALEA_LEAVES)));
  public static final NSHolder<Item, Item> CHEESE_BUCKET = registry().registerItem("cheese_bucket", () -> new SolidBucketItem(CHEESE_BLOCK.get(), SoundEvents.BUCKET_EMPTY, (new Item.Properties()).stacksTo(1).craftRemainder(Items.BUCKET)));
  public static final NSHolder<Item, CheeseArrowItem> CHEESE_ARROW = registry().registerItem("cheese_arrow", () -> new CheeseArrowItem(new Item.Properties()));
  public static final NSBlockHolder<MilkCauldronBlock> MILK_CAULDRON = registry().registerBlock("milk_cauldron", () -> new MilkCauldronBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CAULDRON).dropsLike(Blocks.CAULDRON)));
  public static final NSBlockHolder<CheeseCauldronBlock> CHEESE_CAULDRON = registry().registerBlock("cheese_cauldron", () -> new CheeseCauldronBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CAULDRON).dropsLike(Blocks.CAULDRON)));
  public static final ResourceKey<Registry<PizzaToppingVariant>> PIZZA_TOPPING_VARIANT = ResourceKey.createRegistryKey(NaturesSpirit.id("pizza_topping_variant"));
  public static final FoodProperties STANDARD_PIZZA_COMPONENT = (new FoodProperties.Builder()).nutrition(2).saturationModifier(0.2F).build();
  public static final NSBlockHolder<PizzaBlock> PIZZA_BLOCK = registry().registerTransparentBlock("pizza_block", () -> new PizzaBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CAKE)));
  public static final NSHolder<Item, PizzaItem> WHOLE_PIZZA = registry().registerItem("whole_pizza", () -> new PizzaItem(PIZZA_BLOCK.get(), new Item.Properties().stacksTo(1).food(STANDARD_PIZZA_COMPONENT)));
  public static final NSHolder<BlockEntityType<?>, BlockEntityType<PizzaBlockEntity>> PIZZA_BLOCK_ENTITY_TYPE = registry().registerBlockEntity("pizza_block_entity", () -> BlockEntityType.Builder.of(PizzaBlockEntity::new, PIZZA_BLOCK.get()).build(null));
  public static final NSHolder<Item, PizzaItem> THREE_QUARTERS_PIZZA = registry().registerItem("three_quarters_pizza", () -> new PizzaItem(PIZZA_BLOCK.get(), new Item.Properties().stacksTo(1).food(STANDARD_PIZZA_COMPONENT)));
  public static final NSHolder<Item, PizzaItem> HALF_PIZZA = registry().registerItem("half_pizza", () -> new PizzaItem(PIZZA_BLOCK.get(), new Item.Properties().stacksTo(1).food(STANDARD_PIZZA_COMPONENT)));
  public static final NSHolder<Item, PizzaItem> QUARTER_PIZZA = registry().registerItem("quarter_pizza", () -> new PizzaItem(PIZZA_BLOCK.get(), new Item.Properties().stacksTo(1).food(STANDARD_PIZZA_COMPONENT)));
  public static final NSHolder<Item, Item> CHALK_POWDER = registry().registerItem("chalk_powder", () -> new Item((new Item.Properties())));
  public static final NSHolder<Item, Item> CALCITE_SHARD = registry().registerItem("calcite_shard", () -> new Item(new Item.Properties()));
  public static final NSBlockItemHolder<AmethystClusterBlock> CALCITE_CLUSTER = registry().registerTransparentBlockWithItem("calcite_cluster", () -> new AmethystClusterBlock(7, 3, BlockBehaviour.Properties.of().mapColor(MapColor.SNOW).forceSolidOn().noOcclusion().randomTicks().sound(SoundType.CALCITE).strength(1.5F).pushReaction(PushReaction.DESTROY)));
  public static final NSBlockItemHolder<AmethystClusterBlock> LARGE_CALCITE_BUD = registry().registerTransparentBlockWithItem("large_calcite_bud", () -> new AmethystClusterBlock(4, 3, BlockBehaviour.Properties.ofFullCopy(CALCITE_CLUSTER.get()).sound(SoundType.CALCITE).forceSolidOn().pushReaction(PushReaction.DESTROY)));
  public static final NSBlockItemHolder<AmethystClusterBlock> SMALL_CALCITE_BUD = registry().registerTransparentBlockWithItem("small_calcite_bud", () -> new AmethystClusterBlock(3, 4, BlockBehaviour.Properties.ofFullCopy(CALCITE_CLUSTER.get()).sound(SoundType.CALCITE).forceSolidOn().pushReaction(PushReaction.DESTROY)));

  // Stone Sets and Things

  public static final StoneSet TRAVERTINE = new StoneSet("travertine", MapColor.COLOR_LIGHT_GRAY, 1.5F, true, true, true, true);
  public static final StoneSet CHERT = new StoneSet("chert", MapColor.WOOD, .9F, false, true, false, true, true);
  public static final NSBlockItemHolder<DropExperienceBlock> CHERT_GOLD_ORE = registry().registerBlockWithItem("chert_gold_ore", () -> new DropExperienceBlock(ConstantInt.of(0), BlockBehaviour.Properties.ofFullCopy(Blocks.GOLD_ORE).mapColor(MapColor.WOOD).strength(.9f)));
  public static final NSBlockItemHolder<DropExperienceBlock> CHERT_IRON_ORE = registry().registerBlockWithItem("chert_iron_ore", () -> new DropExperienceBlock(ConstantInt.of(0), BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_ORE).mapColor(MapColor.WOOD).strength(.9f)));
  public static final NSBlockItemHolder<DropExperienceBlock> CHERT_COAL_ORE = registry().registerBlockWithItem("chert_coal_ore", () -> new DropExperienceBlock(UniformInt.of(0, 2), BlockBehaviour.Properties.ofFullCopy(Blocks.COAL_ORE).mapColor(MapColor.WOOD).strength(.9f)));
  public static final NSBlockItemHolder<DropExperienceBlock> CHERT_LAPIS_ORE = registry().registerBlockWithItem("chert_lapis_ore", () -> new DropExperienceBlock(UniformInt.of(2, 5), BlockBehaviour.Properties.ofFullCopy(Blocks.LAPIS_ORE).mapColor(MapColor.WOOD).strength(.9f)));
  public static final NSBlockItemHolder<DropExperienceBlock> CHERT_DIAMOND_ORE = registry().registerBlockWithItem("chert_diamond_ore", () -> new DropExperienceBlock(UniformInt.of(3, 7), BlockBehaviour.Properties.ofFullCopy(Blocks.DIAMOND_ORE).mapColor(MapColor.WOOD).strength(.9f)));
  public static final NSBlockItemHolder<RedStoneOreBlock> CHERT_REDSTONE_ORE = registry().registerBlockWithItem("chert_redstone_ore", () -> new RedStoneOreBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.REDSTONE_ORE).mapColor(MapColor.WOOD).strength(.6f)));
  public static final NSBlockItemHolder<DropExperienceBlock> CHERT_EMERALD_ORE = registry().registerBlockWithItem("chert_emerald_ore", () -> new DropExperienceBlock(UniformInt.of(3, 7), BlockBehaviour.Properties.ofFullCopy(Blocks.EMERALD_ORE).mapColor(MapColor.WOOD).strength(.6f)));
  public static final NSBlockItemHolder<DropExperienceBlock> CHERT_COPPER_ORE = registry().registerBlockWithItem("chert_copper_ore", () -> new DropExperienceBlock(ConstantInt.of(0), BlockBehaviour.Properties.ofFullCopy(Blocks.COPPER_ORE).mapColor(MapColor.WOOD).strength(.6f)));

  // Wood Sets and things

  public static final BarkWoodSet REDWOOD_WOOD_SET = new BarkWoodSet("redwood", MapColor.TERRACOTTA_BROWN, MapColor.COLOR_RED, () -> NSBoatEntity.Type.REDWOOD);
  public static final FrostyTreeSet REDWOOD_TREE_SET = new FrostyTreeSet.Builder("redwood", new TreeGrower(NaturesSpirit.MOD_ID + "_redwood", Optional.of(NSFeatureKeys.LARGE_REDWOOD_TREE), Optional.of(NSFeatureKeys.REDWOOD_TREE), Optional.empty())).build();

  public static final MosaicBarkWoodSet SUGI_WOOD_SET = new MosaicBarkWoodSet("sugi", MapColor.COLOR_BROWN, MapColor.DIRT, () -> NSBoatEntity.Type.SUGI);
  public static final TreeSet SUGI_TREE_SET = new TreeSet.TreeSetBuilder("sugi", new TreeGrower(NaturesSpirit.MOD_ID + "_sugi", Optional.empty(), Optional.of(NSFeatureKeys.SUGI_TREE), Optional.empty())).build();

  public static final Supplier<BlockSetType> PAPER_BLOCK_SET = Suppliers.memoize(() -> BlockSetType.register(new BlockSetType(NaturesSpirit.MOD_ID + ":paper", true, true, true, BlockSetType.PressurePlateSensitivity.EVERYTHING, SoundType.CHERRY_WOOD, SoundEvents.CHERRY_WOOD_DOOR_CLOSE, SoundEvents.CHERRY_WOOD_DOOR_OPEN, SoundEvents.CHERRY_WOOD_TRAPDOOR_CLOSE, SoundEvents.CHERRY_WOOD_TRAPDOOR_OPEN, SoundEvents.CHERRY_WOOD_PRESSURE_PLATE_CLICK_OFF, SoundEvents.CHERRY_WOOD_PRESSURE_PLATE_CLICK_ON, SoundEvents.CHERRY_WOOD_BUTTON_CLICK_OFF, SoundEvents.CHERRY_WOOD_BUTTON_CLICK_ON)));
  public static final Supplier<WoodType> PAPER_WOOD_TYPE = Suppliers.memoize(() -> WoodType.register(new WoodType(NaturesSpirit.MOD_ID + ":paper", PAPER_BLOCK_SET.get())));
  public static final NSBlockHolder<SignBlock> PAPER_SIGN = registry().registerBlock("paper_sign", () -> new StandingSignBlock(PAPER_WOOD_TYPE.get(), BlockBehaviour.Properties.ofFullCopy(SUGI_WOOD_SET.getSign().get())));
  public static final NSBlockHolder<WallSignBlock> PAPER_WALL_SIGN = registry().registerBlock("paper_wall_sign", () -> new WallSignBlock(PAPER_WOOD_TYPE.get(), BlockBehaviour.Properties.ofFullCopy(SUGI_WOOD_SET.getSign().get()).dropsLike(PAPER_SIGN.get())));
  public static final NSHolder<Item, SignItem> PAPER_SIGN_ITEM = registry().registerItem("paper_sign", () -> new SignItem(new Item.Properties().stacksTo(16), PAPER_SIGN.get(), PAPER_WALL_SIGN.get()));
  public static final NSBlockHolder<CeilingHangingSignBlock> PAPER_HANGING_SIGN = registry().registerBlock("paper_hanging_sign", () -> new CeilingHangingSignBlock(PAPER_WOOD_TYPE.get(), BlockBehaviour.Properties.ofFullCopy(SUGI_WOOD_SET.getHangingSign().get())));
  public static final NSBlockHolder<WallHangingSignBlock> PAPER_WALL_HANGING_SIGN = registry().registerBlock("paper_wall_hanging_sign", () -> new WallHangingSignBlock(PAPER_WOOD_TYPE.get(), BlockBehaviour.Properties.ofFullCopy(SUGI_WOOD_SET.getHangingSign().get()).dropsLike(PAPER_HANGING_SIGN.get())));
  public static final NSHolder<Item, HangingSignItem> PAPER_HANGING_SIGN_ITEM = registry().registerItem("paper_hanging_sign", () -> new HangingSignItem(PAPER_HANGING_SIGN.get(), PAPER_WALL_HANGING_SIGN.get(), new Item.Properties().stacksTo(16)));
  public static final NSBlockItemHolder<Block> PAPER_BLOCK = registry().registerBlockWithItem("paper_block", () -> new Block(BlockBehaviour.Properties.ofFullCopy(SUGI_WOOD_SET.getPlanks().get())));
  public static final NSBlockItemHolder<IronBarsBlock> PAPER_PANEL = registry().registerBlockWithItem("paper_panel", () -> new IronBarsBlock(BlockBehaviour.Properties.ofFullCopy(SUGI_WOOD_SET.getPlanks().get()).noOcclusion()));
  public static final NSBlockItemHolder<DoorBlock> PAPER_DOOR = registry().registerTransparentBlockWithItem("paper_door", () -> new DoorBlock(PAPER_BLOCK_SET.get(), BlockBehaviour.Properties.ofFullCopy(SUGI_WOOD_SET.getDoor().get())));
  public static final NSBlockItemHolder<TrapDoorBlock> PAPER_TRAPDOOR = registry().registerTransparentBlockWithItem("paper_trapdoor", () -> new TrapDoorBlock(PAPER_BLOCK_SET.get(), BlockBehaviour.Properties.of().ignitedByLava().instrument(NoteBlockInstrument.BASS).strength(3.0f).sound(SoundType.WOOD).isValidSpawn(IRegistryHelper::never).noOcclusion()));
  public static final NSBlockItemHolder<Block> FRAMED_PAPER_BLOCK = registry().registerBlockWithItem("framed_paper_block", () -> new Block(BlockBehaviour.Properties.ofFullCopy(SUGI_WOOD_SET.getPlanks().get())));
  public static final NSBlockItemHolder<IronBarsBlock> FRAMED_PAPER_PANEL = registry().registerBlockWithItem("framed_paper_panel", () -> new IronBarsBlock(BlockBehaviour.Properties.ofFullCopy(SUGI_WOOD_SET.getPlanks().get()).noOcclusion()));
  public static final NSBlockItemHolder<DoorBlock> FRAMED_PAPER_DOOR = registry().registerTransparentBlockWithItem("framed_paper_door", () -> new DoorBlock(PAPER_BLOCK_SET.get(), BlockBehaviour.Properties.ofFullCopy(SUGI_WOOD_SET.getDoor().get())));
  public static final NSBlockItemHolder<TrapDoorBlock> FRAMED_PAPER_TRAPDOOR = registry().registerTransparentBlockWithItem("framed_paper_trapdoor", () -> new TrapDoorBlock(PAPER_BLOCK_SET.get(), BlockBehaviour.Properties.of().ignitedByLava().instrument(NoteBlockInstrument.BASS).strength(3.0f).sound(SoundType.WOOD).isValidSpawn(IRegistryHelper::never).noOcclusion()));
  public static final NSBlockItemHolder<GlazedTerracottaBlock> BLOOMING_PAPER_BLOCK = registry().registerBlockWithItem("blooming_paper_block", () -> new GlazedTerracottaBlock(BlockBehaviour.Properties.ofFullCopy(SUGI_WOOD_SET.getPlanks().get())));
  public static final NSBlockItemHolder<IronBarsBlock> BLOOMING_PAPER_PANEL = registry().registerBlockWithItem("blooming_paper_panel", () -> new IronBarsBlock(BlockBehaviour.Properties.ofFullCopy(SUGI_WOOD_SET.getPlanks().get()).noOcclusion()));
  public static final NSBlockItemHolder<DoorBlock> BLOOMING_PAPER_DOOR = registry().registerTransparentBlockWithItem("blooming_paper_door", () -> new DoorBlock(PAPER_BLOCK_SET.get(), BlockBehaviour.Properties.ofFullCopy(SUGI_WOOD_SET.getDoor().get())));
  public static final NSBlockItemHolder<TrapDoorBlock> BLOOMING_PAPER_TRAPDOOR = registry().registerTransparentBlockWithItem("blooming_paper_trapdoor", () -> new TrapDoorBlock(PAPER_BLOCK_SET.get(), BlockBehaviour.Properties.of().ignitedByLava().instrument(NoteBlockInstrument.BASS).strength(3.0f).sound(SoundType.WOOD).isValidSpawn(IRegistryHelper::never).noOcclusion()));

  public static final MosaicBarkWoodSet WISTERIA_WOOD_SET = new MosaicBarkWoodSet("wisteria", MapColor.COLOR_GRAY, MapColor.TERRACOTTA_WHITE, () -> NSBoatEntity.Type.WISTERIA);
  public static final NSBlockItemHolder<LeavesBlock> WISTERIA_LEAVES = registry().registerLeavesBlock("wisteria_leaves", () -> new LeavesBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).strength(0.2F).randomTicks().sound(SoundType.GRASS).noOcclusion().isValidSpawn(IRegistryHelper::ocelotOrParrot).isSuffocating(IRegistryHelper::never).isViewBlocking(IRegistryHelper::never).ignitedByLava().pushReaction(PushReaction.DESTROY).isRedstoneConductor(IRegistryHelper::never)));
  public static final WisteriaTreeSet BLUE_WISTERIA_TREE_SET = new WisteriaTreeSet.Builder("blue_wisteria", new TreeGrower(NaturesSpirit.MOD_ID + "blue_wisteria", Optional.empty(), Optional.of(NSFeatureKeys.BLUE_WISTERIA_TREE), Optional.empty())).build();
  public static final WisteriaTreeSet PURPLE_WISTERIA_TREE_SET = new WisteriaTreeSet.Builder("purple_wisteria", new TreeGrower(NaturesSpirit.MOD_ID + "purple_wisteria", Optional.empty(), Optional.of(NSFeatureKeys.PURPLE_WISTERIA_TREE), Optional.empty())).build();
  public static final WisteriaTreeSet PINK_WISTERIA_TREE_SET = new WisteriaTreeSet.Builder("pink_wisteria", new TreeGrower(NaturesSpirit.MOD_ID + "pink_wisteria", Optional.empty(), Optional.of(NSFeatureKeys.PINK_WISTERIA_TREE), Optional.empty())).build();
  public static final WisteriaTreeSet WHITE_WISTERIA_TREE_SET = new WisteriaTreeSet.Builder("white_wisteria", new TreeGrower(NaturesSpirit.MOD_ID + "white_wisteria", Optional.empty(), Optional.of(NSFeatureKeys.WHITE_WISTERIA_TREE), Optional.empty())).build();

  public static final BarkWoodSet FIR_WOOD_SET = new BarkWoodSet("fir", MapColor.COLOR_GRAY, MapColor.DIRT, () -> NSBoatEntity.Type.FIR);
  public static final FrostyTreeSet FIR_TREE_SET = new FrostyTreeSet.Builder("fir", new TreeGrower(NaturesSpirit.MOD_ID + "_fir", Optional.empty(), Optional.of(NSFeatureKeys.FIR_TREE), Optional.empty())).build();

  public static final BarkWoodSet WILLOW_WOOD_SET = new BarkWoodSet("willow", MapColor.TERRACOTTA_BLACK, MapColor.TERRACOTTA_BROWN, () -> NSBoatEntity.Type.WILLOW);
  public static final VinesTreeSet WILLOW_TREE_SET = new VinesTreeSet.VinesTreeSetBuilder("willow", new TreeGrower(NaturesSpirit.MOD_ID + "_willow", Optional.empty(), Optional.of(NSFeatureKeys.WILLOW_TREE), Optional.empty())).build();

  public static final BarkWoodSet ASPEN_WOOD_SET = new BarkWoodSet("aspen", MapColor.WOOL, MapColor.SAND, () -> NSBoatEntity.Type.ASPEN);
  public static final NSBlockItemHolder<LeavesBlock> YELLOW_ASPEN_LEAVES = registry().registerLeavesBlock("yellow_aspen_leaves", () -> new LeavesBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).strength(0.2F).randomTicks().sound(SoundType.GRASS).noOcclusion().isValidSpawn(IRegistryHelper::ocelotOrParrot).isSuffocating(IRegistryHelper::never).isViewBlocking(IRegistryHelper::never).ignitedByLava().pushReaction(PushReaction.DESTROY).isRedstoneConductor(IRegistryHelper::never)));
  public static final TreeSet ASPEN_TREE_SET = new TreeSet.TreeSetBuilder("aspen", new TreeGrower(NaturesSpirit.MOD_ID + "_aspen", .5f, Optional.empty(), Optional.empty(), Optional.of(NSFeatureKeys.ASPEN_TREE), Optional.of(NSFeatureKeys.YELLOW_ASPEN_TREE), Optional.empty(), Optional.empty())).build();

  public static final BarkWoodSet MAPLE_WOOD_SET = new BarkWoodSet("maple", MapColor.PODZOL, MapColor.COLOR_ORANGE, () -> NSBoatEntity.Type.MAPLE);
  public static final ParticleTreeSet RED_MAPLE_TREE_SET = new ParticleTreeSet.Builder("red_maple", new TreeGrower(NaturesSpirit.MOD_ID + "_maple", Optional.empty(), Optional.of(NSFeatureKeys.RED_MAPLE_TREE), Optional.empty()), NSParticleTypes.RED_MAPLE_LEAVES_PARTICLE, 50).build();
  public static final ParticleTreeSet ORANGE_MAPLE_TREE_SET = new ParticleTreeSet.Builder("orange_maple", new TreeGrower(NaturesSpirit.MOD_ID + "_maple", Optional.empty(), Optional.of(NSFeatureKeys.RED_MAPLE_TREE), Optional.empty()), NSParticleTypes.ORANGE_MAPLE_LEAVES_PARTICLE, 50).build();
  public static final ParticleTreeSet YELLOW_MAPLE_TREE_SET = new ParticleTreeSet.Builder("yellow_maple", new TreeGrower(NaturesSpirit.MOD_ID + "_maple", Optional.empty(), Optional.of(NSFeatureKeys.RED_MAPLE_TREE), Optional.empty()), NSParticleTypes.YELLOW_MAPLE_LEAVES_PARTICLE, 50).build();

  public static final BarkWoodSet CYPRESS_WOOD_SET = new BarkWoodSet("cypress", MapColor.PODZOL, MapColor.WOOD, () -> NSBoatEntity.Type.CYPRESS);
  public static final TreeSet CYPRESS_TREE_SET = new TreeSet.TreeSetBuilder("cypress", new TreeGrower(NaturesSpirit.MOD_ID + "_cypress", Optional.empty(), Optional.of(NSFeatureKeys.CYPRESS_TREE), Optional.empty())).build();

  public static final BarkWoodSet OLIVE_WOOD_SET = new BarkWoodSet("olive", MapColor.SAND, MapColor.GRASS, () -> NSBoatEntity.Type.OLIVE);
  public static final TreeSet OLIVE_TREE_SET = new TreeSet.TreeSetBuilder("olive", new TreeGrower(NaturesSpirit.MOD_ID + "_olive", Optional.of(NSFeatureKeys.OLIVE_TREE), Optional.empty(), Optional.empty())).build();
  public static final NSBlockItemHolder<OliveBranchBlock> OLIVE_BRANCH = registry().registerTransparentBlockWithItem("olive_branch", () -> new OliveBranchBlock(BlockBehaviour.Properties.of().instabreak().noCollission().randomTicks().sound(SoundType.GRASS).noOcclusion().pushReaction(PushReaction.DESTROY)));

  public static final JoshuaWoodSet JOSHUA_WOOD_SET = new JoshuaWoodSet("joshua", MapColor.GRASS, MapColor.DEEPSLATE, () -> NSBoatEntity.Type.JOSHUA);
  public static final TreeSet JOSHUA_TREE_SET = new SandyTreeSet.Builder("joshua", new TreeGrower(NaturesSpirit.MOD_ID + "_joshua", Optional.empty(), Optional.of(NSFeatureKeys.JOSHUA_TREE), Optional.empty())).build();

  public static final BarkWoodSet GHAF_WOOD_SET = new BarkWoodSet("ghaf", MapColor.COLOR_LIGHT_GRAY, MapColor.COLOR_BROWN, () -> NSBoatEntity.Type.GHAF);
  public static final TreeSet GHAF_TREE_SET = new TreeSet.TreeSetBuilder("ghaf", new TreeGrower(NaturesSpirit.MOD_ID + "_ghaf", Optional.empty(), Optional.of(NSFeatureKeys.GHAF_TREE), Optional.empty())).build();

  public static final BarkWoodSet PALO_VERDE_WOOD_SET = new BarkWoodSet("palo_verde", MapColor.COLOR_YELLOW, MapColor.GLOW_LICHEN, () -> NSBoatEntity.Type.PALO_VERDE);
  public static final TreeSet PALO_VERDE_TREE_SET = new SandyTreeSet.Builder("palo_verde", new TreeGrower(NaturesSpirit.MOD_ID + "_coconut", Optional.empty(), Optional.of(NSFeatureKeys.COCONUT_TREE), Optional.empty())).build();

  public static final NSBlockItemHolder<Block> XERIC_THATCH = registry().registerTransparentBlockWithItem("xeric_thatch", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_YELLOW).strength(0.4F).sound(SoundType.GRASS)));
  public static final NSBlockItemHolder<StairBlock> XERIC_THATCH_STAIRS = registry().registerTransparentBlockWithItem("xeric_thatch_stairs", () -> new StairBlock(XERIC_THATCH.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(XERIC_THATCH.get())));
  public static final NSBlockItemHolder<SlabBlock> XERIC_THATCH_SLAB = registry().registerTransparentBlockWithItem("xeric_thatch_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_YELLOW).sound(SoundType.GRASS).strength(0.4f)));
  public static final NSBlockItemHolder<CarpetBlock> XERIC_THATCH_CARPET = registry().registerTransparentBlockWithItem("xeric_thatch_carpet", () -> new CarpetBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_YELLOW).strength(0F).pushReaction(PushReaction.DESTROY).sound(SoundType.GRASS)));

  public static final MosaicBarkWoodSet COCONUT_WOOD_SET = new MosaicBarkWoodSet("coconut", MapColor.CRIMSON_STEM, MapColor.COLOR_BROWN, () -> NSBoatEntity.Type.COCONUT);
  public static final CoconutTreeSet COCONUT_TREE_SET = new CoconutTreeSet.Builder("coconut", new TreeGrower(NaturesSpirit.MOD_ID + "_coconut", Optional.empty(), Optional.of(NSFeatureKeys.COCONUT_TREE), Optional.empty())).build();

  public static final NSBlockHolder<CoconutPodBlock> COCONUT_POD = registry().registerTransparentBlock("coconut_pod", () -> new CoconutPodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.COCOA).sound(SoundType.GRASS)));
  public static final NSBlockHolder<CoconutBlock> COCONUT_BLOCK = registry().registerTransparentBlock("coconut", () -> new CoconutBlock(BlockBehaviour.Properties.of().strength(1.0F).sound(SoundType.GRASS).noOcclusion().pushReaction(PushReaction.DESTROY)));
  public static final NSHolder<Item, CoconutItem> COCONUT = registry().registerItem("coconut", () -> new CoconutItem(COCONUT_BLOCK.get(), new Item.Properties()));
  public static final FoodProperties COCONUT_COMPONENT = (new FoodProperties.Builder()).nutrition(6).saturationModifier(0.6F).build();
  public static final NSHolder<Item, Item> COCONUT_SHELL = registry().registerItem("coconut_shell", () -> new Item(new Item.Properties()));
  public static final NSHolder<Item, CoconutHalfItem> COCONUT_HALF = registry().registerItem("coconut_half", () -> new CoconutHalfItem(new Item.Properties().food(COCONUT_COMPONENT), COCONUT_SHELL.get()));

  public static final NSBlockItemHolder<Block> COCONUT_THATCH = registry().registerTransparentBlockWithItem("coconut_thatch", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_GRAY).strength(0.4F).sound(SoundType.GRASS)));
  public static final NSBlockItemHolder<StairBlock> COCONUT_THATCH_STAIRS = registry().registerTransparentBlockWithItem("coconut_thatch_stairs", () -> new StairBlock(COCONUT_THATCH.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(COCONUT_THATCH.get())));
  public static final NSBlockItemHolder<SlabBlock> COCONUT_THATCH_SLAB = registry().registerTransparentBlockWithItem("coconut_thatch_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_GRAY).sound(SoundType.GRASS).strength(0.4f)));
  public static final NSBlockItemHolder<CarpetBlock> COCONUT_THATCH_CARPET = registry().registerTransparentBlockWithItem("coconut_thatch_carpet", () -> new CarpetBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_GRAY).strength(0F).pushReaction(PushReaction.DESTROY).sound(SoundType.GRASS)));

  public static final BarkWoodSet CEDAR_WOOD_SET = new BarkWoodSet("cedar", MapColor.TERRACOTTA_MAGENTA, MapColor.COLOR_GRAY, () -> NSBoatEntity.Type.CEDAR);
  public static final SandyTreeSet CEDAR_TREE_SET = new SandyTreeSet.Builder("cedar", new TreeGrower(NaturesSpirit.MOD_ID + "_cedar", Optional.empty(), Optional.of(NSFeatureKeys.CEDAR_TREE), Optional.empty())).build();

  public static final BarkWoodSet LARCH_WOOD_SET = new BarkWoodSet("larch", MapColor.COLOR_BLUE, MapColor.COLOR_LIGHT_GRAY, () -> NSBoatEntity.Type.LARCH);
  public static final FrostyTreeSet LARCH_TREE_SET = new FrostyTreeSet.Builder("larch", new TreeGrower(NaturesSpirit.MOD_ID + "_larch", Optional.empty(), Optional.of(NSFeatureKeys.LARCH_TREE), Optional.empty())).build();

  public static final NSBlockItemHolder<Block> EVERGREEN_THATCH = registry().registerTransparentBlockWithItem("evergreen_thatch", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_GRAY).strength(0.4F).sound(SoundType.GRASS)));
  public static final NSBlockItemHolder<StairBlock> EVERGREEN_THATCH_STAIRS = registry().registerTransparentBlockWithItem("evergreen_thatch_stairs", () -> new StairBlock(EVERGREEN_THATCH.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(EVERGREEN_THATCH.get())));
  public static final NSBlockItemHolder<SlabBlock> EVERGREEN_THATCH_SLAB = registry().registerTransparentBlockWithItem("evergreen_thatch_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_GRAY).sound(SoundType.GRASS).strength(0.4f)));
  public static final NSBlockItemHolder<CarpetBlock> EVERGREEN_THATCH_CARPET = registry().registerTransparentBlockWithItem("evergreen_thatch_carpet", () -> new CarpetBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_GRAY).strength(0F).pushReaction(PushReaction.DESTROY).sound(SoundType.GRASS)));

  public static final MosaicBarkWoodSet MAHOGANY_WOOD_SET = new MosaicBarkWoodSet("mahogany", MapColor.COLOR_BROWN, MapColor.COLOR_LIGHT_GRAY, () -> NSBoatEntity.Type.MAHOGANY);
  public static final TreeSet MAHOGANY_TREE_SET = new TreeSet.TreeSetBuilder("mahogany", new TreeGrower(NaturesSpirit.MOD_ID + "_mahogany", Optional.of(NSFeatureKeys.MAHOGANY_TREE), Optional.empty(), Optional.empty())).build();

  public static final BarkWoodSet SAXAUL_WOOD_SET = new BarkWoodSet("saxaul", MapColor.COLOR_LIGHT_GRAY, MapColor.COLOR_LIGHT_GRAY, () -> NSBoatEntity.Type.SAXAUL);
  public static final SandyTreeSet SAXAUL_TREE_SET = new SandyTreeSet.Builder("saxaul", new TreeGrower(NaturesSpirit.MOD_ID + "_saxaul", Optional.empty(), Optional.of(NSFeatureKeys.SAXAUL_TREE), Optional.empty())).build();

  // Colored Sets

  public static final NSBlockItemHolder<PaperLanternBlock> PAPER_LANTERN = registry().registerTransparentBlockWithItem("paper_lantern", () -> new PaperLanternBlock(BlockBehaviour.Properties.of().mapColor(MapColor.QUARTZ).forceSolidOn().strength(0.5F).sound(SoundType.LANTERN).lightLevel((state) -> 15).noOcclusion().pushReaction(PushReaction.DESTROY)));
  public static final ColoredSet<PaperLanternBlock> PAPER_LANTERN_COLORED_SET = new ColoredSet.Builder<PaperLanternBlock>("paper_lantern", PaperLanternBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.QUARTZ).forceSolidOn().strength(0.5F).sound(SoundType.LANTERN).lightLevel((state) -> 15).noOcclusion().pushReaction(PushReaction.DESTROY)).baseBlock(PAPER_LANTERN).build();

  public static final NSBlockItemHolder<Block> KAOLIN = registry().registerBlockWithItem("kaolin", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.25F, 4.2F)));
  public static final ColoredSet<Block> KAOLIN_COLORED_SET = new ColoredSet.Builder<>("kaolin", Block::new, BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.25F, 4.2F)).terracottaColors(true).baseBlock(KAOLIN).build();
  public static final NSBlockItemHolder<StairBlock> KAOLIN_STAIRS = registry().registerBlockWithItem("kaolin_stairs", () -> new StairBlock(KAOLIN.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.25F, 4.2F)));
  public static final ColoredStairsSet KAOLIN_STAIRS_COLORED_SET = new ColoredStairsSet.StairsBuilder("kaolin_stairs", BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.25F, 4.2F), () -> KAOLIN_COLORED_SET).terracottaColors(true).baseBlock(KAOLIN_STAIRS).build();
  public static final NSBlockItemHolder<SlabBlock> KAOLIN_SLAB = registry().registerBlockWithItem("kaolin_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.25F, 4.2F)));
  public static final ColoredSet<SlabBlock> KAOLIN_SLAB_COLORED_SET = new ColoredSet.Builder<SlabBlock>("kaolin_slab", SlabBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.25F, 4.2F)).terracottaColors(true).baseBlock(KAOLIN_SLAB).build();

  public static final NSBlockItemHolder<Block> KAOLIN_BRICKS = registry().registerBlockWithItem("kaolin_bricks", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.25F, 4.2F)));
  public static final ColoredSet<Block> KAOLIN_BRICKS_COLORED_SET = new ColoredSet.Builder<>("kaolin_bricks", Block::new, BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.25F, 4.2F)).terracottaColors(true).baseBlock(KAOLIN_BRICKS).build();
  public static final NSBlockItemHolder<StairBlock> KAOLIN_BRICK_STAIRS = registry().registerBlockWithItem("kaolin_brick_stairs", () -> new StairBlock(KAOLIN_BRICKS.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.25F, 4.2F)));
  public static final ColoredStairsSet KAOLIN_BRICK_STAIRS_COLORED_SET = new ColoredStairsSet.StairsBuilder("kaolin_brick_stairs", BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.25F, 4.2F), () -> KAOLIN_BRICKS_COLORED_SET).terracottaColors(true).baseBlock(KAOLIN_BRICK_STAIRS).build();
  public static final NSBlockItemHolder<SlabBlock> KAOLIN_BRICK_SLAB = registry().registerBlockWithItem("kaolin_brick_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.25F, 4.2F)));
  public static final ColoredSet<SlabBlock> KAOLIN_BRICK_SLAB_COLORED_SET = new ColoredSet.Builder<SlabBlock>("kaolin_brick_slab", SlabBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.25F, 4.2F)).terracottaColors(true).baseBlock(KAOLIN_BRICK_SLAB).build();

  public static final ColoredSet<Block> CHALK_COLORED_SET = new ColoredSet.Builder<>("chalk", Block::new, BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_WHITE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(0.5F)).build();
  public static final ColoredStairsSet CHALK_STAIRS_COLORED_SET = new ColoredStairsSet.StairsBuilder("chalk_stairs", BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_WHITE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(0.5F), () -> CHALK_COLORED_SET).build();
  public static final ColoredSet<SlabBlock> CHALK_SLAB_COLORED_SET = new ColoredSet.Builder<SlabBlock>("chalk_slab", SlabBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_WHITE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(0.5F)).build();

  // Lists

  private static final List<AWoodSet> WOOD_SETS = ImmutableList.of(NSBlocks.REDWOOD_WOOD_SET, NSBlocks.SUGI_WOOD_SET, NSBlocks.WISTERIA_WOOD_SET, NSBlocks.FIR_WOOD_SET, NSBlocks.WILLOW_WOOD_SET, NSBlocks.ASPEN_WOOD_SET, NSBlocks.MAPLE_WOOD_SET, NSBlocks.CYPRESS_WOOD_SET, NSBlocks.OLIVE_WOOD_SET, NSBlocks.JOSHUA_WOOD_SET, NSBlocks.GHAF_WOOD_SET, NSBlocks.PALO_VERDE_WOOD_SET, NSBlocks.COCONUT_WOOD_SET, NSBlocks.CEDAR_WOOD_SET, NSBlocks.LARCH_WOOD_SET, NSBlocks.MAHOGANY_WOOD_SET, NSBlocks.SAXAUL_WOOD_SET);
  private static final List<TreeSet> TREE_SETS = ImmutableList.of(REDWOOD_TREE_SET, SUGI_TREE_SET, BLUE_WISTERIA_TREE_SET, PURPLE_WISTERIA_TREE_SET, PINK_WISTERIA_TREE_SET, WHITE_WISTERIA_TREE_SET, FIR_TREE_SET, WILLOW_TREE_SET, ASPEN_TREE_SET, RED_MAPLE_TREE_SET, ORANGE_MAPLE_TREE_SET, YELLOW_MAPLE_TREE_SET, CYPRESS_TREE_SET, OLIVE_TREE_SET, JOSHUA_TREE_SET, GHAF_TREE_SET, PALO_VERDE_TREE_SET, COCONUT_TREE_SET, CEDAR_TREE_SET, LARCH_TREE_SET, MAHOGANY_TREE_SET, SAXAUL_TREE_SET);
  private static final List<StoneSet> STONE_SETS = ImmutableList.of(CHERT, TRAVERTINE);
  private static final List<FlowerSet> FLOWER_SETS = ImmutableList.of(LAVENDER, BLEEDING_HEART, BLUE_BULBS, CARNATION, GARDENIA, SNAPDRAGON, FOXGLOVE, BEGONIA, MARIGOLD, BLUEBELL, TIGER_LILY, PURPLE_WILDFLOWER, YELLOW_WILDFLOWER, RED_HEATHER, WHITE_HEATHER, PURPLE_HEATHER, ANEMONE, DWARF_BLOSSOMS, PROTEA, HIBISCUS, BLUE_IRIS, BLACK_IRIS, RUBY_BLOSSOMS, SILVERBUSH);
  private static final List<ColoredSet<? extends Block>> COLORED_SETS = ImmutableList.of(KAOLIN_COLORED_SET, KAOLIN_STAIRS_COLORED_SET, KAOLIN_SLAB_COLORED_SET, KAOLIN_BRICKS_COLORED_SET, KAOLIN_BRICK_STAIRS_COLORED_SET, KAOLIN_BRICK_SLAB_COLORED_SET, CHALK_COLORED_SET, CHALK_STAIRS_COLORED_SET, CHALK_SLAB_COLORED_SET, PAPER_LANTERN_COLORED_SET);

  public static List<AWoodSet> getWoodSets() {
    return WOOD_SETS;
  }
  public static List<TreeSet> getTreeSets() {return TREE_SETS;}
  public static List<StoneSet> getStoneSets() {return STONE_SETS;}
  public static List<FlowerSet> getFlowerSets() {return FLOWER_SETS;}
  public static List<ColoredSet<? extends Block>> getColoredSets() {return COLORED_SETS;}

  public static void init() {
    System.out.println("BLOCK INIT");
  }
}
