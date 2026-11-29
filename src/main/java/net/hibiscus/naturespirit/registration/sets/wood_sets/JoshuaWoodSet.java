package net.hibiscus.naturespirit.registration.sets.wood_sets;

import net.hibiscus.naturespirit.blocks.BranchingTrunkBlock;
import net.hibiscus.naturespirit.entity.NSBoatEntity;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;

import java.util.function.Supplier;

import static net.hibiscus.naturespirit.registration.NSRegistryHelper.registerBlock;

public class JoshuaWoodSet extends WoodSet implements Mosaic{
    private DeferredBlock<BranchingTrunkBlock> joshuaLog;
    private DeferredBlock<BranchingTrunkBlock> strippedJoshuaLog;
    private DeferredBlock<RotatedPillarBlock> bundle;
    private DeferredBlock<RotatedPillarBlock> strippedBundle;

    private DeferredBlock<Block> mosaic;
    private DeferredBlock<StairBlock> mosaicStairs;
    private DeferredBlock<SlabBlock> mosaicSlab;

    public JoshuaWoodSet(String name, MapColor sideColor, MapColor topColor, Supplier<NSBoatEntity.Type> boatType) {
        super(name, sideColor, topColor, boatType);
    }

    @Override
    public void registerWood() {
        joshuaLog = createJoshuaLog();
        strippedJoshuaLog = createStrippedJoshuaLog();
        bundle = createBundle();
        strippedBundle = createStrippedBundle();

        mosaic = createMosaic();
        mosaicStairs = createMosaicStairs();
        mosaicSlab = createMosaicSlab();
        super.registerWood();
    }
    public DeferredBlock<RotatedPillarBlock> getBundle() {
        return bundle;
    }
    public DeferredBlock<RotatedPillarBlock> getStrippedBundle() {
        return strippedBundle;
    }
    public DeferredBlock<BranchingTrunkBlock> getJoshuaLog() {
        return joshuaLog;
    }
    public DeferredBlock<BranchingTrunkBlock> getStrippedJoshuaLog() {
        return strippedJoshuaLog;
    }

    @Override
    public DeferredBlock<Block> getMosaic() {
        return mosaic;
    }
    @Override
    public DeferredBlock<StairBlock> getMosaicStairs() {
        return mosaicStairs;
    }
    @Override
    public DeferredBlock<SlabBlock> getMosaicSlab() {
        return mosaicSlab;
    }

    private DeferredBlock<BranchingTrunkBlock> createJoshuaLog() {
        return registerBlock(getName() + "_log", () -> new BranchingTrunkBlock(BlockBehaviour.Properties.of().ignitedByLava().mapColor(MapColor.COLOR_GRAY).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD)));
    }

    private DeferredBlock<BranchingTrunkBlock> createStrippedJoshuaLog() {
        return registerBlock("stripped_" + getName() + "_log", () -> new BranchingTrunkBlock(BlockBehaviour.Properties.of().ignitedByLava().mapColor(MapColor.COLOR_GRAY).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD)));
    }

    private DeferredBlock<RotatedPillarBlock> createBundle() {
        String blockID = getName() + "_bundle";
        return registerBlock(blockID, () -> log(topColor, sideColor));
    }

    private DeferredBlock<RotatedPillarBlock> createStrippedBundle() {
        String blockID = "stripped_" + getName() + "_bundle";
        return registerBlock(blockID, () -> log(topColor, sideColor));
    }
}
