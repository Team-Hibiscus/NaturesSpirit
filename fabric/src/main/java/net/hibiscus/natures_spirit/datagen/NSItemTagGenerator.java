package net.hibiscus.natures_spirit.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.hibiscus.natures_spirit.registration.NSBlocks;
import net.hibiscus.natures_spirit.registration.NSTags;
import net.hibiscus.natures_spirit.registration.NSTags.Blocks;
import net.hibiscus.natures_spirit.registration.sets.StoneSet;
import net.hibiscus.natures_spirit.registration.sets.colored_sets.ColoredSet;
import net.hibiscus.natures_spirit.registration.sets.wood_sets.AWoodSet;
import net.hibiscus.natures_spirit.util.NSHolder;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

import static net.hibiscus.natures_spirit.registration.NSBlocks.*;

public class NSItemTagGenerator extends FabricTagProvider.ItemTagProvider {

  public NSItemTagGenerator(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> completableFuture, @Nullable BlockTagProvider blockTagProvider) {
    super(output, completableFuture, blockTagProvider);
  }


  @Override
  protected void addTags(HolderLookup.Provider arg) {

    for (AWoodSet woodSet : NSBlocks.getWoodSets()) {
      tag(ItemTags.BOATS).add(woodSet.getBoatItem().getKey());
      tag(ItemTags.CHEST_BOATS).add(woodSet.getChestBoatItem().getKey());
      copy(woodSet.getBlockLogsTag(), woodSet.getItemLogsTag());
    }

    for (StoneSet stoneSet : NSBlocks.getStoneSets()) {
      tag(NSTags.CommonItems.STONES).add(stoneSet.getBase().getItemKey());
      if (stoneSet.hasCobbled()) {
        tag(NSTags.CommonItems.COBBLESTONES).add(stoneSet.getCobbled().getItemKey());
        tag(ItemTags.STONE_CRAFTING_MATERIALS).add(stoneSet.getCobbled().getItemKey());
        tag(ItemTags.STONE_TOOL_MATERIALS).add(stoneSet.getCobbled().getItemKey());
      }
    }
    tag(ItemTags.STONE_TOOL_MATERIALS).add(CHERT.getBase().getItemKey());
    tag(ItemTags.STONE_CRAFTING_MATERIALS).add(CHERT.getBase().getItemKey());
    copy(BlockTags.WOODEN_DOORS, ItemTags.WOODEN_DOORS);
    copy(BlockTags.WOODEN_STAIRS, ItemTags.WOODEN_STAIRS);
    copy(BlockTags.WOODEN_SLABS, ItemTags.WOODEN_SLABS);
    copy(BlockTags.WOODEN_FENCES, ItemTags.WOODEN_FENCES);
    copy(BlockTags.WOODEN_BUTTONS, ItemTags.WOODEN_BUTTONS);
    copy(Blocks.ALLUAUDIA_BLOCKS, NSTags.Items.ALLUAUDIA_BLOCKS);
    copy(BlockTags.PLANKS, ItemTags.PLANKS);
    copy(BlockTags.FENCE_GATES, ItemTags.FENCE_GATES);
    copy(BlockTags.WOODEN_PRESSURE_PLATES, ItemTags.WOODEN_PRESSURE_PLATES);
    copy(BlockTags.LOGS_THAT_BURN, ItemTags.LOGS_THAT_BURN);
    copy(Blocks.STRIPPED_WOODS, NSTags.Items.STRIPPED_WOODS);
    copy(Blocks.STRIPPED_LOGS, NSTags.Items.STRIPPED_LOGS);
    copy(NSTags.CommonBlocks.SANDSTONE_BLOCKS, NSTags.CommonItems.SANDSTONE_BLOCKS);
    copy(NSTags.CommonBlocks.SANDSTONE_SLABS, NSTags.CommonItems.SANDSTONE_SLABS);
    copy(NSTags.CommonBlocks.SANDSTONE_STAIRS, NSTags.CommonItems.SANDSTONE_STAIRS);
    copy(NSTags.CommonBlocks.SANDSTONE_WALLS, NSTags.CommonItems.SANDSTONE_WALLS);
    copy(BlockTags.WOODEN_TRAPDOORS, ItemTags.WOODEN_TRAPDOORS);
    copy(BlockTags.STANDING_SIGNS, ItemTags.SIGNS);
    copy(BlockTags.CEILING_HANGING_SIGNS, ItemTags.HANGING_SIGNS);
    copy(BlockTags.SMALL_FLOWERS, ItemTags.SMALL_FLOWERS);
    copy(BlockTags.TALL_FLOWERS, ItemTags.TALL_FLOWERS);
    copy(BlockTags.SAND, ItemTags.SAND);
    copy(BlockTags.SLABS, ItemTags.SLABS);
    copy(BlockTags.STAIRS, ItemTags.STAIRS);
    copy(BlockTags.WALLS, ItemTags.WALLS);
    copy(BlockTags.COAL_ORES, ItemTags.COAL_ORES);
    copy(BlockTags.COPPER_ORES, ItemTags.COPPER_ORES);
    copy(BlockTags.DIAMOND_ORES, ItemTags.DIAMOND_ORES);
    copy(BlockTags.GOLD_ORES, ItemTags.GOLD_ORES);
    copy(BlockTags.EMERALD_ORES, ItemTags.EMERALD_ORES);
    copy(BlockTags.IRON_ORES, ItemTags.IRON_ORES);
    copy(BlockTags.LAPIS_ORES, ItemTags.LAPIS_ORES);
    copy(BlockTags.REDSTONE_ORES, ItemTags.REDSTONE_ORES);
    copy(BlockTags.DIRT, ItemTags.DIRT);
    copy(BlockTags.LEAVES, ItemTags.LEAVES);
    copy(BlockTags.SAPLINGS, ItemTags.SAPLINGS);

    copy(Blocks.SUCCULENTS, NSTags.Items.SUCCULENTS);


    for (ColoredSet<? extends Block> coloredSet: NSBlocks.getColoredSets()) {
      copy(coloredSet.getBlockTag(), coloredSet.getItemTag());
    }

    tag(NSTags.Items.DISABLED_PIZZA_TOPPINGS);
    tag(NSTags.Items.CHEESE_MAKER).add(reverseLookup(Items.BROWN_MUSHROOM));
    
    tag(ItemTags.ARROWS).add(CHEESE_ARROW.getKey());

    tag(ItemTags.SMELTS_TO_GLASS).add(PINK_SAND.getItemKey());
    tag(NSTags.Items.EVERGREEN_LEAVES).add(
        NSBlocks.FIR_TREE_SET.getLeaves().getItemKey(),
        NSBlocks.REDWOOD_TREE_SET.getLeaves().getItemKey(),
        NSBlocks.LARCH_TREE_SET.getLeaves().getItemKey(),
        NSBlocks.CEDAR_TREE_SET.getLeaves().getItemKey(),
        NSBlocks.CYPRESS_TREE_SET.getLeaves().getItemKey(),
        NSBlocks.SUGI_TREE_SET.getLeaves().getItemKey(),
        reverseLookup(Items.SPRUCE_LEAVES)
    );
    tag(NSTags.Items.XERIC_LEAVES).add(
        NSBlocks.GHAF_TREE_SET.getLeaves().getItemKey(),
        NSBlocks.OLIVE_TREE_SET.getLeaves().getItemKey(),
        NSBlocks.PALO_VERDE_TREE_SET.getLeaves().getItemKey(),
        NSBlocks.JOSHUA_TREE_SET.getLeaves().getItemKey(),
        reverseLookup(Items.ACACIA_LEAVES)
    );
    tag(NSTags.Items.COCONUT_ITEMS).add(
        //NSBlocks.COCONUT_BLOCK.getItemKey(),
        NSBlocks.COCONUT_HALF.getKey(),
        NSBlocks.COCONUT_SHELL.getKey()
    );
  }
}
