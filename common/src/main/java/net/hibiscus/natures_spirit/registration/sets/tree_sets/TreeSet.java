package net.hibiscus.natures_spirit.registration.sets.tree_sets;

import net.hibiscus.natures_spirit.platform.services.IRegistryHelper;
import net.hibiscus.natures_spirit.util.NSHolder;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

import static net.hibiscus.natures_spirit.platform.Services.registry;


public class TreeSet {
  protected String name;
  protected NSHolder<Block, ? extends LeavesBlock> leaves;
  protected NSHolder<Block, SaplingBlock> sapling;
  protected NSHolder<Block, FlowerPotBlock> pottedSapling;
  protected TreeGrower saplingGenerator;

  protected TreeSet(String name, TreeGrower saplingGenerator) {
    this.name = name;
    this.saplingGenerator = saplingGenerator;
  }

  protected NSHolder<Block, ? extends LeavesBlock> createLeaves() {
    return registry().registerLeavesBlock(getName() + "_leaves", () -> new LeavesBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).strength(0.2F).randomTicks().sound(SoundType.GRASS).noOcclusion().isValidSpawn(IRegistryHelper::ocelotOrParrot).isSuffocating(IRegistryHelper::never).isViewBlocking(IRegistryHelper::never).ignitedByLava().pushReaction(PushReaction.DESTROY).isRedstoneConductor(IRegistryHelper::never)));
  }

  protected NSHolder<Block, SaplingBlock> createSapling(TreeGrower saplingGenerator) {
    return registry().registerTransparentBlockWithItem(getName() + "_sapling", () -> new SaplingBlock(saplingGenerator, BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_SAPLING)));
  }

  protected NSHolder<Block, FlowerPotBlock> createPottedSapling(NSHolder<Block, SaplingBlock> sapling) {
    return registry().registerFlowerPotBlock( getName() + "_sapling", () -> new FlowerPotBlock(sapling.get(), BlockBehaviour.Properties.of().instabreak().noOcclusion().pushReaction(PushReaction.DESTROY)));
  }

  public String getName() {
    return name;
  }

  public NSHolder<Block, ? extends LeavesBlock> getLeaves() {
    return leaves;
  }

  public NSHolder<Block, SaplingBlock> getSapling() {
    return sapling;
  }

  public NSHolder<Block, FlowerPotBlock> getPottedSapling() {
    return pottedSapling;
  }

   abstract static class ABuilder <T extends TreeSet> {
    private T treeSet;
    protected final String name;
    protected final TreeGrower saplingGenerator;

    public ABuilder(String name, TreeGrower saplingGenerator) {
      this.name = name;
      this.saplingGenerator = saplingGenerator;
    }
    protected abstract T self();

    protected T getTreeSet() {
      if (treeSet == null) {
        treeSet = self();
      }
      return treeSet;
    }

    public T build() {
      T tree = getTreeSet();
      tree.leaves = tree.createLeaves();
      tree.sapling = tree.createSapling(tree.saplingGenerator);
      tree.pottedSapling = tree.createPottedSapling(tree.sapling);
      return tree;
    }

  }

  public static class TreeSetBuilder extends ABuilder<TreeSet> {

    public TreeSetBuilder(String name, TreeGrower saplingGenerator) {
      super(name, saplingGenerator);
    }

    @Override
    protected TreeSet self() {
      return new TreeSet(name, saplingGenerator);
    }
  }

}
