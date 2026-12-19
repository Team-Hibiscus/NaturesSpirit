package net.hibiscus.natures_spirit.registration.sets.tree_sets;

import net.hibiscus.natures_spirit.blocks.DownwardsVineBlock;
import net.hibiscus.natures_spirit.blocks.DownwardsVinePlantBlock;
import net.hibiscus.natures_spirit.blocks.VinesLeavesBlock;
import net.hibiscus.natures_spirit.platform.services.IRegistryHelper;
import net.hibiscus.natures_spirit.util.NSHolder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;


import static net.hibiscus.natures_spirit.platform.Services.registry;

public class VinesTreeSet extends TreeSet {

  protected NSHolder<Block, DownwardsVineBlock> vines;
  protected NSHolder<Block, DownwardsVinePlantBlock> vinesPlant;

  public VinesTreeSet(String name, TreeGrower saplingGenerator) {
    super(name, saplingGenerator);
  }

  @Override
  protected NSHolder<Block, ? extends LeavesBlock> createLeaves() {
    return registry().registerLeavesBlock(getName() + "_leaves", () -> new VinesLeavesBlock(BlockBehaviour.Properties.of().strength(0.2F).randomTicks().sound(SoundType.GRASS).mapColor(MapColor.PLANT).noOcclusion().isValidSpawn(IRegistryHelper::ocelotOrParrot).isSuffocating(IRegistryHelper::never).isViewBlocking(IRegistryHelper::never).ignitedByLava().pushReaction(PushReaction.DESTROY).isRedstoneConductor(IRegistryHelper::never), vinesPlant, vines));
  }

  public NSHolder<Block, DownwardsVinePlantBlock> getVinesPlant() {
    return vinesPlant;
  }

  public NSHolder<Block, DownwardsVineBlock> getVines() {
    return vines;
  }

  protected NSHolder<Block, DownwardsVineBlock> createVines() {
    return registry().registerTransparentBlockWithItem(getName() + "_vines", () -> new DownwardsVineBlock(BlockBehaviour.Properties.of().pushReaction(PushReaction.DESTROY).randomTicks().noCollission().noOcclusion().instabreak().sound(SoundType.WEEPING_VINES), () -> vinesPlant));
  }
  protected NSHolder<Block, DownwardsVinePlantBlock> createVinesPlant() {
    return registry().registerTransparentBlock(getName() + "_vines_plant", () -> new DownwardsVinePlantBlock(BlockBehaviour.Properties.of().pushReaction(PushReaction.DESTROY).noCollission().noOcclusion().instabreak().sound(SoundType.WEEPING_VINES).dropsLike(vines.get()), vines));
  }

  public static class VinesTreeSetBuilder extends ABuilder<VinesTreeSet> {

    public VinesTreeSetBuilder(String name, TreeGrower saplingGenerator) {
      super(name, saplingGenerator);
    }

    @Override
    protected VinesTreeSet self() {
      return new VinesTreeSet(name, saplingGenerator);
    }

    @Override
    public VinesTreeSet build() {
      VinesTreeSet vinesTreeSet = getTreeSet();
      vinesTreeSet.vines = vinesTreeSet.createVines();
      vinesTreeSet.vinesPlant = vinesTreeSet.createVinesPlant();
      return super.build();
    }
  }

}
