package net.hibiscus.natures_spirit.registration.sets.wood_sets;

import com.google.common.base.Suppliers;
import net.hibiscus.natures_spirit.entity.NSBoatEntity;
import net.hibiscus.natures_spirit.items.NSBoatItem;
import net.minecraft.core.Direction;
import net.minecraft.world.item.HangingSignItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SignItem;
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

public abstract class WoodSet {

  protected final String name;
  protected final MapColor sideColor;
  protected final MapColor topColor;
  protected final Supplier<NSBoatEntity.Type> boatType;
  protected Supplier<BlockSetType> blockSetType;
  protected Supplier<WoodType> woodType;
  protected Supplier<Block> planks;
  protected Supplier<Block> stairs;
  protected Supplier<Block> slab;
  protected Supplier<Block> fence;
  protected Supplier<Block> fenceGate;
  protected Supplier<Block> pressurePlate;
  protected Supplier<Block> button;
  protected Supplier<Block> door;
  protected Supplier<Block> trapDoor;
  protected Supplier<Block> sign;
  protected Supplier<Block> wallSign;
  protected Supplier<Block> hangingSign;
  protected Supplier<Block> hangingWallSign;
  protected Supplier<Item> signItem;
  protected Supplier<Item> hangingSignItem;
  protected Supplier<Item> boatItem;
  protected Supplier<Item> chestBoatItem;

  public WoodSet(String name, MapColor sideColor, MapColor topColor, Supplier<NSBoatEntity.Type> boatType) {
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
    boatItem = registry().registerItem(getName() + "_boat", () -> new NSBoatItem(false, boatType.get(), new Item.Properties().stacksTo(1)));
    chestBoatItem = registry().registerItem(getName() + "_chest_boat", () -> new NSBoatItem(true, boatType.get(), new Item.Properties().stacksTo(1)));
  }

  protected Supplier<BlockSetType> createBlockSetType() {
    return Suppliers.memoize(() -> BlockSetType.register(new BlockSetType(MOD_ID + ":" + getName())));
  }

  public String getName() {
    return name;
  }

  protected Supplier<Block> createPlanks() {
    String blockID = getName() + "_planks";
    return registry().registerBlock(blockID, () -> new Block(Properties.ofFullCopy(getBase()).sound(getBlockSetType().get().soundType()).mapColor(getTopColor())));
  }

  protected Supplier<Block> createStairs() {
    String blockID = getName() + "_stairs";
    return registry().registerBlock(blockID, () -> new StairBlock(getBase().defaultBlockState(), Properties.ofFullCopy(getBase()).sound(getBlockSetType().get().soundType()).mapColor(getTopColor())));
  }

  protected Supplier<Block> createSlab() {
    String blockID = getName() + "_slab";
    return registry().registerBlock(blockID, () -> new SlabBlock(Properties.ofFullCopy(getBase()).sound(getBlockSetType().get().soundType()).mapColor(getTopColor())));
  }

  protected Supplier<Block> createFence() {
    String blockID = getName() + "_fence";
    return registry().registerBlock(blockID, () -> new FenceBlock(Properties.ofFullCopy(getBase()).sound(getBlockSetType().get().soundType()).mapColor(getTopColor())));
  }

  protected Supplier<Block> createFenceGate() {
    String blockID = getName() + "_fence_gate";
    return registry().registerBlock(blockID, () -> new FenceGateBlock(getWoodType().get(), Properties.of().mapColor(getBase().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava()));
  }

  protected Supplier<Block> createPressurePlate() {
    String blockID = getName() + "_pressure_plate";
    return registry().registerBlock(blockID, () -> new PressurePlateBlock(getBlockSetType().get(), Properties.of().mapColor(this.getBase().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).noCollission().strength(0.5F).ignitedByLava().pushReaction(PushReaction.DESTROY)));
  }

  protected Supplier<Block> createButton() {
    String blockID = getName() + "_button";
    return registry().registerBlock(blockID, () -> new ButtonBlock(getBlockSetType().get(), 30, Properties.of().noCollission().strength(0.5F).pushReaction(PushReaction.DESTROY)));
  }

  protected Supplier<Block> createDoor() {
    String blockID = getName() + "_door";
    return registry().registerTransparentBlock(blockID, () -> new DoorBlock(getBlockSetType().get(), Properties.ofFullCopy(getBase()).sound(getBlockSetType().get().soundType()).noOcclusion().mapColor(getTopColor())));
  }

  protected Supplier<Block> createTrapDoor() {
    String blockID = getName() + "_trapdoor";
    return registry().registerTransparentBlock(blockID, () -> new TrapDoorBlock(getBlockSetType().get(), Properties.ofFullCopy(getBase()).sound(getBlockSetType().get().soundType()).noOcclusion().mapColor(getTopColor())));
  }

  protected Supplier<Block> createSign() {
    return registry().registerBlockWithoutItem(getName() + "_sign", () -> new StandingSignBlock(getWoodType().get(), Properties.ofFullCopy(getSignBase()).mapColor(this.getTopColor())));
  }

  protected Supplier<Block> createWallSign() {
    return registry().registerBlockWithoutItem(getName() + "_wall_sign", () -> new WallSignBlock(getWoodType().get(), Properties.ofFullCopy(getSignBase()).mapColor(this.getTopColor()).dropsLike(sign.get())));
  }

  protected Supplier<Block> createHangingSign() {
    return registry().registerBlockWithoutItem(getName() + "_hanging_sign", () -> new CeilingHangingSignBlock(getWoodType().get(), Properties.ofFullCopy(getHangingSignBase()).mapColor(this.getTopColor())));
  }

  protected Supplier<Block> createWallHangingSign() {
    return registry().registerBlockWithoutItem(getName() + "_wall_hanging_sign", () -> new WallHangingSignBlock(getWoodType().get(), Properties.ofFullCopy(getHangingSignBase()).mapColor(this.getTopColor()).dropsLike(hangingSign.get())));
  }

  protected Supplier<Item> createSignItem() {
    return registry().registerItem(getName() + "_sign", () -> new SignItem(new Item.Properties().stacksTo(16), sign.get(), wallSign.get()));
  }

  protected Supplier<Item> createHangingSignItem() {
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

  public Supplier<Block> getButton() {
    return button;
  }

  public Supplier<Block> getFence() {
    return fence;
  }

  public Supplier<Block> getPlanks() {
    return planks;
  }

  public Supplier<Block> getSlab() {
    return slab;
  }

  public Supplier<Block> getFenceGate() {
    return fenceGate;
  }

  public Supplier<Block> getStairs() {
    return stairs;
  }

  public Supplier<Block> getDoor() {
    return door;
  }

  public Supplier<Block> getHangingSign() {
    return hangingSign;
  }

  public Supplier<Block> getHangingWallSign() {
    return hangingWallSign;
  }

  public Supplier<Block> getPressurePlate() {
    return pressurePlate;
  }

  public Supplier<Block> getSign() {
    return sign;
  }

  public Supplier<Block> getTrapDoor() {
    return trapDoor;
  }

  public Supplier<Block> getWallSign() {
    return wallSign;
  }

  public Supplier<Item> getHangingSignItem() {
    return hangingSignItem;
  }

  public Supplier<Item> getSignItem() {
    return signItem;
  }

  public Supplier<Item> getBoatItem() {
    return boatItem;
  }

  public Supplier<Item> getChestBoatItem() {
    return chestBoatItem;
  }

  public Supplier<NSBoatEntity.Type> getBoatType() {
    return boatType;
  }

  protected RotatedPillarBlock log(MapColor p_285370_, MapColor p_285126_) {
    return new RotatedPillarBlock(Properties.of().mapColor((p_152624_) -> p_152624_.getValue(RotatedPillarBlock.AXIS) == Direction.Axis.Y ? p_285370_ : p_285126_).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(getBlockSetType().get().soundType()).ignitedByLava());
  }

  protected Supplier<Block> createMosaic() {
    return registry().registerBlock(getName() + "_mosaic", () -> new Block(Properties.ofFullCopy(getBase()).sound(getBlockSetType().get().soundType()).mapColor(getTopColor())));
  }

  protected Supplier<Block> createMosaicStairs() {
    return registry().registerBlock(getName() + "_mosaic_stairs", () -> new StairBlock(getBase().defaultBlockState(), Properties.ofFullCopy(getBase()).sound(getBlockSetType().get().soundType()).mapColor(getTopColor())));
  }

  protected Supplier<Block> createMosaicSlab() {
    return registry().registerBlock(getName() + "_mosaic_slab", () -> new SlabBlock(Properties.ofFullCopy(getBase()).sound(getBlockSetType().get().soundType()).mapColor(getTopColor())));
  }

}
