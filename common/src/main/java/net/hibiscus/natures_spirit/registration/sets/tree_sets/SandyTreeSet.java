package net.hibiscus.natures_spirit.registration.sets.tree_sets;

import net.hibiscus.natures_spirit.blocks.SandySaplingBlock;
import net.hibiscus.natures_spirit.registration.sets.plant_sets.PottedHolder;
import net.hibiscus.natures_spirit.util.NSHolder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockBehaviour;


import static net.hibiscus.natures_spirit.platform.Services.registry;

public class SandyTreeSet extends TreeSet {
  public SandyTreeSet(String name, TreeGrower saplingGenerator) {
    super(name, saplingGenerator);
  }

  @Override
  protected PottedHolder<SaplingBlock> createSapling(TreeGrower saplingGenerator) {
    return new PottedHolder<>(getName() + "_sapling", () -> new SandySaplingBlock(saplingGenerator, BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_SAPLING)));
  }

  public static class Builder extends ABuilder<SandyTreeSet> {

    public Builder(String name, TreeGrower saplingGenerator) {
      super(name, saplingGenerator);
    }

    @Override
    protected SandyTreeSet self() {
      return new SandyTreeSet(name, saplingGenerator);
    }
  }
}
