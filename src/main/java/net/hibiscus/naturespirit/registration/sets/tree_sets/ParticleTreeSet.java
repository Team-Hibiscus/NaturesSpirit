package net.hibiscus.naturespirit.registration.sets.tree_sets;

import net.hibiscus.naturespirit.blocks.ParticleLeavesBlock;
import net.hibiscus.naturespirit.registration.NSRegistryHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.neoforge.registries.DeferredBlock;

import java.util.function.Supplier;

import static net.hibiscus.naturespirit.registration.NSRegistryHelper.*;

public class ParticleTreeSet extends TreeSet {

    protected Supplier<? extends ParticleOptions> particle;
    protected int chance;

    public ParticleTreeSet(String name, TreeGrower saplingGenerator, Supplier<? extends ParticleOptions> particle, int chance) {
        super(name, saplingGenerator);
        this.particle = particle;
        this.chance = chance;
    }

    @Override
    public DeferredBlock<ParticleLeavesBlock> createLeaves() {
        DeferredBlock<ParticleLeavesBlock> block = registerTransparentBlock(getName() + "_leaves", () -> new ParticleLeavesBlock(
                BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).strength(0.2F).randomTicks().sound(SoundType.GRASS).noOcclusion()
                        .isValidSpawn(NSRegistryHelper::ocelotOrParrot).isSuffocating(NSRegistryHelper::never).isViewBlocking(NSRegistryHelper::never).ignitedByLava().pushReaction(PushReaction.DESTROY)
                        .isRedstoneConductor(NSRegistryHelper::never), particle, chance){
            @Override
            public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                return true;
            }

            @Override
            public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                return 60;
            }

            @Override
            public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                return 30;
            }
        });
        LeavesHashMap.put(getName(), block);
        return block;
    }
}
