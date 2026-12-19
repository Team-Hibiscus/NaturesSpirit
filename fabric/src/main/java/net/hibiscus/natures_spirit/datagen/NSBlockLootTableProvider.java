package net.hibiscus.natures_spirit.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.hibiscus.natures_spirit.blocks.AzollaBlock;
import net.hibiscus.natures_spirit.platform.FabricRegistryHelper;
import net.hibiscus.natures_spirit.registration.NSBlocks;
import net.hibiscus.natures_spirit.registration.sets.plant_sets.FlowerSet;
import net.hibiscus.natures_spirit.registration.sets.StoneSet;
import net.hibiscus.natures_spirit.registration.sets.plant_sets.PottedHolder;
import net.hibiscus.natures_spirit.registration.sets.tree_sets.FrostyTreeSet;
import net.hibiscus.natures_spirit.registration.sets.tree_sets.TreeSet;
import net.hibiscus.natures_spirit.registration.sets.tree_sets.VinesTreeSet;
import net.hibiscus.natures_spirit.registration.sets.tree_sets.WisteriaTreeSet;
import net.hibiscus.natures_spirit.registration.sets.wood_sets.*;
import net.hibiscus.natures_spirit.util.NSBlockHolder;
import net.hibiscus.natures_spirit.util.NSColor;
import net.hibiscus.natures_spirit.util.NSColors;
import net.minecraft.advancements.critereon.ItemPredicate;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.FlowerPotBlock;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.LootPoolSingletonContainer;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.BonusLevelTableCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.predicates.MatchTool;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.stream.IntStream;

import static net.hibiscus.natures_spirit.registration.NSBlocks.*;

class NSBlockLootTableProvider extends FabricBlockLootTableProvider {

  private final float[] SAPLING_DROP_CHANCE_2 = new float[]{0.4F, 0.4533333333F, 0.625F, 0.758F};

  private final static float[] LEAVES_STICK_DROP_CHANCE = new float[]{0.02F, 0.022222223F, 0.025F, 0.033333335F, 0.1F};

  protected NSBlockLootTableProvider(FabricDataOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
    super(dataOutput, registryLookup);
  }


  private void addWoodTable(List<AWoodSet> woods) {
    for (AWoodSet woodSet : woods) {
      if (woodSet instanceof ALogWoodSet logWoodSet) {
        dropSelf(logWoodSet.getLog().get());
        dropSelf(logWoodSet.getStrippedLog().get());
        if (logWoodSet instanceof BarkWoodSet barkWoodSet) {
          dropSelf(barkWoodSet.getWood().get());
          dropSelf(barkWoodSet.getStrippedWood().get());
        }
      } else if (woodSet instanceof JoshuaWoodSet joshuaWoodSet) {
        dropSelf(joshuaWoodSet.getJoshuaLog().get());
        dropSelf(joshuaWoodSet.getStrippedJoshuaLog().get());
        dropSelf(joshuaWoodSet.getBundle().get());
        dropSelf(joshuaWoodSet.getStrippedBundle().get());
      }
      if (woodSet instanceof Mosaic mosaic) {
        dropSelf(mosaic.getMosaic().get());
        dropSelf(mosaic.getMosaicStairs().get());
        this.add(mosaic.getMosaicSlab().get(), this::createSlabItemTable);
      }
      dropSelf(woodSet.getPlanks().get());
      dropSelf(woodSet.getButton().get());
      this.add(woodSet.getDoor().get(), this::createDoorTable);
      dropSelf(woodSet.getStairs().get());
      this.add(woodSet.getSlab().get(), this::createSlabItemTable);
      dropSelf(woodSet.getFence().get());
      dropSelf(woodSet.getTrapDoor().get());
      dropSelf(woodSet.getSign().get());
      dropSelf(woodSet.getHangingSign().get());
      dropSelf(woodSet.getPressurePlate().get());
      dropSelf(woodSet.getFenceGate().get());
    }
  }

  private void addStoneTable(List<StoneSet> stones) {
    for (StoneSet stoneSet : stones) {

      if (stoneSet.hasTiles()) {
        dropSelf(stoneSet.getTiles().get());
        dropSelf(stoneSet.getTilesStairs().get());
        this.add(stoneSet.getTilesSlab().get(), this::createSlabItemTable);
        dropSelf(stoneSet.getTilesWall().get());
        if (stoneSet.hasCracked()) {
          dropSelf(stoneSet.getCrackedTiles().get());
        }
      }
      if (stoneSet.hasMossy()) {
        dropSelf(stoneSet.getMossyBricks().get());
        dropSelf(stoneSet.getMossyBricksStairs().get());
        this.add(stoneSet.getMossyBricksSlab().get(), this::createSlabItemTable);
        dropSelf(stoneSet.getMossyBricksWall().get());
      }
      if (stoneSet.hasCracked()) {
        dropSelf(stoneSet.getCrackedBricks().get());
      }
      if (stoneSet.hasCobbled()) {
        dropSelf(stoneSet.getCobbled().get());
        dropSelf(stoneSet.getCobbledStairs().get());
        this.add(stoneSet.getCobbledSlab().get(), this::createSlabItemTable);
        dropSelf(stoneSet.getCobbledWall().get());
        this.add(stoneSet.getBase().get(), (block) -> this.createSingleItemTableWithSilkTouch(block, stoneSet.getCobbled().get()));
        if (stoneSet.hasMossy()) {
          dropSelf(stoneSet.getMossyCobbled().get());
          dropSelf(stoneSet.getMossyCobbledStairs().get());
          this.add(stoneSet.getMossyCobbledSlab().get(), this::createSlabItemTable);
          dropSelf(stoneSet.getMossyCobbledWall().get());
        }
      } else {
        dropSelf(stoneSet.getBase().get());
      }
      dropSelf(stoneSet.getBaseStairs().get());
      this.add(stoneSet.getBaseSlab().get(), this::createSlabItemTable);

      dropSelf(stoneSet.getBricks().get());
      dropSelf(stoneSet.getBricksStairs().get());
      this.add(stoneSet.getBricksSlab().get(), this::createSlabItemTable);
      dropSelf(stoneSet.getBricksWall().get());
      dropSelf(stoneSet.getPolished().get());
      dropSelf(stoneSet.getPolishedStairs().get());
      dropSelf(stoneSet.getChiseled().get());
      this.add(stoneSet.getPolishedSlab().get(), this::createSlabItemTable);
      dropSelf(stoneSet.getPolishedWall().get());
    }
  }

  private void addFlowerTable(List<FlowerSet> flowers) {
    for (FlowerSet flowerSet : flowers) {
      if (flowerSet.isTall()) {
        this.add(flowerSet.getFlowerBlock().get(), (block) -> this.createSinglePropConditionTable(block, DoublePlantBlock.HALF, DoubleBlockHalf.LOWER));
      } else {
        this.dropSelf(flowerSet.getFlowerBlock().get());
      }
    }
  }

  public final LootTable.Builder dropsWithSilkTouchOrShears2(ItemLike drop) {
    return LootTable.lootTable()
        .withPool(LootPool.lootPool().when(this.hasShearsOrSilkTouch()).setRolls(ConstantValue.exactly(1F)).add(LootItem.lootTableItem(drop)));
  }

  public LootTable.Builder noSaplingLeavesDrop(Block leaves) {
    HolderLookup.RegistryLookup<Enchantment> impl = this.registries.lookupOrThrow(Registries.ENCHANTMENT);
    return this.dropsWithSilkTouchOrShears2(leaves)
        .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1F)).when(this.doesNotHaveShearsOrSilkTouch()).add(
            ((LootPoolSingletonContainer.Builder<?>) this.applyExplosionDecay(leaves,
                LootItem.lootTableItem(Items.STICK).apply(SetItemCountFunction.setCount(UniformGenerator.between(1F, 2F))))).when(
                BonusLevelTableCondition.bonusLevelFlatChance(impl.getOrThrow(Enchantments.FORTUNE), LEAVES_STICK_DROP_CHANCE))));
  }

  public LootTable.Builder flowerbedDropsWithShears(Block flowerbed) {
    return LootTable.lootTable().withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1F)).add(this.applyExplosionDecay(flowerbed, LootItem.lootTableItem(flowerbed).apply(
        IntStream.rangeClosed(1, 4).boxed().toList(), (flowerAmount) -> SetItemCountFunction.setCount(ConstantValue.exactly((float) flowerAmount)).when(
                LootItemBlockStatePropertyCondition
                    .hasBlockStateProperties(flowerbed).setProperties(net.minecraft.advancements.critereon.StatePropertiesPredicate.Builder.properties().hasProperty(AzollaBlock.AMOUNT, flowerAmount)))))).when(this.hasShearsOrSilkTouch()));
  }

  private void addShearsOnlyVinePlantDrop(Block vine, Block vinePlant) {
    this.add(vine, BlockLootSubProvider::createShearsOnlyDrop);
    this.add(vinePlant, (block) -> BlockLootSubProvider.createShearsOnlyDrop(vine));
  }

  private void addTreeTable(List<TreeSet> treeSets) {

    for (TreeSet treeSet: treeSets) {
      dropSelf(treeSet.getSapling().get());
      if(treeSet.getName().equals("joshua")) {
        this.add(treeSet.getLeaves().get(), (block) -> this.createLeavesDrops(block, treeSet.getSapling().get(), SAPLING_DROP_CHANCE_2));
      } else if (treeSet.getName().equals("coconut")) {
        this.add(treeSet.getLeaves().get(), this::noSaplingLeavesDrop);
      } else {
        this.add(treeSet.getLeaves().get(), (block) -> this.createLeavesDrops(block, treeSet.getSapling().get(), NORMAL_LEAVES_SAPLING_CHANCES));
      }
      if (treeSet instanceof FrostyTreeSet frostyTreeSet) {
        this.add(frostyTreeSet.getFrostyLeaves().get(), (block) -> this.createLeavesDrops(block, treeSet.getSapling().get(), NORMAL_LEAVES_SAPLING_CHANCES));
      } else if (treeSet instanceof VinesTreeSet vinesTreeSet) {
        addShearsOnlyVinePlantDrop(vinesTreeSet.getVines().get(), vinesTreeSet.getVinesPlant().get());
        if (treeSet instanceof WisteriaTreeSet wisteriaTreeSet) {
          this.add(wisteriaTreeSet.getPartLeaves().get(), (block) -> this.createLeavesDrops(block, treeSet.getSapling().get(), NORMAL_LEAVES_SAPLING_CHANCES));
        }
      }
    }

    this.add(YELLOW_ASPEN_LEAVES.get(), (block) -> this.createLeavesDrops(block, ASPEN_TREE_SET.getSapling().get(), NORMAL_LEAVES_SAPLING_CHANCES));
    this.add(WISTERIA_LEAVES.get(), this::noSaplingLeavesDrop);
  }

  @Override
  public void generate() {
    addFlowerTable(NSBlocks.getFlowerSets());
    addStoneTable(NSBlocks.getStoneSets());
    addWoodTable(NSBlocks.getWoodSets());
    addTreeTable(NSBlocks.getTreeSets());
    this.add(NSBlocks.OLIVE_BRANCH.get(), BlockLootSubProvider::createShearsOnlyDrop);

    for(NSBlockHolder<FlowerPotBlock> pottedHolder: FabricRegistryHelper.FLOWER_POTS) {
      dropPottedContents(pottedHolder.get());
    }

    HolderLookup.RegistryLookup<Enchantment> impl = this.registries.lookupOrThrow(Registries.ENCHANTMENT);
    this.add(CALCITE_CLUSTER.get(), (block) -> createSilkTouchDispatchTable(block,
        LootItem.lootTableItem(CALCITE_SHARD.get())
            .apply(SetItemCountFunction.setCount(ConstantValue.exactly(4F)))
            .apply(ApplyBonusCount.addOreBonusCount(impl.getOrThrow(Enchantments.FORTUNE)))
            .when(MatchTool.toolMatches(ItemPredicate.Builder.item().of(ItemTags.CLUSTER_MAX_HARVESTABLES)))
            .otherwise(this.applyExplosionDecay(block, LootItem.lootTableItem(CALCITE_SHARD.get()).apply(SetItemCountFunction.setCount(ConstantValue.exactly(2F)))))
    ));
    this.dropWhenSilkTouch(SMALL_CALCITE_BUD.get());
    this.dropWhenSilkTouch(LARGE_CALCITE_BUD.get());

    this.add(CATTAIL.get(), (block) -> this.createSinglePropConditionTable(block, DoublePlantBlock.HALF, DoubleBlockHalf.LOWER));

//    addShearsOnlyVinePlantDrop(NSBlocks.WHITE_WISTERIA_TREE_SET.getVines().get(), NSBlocks.WHITE_WISTERIA_TREE_SET.getVinesPlant().get());
//    addShearsOnlyVinePlantDrop(NSBlocks.BLUE_WISTERIA_TREE_SET.getVines().get(), NSBlocks.BLUE_WISTERIA_TREE_SET.getVinesPlant().get());
//    addShearsOnlyVinePlantDrop(NSBlocks.PURPLE_WISTERIA_TREE_SET.getVines().get(), NSBlocks.PURPLE_WISTERIA_TREE_SET.getVinesPlant().get());
//    addShearsOnlyVinePlantDrop(NSBlocks.PINK_WISTERIA_TREE_SET.getVines().get(), NSBlocks.PINK_WISTERIA_TREE_SET.getVinesPlant().get());

    this.dropSelf(ALLUAUDIA.get());
    this.dropSelf(ALLUAUDIA_BUNDLE.get());
    this.dropSelf(STRIPPED_ALLUAUDIA.get());
    this.dropSelf(STRIPPED_ALLUAUDIA_BUNDLE.get());

    this.add(AZOLLA.get(), this::flowerbedDropsWithShears);

    this.add(CHERT_COAL_ORE.get(), (Block block) -> this.createOreDrop(block, Items.COAL));
    this.add(CHERT_EMERALD_ORE.get(), (Block block) -> this.createOreDrop(block, Items.EMERALD));
    this.add(CHERT_DIAMOND_ORE.get(), (Block block) -> this.createOreDrop(block, Items.DIAMOND));
    this.add(CHERT_COPPER_ORE.get(), this::createCopperOreDrops);
    this.add(CHERT_REDSTONE_ORE.get(), this::createRedstoneOreDrops);
    this.add(CHERT_IRON_ORE.get(), (Block block) -> this.createOreDrop(block, Items.RAW_IRON));
    this.add(CHERT_GOLD_ORE.get(), (Block block) -> this.createOreDrop(block, Items.RAW_GOLD));
    this.add(CHERT_LAPIS_ORE.get(), this::createLapisOreDrops);

    this.dropSelf(SHIITAKE_MUSHROOM.get());
    this.add(SHIITAKE_MUSHROOM_BLOCK.get(), this.createMushroomBlockDrop(SHIITAKE_MUSHROOM_BLOCK.get(), SHIITAKE_MUSHROOM.asItem()));
    this.dropSelf(GRAY_POLYPORE.get());
    this.add(GRAY_POLYPORE_BLOCK.get(), this.createMushroomBlockDrop(GRAY_POLYPORE_BLOCK.get(), GRAY_POLYPORE.asItem()));

    addNetherVinesDropTable(LOTUS_STEM.get(), LOTUS_STEM.get());
    this.dropOther(LOTUS_FLOWER.get(), LOTUS_FLOWER_ITEM.get());

    this.dropSelf(NSBlocks.COCONUT_THATCH.get());
    this.dropSelf(NSBlocks.COCONUT_THATCH_CARPET.get());
    this.dropSelf(NSBlocks.COCONUT_THATCH_STAIRS.get());
    this.add(NSBlocks.COCONUT_THATCH_SLAB.get(), this::createSlabItemTable);

    this.dropSelf(NSBlocks.EVERGREEN_THATCH.get());
    this.dropSelf(NSBlocks.EVERGREEN_THATCH_CARPET.get());
    this.dropSelf(NSBlocks.EVERGREEN_THATCH_STAIRS.get());
    this.add(NSBlocks.EVERGREEN_THATCH_SLAB.get(), this::createSlabItemTable);

    this.dropSelf(NSBlocks.XERIC_THATCH.get());
    this.dropSelf(NSBlocks.XERIC_THATCH_CARPET.get());
    this.dropSelf(NSBlocks.XERIC_THATCH_STAIRS.get());
    this.add(NSBlocks.XERIC_THATCH_SLAB.get(), this::createSlabItemTable);

    this.add(PAPER_DOOR.get(), this::createDoorTable);
    this.dropSelf(PAPER_TRAPDOOR.get());
    this.add(FRAMED_PAPER_DOOR.get(), this::createDoorTable);
    this.dropSelf(FRAMED_PAPER_TRAPDOOR.get());
    this.add(BLOOMING_PAPER_DOOR.get(), this::createDoorTable);
    this.dropSelf(BLOOMING_PAPER_TRAPDOOR.get());
    this.dropSelf(PAPER_BLOCK.get());
    this.dropSelf(BLOOMING_PAPER_BLOCK.get());
    this.dropSelf(FRAMED_PAPER_BLOCK.get());
    this.dropSelf(PAPER_SIGN.get());
    this.dropSelf(PAPER_HANGING_SIGN.get());
    this.dropSelf(PAPER_PANEL.get());
    this.dropSelf(BLOOMING_PAPER_PANEL.get());
    this.dropSelf(FRAMED_PAPER_PANEL.get());

    this.dropSelf(RED_MOSS_BLOCK.get());
    this.dropSelf(RED_MOSS_CARPET.get());
    this.dropSelf(SANDY_SOIL.get());

    this.dropSelf(ORNATE_SUCCULENT.get());
    this.dropSelf(DROWSY_SUCCULENT.get());
    this.dropSelf(AUREATE_SUCCULENT.get());
    this.dropSelf(SAGE_SUCCULENT.get());
    this.dropSelf(FOAMY_SUCCULENT.get());
    this.dropSelf(IMPERIAL_SUCCULENT.get());
    this.dropSelf(REGAL_SUCCULENT.get());

    this.dropSelf(PINK_SAND.get());
    this.dropSelf(PINK_SANDSTONE.get());
    this.add(PINK_SANDSTONE_SLAB.get(), this::createSlabItemTable);
    this.dropSelf(PINK_SANDSTONE_STAIRS.get());
    this.dropSelf(PINK_SANDSTONE_WALL.get());
    this.dropSelf(SMOOTH_PINK_SANDSTONE.get());
    this.add(SMOOTH_PINK_SANDSTONE_SLAB.get(), this::createSlabItemTable);
    this.dropSelf(SMOOTH_PINK_SANDSTONE_STAIRS.get());
    this.dropSelf(CUT_PINK_SANDSTONE.get());
    this.add(CUT_PINK_SANDSTONE_SLAB.get(), this::createSlabItemTable);
    this.dropSelf(CHISELED_PINK_SANDSTONE.get());

    this.dropSelf(NSBlocks.KAOLIN.get());
    this.add(NSBlocks.KAOLIN_SLAB.get(), this::createSlabItemTable);
    this.dropSelf(NSBlocks.KAOLIN_STAIRS.get());
    this.dropSelf(NSBlocks.KAOLIN_BRICKS.get());
    this.add(NSBlocks.KAOLIN_BRICK_SLAB.get(), this::createSlabItemTable);
    this.dropSelf(NSBlocks.KAOLIN_BRICK_STAIRS.get());
    this.dropSelf(NSBlocks.PAPER_LANTERN.get());

    for(NSColor color: NSColors.COLORS) {
      this.dropSelf(NSBlocks.KAOLIN_COLORED_SET.getBlocks().get(color).get());
      this.add(NSBlocks.KAOLIN_SLAB_COLORED_SET.getBlocks().get(color).get(), this::createSlabItemTable);
      this.dropSelf(NSBlocks.KAOLIN_STAIRS_COLORED_SET.getBlocks().get(color).get());
      this.dropSelf(NSBlocks.KAOLIN_BRICKS_COLORED_SET.getBlocks().get(color).get());
      this.add(NSBlocks.KAOLIN_BRICK_SLAB_COLORED_SET.getBlocks().get(color).get(), this::createSlabItemTable);
      this.dropSelf(NSBlocks.KAOLIN_BRICK_STAIRS_COLORED_SET.getBlocks().get(color).get());
      this.dropSelf(NSBlocks.PAPER_LANTERN_COLORED_SET.getBlocks().get(color).get());
      this.dropSelf(NSBlocks.CHALK_COLORED_SET.getBlocks().get(color).get());
      this.add(NSBlocks.CHALK_SLAB_COLORED_SET.getBlocks().get(color).get(), this::createSlabItemTable);
      this.dropSelf(NSBlocks.CHALK_STAIRS_COLORED_SET.getBlocks().get(color).get());
    }

    this.dropSelf(NSBlocks.DESERT_TURNIP_ROOT_BLOCK.get());
    this.dropSelf(NSBlocks.COCONUT_BLOCK.get());

    this.add(FRIGID_GRASS.get(), this::createGrassDrops);
    this.add(SCORCHED_GRASS.get(), this::createGrassDrops);
    this.add(BEACH_GRASS.get(), this::createGrassDrops);
    this.add(SEDGE_GRASS.get(), this::createGrassDrops);
    this.add(FLAXEN_FERN.get(), this::createGrassDrops);
    this.add(OAT_GRASS.get(), this::createGrassDrops);
    this.add(LUSH_FERN.get(), this::createGrassDrops);
    this.add(MELIC_GRASS.get(), this::createGrassDrops);
    this.add(RED_BEARBERRIES.get(), this::createGrassDrops);
    this.add(RED_BITTER_SPROUTS.get(), this::createGrassDrops);
    this.add(GREEN_BEARBERRIES.get(), this::createGrassDrops);
    this.add(GREEN_BITTER_SPROUTS.get(), this::createGrassDrops);
    this.add(PURPLE_BEARBERRIES.get(), this::createGrassDrops);
    this.add(PURPLE_BITTER_SPROUTS.get(), this::createGrassDrops);

    this.add(TALL_FRIGID_GRASS.get(), createDoublePlantWithSeedDrops(TALL_FRIGID_GRASS.get(), FRIGID_GRASS.get()));
    this.add(TALL_SCORCHED_GRASS.get(), createDoublePlantWithSeedDrops(TALL_SCORCHED_GRASS.get(), SCORCHED_GRASS.get()));
    this.add(TALL_BEACH_GRASS.get(), createDoublePlantWithSeedDrops(TALL_BEACH_GRASS.get(), BEACH_GRASS.get()));
    this.add(TALL_SEDGE_GRASS.get(), createDoublePlantWithSeedDrops(TALL_SEDGE_GRASS.get(), SEDGE_GRASS.get()));
    this.add(LARGE_FLAXEN_FERN.get(), createDoublePlantWithSeedDrops(LARGE_FLAXEN_FERN.get(), FLAXEN_FERN.get()));
    this.add(TALL_OAT_GRASS.get(), createDoublePlantWithSeedDrops(TALL_OAT_GRASS.get(), OAT_GRASS.get()));
    this.add(LARGE_LUSH_FERN.get(), createDoublePlantWithSeedDrops(LARGE_LUSH_FERN.get(), LUSH_FERN.get()));
    this.add(TALL_MELIC_GRASS.get(), createDoublePlantWithSeedDrops(TALL_MELIC_GRASS.get(), MELIC_GRASS.get()));


  }
}
