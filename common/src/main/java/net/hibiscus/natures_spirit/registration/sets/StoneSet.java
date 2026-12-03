package net.hibiscus.natures_spirit.registration.sets;

import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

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
  private Supplier<Block> cobbled;
  private Supplier<Block> cobbledStairs;
  private Supplier<Block> cobbledSlab;
  private Supplier<Block> cobbledWall;
  private Supplier<Block> mossyCobbled;
  private Supplier<Block> mossyCobbledStairs;
  private Supplier<Block> mossyCobbledSlab;
  private Supplier<Block> mossyCobbledWall;
  private Supplier<Block> base;
  private Supplier<Block> baseStairs;
  private Supplier<Block> baseSlab;
  private Supplier<Block> polished;
  private Supplier<Block> polishedStairs;
  private Supplier<Block> polishedSlab;
  private Supplier<Block> polishedWall;
  private Supplier<Block> tiles;
  private Supplier<Block> tilesStairs;
  private Supplier<Block> tilesSlab;
  private Supplier<Block> tilesWall;
  private Supplier<Block> bricks;
  private Supplier<Block> bricksStairs;
  private Supplier<Block> bricksSlab;
  private Supplier<Block> bricksWall;
  private Supplier<Block> chiseled;
  private Supplier<Block> crackedBricks;
  private Supplier<Block> crackedTiles;
  private Supplier<Block> mossyBricks;
  private Supplier<Block> mossyBricksStairs;
  private Supplier<Block> mossyBricksSlab;
  private Supplier<Block> mossyBricksWall;
  private boolean isRotatable;

  public StoneSet(String name, MapColor mapColor, float hardness, boolean hasCobbled, boolean hasCracked, boolean hasMossy, boolean hasTiles) {
    this.name = name;
    this.mapColor = mapColor;
    this.hardness = hardness;
    this.hasTiles = hasTiles;
    this.hasCobbled = hasCobbled;
    this.hasCracked = hasCracked;
    this.hasMossy = hasMossy;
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

  private Supplier<Block> createRotatable(String name, Supplier<Block> template) {
    return registry().registerBlock(name, () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(template.get()).destroyTime(hardness).mapColor(getMapColor())));
  }

  public String getName() {
    return name;
  }

  private Supplier<Block> createBasic(String name, Supplier<Block> template) {
    return registry().registerBlock(name, () -> new Block(BlockBehaviour.Properties.ofFullCopy(template.get()).destroyTime(hardness).mapColor(getMapColor())));
  }

  private Supplier<Block> createStairs(String name, Supplier<? extends Block> template) {
    return registry().registerBlock(name + "_stairs", () -> new StairBlock(template.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(template.get())));
  }

  private Supplier<Block> createSlab(String name, Supplier<? extends Block> template) {
    return registry().registerBlock(name + "_slab", () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(template.get())));
  }

  public boolean hasCobbled() {
    return hasCobbled;
  }

  private Supplier<Block> createWall(String name, Supplier<Block> template) {
    return registry().registerBlock(name + "_wall", () -> new WallBlock(BlockBehaviour.Properties.ofFullCopy(template.get()).forceSolidOn()));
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
    registerStone();
  }

  public boolean isRotatable() {
    return isRotatable;
  }

  public Supplier<Block> getCobbled() {
    return cobbled;
  }

  public Supplier<Block> getCobbledStairs() {return cobbledStairs;}

  public Supplier<Block> getCobbledSlab() {
    return cobbledSlab;
  }

  public Supplier<Block> getCobbledWall() {
    return cobbledWall;
  }

  public Supplier<Block> getBase() {
    return base;
  }

  public Supplier<Block> getBaseStairs() {
    return baseStairs;
  }

  public Supplier<Block> getBaseSlab() {
    return baseSlab;
  }

  public Supplier<Block> getPolished() {
    return polished;
  }

  public Supplier<Block> getPolishedStairs() {
    return polishedStairs;
  }

  public Supplier<Block> getPolishedSlab() {
    return polishedSlab;
  }

  public Supplier<Block> getPolishedWall() {
    return polishedWall;
  }

  public Supplier<Block> getTiles() {
    return tiles;
  }

  public Supplier<Block> getTilesStairs() {
    return tilesStairs;
  }

  public Supplier<Block> getTilesSlab() {
    return tilesSlab;
  }

  public Supplier<Block> getTilesWall() {
    return tilesWall;
  }

  public Supplier<Block> getBricks() {
    return bricks;
  }

  public Supplier<Block> getBricksStairs() {
    return bricksStairs;
  }

  public Supplier<Block> getBricksSlab() {
    return bricksSlab;
  }

  public Supplier<Block> getBricksWall() {
    return bricksWall;
  }

  public Supplier<Block> getChiseled() {
    return chiseled;
  }

  public Supplier<Block> getCrackedBricks() {
    return crackedBricks;
  }

  public Supplier<Block> getCrackedTiles() {
    return crackedTiles;
  }

  public Supplier<Block> getMossyBricks() {
    return mossyBricks;
  }

  public Supplier<Block> getMossyBricksStairs() {
    return mossyBricksStairs;
  }

  public Supplier<Block> getMossyBricksSlab() {
    return mossyBricksSlab;
  }

  public Supplier<Block> getMossyBricksWall() {
    return mossyBricksWall;
  }

  public Supplier<Block> getMossyCobbled() {
    return mossyCobbled;
  }

  public Supplier<Block> getMossyCobbledStairs() {
    return mossyCobbledStairs;
  }

  public Supplier<Block> getMossyCobbledSlab() {
    return mossyCobbledSlab;
  }

  public Supplier<Block> getMossyCobbledWall() {
    return mossyCobbledWall;
  }
}
