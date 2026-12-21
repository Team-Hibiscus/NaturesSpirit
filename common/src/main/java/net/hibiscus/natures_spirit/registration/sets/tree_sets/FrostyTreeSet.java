package net.hibiscus.natures_spirit.registration.sets.tree_sets;

import net.hibiscus.natures_spirit.blocks.ProjectileLeavesBlock;
import net.hibiscus.natures_spirit.platform.services.IRegistryHelper;
import net.hibiscus.natures_spirit.util.NSBlockItemHolder;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

import static net.hibiscus.natures_spirit.platform.Services.registry;

public class FrostyTreeSet extends TreeSet {

  protected NSBlockItemHolder<LeavesBlock> frostyLeaves;

  protected FrostyTreeSet(String name, TreeGrower treeGrower) {
    super(name, treeGrower);
  }

  @Override
  protected NSBlockItemHolder<? extends LeavesBlock> createLeaves() {
    return registry().registerLeavesBlock(getName() + "_leaves", () -> new ProjectileLeavesBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).strength(0.2F).randomTicks().sound(SoundType.GRASS).noOcclusion().isValidSpawn(IRegistryHelper::ocelotOrParrot).isSuffocating(IRegistryHelper::never).isViewBlocking(IRegistryHelper::never).ignitedByLava().pushReaction(PushReaction.DESTROY).isRedstoneConductor(IRegistryHelper::never), frostyLeaves));
  }

  protected NSBlockItemHolder<LeavesBlock> createFrostyLeaves() {
    return registry().registerLeavesBlock("frosty_" + getName() + "_leaves", () -> new LeavesBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).strength(0.2F).randomTicks().sound(SoundType.GRASS).noOcclusion().isValidSpawn(IRegistryHelper::ocelotOrParrot).isSuffocating(IRegistryHelper::never).isViewBlocking(IRegistryHelper::never).ignitedByLava().pushReaction(PushReaction.DESTROY).isRedstoneConductor(IRegistryHelper::never)));
  }

  public NSBlockItemHolder<LeavesBlock> getFrostyLeaves() {
    return frostyLeaves;
  }


  public static class Builder extends ABuilder<FrostyTreeSet> {

    public Builder(String name, TreeGrower saplingGenerator) {
      super(name, saplingGenerator);
    }

    @Override
    protected FrostyTreeSet self() {
      return new FrostyTreeSet(name, saplingGenerator);
    }

    @Override
    public FrostyTreeSet build() {
      getTreeSet().frostyLeaves = getTreeSet().createFrostyLeaves();
      getTreeSet().allBlocks.add(getTreeSet().frostyLeaves);
      return super.build();
    }
  }

}
