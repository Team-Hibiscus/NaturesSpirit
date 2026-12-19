package net.hibiscus.natures_spirit.registration.sets;

import net.hibiscus.natures_spirit.util.NSBlockItemHolder;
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
  private final List<NSBlockItemHolder<? extends Block>> allBlocks;
  private NSBlockItemHolder<Block> cobbled;
  private NSBlockItemHolder<StairBlock> cobbledStairs;
  private NSBlockItemHolder<SlabBlock> cobbledSlab;
  private NSBlockItemHolder<WallBlock> cobbledWall;
  private NSBlockItemHolder<Block> mossyCobbled;
  private NSBlockItemHolder<StairBlock> mossyCobbledStairs;
  private NSBlockItemHolder<SlabBlock> mossyCobbledSlab;
  private NSBlockItemHolder<WallBlock> mossyCobbledWall;
  private NSBlockItemHolder<Block> base;
  private NSBlockItemHolder<StairBlock> baseStairs;
  private NSBlockItemHolder<SlabBlock> baseSlab;
  private NSBlockItemHolder<Block> polished;
  private NSBlockItemHolder<StairBlock> polishedStairs;
  private NSBlockItemHolder<SlabBlock> polishedSlab;
  private NSBlockItemHolder<WallBlock> polishedWall;
  private NSBlockItemHolder<Block> tiles;
  private NSBlockItemHolder<StairBlock> tilesStairs;
  private NSBlockItemHolder<SlabBlock> tilesSlab;
  private NSBlockItemHolder<WallBlock> tilesWall;
  private NSBlockItemHolder<Block> bricks;
  private NSBlockItemHolder<StairBlock> bricksStairs;
  private NSBlockItemHolder<SlabBlock> bricksSlab;
  private NSBlockItemHolder<WallBlock> bricksWall;
  private NSBlockItemHolder<Block> chiseled;
  private NSBlockItemHolder<Block> crackedBricks;
  private NSBlockItemHolder<Block> crackedTiles;
  private NSBlockItemHolder<Block> mossyBricks;
  private NSBlockItemHolder<StairBlock> mossyBricksStairs;
  private NSBlockItemHolder<SlabBlock> mossyBricksSlab;
  private NSBlockItemHolder<WallBlock> mossyBricksWall;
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

  private NSBlockItemHolder<Block> createRotatable(String name, Supplier<Block> template) {
    NSBlockItemHolder<Block> holder = registry().registerBlockWithItem(name, () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(template.get()).destroyTime(hardness).mapColor(getMapColor())));
    allBlocks.add(holder);
    return holder;
  }

  public String getName() {
    return name;
  }

  private NSBlockItemHolder<Block> createBasic(String name, Supplier<Block> template) {
    NSBlockItemHolder<Block> holder = registry().registerBlockWithItem(name, () -> new Block(BlockBehaviour.Properties.ofFullCopy(template.get()).destroyTime(hardness).mapColor(getMapColor())));
    allBlocks.add(holder);
    return holder;
  }

  private NSBlockItemHolder<StairBlock> createStairs(String name, Supplier<Block> template) {
    NSBlockItemHolder<StairBlock> holder = registry().registerBlockWithItem(name + "_stairs", () -> new StairBlock(template.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(template.get())));
    allBlocks.add(holder);
    return holder;
  }

  private NSBlockItemHolder<SlabBlock> createSlab(String name, Supplier<Block> template) {
    NSBlockItemHolder<SlabBlock> holder = registry().registerBlockWithItem(name + "_slab", () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(template.get())));
    allBlocks.add(holder);
    return holder;
  }

  private NSBlockItemHolder<WallBlock> createWall(String name, Supplier<Block> template) {
    NSBlockItemHolder<WallBlock> holder = registry().registerBlockWithItem(name + "_wall", () -> new WallBlock(BlockBehaviour.Properties.ofFullCopy(template.get()).forceSolidOn()));
    allBlocks.add(holder);
    return holder;
  }

  public List<NSBlockItemHolder<? extends Block>> getAllBlocks() {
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

  public NSBlockItemHolder<Block> getCobbled() {
    return cobbled;
  }

  public NSBlockItemHolder<StairBlock> getCobbledStairs() {return cobbledStairs;}

  public NSBlockItemHolder<SlabBlock> getCobbledSlab() {
    return cobbledSlab;
  }

  public NSBlockItemHolder<WallBlock> getCobbledWall() {
    return cobbledWall;
  }

  public NSBlockItemHolder<Block> getBase() {
    return base;
  }

  public NSBlockItemHolder<StairBlock> getBaseStairs() {return baseStairs;}

  public NSBlockItemHolder<SlabBlock> getBaseSlab() {
    return baseSlab;
  }

  public NSBlockItemHolder<Block> getPolished() {
    return polished;
  }

  public NSBlockItemHolder<StairBlock> getPolishedStairs() {return polishedStairs;}

  public NSBlockItemHolder<SlabBlock> getPolishedSlab() {
    return polishedSlab;
  }

  public NSBlockItemHolder<WallBlock> getPolishedWall() {
    return polishedWall;
  }

  public NSBlockItemHolder<Block> getTiles() {
    return tiles;
  }

  public NSBlockItemHolder<StairBlock> getTilesStairs() {return tilesStairs;}

  public NSBlockItemHolder<SlabBlock> getTilesSlab() {
    return tilesSlab;
  }

  public NSBlockItemHolder<WallBlock> getTilesWall() {
    return tilesWall;
  }

  public NSBlockItemHolder<Block> getBricks() {
    return bricks;
  }

  public NSBlockItemHolder<StairBlock> getBricksStairs() {return bricksStairs;}

  public NSBlockItemHolder<SlabBlock> getBricksSlab() {
    return bricksSlab;
  }

  public NSBlockItemHolder<WallBlock> getBricksWall() {
    return bricksWall;
  }

  public NSBlockItemHolder<Block> getChiseled() {
    return chiseled;
  }

  public NSBlockItemHolder<Block> getCrackedBricks() {
    return crackedBricks;
  }

  public NSBlockItemHolder<Block> getCrackedTiles() {
    return crackedTiles;
  }

  public NSBlockItemHolder<Block> getMossyBricks() {
    return mossyBricks;
  }

  public NSBlockItemHolder<StairBlock> getMossyBricksStairs() {return mossyBricksStairs;}

  public NSBlockItemHolder<SlabBlock> getMossyBricksSlab() {
    return mossyBricksSlab;
  }

  public NSBlockItemHolder<WallBlock> getMossyBricksWall() {
    return mossyBricksWall;
  }

  public NSBlockItemHolder<Block> getMossyCobbled() {
    return mossyCobbled;
  }

  public NSBlockItemHolder<StairBlock> getMossyCobbledStairs() {return mossyCobbledStairs;}

  public NSBlockItemHolder<SlabBlock> getMossyCobbledSlab() {
    return mossyCobbledSlab;
  }

  public NSBlockItemHolder<WallBlock> getMossyCobbledWall() {
    return mossyCobbledWall;
  }
}
