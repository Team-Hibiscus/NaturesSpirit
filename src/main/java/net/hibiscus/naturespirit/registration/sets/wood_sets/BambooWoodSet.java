package net.hibiscus.naturespirit.registration.sets.wood_sets;

import com.google.common.base.Suppliers;
import net.hibiscus.naturespirit.entity.NSBoatEntity;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.material.MapColor;

import java.util.function.Supplier;

import static net.hibiscus.naturespirit.NatureSpirit.MOD_ID;

public class BambooWoodSet extends LogWoodSet {
    public BambooWoodSet(String name, MapColor sideColor, MapColor topColor, Supplier<NSBoatEntity.Type> boatType) {
        super(name, sideColor, topColor, boatType);
    }

    @Override
    public String getLogName() {
        return getName() + "_block";
    }

    @Override
    protected Supplier<BlockSetType> createBlockSetType() {
        return Suppliers.memoize(() -> BlockSetType.register(new BlockSetType(MOD_ID + ":" + getName(), true,true, true, BlockSetType.PressurePlateSensitivity.EVERYTHING, SoundType.BAMBOO_WOOD, SoundEvents.BAMBOO_WOOD_DOOR_CLOSE, SoundEvents.BAMBOO_WOOD_DOOR_OPEN, SoundEvents.BAMBOO_WOOD_TRAPDOOR_CLOSE, SoundEvents.BAMBOO_WOOD_TRAPDOOR_OPEN, SoundEvents.BAMBOO_WOOD_PRESSURE_PLATE_CLICK_OFF, SoundEvents.BAMBOO_WOOD_PRESSURE_PLATE_CLICK_ON, SoundEvents.BAMBOO_WOOD_BUTTON_CLICK_OFF, SoundEvents.BAMBOO_WOOD_BUTTON_CLICK_ON)));
    }

    @Override
    protected Block getBase() {
        return Blocks.BAMBOO_PLANKS;
    }

    @Override
    protected Block getSignBase() {
        return Blocks.BAMBOO_SIGN;
    }

    @Override
    protected Block getHangingSignBase() {
        return  Blocks.BAMBOO_HANGING_SIGN;
    }

}
