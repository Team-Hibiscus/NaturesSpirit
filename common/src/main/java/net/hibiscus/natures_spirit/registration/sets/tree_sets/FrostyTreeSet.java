package net.hibiscus.natures_spirit.registration.sets.tree_sets;

import net.hibiscus.natures_spirit.blocks.ProjectileLeavesBlock;
import net.hibiscus.natures_spirit.platform.services.IRegistryHelper;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;


import java.util.function.Supplier;

import static net.hibiscus.natures_spirit.platform.Services.registry;
import static net.hibiscus.natures_spirit.platform.services.IRegistryHelper.LeavesHashMap;

public class FrostyTreeSet extends TreeSet {

  protected Supplier<Block> frostyLeaves;

  public FrostyTreeSet(String name, TreeGrower treeGrower) {
    super(name, treeGrower);
  }

  @Override
  protected void registerTree() {
    frostyLeaves = createFrostyLeaves();
    super.registerTree();
  }

  @Override
  public Supplier<Block> createLeaves() {
    Supplier<Block> block = registry().registerTransparentBlock(getName() + "_leaves", () -> new ProjectileLeavesBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).strength(0.2F).randomTicks().sound(SoundType.GRASS).noOcclusion().isValidSpawn(IRegistryHelper::ocelotOrParrot).isSuffocating(IRegistryHelper::never).isViewBlocking(IRegistryHelper::never).ignitedByLava().pushReaction(PushReaction.DESTROY).isRedstoneConductor(IRegistryHelper::never), frostyLeaves));
    LeavesHashMap.put(getName(), block);
    return block;
  }

  public Supplier<Block> createFrostyLeaves() {
    Supplier<Block> block = registry().registerTransparentBlock("frosty_" + getName() + "_leaves", () -> new LeavesBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).strength(0.2F).randomTicks().sound(SoundType.GRASS).noOcclusion().isValidSpawn(IRegistryHelper::ocelotOrParrot).isSuffocating(IRegistryHelper::never).isViewBlocking(IRegistryHelper::never).ignitedByLava().pushReaction(PushReaction.DESTROY).isRedstoneConductor(IRegistryHelper::never)));
    LeavesHashMap.put("frosty_" + getName(), block);
    return block;
  }

  public Supplier<Block> getFrostyLeaves() {
    return frostyLeaves;
  }
}
