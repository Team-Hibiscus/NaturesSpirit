package net.hibiscus.naturespirit.registration.sets.wood_sets;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.neoforged.neoforge.registries.DeferredBlock;

public interface Mosaic {
    DeferredBlock<Block> getMosaic();
    DeferredBlock<StairBlock> getMosaicStairs();
    DeferredBlock<SlabBlock> getMosaicSlab();
}
