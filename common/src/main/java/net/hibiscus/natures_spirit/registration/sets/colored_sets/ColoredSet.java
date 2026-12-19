package net.hibiscus.natures_spirit.registration.sets.colored_sets;

import net.hibiscus.natures_spirit.NaturesSpirit;
import net.hibiscus.natures_spirit.util.NSColor;
import net.hibiscus.natures_spirit.util.NSColors;
import net.hibiscus.natures_spirit.util.NSHolder;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.HashMap;
import java.util.function.Function;
import java.util.function.Supplier;

import static net.hibiscus.natures_spirit.platform.Services.registry;

public class ColoredSet<T extends Block> {

  protected final HashMap<NSColor, NSHolder<Block, T>> blocks;
  protected final String name;
  protected final BlockBehaviour.Properties properties;

  protected Function<BlockBehaviour.Properties, T> template;

  protected boolean terracottaColors;
  protected NSHolder<Block, T> baseBlock;

  private final TagKey<Block> blockTag;
  private final TagKey<Item> itemTag;

  protected  <U extends Function<BlockBehaviour.Properties, T>> ColoredSet(String name, U template, BlockBehaviour.Properties properties) {
    this.blocks = new HashMap<>();
    this.name = name;
    this.template = template;
    this.properties = properties;
    String tagName = name.endsWith("s") ? name : name + "s";
    this.blockTag = TagKey.create(Registries.BLOCK, NaturesSpirit.id(tagName));
    this.itemTag = TagKey.create(Registries.ITEM, NaturesSpirit.id(tagName));
  }

  public HashMap<NSColor, NSHolder<Block, T>> getBlocks() {
    return blocks;
  }

  public NSHolder<Block, T> getBaseBlock() {
    return baseBlock;
  }

  public TagKey<Block> getBlockTag() {
    return blockTag;
  }

  public TagKey<Item> getItemTag() {
    return itemTag;
  }

  public static abstract class ABuilder<T extends Block, U extends ColoredSet<T>> {

    private U coloredSet;
    protected final String name;
    protected Function<BlockBehaviour.Properties, T> template;
    protected final BlockBehaviour.Properties properties;

    public <V extends Function<BlockBehaviour.Properties, T>> ABuilder(String name, V template, BlockBehaviour.Properties properties) {
      this.name = name;
      this.template = template;
      this.properties = properties;
    }

    protected abstract U self();

    protected U getColoredSet() {
      if (coloredSet == null) {
        coloredSet = self();
      }
      return coloredSet;
    }

    public ABuilder<T, U> baseBlock(NSHolder<Block, T> baseBlock) {
      getColoredSet().baseBlock = baseBlock;
      return this;
    }

    public ABuilder<T, U> terracottaColors(boolean bl) {
      getColoredSet().terracottaColors = bl;
      return this;
    }

    public abstract U build();
  }

  public static class Builder<T extends Block> extends ABuilder<T, ColoredSet<T>> {

    public <V extends Function<BlockBehaviour.Properties, T>> Builder(String name, V template, BlockBehaviour.Properties properties) {
      super(name, template, properties);
    }

    @Override
    protected ColoredSet<T> self() {
      return new ColoredSet<>(name, template, properties);
    }

    @Override
    public ColoredSet<T> build() {
      ColoredSet<T> coloredSet1 = getColoredSet();
      for(NSColor color: NSColors.COLORS) {
        coloredSet1.template = coloredSet1.template.compose((input) -> input.mapColor(coloredSet1.terracottaColors ? color.terracottaColor() : color.mapColor()));
        NSHolder<Block, T> holder = registry().registerBlockWithItem(color.name() + "_" + coloredSet1.name, () -> coloredSet1.template.apply(coloredSet1.properties));
        coloredSet1.blocks.put(color, holder);
      }
      return coloredSet1;
    }
  }

}
