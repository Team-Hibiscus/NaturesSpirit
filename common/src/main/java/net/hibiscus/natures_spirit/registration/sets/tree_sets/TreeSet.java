package net.hibiscus.natures_spirit.registration.sets.tree_sets;

import net.hibiscus.natures_spirit.platform.services.IRegistryHelper;
import net.hibiscus.natures_spirit.registration.sets.plant_sets.PottedWithItemHolder;
import net.hibiscus.natures_spirit.util.NSBlockHolder;
import net.hibiscus.natures_spirit.util.NSBlockItemHolder;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

import java.util.ArrayList;
import java.util.List;

import static net.hibiscus.natures_spirit.platform.Services.registry;


public class TreeSet {
  protected final String name;
  protected NSBlockItemHolder<? extends LeavesBlock> leaves;
  protected PottedWithItemHolder<SaplingBlock> sapling;
  protected NSBlockItemHolder<FlowerPotBlock> pottedSapling;
  protected final TreeGrower saplingGenerator;
  protected final List<NSBlockHolder<?>> allBlocks;

  protected TreeSet(String name, TreeGrower saplingGenerator) {
    this.name = name;
    this.saplingGenerator = saplingGenerator;
    this.allBlocks = new ArrayList<>();
  }

  protected NSBlockItemHolder<? extends LeavesBlock> createLeaves() {
    return registry().registerLeavesBlock(getName() + "_leaves", () -> new LeavesBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).strength(0.2F).randomTicks().sound(SoundType.GRASS).noOcclusion().isValidSpawn(IRegistryHelper::ocelotOrParrot).isSuffocating(IRegistryHelper::never).isViewBlocking(IRegistryHelper::never).ignitedByLava().pushReaction(PushReaction.DESTROY).isRedstoneConductor(IRegistryHelper::never)));
  }

  protected PottedWithItemHolder<SaplingBlock> createSapling(TreeGrower saplingGenerator) {
    return new PottedWithItemHolder<>(getName() + "_sapling", () -> new SaplingBlock(saplingGenerator, BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_SAPLING)));
  }

  public String getName() {
    return name;
  }

  public List<NSBlockHolder<?>> getAllBlocks() {
    return allBlocks;
  }

  public NSBlockItemHolder<? extends LeavesBlock> getLeaves() {
    return leaves;
  }

  public PottedWithItemHolder<SaplingBlock> getSapling() {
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
      tree.allBlocks.add(tree.leaves);
      tree.allBlocks.add(tree.sapling);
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
