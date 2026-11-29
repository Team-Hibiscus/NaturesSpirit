package net.hibiscus.naturespirit.registration.sets.tree_sets;

import net.hibiscus.naturespirit.blocks.ProjectileLeavesBlock;
import net.hibiscus.naturespirit.registration.NSRegistryHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.neoforge.registries.DeferredBlock;

import static net.hibiscus.naturespirit.registration.NSRegistryHelper.*;

public class FrostyTreeSet extends TreeSet {

    protected DeferredBlock<? extends LeavesBlock> frostyLeaves;

    public FrostyTreeSet(String name, TreeGrower treeGrower) {
        super(name, treeGrower);
    }

    @Override
    protected void registerTree() {
        frostyLeaves = createFrostyLeaves();
        super.registerTree();
    }

    public DeferredBlock<? extends LeavesBlock> getFrostyLeaves() {
        return frostyLeaves;
    }

    @Override
    public DeferredBlock<ProjectileLeavesBlock> createLeaves() {
        DeferredBlock<ProjectileLeavesBlock> block = registerTransparentBlock(getName() + "_leaves",
                () -> new ProjectileLeavesBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).strength(0.2F).randomTicks().sound(SoundType.GRASS).noOcclusion()
                        .isValidSpawn(NSRegistryHelper::ocelotOrParrot).isSuffocating(NSRegistryHelper::never).isViewBlocking(NSRegistryHelper::never).ignitedByLava().pushReaction(PushReaction.DESTROY)
                        .isRedstoneConductor(NSRegistryHelper::never), frostyLeaves){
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

    public DeferredBlock<? extends LeavesBlock> createFrostyLeaves() {
        DeferredBlock<LeavesBlock> block = registerTransparentBlock("frosty_" + getName() + "_leaves", () -> new LeavesBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).strength(0.2F).randomTicks().sound(SoundType.GRASS).noOcclusion().isValidSpawn(NSRegistryHelper::ocelotOrParrot).isSuffocating(NSRegistryHelper::never).isViewBlocking(NSRegistryHelper::never).ignitedByLava().pushReaction(PushReaction.DESTROY).isRedstoneConductor(NSRegistryHelper::never)){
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
        LeavesHashMap.put("frosty_" + getName(), block);
        return block;
    }
}
