package net.hibiscus.natures_spirit.registration.sets.tree_sets;

import net.hibiscus.natures_spirit.blocks.VinesLeavesBlock;
import net.hibiscus.natures_spirit.platform.services.IRegistryHelper;
import net.hibiscus.natures_spirit.util.NSBlockItemHolder;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

import static net.hibiscus.natures_spirit.platform.Services.registry;

public class WisteriaTreeSet extends VinesTreeSet {

  protected NSBlockItemHolder<VinesLeavesBlock> partLeaves;

  public WisteriaTreeSet(String name, TreeGrower saplingGenerator) {
    super(name, saplingGenerator);
  }

  protected NSBlockItemHolder<VinesLeavesBlock> createPartLeaves() {
    return registry().registerLeavesBlock("part_" + getName() + "_leaves", () -> new VinesLeavesBlock(BlockBehaviour.Properties.of().strength(0.2F).randomTicks().sound(SoundType.GRASS).mapColor(MapColor.PLANT).noOcclusion().isValidSpawn(IRegistryHelper::ocelotOrParrot).isSuffocating(IRegistryHelper::never).isViewBlocking(IRegistryHelper::never).ignitedByLava().pushReaction(PushReaction.DESTROY).isRedstoneConductor(IRegistryHelper::never), vinesPlant, vines));
  }

  public NSBlockItemHolder<VinesLeavesBlock> getPartLeaves() {
    return partLeaves;
  }

  public static class Builder extends ABuilder<WisteriaTreeSet> {

    public Builder(String name, TreeGrower saplingGenerator) {
      super(name, saplingGenerator);
    }

    @Override
    protected WisteriaTreeSet self() {
      return new WisteriaTreeSet(name, saplingGenerator);
    }

    @Override
    public WisteriaTreeSet build() {
      WisteriaTreeSet wisteriaTreeSet = getTreeSet();
      wisteriaTreeSet.vines = wisteriaTreeSet.createVines();
      wisteriaTreeSet.vinesPlant = wisteriaTreeSet.createVinesPlant();
      wisteriaTreeSet.partLeaves = wisteriaTreeSet.createPartLeaves();
      wisteriaTreeSet.allBlocks.add(wisteriaTreeSet.vines);
      wisteriaTreeSet.allBlocks.add(wisteriaTreeSet.vinesPlant);
      wisteriaTreeSet.allBlocks.add(wisteriaTreeSet.partLeaves);
      return super.build();
    }
  }

}
