package net.hibiscus.naturespirit.registration.sets.tree_sets;

import net.hibiscus.naturespirit.NatureSpirit;
import net.hibiscus.naturespirit.blocks.SandySaplingBlock;
import net.hibiscus.naturespirit.blocks.SproutingCoconutBlock;
import net.hibiscus.naturespirit.datagen.NSConfiguredFeatures;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.neoforge.registries.DeferredBlock;

import java.util.Optional;

import static net.hibiscus.naturespirit.registration.NSRegistryHelper.RenderLayerHashMap;
import static net.hibiscus.naturespirit.registration.NSRegistryHelper.registerTransparentBlock;

public class CoconutTreeSet extends TreeSet{
    public CoconutTreeSet(String name, TreeGrower saplingGenerator) {
        super(name, saplingGenerator);
    }

    @Override
    public DeferredBlock<SproutingCoconutBlock> createSapling(TreeGrower saplingGenerator) {
        return registerTransparentBlock(getName() + "_sprout", () -> new SproutingCoconutBlock(new TreeGrower(NatureSpirit.MOD_ID + "_coconut", Optional.empty(), Optional.of(NSConfiguredFeatures.COCONUT_TREE), Optional.empty()), BlockBehaviour.Properties.of().strength(1.0F).sound(SoundType.GRASS).noOcclusion().pushReaction(PushReaction.DESTROY)));
    }
}
