package net.hibiscus.natures_spirit.registration.sets.tree_sets;

import net.hibiscus.natures_spirit.blocks.SandySaplingBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockBehaviour;


import java.util.function.Supplier;

import static net.hibiscus.natures_spirit.platform.Services.registry;

public class SandyTreeSet extends TreeSet {
  public SandyTreeSet(String name, TreeGrower saplingGenerator) {
    super(name, saplingGenerator);
  }

  @Override
  public Supplier<Block> createSapling(TreeGrower saplingGenerator) {
    return registry().registerTransparentBlock(getName() + "_sapling", () -> new SandySaplingBlock(saplingGenerator, BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_SAPLING)));
  }
}
