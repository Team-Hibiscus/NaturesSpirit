package net.hibiscus.natures_spirit.registration.sets.colored_sets;

import net.hibiscus.natures_spirit.util.NSColor;
import net.hibiscus.natures_spirit.util.NSColors;
import net.hibiscus.natures_spirit.util.NSHolder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Function;
import java.util.function.Supplier;

import static net.hibiscus.natures_spirit.platform.Services.registry;

public class ColoredStairsSet extends ColoredSet<StairBlock> {

  protected final BlockBehaviour.Properties properties;
  protected final Supplier<ColoredSet<?>> fullBlocksSet;

  protected ColoredStairsSet(String name, BlockBehaviour.Properties properties, Supplier<ColoredSet<?>> fullBlocksSet) {
    super(name, null, properties);
    this.properties = properties;
    this.fullBlocksSet = fullBlocksSet;
  }

  public static class StairsBuilder extends ABuilder<StairBlock, ColoredStairsSet> {

    private final Supplier<ColoredSet<? extends Block>> fullBlocksSet;

    public StairsBuilder(String name, BlockBehaviour.Properties properties, Supplier<ColoredSet<?>> set) {
      super(name, null, properties);
      this.fullBlocksSet = set;
    }

    @Override
    protected ColoredStairsSet self() {
      return new ColoredStairsSet(name, properties, fullBlocksSet);
    }

    @Override
    public ColoredStairsSet build() {
      ColoredStairsSet coloredSet1 = getColoredSet();
      for(NSColor color: NSColors.COLORS) {
        coloredSet1.template = (p) -> new StairBlock(coloredSet1.fullBlocksSet.get().getBlocks().get(color).get().defaultBlockState(), p.mapColor(coloredSet1.terracottaColors ? color.terracottaColor(): color.mapColor()));
        NSHolder<Block, StairBlock> holder = registry().registerBlockWithItem(color.name() + "_" + name, () -> coloredSet1.template.apply(properties));
        coloredSet1.blocks.put(color, holder);
      }
      return coloredSet1;
    }
  }
}
