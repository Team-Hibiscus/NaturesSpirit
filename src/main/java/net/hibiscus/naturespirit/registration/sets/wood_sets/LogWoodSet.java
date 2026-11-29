package net.hibiscus.naturespirit.registration.sets.wood_sets;

import net.hibiscus.naturespirit.entity.NSBoatEntity;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;

import java.util.function.Supplier;

import static net.hibiscus.naturespirit.registration.NSRegistryHelper.registerBlock;

public abstract class LogWoodSet extends WoodSet {
    protected DeferredBlock<RotatedPillarBlock> log;
    protected DeferredBlock<RotatedPillarBlock> strippedLog;

    public LogWoodSet(String name, MapColor sideColor, MapColor topColor, Supplier<NSBoatEntity.Type> boatType) {
        super(name, sideColor, topColor, boatType);
    }

    @Override
    public void registerWood() {
        log = createLog();
        strippedLog = createStrippedLog();
        super.registerWood();
    }

    public DeferredBlock<? extends Block> getLog() {return log;}
    public DeferredBlock<? extends Block> getStrippedLog() {return strippedLog;}

    protected String getLogName() {
        return getName() + "_log";
    }

    protected DeferredBlock<RotatedPillarBlock> createLog() {
        String blockID = getLogName();
        return registerBlock(blockID, () -> log(topColor, sideColor));
    }

    protected DeferredBlock<RotatedPillarBlock> createStrippedLog() {
        String blockID = "stripped_" + getLogName();
        return registerBlock(blockID, () -> log(topColor, sideColor));
    }
}
