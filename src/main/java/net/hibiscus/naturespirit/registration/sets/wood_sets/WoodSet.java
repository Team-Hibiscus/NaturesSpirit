package net.hibiscus.naturespirit.registration.sets.wood_sets;

import com.google.common.base.Suppliers;
import net.hibiscus.naturespirit.entity.NSBoatEntity;
import net.hibiscus.naturespirit.items.NSBoatItem;
import net.hibiscus.naturespirit.registration.NSRegistryHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;

import javax.annotation.Nullable;
import java.util.function.Supplier;

import static net.hibiscus.naturespirit.NatureSpirit.MOD_ID;
import static net.hibiscus.naturespirit.registration.NSRegistryHelper.*;

public abstract class WoodSet {

  protected final String name;
  protected final MapColor sideColor;
  protected final MapColor topColor;
  protected Supplier<BlockSetType> blockSetType;
  protected Supplier<WoodType> woodType;
  protected DeferredBlock<Block> planks;
  protected DeferredBlock<StairBlock> stairs;
  protected DeferredBlock<SlabBlock> slab;
  protected DeferredBlock<FenceBlock> fence;
  protected DeferredBlock<FenceGateBlock> fenceGate;
  protected DeferredBlock<PressurePlateBlock> pressurePlate;
  protected DeferredBlock<ButtonBlock> button;
  protected DeferredBlock<DoorBlock> door;
  protected DeferredBlock<TrapDoorBlock> trapDoor;
  protected DeferredBlock<StandingSignBlock> sign;
  protected DeferredBlock<WallSignBlock> wallSign;
  protected DeferredBlock<CeilingHangingSignBlock> hangingSign;
  protected DeferredBlock<WallHangingSignBlock> hangingWallSign;
  protected DeferredItem<SignItem> signItem;
  protected DeferredItem<HangingSignItem> hangingSignItem;
  protected DeferredItem<NSBoatItem> boatItem;
  protected DeferredItem<NSBoatItem> chestBoatItem;
  protected final Supplier<NSBoatEntity.Type> boatType;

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
    boatItem = createItem(getName() + "_boat", () -> new NSBoatItem(false, boatType.get(), new Item.Properties().stacksTo(1)));
    chestBoatItem = createItem(getName() + "_chest_boat", () -> new NSBoatItem(true, boatType.get(), new Item.Properties().stacksTo(1)));
  }

  public WoodSet(String name, MapColor sideColor, MapColor topColor, Supplier<NSBoatEntity.Type> boatType) {
    this.name = name;
    this.sideColor = sideColor;
    this.topColor = topColor;
    this.boatType = boatType;
    registerWood();
  }

  public String getName() {
    return name;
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

  public DeferredBlock<ButtonBlock> getButton() {
    return button;
  }

  public DeferredBlock<FenceBlock> getFence() {
    return fence;
  }

  public DeferredBlock<Block> getPlanks() {
    return planks;
  }

  public DeferredBlock<SlabBlock> getSlab() {
    return slab;
  }

  public DeferredBlock<FenceGateBlock> getFenceGate() {
    return fenceGate;
  }

  public DeferredBlock<StairBlock> getStairs() {
    return stairs;
  }

  public DeferredBlock<DoorBlock> getDoor() {
    return door;
  }

  public DeferredBlock<CeilingHangingSignBlock> getHangingSign() {
    return hangingSign;
  }

  public DeferredBlock<WallHangingSignBlock> getHangingWallSign() {
    return hangingWallSign;
  }

  public DeferredBlock<PressurePlateBlock> getPressurePlate() {
    return pressurePlate;
  }

  public DeferredBlock<StandingSignBlock> getSign() {
    return sign;
  }

  public DeferredBlock<TrapDoorBlock> getTrapDoor() {
    return trapDoor;
  }

  public DeferredBlock<WallSignBlock> getWallSign() {
    return wallSign;
  }

  public DeferredItem<HangingSignItem> getHangingSignItem() {
    return hangingSignItem;
  }

  public DeferredItem<SignItem> getSignItem() {
    return signItem;
  }

  public DeferredItem<NSBoatItem> getBoatItem() {
    return boatItem;
  }

  public DeferredItem<NSBoatItem> getChestBoatItem() {
    return chestBoatItem;
  }

  protected Block getBase() {
    return Blocks.OAK_PLANKS;
  }

  protected Block getSignBase() {
    return Blocks.OAK_SIGN;
  }

  protected Block getHangingSignBase() {
    return Blocks.OAK_HANGING_SIGN;
  }

  public Supplier<NSBoatEntity.Type> getBoatType() {
    return boatType;
  }

    protected <T extends Item> DeferredItem<T> createItem(String blockID, Supplier<T> item) {
      return registerItem(blockID, item);
  }

  protected RotatedPillarBlock log(MapColor p_285370_, MapColor p_285126_) {
    return new RotatedPillarBlock(Properties.of().mapColor((p_152624_) -> p_152624_.getValue(RotatedPillarBlock.AXIS) == Direction.Axis.Y ? p_285370_ : p_285126_).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(getBlockSetType().get().soundType()).ignitedByLava()){
      @Override
      public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return true;
      }
      @Override
      public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return 5;
      }

      @Override
      public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return 5;
      }
    };
  }

  protected DeferredBlock<Block> createPlanks() {
      String blockID = getName() + "_planks";
      return registerBlock(blockID, () -> new Block(Properties.ofFullCopy(getBase()).sound(getBlockSetType().get().soundType()).mapColor(getTopColor())){
      @Override
      public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return true;
      }

      @Override
      public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return 20;
      }

      @Override
      public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return 5;
      }
    });
  }

  protected DeferredBlock<StairBlock> createStairs() {
      String blockID = getName() + "_stairs";
      return registerBlock(blockID, () -> new StairBlock(getBase().defaultBlockState(), Properties.ofFullCopy(getBase()).sound(getBlockSetType().get().soundType()).mapColor(getTopColor())){
              @Override
              public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                return true;
              }

              @Override
              public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                return 20;
              }

              @Override
              public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                return 5;
              }
            });
  }

  protected DeferredBlock<SlabBlock> createSlab() {
      String blockID = getName() + "_slab";
      return registerBlock(blockID, () -> new SlabBlock(Properties.ofFullCopy(getBase()).sound(getBlockSetType().get().soundType()).mapColor(getTopColor())){
      @Override
      public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return true;
      }

      @Override
      public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return 20;
      }

      @Override
      public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return 5;
      }
    });
  }

  protected DeferredBlock<FenceBlock> createFence() {
      String blockID = getName() + "_fence";
      return registerBlock(blockID, () -> new FenceBlock(Properties.ofFullCopy(getBase()).sound(getBlockSetType().get().soundType()).mapColor(getTopColor())){
      @Override
      public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return true;
      }

      @Override
      public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return 20;
      }

      @Override
      public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return 5;
      }
    });
  }

  protected DeferredBlock<FenceGateBlock> createFenceGate() {
      String blockID = getName() + "_fence_gate";
      return registerBlock(blockID, () -> new FenceGateBlock(getWoodType().get(),
            Properties.of().mapColor(getBase().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava()){
      @Override
      public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return true;
      }

      @Override
      public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return 20;
      }

      @Override
      public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return 5;
      }
    });
  }

  protected DeferredBlock<PressurePlateBlock> createPressurePlate() {
      String blockID = getName() + "_pressure_plate";
      return registerBlock(blockID, () -> new PressurePlateBlock(getBlockSetType().get(),
            Properties.of().mapColor(this.getBase().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).noCollission().strength(0.5F).ignitedByLava()
                    .pushReaction(PushReaction.DESTROY)));
  }

  protected DeferredBlock<ButtonBlock> createButton() {
      String blockID = getName() + "_button";
      return registerBlock(blockID, () -> new ButtonBlock(getBlockSetType().get(), 30, Properties.of().noCollission().strength(0.5F).pushReaction(PushReaction.DESTROY)));
  }

  protected DeferredBlock<DoorBlock> createDoor() {
      String blockID = getName() + "_door";
      DeferredBlock<DoorBlock> block = NSRegistryHelper.registerBlock(blockID, () -> new DoorBlock(getBlockSetType().get(), Properties.ofFullCopy(getBase()).sound(getBlockSetType().get().soundType()).noOcclusion().mapColor(getTopColor())));
    RenderLayerHashMap.put(getName() + "_door", block);
    return block;
  }

  protected DeferredBlock<TrapDoorBlock> createTrapDoor() {
      String blockID = getName() + "_trapdoor";
      DeferredBlock<TrapDoorBlock> block = NSRegistryHelper.registerBlock(blockID, () -> new TrapDoorBlock(getBlockSetType().get(), Properties.ofFullCopy(getBase()).sound(getBlockSetType().get().soundType()).noOcclusion().mapColor(getTopColor())));
    RenderLayerHashMap.put(getName() + "_trapdoor", block);
    return block;
  }

  protected DeferredBlock<StandingSignBlock> createSign() {
    return registerBlockWithoutItem(getName() + "_sign", () -> new StandingSignBlock(getWoodType().get(), Properties.ofFullCopy(getSignBase()).mapColor(this.getTopColor())));
  }

  protected DeferredBlock<WallSignBlock> createWallSign() {
    return registerBlockWithoutItem(getName() + "_wall_sign", () -> new WallSignBlock(getWoodType().get(), Properties.ofFullCopy(getSignBase()).mapColor(this.getTopColor()).dropsLike(sign.get())));
  }

  protected DeferredBlock<CeilingHangingSignBlock> createHangingSign() {
    return registerBlockWithoutItem(getName() + "_hanging_sign", () -> new CeilingHangingSignBlock(getWoodType().get(), Properties.ofFullCopy(getHangingSignBase()).mapColor(this.getTopColor())));
  }

  protected DeferredBlock<WallHangingSignBlock> createWallHangingSign() {
    return registerBlockWithoutItem(getName() + "_wall_hanging_sign",
            () -> new WallHangingSignBlock(getWoodType().get(), Properties.ofFullCopy(getHangingSignBase()).mapColor(this.getTopColor()).dropsLike(hangingSign.get())));
  }

  protected DeferredItem<SignItem> createSignItem() {
    return createItem(getName() + "_sign", () -> new SignItem(new Item.Properties().stacksTo(16), sign.get(), wallSign.get()));
  }

  protected DeferredItem<HangingSignItem> createHangingSignItem() {
    return createItem(getName() + "_hanging_sign", () -> new HangingSignItem(hangingSign.get(), hangingWallSign.get(), new Item.Properties().stacksTo(16)));
  }

  protected Supplier<BlockSetType> createBlockSetType() {
      return Suppliers.memoize(() -> BlockSetType.register(new BlockSetType(MOD_ID + ":" + getName())));
  }

    protected DeferredBlock<Block> createMosaic() {
        String blockID = getName() + "_mosaic";
        DeferredBlock<Block> block = NSRegistryHelper.registerBlockWithoutItem(blockID, () -> new Block(BlockBehaviour.Properties.ofFullCopy(getBase()).sound(getBlockSetType().get().soundType()).mapColor(getTopColor())) {
            @Override
            public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                return true;
            }

            @Override
            public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                return 20;
            }

            @Override
            public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                return 5;
            }
        });
        NSRegistryHelper.registerItem(getName() + "_mosaic", () -> new BlockItem(block.get(), new Item.Properties()){
            @Override
            public int getBurnTime(ItemStack itemStack, @Nullable RecipeType<?> recipeType) {
                return 300;
            }
        });
        return block;
    }

    protected DeferredBlock<StairBlock> createMosaicStairs() {
        String blockID = getName() + "_mosaic_stairs";
        DeferredBlock<StairBlock> block = NSRegistryHelper.registerBlockWithoutItem(blockID, () -> new StairBlock(getBase().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(getBase()).sound(getBlockSetType().get().soundType()).mapColor(getTopColor())) {
            @Override
            public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                return true;
            }

            @Override
            public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                return 20;
            }

            @Override
            public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                return 5;
            }
        });
        NSRegistryHelper.registerItem(getName() + "_mosaic_stairs", () -> new BlockItem(block.get(), new Item.Properties()){
            @Override
            public int getBurnTime(ItemStack itemStack, @Nullable RecipeType<?> recipeType) {
                return 300;
            }
        });
        return block;
    }

    protected DeferredBlock<SlabBlock> createMosaicSlab() {
        String blockID = getName() + "_mosaic_slab";
        DeferredBlock<SlabBlock> block = NSRegistryHelper.registerBlockWithoutItem(blockID, () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(getBase()).sound(getBlockSetType().get().soundType()).mapColor(getTopColor())) {
            @Override
            public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                return true;
            }

            @Override
            public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                return 20;
            }

            @Override
            public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                return 5;
            }
        });
        NSRegistryHelper.registerItem(getName() + "_mosaic_slab", () -> new BlockItem(block.get(), new Item.Properties()){
            @Override
            public int getBurnTime(ItemStack itemStack, @Nullable RecipeType<?> recipeType) {
                return 150;
            }
        });
        return block;
    }

}
