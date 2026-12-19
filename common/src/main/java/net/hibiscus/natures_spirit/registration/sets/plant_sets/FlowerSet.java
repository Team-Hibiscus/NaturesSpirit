package net.hibiscus.natures_spirit.registration.sets.plant_sets;

import net.hibiscus.natures_spirit.blocks.LargeFlowerBlock;
import net.hibiscus.natures_spirit.blocks.MidFlowerBlock;
import net.hibiscus.natures_spirit.util.NSBlockHolder;
import net.hibiscus.natures_spirit.util.NSBlockItemHolder;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

import static net.hibiscus.natures_spirit.platform.Services.registry;

public class FlowerSet {

  private final String name;
  private final Item dyeColor;
  private final Holder<MobEffect> statusEffect;
  private final FlowerPreset preset;
  private NSBlockItemHolder<Block> flowerBlock;
  private NSBlockHolder<FlowerPotBlock> pottedFlowerBlock;

  public FlowerSet(String name, Item dyeColor, Holder<MobEffect> statusEffect, FlowerPreset preset) {
    this.name = name;
    this.dyeColor = dyeColor;
    this.statusEffect = statusEffect;
    this.preset = preset;
    this.registerFlower();
  }

  private void registerFlower() {
    if (isTall()) {
      flowerBlock = registry().registerTallPlantBlock(name, () -> new TallFlowerBlock(BlockBehaviour.Properties.of().noCollission().instabreak().sound(SoundType.GRASS).ignitedByLava().offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)));
    } else if (preset == FlowerPreset.BIG_SMALL) {
      flowerBlock = registry().registerTransparentBlockWithItem(name, () -> new LargeFlowerBlock(statusEffect, 7, BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollission().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)));
    } else if (preset == FlowerPreset.SMALL) {
      flowerBlock = registry().registerTransparentBlockWithItem(name, () -> new FlowerBlock(statusEffect, 7, BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollission().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)));
    } else if (preset == FlowerPreset.MID_SMALL) {
      flowerBlock = registry().registerTransparentBlockWithItem(name, () -> new MidFlowerBlock(statusEffect, 7, BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollission().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)));
    }
    if (hasFlowerPot()) {
      pottedFlowerBlock = registry().registerFlowerPotBlock(name, () -> new FlowerPotBlock(flowerBlock.get(), BlockBehaviour.Properties.of().instabreak().noOcclusion().pushReaction(PushReaction.DESTROY)));
    }
  }

  public boolean isTall() {
    return getPreset() == FlowerPreset.TALL || getPreset() == FlowerPreset.BIG_TALL;
  }

  public boolean hasFlowerPot() {
    return getPreset() == FlowerPreset.SMALL || getPreset() == FlowerPreset.BIG_SMALL || getPreset() == FlowerPreset.MID_SMALL;
  }

  public FlowerPreset getPreset() {
    return preset;
  }

  public FlowerSet(String name, Item dyeColor, FlowerPreset preset) {
    this.name = name;
    this.dyeColor = dyeColor;
    this.statusEffect = null;
    this.preset = preset;
    this.registerFlower();
  }

  public FlowerSet(String name, Holder<MobEffect> statusEffect, FlowerPreset preset) {
    this.name = name;
    this.dyeColor = null;
    this.statusEffect = statusEffect;
    this.preset = preset;
    this.registerFlower();
  }

  public FlowerSet(String name, FlowerPreset preset) {
    this.name = name;
    this.dyeColor = null;
    this.statusEffect = null;
    this.preset = preset;
    this.registerFlower();
  }

  public int getDyeNumber() {
    switch (preset) {
      case TALL, BIG_SMALL -> {
        return 2;
      }
      case BIG_TALL -> {
        return 4;
      }
      default -> {
        return 1;
      }
    }
  }

  public Item getDyeColor() {
    return dyeColor;
  }

  public NSBlockItemHolder<Block> getFlowerBlock() {
    return flowerBlock;
  }

  public NSBlockHolder<FlowerPotBlock> getPottedFlowerBlock() {
    return pottedFlowerBlock;
  }

  public String getName() {
    return name;
  }

  public enum FlowerPreset {
    SMALL, MID_SMALL, TALL, BIG_SMALL, BIG_TALL
  }
}
