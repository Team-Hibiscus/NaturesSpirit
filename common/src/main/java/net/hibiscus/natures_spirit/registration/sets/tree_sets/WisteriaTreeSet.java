package net.hibiscus.natures_spirit.registration.sets.tree_sets;

import net.hibiscus.natures_spirit.blocks.VinesLeavesBlock;
import net.hibiscus.natures_spirit.platform.services.IRegistryHelper;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;


import java.util.function.Supplier;

import static net.hibiscus.natures_spirit.platform.Services.registry;
import static net.hibiscus.natures_spirit.platform.services.IRegistryHelper.LeavesHashMap;

public class WisteriaTreeSet extends VinesTreeSet {

  protected Supplier<Block> partLeaves;

  public WisteriaTreeSet(String name, TreeGrower saplingGenerator) {
    super(name, saplingGenerator);
  }

  @Override
  protected void registerTree() {
    partLeaves = createPartLeaves();
    super.registerTree();
  }

  public Supplier<Block> createPartLeaves() {
    return registry().registerLeavesBlock("part_" + getName() + "_leaves", () -> new VinesLeavesBlock(BlockBehaviour.Properties.of().strength(0.2F).randomTicks().sound(SoundType.GRASS).mapColor(MapColor.PLANT).noOcclusion().isValidSpawn(IRegistryHelper::ocelotOrParrot).isSuffocating(IRegistryHelper::never).isViewBlocking(IRegistryHelper::never).ignitedByLava().pushReaction(PushReaction.DESTROY).isRedstoneConductor(IRegistryHelper::never), vinesPlant, vines));
  }

  public Supplier<Block> getPartLeaves() {
    return partLeaves;
  }
}
