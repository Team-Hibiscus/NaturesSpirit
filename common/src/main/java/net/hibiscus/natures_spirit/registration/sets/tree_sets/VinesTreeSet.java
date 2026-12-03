package net.hibiscus.natures_spirit.registration.sets.tree_sets;

import net.hibiscus.natures_spirit.blocks.DownwardVineBlock;
import net.hibiscus.natures_spirit.blocks.DownwardsVinePlantBlock;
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

public class VinesTreeSet extends TreeSet {

  protected Supplier<Block> vines;
  protected Supplier<Block> vinesPlant;

  public VinesTreeSet(String name, TreeGrower saplingGenerator) {
    super(name, saplingGenerator);
  }

  @Override
  protected void registerTree() {
    vines = createVines(this::getVinesPlant);
    vinesPlant = createVinesPlant(vines);
    super.registerTree();
  }

  @Override
  public Supplier<Block> createLeaves() {
    Supplier<Block> block = registry().registerTransparentBlock(getName() + "_leaves", () -> new VinesLeavesBlock(BlockBehaviour.Properties.of().strength(0.2F).randomTicks().sound(SoundType.GRASS).mapColor(MapColor.PLANT).noOcclusion().isValidSpawn(IRegistryHelper::ocelotOrParrot).isSuffocating(IRegistryHelper::never).isViewBlocking(IRegistryHelper::never).ignitedByLava().pushReaction(PushReaction.DESTROY).isRedstoneConductor(IRegistryHelper::never), vinesPlant, vines));
    LeavesHashMap.put(getName(), block);
    return block;
  }

  public Supplier<Block> getVinesPlant() {
    return vinesPlant;
  }

  public Supplier<Block> getVines() {
    return vines;
  }

  public Supplier<Block> createVines(Supplier<Supplier<Block>> vinesPlantBlock) {
    return registry().registerTransparentBlock(getName() + "_vines", () -> new DownwardVineBlock(BlockBehaviour.Properties.of().pushReaction(PushReaction.DESTROY).randomTicks().noCollission().noOcclusion().instabreak().sound(SoundType.WEEPING_VINES), vinesPlantBlock.get()));
  }

  public Supplier<Block> createVinesPlant(Supplier<Block> vines) {
    return registry().registerTransparentBlockWithoutItem(getName() + "_vines_plant", () -> new DownwardsVinePlantBlock(BlockBehaviour.Properties.of().pushReaction(PushReaction.DESTROY).noCollission().noOcclusion().instabreak().sound(SoundType.WEEPING_VINES).dropsLike(vines.get()), vines));
  }
}
