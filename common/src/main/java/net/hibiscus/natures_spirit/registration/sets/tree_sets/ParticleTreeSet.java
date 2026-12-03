package net.hibiscus.natures_spirit.registration.sets.tree_sets;

import net.hibiscus.natures_spirit.blocks.ParticleLeavesBlock;
import net.hibiscus.natures_spirit.platform.services.IRegistryHelper;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;


import java.util.function.Supplier;

import static net.hibiscus.natures_spirit.platform.Services.registry;
import static net.hibiscus.natures_spirit.platform.services.IRegistryHelper.LeavesHashMap;


public class ParticleTreeSet extends TreeSet {

  protected Supplier<? extends ParticleOptions> particle;
  protected int chance;

  public ParticleTreeSet(String name, TreeGrower saplingGenerator, Supplier<? extends ParticleOptions> particle, int chance) {
    super(name, saplingGenerator);
    this.particle = particle;
    this.chance = chance;
  }

  @Override
  public Supplier<Block> createLeaves() {
    Supplier<Block> block = registry().registerTransparentBlock(getName() + "_leaves", () -> new ParticleLeavesBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).strength(0.2F).randomTicks().sound(SoundType.GRASS).noOcclusion().isValidSpawn(IRegistryHelper::ocelotOrParrot).isSuffocating(IRegistryHelper::never).isViewBlocking(IRegistryHelper::never).ignitedByLava().pushReaction(PushReaction.DESTROY).isRedstoneConductor(IRegistryHelper::never), particle, chance));
    LeavesHashMap.put(getName(), block);
    return block;
  }
}
