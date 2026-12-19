package net.hibiscus.natures_spirit.registration.sets.colored_sets;

import net.hibiscus.natures_spirit.util.NSColor;
import net.hibiscus.natures_spirit.util.NSHolder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Supplier;

import static net.hibiscus.natures_spirit.platform.Services.registry;

public class ColoredStairsSet extends ColoredSet<StairBlock> {

  protected final BlockBehaviour.Properties properties;
  protected final ColoredSet<?> fullBlocksSet;

  public ColoredStairsSet(String name, BlockBehaviour.Properties properties, boolean terracottaColors, ColoredSet<?> fullBlocksSet,Supplier<StairBlock> baseBlock) {
    super(name, null, properties, terracottaColors, baseBlock);
    this.properties = properties;
    this.fullBlocksSet = fullBlocksSet;
  }
  public ColoredStairsSet(String name, BlockBehaviour.Properties properties,  boolean terracottaColors, ColoredSet<?> fullBlocksSet) {
    this(name, properties, terracottaColors, fullBlocksSet, null);
  }
  @Override
  protected void registerBlocks() {
    for(NSColor color: NSColor.COLORS) {
      template = (p) -> new StairBlock(fullBlocksSet.getBlocks().get(color).get().defaultBlockState(), p.mapColor(terracottaColors ? color.terracottaColor(): color.mapColor()));
      NSHolder<Block, StairBlock> holder = registry().registerBlockWithItem(color.name() + "_" + name, () -> template.apply(properties));
      blocks.put(color, holder);
    }
  }
}
