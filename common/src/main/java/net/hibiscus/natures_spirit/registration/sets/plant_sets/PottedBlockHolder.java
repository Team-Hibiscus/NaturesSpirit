package net.hibiscus.natures_spirit.registration.sets.plant_sets;

import net.hibiscus.natures_spirit.util.NSBlockHolder;
import net.hibiscus.natures_spirit.util.NSBlockItemHolder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.FlowerPotBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.PushReaction;

import java.util.function.Supplier;

import static net.hibiscus.natures_spirit.platform.Services.registry;

public class PottedBlockHolder<T extends Block> extends NSBlockHolder<T> implements PottedHolder {

  private final NSBlockHolder<FlowerPotBlock> pottedBlock;

  public PottedBlockHolder(String name, Supplier<T> block) {
    super(registry().registerTransparentBlock(name, block));
    this.pottedBlock = registry().registerFlowerPotBlock(name, () -> new FlowerPotBlock(this.get(), BlockBehaviour.Properties.of().instabreak().noOcclusion().pushReaction(PushReaction.DESTROY)));
  }

  @Override
  public NSBlockHolder<FlowerPotBlock> getPottedBlock() {
    return pottedBlock;
  }
}
