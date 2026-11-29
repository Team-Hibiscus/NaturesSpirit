package net.hibiscus.naturespirit.registration.sets.wood_sets;

import net.hibiscus.naturespirit.entity.NSBoatEntity;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;

import java.util.function.Supplier;

import static net.hibiscus.naturespirit.registration.NSRegistryHelper.registerBlock;

public class BarkWoodSet extends LogWoodSet {

    private DeferredBlock<RotatedPillarBlock> wood;
    private DeferredBlock<RotatedPillarBlock> strippedWood;

    public BarkWoodSet(String name, MapColor sideColor, MapColor topColor, Supplier<NSBoatEntity.Type> boatType) {
        super(name, sideColor, topColor, boatType);
    }

    @Override
    public void registerWood() {
        wood = createWood();
        strippedWood = createStrippedWood();
        super.registerWood();
    }

    public DeferredBlock<RotatedPillarBlock> getWood() {
        return wood;
    }
    public DeferredBlock<RotatedPillarBlock> getStrippedWood() {
        return strippedWood;
    }

    protected String getBarkName() {
        return getName() + "_wood";
    }

    private DeferredBlock<RotatedPillarBlock> createWood() {
        String blockID = getBarkName();
        return registerBlock(blockID, () -> log(sideColor, sideColor));
    }
    private DeferredBlock<RotatedPillarBlock> createStrippedWood() {
        String blockID = "stripped_" + getBarkName();
        return registerBlock(blockID, () -> log(topColor, topColor));
    }
}
