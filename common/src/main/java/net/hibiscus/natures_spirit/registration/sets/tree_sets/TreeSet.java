package net.hibiscus.natures_spirit.registration.sets.tree_sets;

import net.hibiscus.natures_spirit.platform.services.IRegistryHelper;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

import java.util.function.Supplier;

import static net.hibiscus.natures_spirit.platform.Services.registry;
import static net.hibiscus.natures_spirit.platform.services.IRegistryHelper.LeavesHashMap;


public class TreeSet {
  protected String name;
  protected Supplier<Block> leaves;
  protected Supplier<Block> sapling;
  protected Supplier<Block> pottedSapling;
  protected TreeGrower saplingGenerator;

  public TreeSet(String name, TreeGrower saplingGenerator) {
    this.name = name;
    this.saplingGenerator = saplingGenerator;
    registerTree();
  }

  protected void registerTree() {
    leaves = createLeaves();
    sapling = createSapling(saplingGenerator);
    pottedSapling = createPottedSapling(sapling);
  }

  public Supplier<Block> createLeaves() {
    Supplier<Block> block = registry().registerTransparentBlock(getName() + "_leaves", () -> new LeavesBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).strength(0.2F).randomTicks().sound(SoundType.GRASS).noOcclusion().isValidSpawn(IRegistryHelper::ocelotOrParrot).isSuffocating(IRegistryHelper::never).isViewBlocking(IRegistryHelper::never).ignitedByLava().pushReaction(PushReaction.DESTROY).isRedstoneConductor(IRegistryHelper::never)));
    LeavesHashMap.put(getName(), block);
    return block;
  }

  public Supplier<Block> createSapling(TreeGrower saplingGenerator) {
    return registry().registerTransparentBlock(getName() + "_sapling", () -> new SaplingBlock(saplingGenerator, BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_SAPLING)));
  }

  public Supplier<Block> createPottedSapling(Supplier<Block> sapling) {
    return registry().registerFlowerPotBlock( getName() + "_sapling", () -> new FlowerPotBlock(sapling.get(), BlockBehaviour.Properties.of().instabreak().noOcclusion().pushReaction(PushReaction.DESTROY)));
  }

  public String getName() {
    return name;
  }

  public Supplier<Block> getLeaves() {
    return leaves;
  }

  public Supplier<Block> getSapling() {
    return sapling;
  }

  public Supplier<Block> getPottedSapling() {
    return pottedSapling;
  }
}
