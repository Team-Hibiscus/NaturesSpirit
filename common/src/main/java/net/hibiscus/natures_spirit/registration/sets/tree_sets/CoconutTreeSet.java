package net.hibiscus.natures_spirit.registration.sets.tree_sets;

import net.hibiscus.natures_spirit.NaturesSpirit;
import net.hibiscus.natures_spirit.blocks.SproutingCoconutBlock;
import net.hibiscus.natures_spirit.datagen.NSConfiguredFeatures;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.PushReaction;

import java.util.Optional;
import java.util.function.Supplier;

import static net.hibiscus.natures_spirit.platform.Services.registry;

public class CoconutTreeSet extends TreeSet {
  public CoconutTreeSet(String name, TreeGrower saplingGenerator) {
    super(name, saplingGenerator);
  }

  @Override
  public Supplier<Block> createSapling(TreeGrower saplingGenerator) {
    return registry().registerTransparentBlock(getName() + "_sprout", () -> new SproutingCoconutBlock(new TreeGrower(NaturesSpirit.MOD_ID + "_coconut", Optional.empty(), Optional.of(NSConfiguredFeatures.COCONUT_TREE), Optional.empty()), BlockBehaviour.Properties.of().strength(1.0F).sound(SoundType.GRASS).noOcclusion().pushReaction(PushReaction.DESTROY)));
  }
}
