package net.hibiscus.naturespirit.registration.sets.tree_sets;

import net.hibiscus.naturespirit.NatureSpirit;
import net.hibiscus.naturespirit.blocks.*;
import net.hibiscus.naturespirit.datagen.NSConfiguredFeatures;
import net.hibiscus.naturespirit.registration.NSParticleTypes;
import net.hibiscus.naturespirit.registration.NSRegistryHelper;
import net.hibiscus.naturespirit.registration.sets.wood_sets.WoodSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.neoforge.registries.DeferredBlock;

import static net.hibiscus.naturespirit.registration.NSRegistryHelper.*;
import static net.hibiscus.naturespirit.registration.NSRegistryHelper.RenderLayerHashMap;

public class TreeSet {
    protected String name;
    protected DeferredBlock<? extends LeavesBlock> leaves;
    protected DeferredBlock<? extends SaplingBlock> sapling;
    protected DeferredBlock<FlowerPotBlock> pottedSapling;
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

    public String getName() {
        return name;
    }

    public DeferredBlock<? extends LeavesBlock> getLeaves() {
        return leaves;
    }

    public DeferredBlock<? extends SaplingBlock> getSapling() {
        return sapling;
    }

    public DeferredBlock<FlowerPotBlock> getPottedSapling() {
        return pottedSapling;
    }


    public DeferredBlock<? extends LeavesBlock> createLeaves() {
        DeferredBlock<LeavesBlock> block = registerTransparentBlock(getName() + "_leaves", () -> new LeavesBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).strength(0.2F).randomTicks().sound(SoundType.GRASS).noOcclusion().isValidSpawn(NSRegistryHelper::ocelotOrParrot).isSuffocating(NSRegistryHelper::never).isViewBlocking(NSRegistryHelper::never).ignitedByLava().pushReaction(PushReaction.DESTROY).isRedstoneConductor(NSRegistryHelper::never)){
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

    public DeferredBlock<? extends SaplingBlock> createSapling(TreeGrower saplingGenerator) {
        return registerTransparentBlock(getName() + "_sapling", () -> new SaplingBlock(saplingGenerator, BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_SAPLING)));
    }

    public DeferredBlock<FlowerPotBlock> createPottedSapling(DeferredBlock<? extends SaplingBlock> sapling) {
        return registerTransparentBlockWithoutItem("potted_" + getName() + "_sapling", () -> new FlowerPotBlock(() -> ((FlowerPotBlock) Blocks.FLOWER_POT).getEmptyPot(), sapling, BlockBehaviour.Properties.of().instabreak().noOcclusion().pushReaction(PushReaction.DESTROY)));
    }
}
