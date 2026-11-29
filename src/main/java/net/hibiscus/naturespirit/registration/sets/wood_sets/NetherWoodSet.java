package net.hibiscus.naturespirit.registration.sets.wood_sets;

import com.google.common.base.Suppliers;
import net.hibiscus.naturespirit.entity.NSBoatEntity;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;

import java.util.function.Supplier;

import static net.hibiscus.naturespirit.NatureSpirit.MOD_ID;
import static net.hibiscus.naturespirit.registration.NSRegistryHelper.registerBlock;

public class NetherWoodSet extends BarkWoodSet {
    public NetherWoodSet(String name, MapColor sideColor, MapColor topColor, Supplier<NSBoatEntity.Type> boatType) {
        super(name, sideColor, topColor, boatType);
    }

    @Override
    protected String getBarkName() {
        return getName() + "_hyphae";
    }

    @Override
    protected String getLogName() {
        return getName() + "_stem";
    }

    @Override
    protected Supplier<BlockSetType> createBlockSetType() {
        return Suppliers.memoize(() -> BlockSetType.register(new BlockSetType(MOD_ID + ":" + getName(), true,true, true, BlockSetType.PressurePlateSensitivity.EVERYTHING, SoundType.NETHER_WOOD, SoundEvents.NETHER_WOOD_DOOR_CLOSE, SoundEvents.NETHER_WOOD_DOOR_OPEN, SoundEvents.NETHER_WOOD_TRAPDOOR_CLOSE, SoundEvents.NETHER_WOOD_TRAPDOOR_OPEN, SoundEvents.NETHER_WOOD_PRESSURE_PLATE_CLICK_OFF, SoundEvents.NETHER_WOOD_PRESSURE_PLATE_CLICK_ON, SoundEvents.NETHER_WOOD_BUTTON_CLICK_OFF, SoundEvents.NETHER_WOOD_BUTTON_CLICK_ON)));
    }

    @Override
    protected Block getBase() {
        return Blocks.CRIMSON_PLANKS;
    }

    @Override
    protected Block getSignBase() {
        return Blocks.CRIMSON_SIGN;
    }

    @Override
    protected Block getHangingSignBase() {
        return Blocks.CRIMSON_HANGING_SIGN;
    }

    @Override
    protected RotatedPillarBlock log(MapColor p_285370_, MapColor p_285126_) {
        return new RotatedPillarBlock(BlockBehaviour.Properties.of().mapColor((p_152624_) -> p_152624_.getValue(RotatedPillarBlock.AXIS) == Direction.Axis.Y ? p_285370_ : p_285126_).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(getBlockSetType().get().soundType()));
    }

    @Override
    protected DeferredBlock<Block> createPlanks() {
        String blockID = getName() + "_planks";
        return registerBlock(blockID, () -> new Block(BlockBehaviour.Properties.ofFullCopy(getBase()).sound(getBlockSetType().get().soundType()).mapColor(getTopColor())));
    }

    @Override
    protected DeferredBlock<StairBlock> createStairs() {
        String blockID = getName() + "_stairs";
        return registerBlock(blockID, () -> new StairBlock(getBase().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(getBase()).sound(getBlockSetType().get().soundType()).mapColor(getTopColor())));
    }

    @Override
    protected DeferredBlock<SlabBlock> createSlab() {
        String blockID = getName() + "_slab";
        return registerBlock(blockID, () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(getBase()).sound(getBlockSetType().get().soundType()).mapColor(getTopColor())));
    }

    @Override
    protected DeferredBlock<FenceBlock> createFence() {
        String blockID = getName() + "_fence";
        return registerBlock(blockID, () -> new FenceBlock(BlockBehaviour.Properties.ofFullCopy(getBase()).sound(getBlockSetType().get().soundType()).mapColor(getTopColor())));
    }

    @Override
    protected DeferredBlock<FenceGateBlock> createFenceGate() {
        String blockID = getName() + "_fence_gate";
        return registerBlock(blockID, () -> new FenceGateBlock(getWoodType().get(), BlockBehaviour.Properties.of().mapColor(getBase().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F)));
    }

}
