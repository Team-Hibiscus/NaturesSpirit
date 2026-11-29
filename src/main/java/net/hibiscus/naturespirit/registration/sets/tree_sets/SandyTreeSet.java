package net.hibiscus.naturespirit.registration.sets.tree_sets;

import net.hibiscus.naturespirit.blocks.SandySaplingBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.registries.DeferredBlock;

import static net.hibiscus.naturespirit.registration.NSRegistryHelper.RenderLayerHashMap;
import static net.hibiscus.naturespirit.registration.NSRegistryHelper.registerTransparentBlock;

public class SandyTreeSet extends TreeSet {
    public SandyTreeSet(String name, TreeGrower saplingGenerator) {
        super(name, saplingGenerator);
    }

    @Override
    public DeferredBlock<SandySaplingBlock> createSapling(TreeGrower saplingGenerator) {
        return registerTransparentBlock(getName() + "_sapling", () -> new SandySaplingBlock(saplingGenerator, BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_SAPLING)));
    }
}
