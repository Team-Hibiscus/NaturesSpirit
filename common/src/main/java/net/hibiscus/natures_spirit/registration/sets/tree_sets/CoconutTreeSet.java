package net.hibiscus.natures_spirit.registration.sets.tree_sets;

import net.hibiscus.natures_spirit.NaturesSpirit;
import net.hibiscus.natures_spirit.blocks.SproutingCoconutBlock;
import net.hibiscus.natures_spirit.registration.NSFeatureKeys;
import net.hibiscus.natures_spirit.registration.sets.plant_sets.PottedHolder;
import net.hibiscus.natures_spirit.util.NSHolder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.PushReaction;

import java.util.Optional;

import static net.hibiscus.natures_spirit.platform.Services.registry;

public class CoconutTreeSet extends TreeSet {
  protected CoconutTreeSet(String name, TreeGrower saplingGenerator) {
    super(name, saplingGenerator);
  }

  @Override
  protected PottedHolder<SaplingBlock> createSapling(TreeGrower saplingGenerator) {
    return new PottedHolder<>(getName() + "_sprout", () -> new SproutingCoconutBlock(new TreeGrower(NaturesSpirit.MOD_ID + "_coconut", Optional.empty(), Optional.of(NSFeatureKeys.COCONUT_TREE), Optional.empty()), BlockBehaviour.Properties.of().strength(1.0F).sound(SoundType.GRASS).noOcclusion().pushReaction(PushReaction.DESTROY)));
  }

  public static class Builder extends ABuilder<CoconutTreeSet> {

    public Builder(String name, TreeGrower saplingGenerator) {
      super(name, saplingGenerator);
    }

    @Override
    protected CoconutTreeSet self() {
      return new CoconutTreeSet(name, saplingGenerator);
    }
  }
}
