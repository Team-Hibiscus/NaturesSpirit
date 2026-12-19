package net.hibiscus.natures_spirit.registration.sets.tree_sets;

import net.hibiscus.natures_spirit.platform.services.IRegistryHelper;
import net.hibiscus.natures_spirit.registration.sets.plant_sets.PottedHolder;
import net.hibiscus.natures_spirit.util.NSBlockItemHolder;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

import static net.hibiscus.natures_spirit.platform.Services.registry;


public class TreeSet {
  protected String name;
  protected NSBlockItemHolder<? extends LeavesBlock> leaves;
  protected PottedHolder<SaplingBlock> sapling;
  protected NSBlockItemHolder<FlowerPotBlock> pottedSapling;
  protected TreeGrower saplingGenerator;

  protected TreeSet(String name, TreeGrower saplingGenerator) {
    this.name = name;
    this.saplingGenerator = saplingGenerator;
  }

  protected NSBlockItemHolder<? extends LeavesBlock> createLeaves() {
    return registry().registerLeavesBlock(getName() + "_leaves", () -> new LeavesBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).strength(0.2F).randomTicks().sound(SoundType.GRASS).noOcclusion().isValidSpawn(IRegistryHelper::ocelotOrParrot).isSuffocating(IRegistryHelper::never).isViewBlocking(IRegistryHelper::never).ignitedByLava().pushReaction(PushReaction.DESTROY).isRedstoneConductor(IRegistryHelper::never)));
  }

  protected PottedHolder<SaplingBlock> createSapling(TreeGrower saplingGenerator) {
    return new PottedHolder<>(getName() + "_sapling", () -> new SaplingBlock(saplingGenerator, BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_SAPLING)));
  }

  public String getName() {
    return name;
  }

  public NSBlockItemHolder<? extends LeavesBlock> getLeaves() {
    return leaves;
  }

  public PottedHolder<SaplingBlock> getSapling() {
    return sapling;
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
