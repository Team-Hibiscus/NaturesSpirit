package net.hibiscus.natures_spirit.registration.sets.colored_sets;

import com.google.common.collect.Maps;
import net.hibiscus.natures_spirit.util.NSColor;
import net.hibiscus.natures_spirit.util.NSHolder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;

import javax.annotation.Nullable;
import java.util.HashMap;
import java.util.function.Function;
import java.util.function.Supplier;

import static net.hibiscus.natures_spirit.platform.Services.registry;

public class ColoredSet<T extends Block> {

  protected final HashMap<NSColor, NSHolder<Block, T>> blocks;
  protected final Supplier<T> baseBlock;
  protected final String name;
  protected Function<BlockBehaviour.Properties, T> template;
  protected final BlockBehaviour.Properties properties;
  protected final boolean terracottaColors;

  public <U extends Function<BlockBehaviour.Properties, T>> ColoredSet(String name, U template, BlockBehaviour.Properties properties, boolean terracottaColors, Supplier<T> baseBlock) {
    this.baseBlock = baseBlock;
    this.blocks = new HashMap<>();
    this.name = name;
    this.template = template;
    this.properties = properties;
    this.terracottaColors = terracottaColors;
    registerBlocks();
  }

  public <U extends Function<BlockBehaviour.Properties, T>> ColoredSet(String name, U template, BlockBehaviour.Properties properties, boolean terracottaColors) {
    this(name, template, properties, terracottaColors, null);
  }

  protected void registerBlocks() {
    for(NSColor color: NSColor.COLORS) {
      template = template.compose((input) -> input.mapColor(terracottaColors ? color.terracottaColor() : color.mapColor()));
      NSHolder<Block, T> holder = registry().registerBlockWithItem(color.name() + "_" + name, () -> template.apply(properties));
      blocks.put(color, holder);
    }
  }

  public HashMap<NSColor, NSHolder<Block, T>> getBlocks() {
    return blocks;
  }

  @Nullable
  public Supplier<T> getBaseBlock() {
    return baseBlock;
  }
}
