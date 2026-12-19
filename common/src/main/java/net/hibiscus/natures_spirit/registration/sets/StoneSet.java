package net.hibiscus.natures_spirit.registration.sets;

import net.hibiscus.natures_spirit.util.NSHolder;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

import static net.hibiscus.natures_spirit.platform.Services.registry;


public class StoneSet {


  private final String name;
  private final MapColor mapColor;
  private final boolean hasTiles;
  private final boolean hasCobbled;
  private final boolean hasCracked;
  private final boolean hasMossy;
  private final float hardness;
  private final List<NSHolder<Block, ? extends Block>> allBlocks;
  private NSHolder<Block, Block> cobbled;
  private NSHolder<Block, StairBlock> cobbledStairs;
  private NSHolder<Block, SlabBlock> cobbledSlab;
  private NSHolder<Block, WallBlock> cobbledWall;
  private NSHolder<Block, Block> mossyCobbled;
  private NSHolder<Block, StairBlock> mossyCobbledStairs;
  private NSHolder<Block, SlabBlock> mossyCobbledSlab;
  private NSHolder<Block, WallBlock> mossyCobbledWall;
  private NSHolder<Block, Block> base;
  private NSHolder<Block, StairBlock> baseStairs;
  private NSHolder<Block, SlabBlock> baseSlab;
  private NSHolder<Block, Block> polished;
  private NSHolder<Block, StairBlock> polishedStairs;
  private NSHolder<Block, SlabBlock> polishedSlab;
  private NSHolder<Block, WallBlock> polishedWall;
  private NSHolder<Block, Block> tiles;
  private NSHolder<Block, StairBlock> tilesStairs;
  private NSHolder<Block, SlabBlock> tilesSlab;
  private NSHolder<Block, WallBlock> tilesWall;
  private NSHolder<Block, Block> bricks;
  private NSHolder<Block, StairBlock> bricksStairs;
  private NSHolder<Block, SlabBlock> bricksSlab;
  private NSHolder<Block, WallBlock> bricksWall;
  private NSHolder<Block, Block> chiseled;
  private NSHolder<Block, Block> crackedBricks;
  private NSHolder<Block, Block> crackedTiles;
  private NSHolder<Block, Block> mossyBricks;
  private NSHolder<Block, StairBlock> mossyBricksStairs;
  private NSHolder<Block, SlabBlock> mossyBricksSlab;
  private NSHolder<Block, WallBlock> mossyBricksWall;
  private boolean isRotatable;

  public StoneSet(String name, MapColor mapColor, float hardness, boolean hasCobbled, boolean hasCracked, boolean hasMossy, boolean hasTiles) {
    this.name = name;
    this.mapColor = mapColor;
    this.hardness = hardness;
    this.hasTiles = hasTiles;
    this.hasCobbled = hasCobbled;
    this.hasCracked = hasCracked;
    this.hasMossy = hasMossy;
    this.allBlocks = new ArrayList<>();
    registerStone();
  }

  private void registerStone() {

    base = isRotatable ? createRotatable(getName(), () -> Blocks.ANDESITE) : createBasic(getName(), () -> Blocks.ANDESITE);
    baseStairs = createStairs(getName(), base);
    baseSlab = createSlab(getName(), base);
    chiseled = createBasic("chiseled_" + getName(), () -> Blocks.CHISELED_STONE_BRICKS);

    if (hasCobbled()) {
      cobbled = createBasic("cobbled_" + getName(), () -> Blocks.COBBLESTONE);
      cobbledStairs = createStairs("cobbled_" + getName(), cobbled);
      cobbledSlab = createSlab("cobbled_" + getName(), cobbled);
      cobbledWall = createWall("cobbled_" + getName(), cobbled);
    }
    if (hasMossy() && hasCobbled()) {
      mossyCobbled = createBasic("mossy_cobbled_" + getName(), () -> Blocks.MOSSY_COBBLESTONE);
      mossyCobbledStairs = createStairs("mossy_cobbled_" + getName(), mossyCobbled);
      mossyCobbledSlab = createSlab("mossy_cobbled_" + getName(), mossyCobbled);
      mossyCobbledWall = createWall("mossy_cobbled_" + getName(), mossyCobbled);
    }

    polished = createBasic("polished_" + getName(), () -> Blocks.POLISHED_ANDESITE);
    polishedStairs = createStairs("polished_" + getName(), polished);
    polishedSlab = createSlab("polished_" + getName(), polished);
    polishedWall = createWall("polished_" + getName(), polished);

    bricks = createBasic(getName() + "_bricks", () -> Blocks.STONE_BRICKS);
    bricksStairs = createStairs(getName() + "_brick", bricks);
    bricksSlab = createSlab(getName() + "_brick", bricks);
    bricksWall = createWall(getName() + "_brick", bricks);

    if (hasMossy()) {
      mossyBricks = createBasic("mossy_" + getName() + "_bricks", () -> Blocks.MOSSY_STONE_BRICKS);
      mossyBricksStairs = createStairs("mossy_" + getName() + "_brick", bricks);
      mossyBricksSlab = createSlab("mossy_" + getName() + "_brick", bricks);
      mossyBricksWall = createWall("mossy_" + getName() + "_brick", bricks);
    }
    if (hasCracked()) {
      crackedBricks = createBasic("cracked_" + getName() + "_bricks", () -> Blocks.CRACKED_STONE_BRICKS);
    }
    if (hasTiles()) {
      tiles = createBasic(getName() + "_tiles", () -> Blocks.COBBLESTONE);
      tilesStairs = createStairs(getName() + "_tile", polished);
      tilesSlab = createSlab(getName() + "_tile", polished);
      tilesWall = createWall(getName() + "_tile", polished);
      if (hasCracked()) {
        crackedTiles = createBasic("cracked_" + getName() + "_tiles", () -> Blocks.CRACKED_STONE_BRICKS);
      }
    }
  }

  private NSHolder<Block, Block> createRotatable(String name, Supplier<Block> template) {
    NSHolder<Block, Block> holder = registry().registerBlockWithItem(name, () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(template.get()).destroyTime(hardness).mapColor(getMapColor())));
    allBlocks.add(holder);
    return holder;
  }

  public String getName() {
    return name;
  }

  private NSHolder<Block, Block> createBasic(String name, Supplier<Block> template) {
    NSHolder<Block, Block> holder = registry().registerBlockWithItem(name, () -> new Block(BlockBehaviour.Properties.ofFullCopy(template.get()).destroyTime(hardness).mapColor(getMapColor())));
    allBlocks.add(holder);
    return holder;
  }

  private NSHolder<Block, StairBlock> createStairs(String name, Supplier<Block> template) {
    NSHolder<Block, StairBlock> holder = registry().registerBlockWithItem(name + "_stairs", () -> new StairBlock(template.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(template.get())));
    allBlocks.add(holder);
    return holder;
  }

  private NSHolder<Block, SlabBlock> createSlab(String name, Supplier<Block> template) {
    NSHolder<Block, SlabBlock> holder = registry().registerBlockWithItem(name + "_slab", () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(template.get())));
    allBlocks.add(holder);
    return holder;
  }

  private NSHolder<Block, WallBlock> createWall(String name, Supplier<Block> template) {
    NSHolder<Block, WallBlock> holder = registry().registerBlockWithItem(name + "_wall", () -> new WallBlock(BlockBehaviour.Properties.ofFullCopy(template.get()).forceSolidOn()));
    allBlocks.add(holder);
    return holder;
  }

  public List<NSHolder<Block, ? extends Block>> getAllBlocks() {
    return allBlocks;
  }

  public boolean hasCobbled() {
    return hasCobbled;
  }

  public boolean hasMossy() {
    return hasMossy;
  }

  public boolean hasCracked() {
    return hasCracked;
  }

  public boolean hasTiles() {
    return hasTiles;
  }

  public MapColor getMapColor() {
    return mapColor;
  }

  public StoneSet(String name, MapColor mapColor, float hardness, boolean hasCobbled, boolean hasCracked, boolean hasMossy, boolean hasTiles, boolean isRotatable) {
    this.name = name;
    this.mapColor = mapColor;
    this.hardness = hardness;
    this.hasTiles = hasTiles;
    this.hasCobbled = hasCobbled;
    this.hasCracked = hasCracked;
    this.hasMossy = hasMossy;
    this.isRotatable = isRotatable;
    this.allBlocks = new ArrayList<>();
    registerStone();
  }

  public boolean isRotatable() {
    return isRotatable;
  }

  public NSHolder<Block, Block> getCobbled() {
    return cobbled;
  }

  public NSHolder<Block, StairBlock> getCobbledStairs() {return cobbledStairs;}

  public NSHolder<Block, SlabBlock> getCobbledSlab() {
    return cobbledSlab;
  }

  public NSHolder<Block, WallBlock> getCobbledWall() {
    return cobbledWall;
  }

  public NSHolder<Block, Block> getBase() {
    return base;
  }

  public NSHolder<Block, StairBlock> getBaseStairs() {return baseStairs;}

  public NSHolder<Block, SlabBlock> getBaseSlab() {
    return baseSlab;
  }

  public NSHolder<Block, Block> getPolished() {
    return polished;
  }

  public NSHolder<Block, StairBlock> getPolishedStairs() {return polishedStairs;}

  public NSHolder<Block, SlabBlock> getPolishedSlab() {
    return polishedSlab;
  }

  public NSHolder<Block, WallBlock> getPolishedWall() {
    return polishedWall;
  }

  public NSHolder<Block, Block> getTiles() {
    return tiles;
  }

  public NSHolder<Block, StairBlock> getTilesStairs() {return tilesStairs;}

  public NSHolder<Block, SlabBlock> getTilesSlab() {
    return tilesSlab;
  }

  public NSHolder<Block, WallBlock> getTilesWall() {
    return tilesWall;
  }

  public NSHolder<Block, Block> getBricks() {
    return bricks;
  }

  public NSHolder<Block, StairBlock> getBricksStairs() {return bricksStairs;}

  public NSHolder<Block, SlabBlock> getBricksSlab() {
    return bricksSlab;
  }

  public NSHolder<Block, WallBlock> getBricksWall() {
    return bricksWall;
  }

  public NSHolder<Block, Block> getChiseled() {
    return chiseled;
  }

  public NSHolder<Block, Block> getCrackedBricks() {
    return crackedBricks;
  }

  public NSHolder<Block, Block> getCrackedTiles() {
    return crackedTiles;
  }

  public NSHolder<Block, Block> getMossyBricks() {
    return mossyBricks;
  }

  public NSHolder<Block, StairBlock> getMossyBricksStairs() {return mossyBricksStairs;}

  public NSHolder<Block, SlabBlock> getMossyBricksSlab() {
    return mossyBricksSlab;
  }

  public NSHolder<Block, WallBlock> getMossyBricksWall() {
    return mossyBricksWall;
  }

  public NSHolder<Block, Block> getMossyCobbled() {
    return mossyCobbled;
  }

  public NSHolder<Block, StairBlock> getMossyCobbledStairs() {return mossyCobbledStairs;}

  public NSHolder<Block, SlabBlock> getMossyCobbledSlab() {
    return mossyCobbledSlab;
  }

  public NSHolder<Block, WallBlock> getMossyCobbledWall() {
    return mossyCobbledWall;
  }
}
