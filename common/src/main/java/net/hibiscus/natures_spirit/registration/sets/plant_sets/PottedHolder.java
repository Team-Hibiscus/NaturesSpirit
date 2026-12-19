package net.hibiscus.natures_spirit.registration.sets.plant_sets;

import net.hibiscus.natures_spirit.util.NSHolder;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.PushReaction;

import java.util.function.Supplier;

import static net.hibiscus.natures_spirit.platform.Services.registry;

public class PottedHolder<T extends Block> extends NSHolder<Block, T>{

  private final NSHolder<Block, FlowerPotBlock> pottedBlock;

  public PottedHolder(String name, Supplier<T> block) {
    super(registry().registerTransparentBlock(name, block));
    this.pottedBlock = registry().registerFlowerPotBlock(name, () -> new FlowerPotBlock(this.get(), BlockBehaviour.Properties.of().instabreak().noOcclusion().pushReaction(PushReaction.DESTROY)));
  }

  public NSHolder<Block, FlowerPotBlock> getPottedBlock() {
    return pottedBlock;
  }
}
