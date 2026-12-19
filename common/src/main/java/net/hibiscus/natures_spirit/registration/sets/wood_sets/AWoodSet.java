package net.hibiscus.natures_spirit.registration.sets.wood_sets;

import com.google.common.base.Suppliers;
import net.hibiscus.natures_spirit.NaturesSpirit;
import net.hibiscus.natures_spirit.entity.NSBoatEntity;
import net.hibiscus.natures_spirit.items.NSBoatItem;
import net.hibiscus.natures_spirit.util.NSHolder;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

import java.util.function.Supplier;

import static net.hibiscus.natures_spirit.NaturesSpirit.MOD_ID;
import static net.hibiscus.natures_spirit.platform.Services.registry;

public abstract class AWoodSet {

  protected final String name;
  protected final MapColor sideColor;
  protected final MapColor topColor;
  protected final Supplier<NSBoatEntity.Type> boatType;
  protected Supplier<BlockSetType> blockSetType;
  protected Supplier<WoodType> woodType;
  protected TagKey<Block> blockLogsTag;
  protected TagKey<Item> itemLogsTag;
  protected NSHolder<Block, Block> planks;
  protected NSHolder<Block, StairBlock> stairs;
  protected NSHolder<Block, SlabBlock> slab;
  protected NSHolder<Block, FenceBlock> fence;
  protected NSHolder<Block, FenceGateBlock> fenceGate;
  protected NSHolder<Block, PressurePlateBlock> pressurePlate;
  protected NSHolder<Block, ButtonBlock> button;
  protected NSHolder<Block, DoorBlock> door;
  protected NSHolder<Block, TrapDoorBlock> trapDoor;
  protected NSHolder<Block, SignBlock> sign;
  protected NSHolder<Block, WallSignBlock> wallSign;
  protected NSHolder<Block, CeilingHangingSignBlock> hangingSign;
  protected NSHolder<Block, WallHangingSignBlock> hangingWallSign;
  protected NSHolder<Item, SignItem> signItem;
  protected NSHolder<Item, HangingSignItem> hangingSignItem;
  protected NSHolder<Item, NSBoatItem> boatItem;
  protected NSHolder<Item, NSBoatItem> chestBoatItem;

  public AWoodSet(String name, MapColor sideColor, MapColor topColor, Supplier<NSBoatEntity.Type> boatType) {
    this.name = name;
    this.sideColor = sideColor;
    this.topColor = topColor;
    this.boatType = boatType;
    registerWood();
  }

  public void registerWood() {
    blockSetType = createBlockSetType();
    woodType = Suppliers.memoize(() -> WoodType.register(new WoodType(MOD_ID + ":" + getName(), blockSetType.get())));
    planks = createPlanks();
    stairs = createStairs();
    slab = createSlab();
    fence = createFence();
    fenceGate = createFenceGate();
    pressurePlate = createPressurePlate();
    button = createButton();
    door = createDoor();
    trapDoor = createTrapDoor();
    sign = createSign();
    wallSign = createWallSign();
    hangingSign = createHangingSign();
    hangingWallSign = createWallHangingSign();
    signItem = createSignItem();
    hangingSignItem = createHangingSignItem();
    boatItem = registry().registerItem(getName() + "_boat", () -> new NSBoatItem(false, getBoatType().get(), new Item.Properties().stacksTo(1)));
    chestBoatItem = registry().registerItem(getName() + "_chest_boat", () -> new NSBoatItem(true, getBoatType().get(), new Item.Properties().stacksTo(1)));
    blockLogsTag = TagKey.create(Registries.BLOCK, NaturesSpirit.id(getName() + "_logs"));
    itemLogsTag = TagKey.create(Registries.ITEM, NaturesSpirit.id(getName() + "_logs"));
  }

  protected Supplier<BlockSetType> createBlockSetType() {
    return Suppliers.memoize(() -> BlockSetType.register(new BlockSetType(MOD_ID + ":" + getName())));
  }

  public String getName() {
    return name;
  }

  protected NSHolder<Block, Block> createPlanks() {
    String blockID = getName() + "_planks";
    return registry().registerBlockWithItem(blockID, () -> new Block(Properties.ofFullCopy(getBase()).sound(getBlockSetType().get().soundType()).mapColor(getTopColor())));
  }

  protected NSHolder<Block, StairBlock> createStairs() {
    String blockID = getName() + "_stairs";
    return registry().registerBlockWithItem(blockID, () -> new StairBlock(getBase().defaultBlockState(), Properties.ofFullCopy(getBase()).sound(getBlockSetType().get().soundType()).mapColor(getTopColor())));
  }

  protected NSHolder<Block, SlabBlock> createSlab() {
    String blockID = getName() + "_slab";
    return registry().registerBlockWithItem(blockID, () -> new SlabBlock(Properties.ofFullCopy(getBase()).sound(getBlockSetType().get().soundType()).mapColor(getTopColor())));
  }

  protected NSHolder<Block, FenceBlock> createFence() {
    String blockID = getName() + "_fence";
    return registry().registerBlockWithItem(blockID, () -> new FenceBlock(Properties.ofFullCopy(getBase()).sound(getBlockSetType().get().soundType()).mapColor(getTopColor())));
  }

  protected NSHolder<Block, FenceGateBlock> createFenceGate() {
    String blockID = getName() + "_fence_gate";
    return registry().registerBlockWithItem(blockID, () -> new FenceGateBlock(getWoodType().get(), Properties.of().mapColor(getBase().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava()));
  }

  protected NSHolder<Block, PressurePlateBlock> createPressurePlate() {
    String blockID = getName() + "_pressure_plate";
    return registry().registerBlockWithItem(blockID, () -> new PressurePlateBlock(getBlockSetType().get(), Properties.of().mapColor(this.getBase().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).noCollission().strength(0.5F).ignitedByLava().pushReaction(PushReaction.DESTROY)));
  }

  protected NSHolder<Block, ButtonBlock> createButton() {
    String blockID = getName() + "_button";
    return registry().registerBlockWithItem(blockID, () -> new ButtonBlock(getBlockSetType().get(), 30, Properties.of().noCollission().strength(0.5F).pushReaction(PushReaction.DESTROY)));
  }

  protected NSHolder<Block, DoorBlock> createDoor() {
    String blockID = getName() + "_door";
    return registry().registerTransparentBlockWithItem(blockID, () -> new DoorBlock(getBlockSetType().get(), Properties.ofFullCopy(getBase()).sound(getBlockSetType().get().soundType()).noOcclusion().mapColor(getTopColor())));
  }

  protected NSHolder<Block, TrapDoorBlock> createTrapDoor() {
    String blockID = getName() + "_trapdoor";
    return registry().registerTransparentBlockWithItem(blockID, () -> new TrapDoorBlock(getBlockSetType().get(), Properties.ofFullCopy(getBase()).sound(getBlockSetType().get().soundType()).noOcclusion().mapColor(getTopColor())));
  }

  protected NSHolder<Block, SignBlock> createSign() {
    return registry().registerBlock(getName() + "_sign", () -> new StandingSignBlock(getWoodType().get(), Properties.ofFullCopy(getSignBase()).mapColor(this.getTopColor())));
  }

  protected NSHolder<Block, WallSignBlock> createWallSign() {
    return registry().registerBlock(getName() + "_wall_sign", () -> new WallSignBlock(getWoodType().get(), Properties.ofFullCopy(getSignBase()).mapColor(this.getTopColor()).dropsLike(sign.get())));
  }

  protected NSHolder<Block, CeilingHangingSignBlock> createHangingSign() {
    return registry().registerBlock(getName() + "_hanging_sign", () -> new CeilingHangingSignBlock(getWoodType().get(), Properties.ofFullCopy(getHangingSignBase()).mapColor(this.getTopColor())));
  }

  protected NSHolder<Block, WallHangingSignBlock> createWallHangingSign() {
    return registry().registerBlock(getName() + "_wall_hanging_sign", () -> new WallHangingSignBlock(getWoodType().get(), Properties.ofFullCopy(getHangingSignBase()).mapColor(this.getTopColor()).dropsLike(hangingSign.get())));
  }

  protected NSHolder<Item, SignItem> createSignItem() {
    return registry().registerItem(getName() + "_sign", () -> new SignItem(new Item.Properties().stacksTo(16), sign.get(), wallSign.get()));
  }

  protected NSHolder<Item, HangingSignItem> createHangingSignItem() {
    return registry().registerItem(getName() + "_hanging_sign", () -> new HangingSignItem(hangingSign.get(), hangingWallSign.get(), new Item.Properties().stacksTo(16)));
  }

  protected Block getBase() {
    return Blocks.OAK_PLANKS;
  }

  public Supplier<BlockSetType> getBlockSetType() {
    return this.blockSetType;
  }

  public MapColor getTopColor() {
    return topColor;
  }

  public Supplier<WoodType> getWoodType() {
    return woodType;
  }

  protected Block getSignBase() {
    return Blocks.OAK_SIGN;
  }

  protected Block getHangingSignBase() {
    return Blocks.OAK_HANGING_SIGN;
  }

  public TagKey<Block> getBlockLogsTag() {return blockLogsTag;}

  public TagKey<Item> getItemLogsTag() {return itemLogsTag;}

  public NSHolder<Block, ButtonBlock> getButton() {
    return button;
  }

  public NSHolder<Block, FenceBlock> getFence() {
    return fence;
  }

  public NSHolder<Block, Block> getPlanks() {return planks;}

  public NSHolder<Block, SlabBlock> getSlab() {
    return slab;
  }

  public NSHolder<Block, FenceGateBlock> getFenceGate() {
    return fenceGate;
  }

  public NSHolder<Block, StairBlock> getStairs() {
    return stairs;
  }

  public NSHolder<Block, DoorBlock> getDoor() {
    return door;
  }

  public NSHolder<Block, CeilingHangingSignBlock> getHangingSign() {
    return hangingSign;
  }

  public NSHolder<Block, WallHangingSignBlock> getHangingWallSign() {
    return hangingWallSign;
  }

  public NSHolder<Block, PressurePlateBlock> getPressurePlate() {
    return pressurePlate;
  }

  public NSHolder<Block, SignBlock> getSign() {
    return sign;
  }

  public NSHolder<Block, TrapDoorBlock> getTrapDoor() {
    return trapDoor;
  }

  public NSHolder<Block, WallSignBlock> getWallSign() {
    return wallSign;
  }

  public NSHolder<Item, HangingSignItem> getHangingSignItem() {
    return hangingSignItem;
  }

  public NSHolder<Item, SignItem> getSignItem() {
    return signItem;
  }

  public NSHolder<Item, NSBoatItem> getBoatItem() {
    return boatItem;
  }

  public NSHolder<Item, NSBoatItem> getChestBoatItem() {
    return chestBoatItem;
  }

  public Supplier<NSBoatEntity.Type> getBoatType() {
    return boatType;
  }

  protected RotatedPillarBlock log(MapColor p_285370_, MapColor p_285126_) {
    return new RotatedPillarBlock(Properties.of().mapColor((p_152624_) -> p_152624_.getValue(RotatedPillarBlock.AXIS) == Direction.Axis.Y ? p_285370_ : p_285126_).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(getBlockSetType().get().soundType()).ignitedByLava());
  }

  protected NSHolder<Block, Block> createMosaic() {
    return registry().registerBlockWithItem(getName() + "_mosaic", () -> new Block(Properties.ofFullCopy(getBase()).sound(getBlockSetType().get().soundType()).mapColor(getTopColor())));
  }

  protected NSHolder<Block, StairBlock> createMosaicStairs() {
    return registry().registerBlockWithItem(getName() + "_mosaic_stairs", () -> new StairBlock(getBase().defaultBlockState(), Properties.ofFullCopy(getBase()).sound(getBlockSetType().get().soundType()).mapColor(getTopColor())));
  }

  protected NSHolder<Block, SlabBlock> createMosaicSlab() {
    return registry().registerBlockWithItem(getName() + "_mosaic_slab", () -> new SlabBlock(Properties.ofFullCopy(getBase()).sound(getBlockSetType().get().soundType()).mapColor(getTopColor())));
  }

}
