package net.hibiscus.naturespirit.registration.sets.tree_sets;

import net.hibiscus.naturespirit.blocks.DownwardVineBlock;
import net.hibiscus.naturespirit.blocks.DownwardsVinePlantBlock;
import net.hibiscus.naturespirit.blocks.VinesLeavesBlock;
import net.hibiscus.naturespirit.registration.NSRegistryHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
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
import static net.hibiscus.naturespirit.registration.NSRegistryHelper.RenderLayerHashMap;
import static net.hibiscus.naturespirit.registration.NSRegistryHelper.registerBlockWithoutItem;

public class VinesTreeSet extends TreeSet {

    protected DeferredBlock<DownwardVineBlock> vines;
    protected DeferredBlock<DownwardsVinePlantBlock> vinesPlant;

    public VinesTreeSet(String name, TreeGrower saplingGenerator) {
        super(name, saplingGenerator);
    }

    @Override
    protected void registerTree() {
        vines = createVines(this::getVinesPlant);
        vinesPlant = createVinesPlant(vines);
        super.registerTree();
    }

    public DeferredBlock<DownwardVineBlock> getVines() {
        return vines;
    }

    public DeferredBlock<DownwardsVinePlantBlock> getVinesPlant() {
        return vinesPlant;
    }

    @Override
    public DeferredBlock<VinesLeavesBlock> createLeaves() {
        DeferredBlock<VinesLeavesBlock> block = registerTransparentBlock(getName() + "_leaves",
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
        LeavesHashMap.put(getName(), block);
        return block;
    }


    public DeferredBlock<DownwardVineBlock> createVines(Supplier<DeferredBlock<DownwardsVinePlantBlock>> vinesPlantBlock) {
        DeferredBlock<DownwardVineBlock> vinesBlock = registerTransparentBlock(getName() + "_vines",
                () -> new DownwardVineBlock(BlockBehaviour.Properties
                        .of()
                        .pushReaction(PushReaction.DESTROY)
                        .randomTicks()
                        .noCollission()
                        .noOcclusion()
                        .instabreak()
                        .sound(SoundType.WEEPING_VINES), vinesPlantBlock));
        return vinesBlock;
    }

    public DeferredBlock<DownwardsVinePlantBlock> createVinesPlant(DeferredBlock<DownwardVineBlock> vines) {
        DeferredBlock<DownwardsVinePlantBlock> vinesPlant = registerTransparentBlockWithoutItem(getName() + "_vines_plant", () -> new DownwardsVinePlantBlock(BlockBehaviour.Properties
                .of()
                .pushReaction(PushReaction.DESTROY)
                .noCollission()
                .noOcclusion()
                .instabreak()
                .sound(SoundType.WEEPING_VINES)
                .dropsLike(vines.get()), vines));
        return vinesPlant;
    }
}
