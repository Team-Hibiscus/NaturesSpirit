package net.hibiscus.naturespirit.registration.sets.tree_sets;

import net.hibiscus.naturespirit.blocks.DownwardVineBlock;
import net.hibiscus.naturespirit.blocks.DownwardsVinePlantBlock;
import net.hibiscus.naturespirit.blocks.VinesLeavesBlock;
import net.hibiscus.naturespirit.registration.NSRegistryHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.neoforge.registries.DeferredBlock;

import static net.hibiscus.naturespirit.registration.NSRegistryHelper.*;

public class WisteriaTreeSet extends VinesTreeSet {

    protected DeferredBlock<? extends LeavesBlock> partLeaves;

    public WisteriaTreeSet(String name, TreeGrower saplingGenerator) {
        super(name, saplingGenerator);
    }

    @Override
    protected void registerTree() {
        partLeaves = createPartLeaves();
        super.registerTree();
    }

    public DeferredBlock<? extends LeavesBlock> getPartLeaves() {
        return partLeaves;
    }

    public DeferredBlock<VinesLeavesBlock> createPartLeaves() {
        DeferredBlock<VinesLeavesBlock> block = registerTransparentBlock("part_" + getName() + "_leaves",
                () -> new VinesLeavesBlock(BlockBehaviour.Properties.of().strength(0.2F).randomTicks().sound(SoundType.GRASS).mapColor(MapColor.PLANT).noOcclusion()
                        .isValidSpawn(NSRegistryHelper::ocelotOrParrot).isSuffocating(NSRegistryHelper::never).isViewBlocking(NSRegistryHelper::never).ignitedByLava().pushReaction(PushReaction.DESTROY)
                        .isRedstoneConductor(NSRegistryHelper::never), vinesPlant, vines){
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
        LeavesHashMap.put("part_" + getName(), block);
        return block;
    }
}
