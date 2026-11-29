package net.hibiscus.naturespirit.registration.sets.wood_sets;

import net.hibiscus.naturespirit.entity.NSBoatEntity;
import net.hibiscus.naturespirit.registration.NSRegistryHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;

import javax.annotation.Nullable;
import java.util.function.Supplier;

public class MosaicBarkWoodSet extends BarkWoodSet implements Mosaic {
    private DeferredBlock<Block> mosaic;
    private DeferredBlock<StairBlock> mosaicStairs;
    private DeferredBlock<SlabBlock> mosaicSlab;

    public MosaicBarkWoodSet(String name, MapColor sideColor, MapColor topColor, Supplier<NSBoatEntity.Type> boatType) {
        super(name, sideColor, topColor, boatType);
    }

    @Override
    public void registerWood() {
        mosaic = createMosaic();
        mosaicStairs = createMosaicStairs();
        mosaicSlab = createMosaicSlab();
        super.registerWood();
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
}
