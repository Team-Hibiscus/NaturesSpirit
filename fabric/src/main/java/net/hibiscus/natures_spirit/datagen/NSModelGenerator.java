package net.hibiscus.natures_spirit.datagen;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.hibiscus.natures_spirit.blocks.DesertTurnipStemBlock;
import net.hibiscus.natures_spirit.blocks.SucculentBlock;
import net.hibiscus.natures_spirit.registration.*;
import net.hibiscus.natures_spirit.registration.sets.plant_sets.FlowerSet;
import net.hibiscus.natures_spirit.registration.sets.StoneSet;
import net.hibiscus.natures_spirit.registration.sets.plant_sets.PottedBlockHolder;
import net.hibiscus.natures_spirit.registration.sets.plant_sets.PottedWithItemHolder;
import net.hibiscus.natures_spirit.registration.sets.tree_sets.FrostyTreeSet;
import net.hibiscus.natures_spirit.registration.sets.tree_sets.TreeSet;
import net.hibiscus.natures_spirit.registration.sets.tree_sets.VinesTreeSet;
import net.hibiscus.natures_spirit.registration.sets.tree_sets.WisteriaTreeSet;
import net.hibiscus.natures_spirit.registration.sets.wood_sets.*;
import net.hibiscus.natures_spirit.util.NSColors;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.models.BlockModelGenerators;
import net.minecraft.data.models.BlockModelGenerators.TintState;
import net.minecraft.data.models.ItemModelGenerators;
import net.minecraft.data.models.blockstates.Condition;
import net.minecraft.data.models.blockstates.MultiPartGenerator;
import net.minecraft.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.data.models.blockstates.PropertyDispatch;
import net.minecraft.data.models.blockstates.Variant;
import net.minecraft.data.models.blockstates.VariantProperties;
import net.minecraft.data.models.model.ModelLocationUtils;
import net.minecraft.data.models.model.ModelTemplate;
import net.minecraft.data.models.model.ModelTemplates;
import net.minecraft.data.models.model.TextureMapping;
import net.minecraft.data.models.model.TextureSlot;
import net.minecraft.data.models.model.TexturedModel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.Property;

import java.util.*;
import java.util.stream.IntStream;

import static net.hibiscus.natures_spirit.registration.NSBlocks.*;
import static net.minecraft.data.models.BlockModelGenerators.*;
import static net.minecraft.data.models.model.TexturedModel.createDefault;

class NSModelGenerator extends FabricModelProvider {

  private static final ModelTemplate TALL_LARGE_CROSS = block("tall_large_cross", TextureSlot.CROSS);
  private static final ModelTemplate TINTED_TALL_LARGE_CROSS = block("tinted_tall_large_cross", TextureSlot.CROSS);
  private static final ModelTemplate LARGE_CROSS = block("large_cross", TextureSlot.CROSS);
  private static final ModelTemplate TINTED_LARGE_CROSS = block("tinted_large_cross", TextureSlot.CROSS);
  private static final ModelTemplate TALL_CROSS = block("tall_cross", TextureSlot.CROSS);
  private static final ModelTemplate FLOWER_POT_TALL_CROSS = block("flower_pot_tall_cross", TextureSlot.PLANT);
  private static final ModelTemplate FLOWER_POT_LARGE_CROSS = block("flower_pot_large_cross", TextureSlot.PLANT);
  private static final ModelTemplate SUCCULENT = block("succulent", TextureSlot.PLANT);
  private static final ModelTemplate POLYPORE = block("polypore", TextureSlot.PLANT);
  private static final ModelTemplate SUCCULENT_WALL = block("succulent_wall", TextureSlot.PLANT);
  private static final ModelTemplate FLOWER_POT_SUCCULENT = block("flower_pot_succulent", TextureSlot.PLANT);
  private static final ModelTemplate FLOWER_POT_TINTED_LARGE_CROSS = block("tinted_flower_pot_large_cross", TextureSlot.PLANT);
  private static final ModelTemplate CROP = block("crop", TextureSlot.CROP);
  private static final ModelTemplate PAPER_LANTERN = block("template_paper_lantern", TextureSlot.TOP, TextureSlot.SIDE);
  private static final ModelTemplate HANGING_PAPER_LANTERN = block("template_hanging_paper_lantern", "_hanging", TextureSlot.TOP, TextureSlot.SIDE);

  private static final ModelTemplate AZOLLA_1 = block("template_azolla_1", "_1", TextureSlot.PLANT);
  private static final ModelTemplate AZOLLA_2 = block("template_azolla_2", "_2", TextureSlot.PLANT);
  private static final ModelTemplate AZOLLA_3 = block("template_azolla_3", "_3", TextureSlot.PLANT);
  private static final ModelTemplate AZOLLA_4 = block("template_azolla_4", "_4", TextureSlot.PLANT);

  public static final ModelTemplate[] OLIVE_BRANCH_STAGES = IntStream.range(0, 4).mapToObj((stage) -> minecraftBlock("cross", "_stage" + stage, TextureSlot.CROSS)).toArray(ModelTemplate[]::new);

  public static TextureMapping paperLantern(Block block) {
    return (new TextureMapping()).put(TextureSlot.SIDE, getId(block)).put(TextureSlot.TOP, getId(block).withSuffix("_top"));
  }


  public static final TexturedModel.Provider TEXTURED_SUCCULENT = createDefault(TextureMapping::plant, SUCCULENT);
  public static final TexturedModel.Provider TEXTURED_POLYPORE = createDefault(TextureMapping::plant, POLYPORE);
  public static final TexturedModel.Provider TEMPLATE_PAPER_LANTERN = createDefault(NSModelGenerator::paperLantern, PAPER_LANTERN);
  public static final TexturedModel.Provider TEMPLATE_HANGING_PAPER_LANTERN = createDefault(NSModelGenerator::paperLantern, HANGING_PAPER_LANTERN);

  public static final TexturedModel.Provider TEXTURED_AZOLLA_1 = createDefault(TextureMapping::plant, AZOLLA_1);
  public static final TexturedModel.Provider TEXTURED_AZOLLA_2 = createDefault(TextureMapping::plant, AZOLLA_2);
  public static final TexturedModel.Provider TEXTURED_AZOLLA_3 = createDefault(TextureMapping::plant, AZOLLA_3);
  public static final TexturedModel.Provider TEXTURED_AZOLLA_4 = createDefault(TextureMapping::plant, AZOLLA_4);



  public NSModelGenerator(FabricDataOutput output) {
    super(output);
  }

  private static ModelTemplate block(String parent, TextureSlot... requiredTextureKeys) {
    return new ModelTemplate(Optional.of(ResourceLocation.fromNamespaceAndPath("natures_spirit", "block/" + parent)), Optional.empty(), requiredTextureKeys);
  }

  private static ModelTemplate block(String parent, String variant, TextureSlot... requiredTextureKeys) {
    return new ModelTemplate(Optional.of(ResourceLocation.fromNamespaceAndPath("natures_spirit", "block/" + parent)), Optional.of(variant), requiredTextureKeys);
  }
  private static ModelTemplate minecraftBlock(String parent, String variant, TextureSlot... requiredTextureKeys) {
    return new ModelTemplate(Optional.of(ResourceLocation.fromNamespaceAndPath("minecraft", "block/" + parent)), Optional.of(variant), requiredTextureKeys);
  }

  public static ResourceLocation getId(Block block) {
    ResourceLocation identifier = BuiltInRegistries.BLOCK.getKey(block);
    return identifier.withPrefix("block/");
  }

  private void createSlab(Block block, Block slab, BlockModelGenerators blockStateModelGenerator) {
    ResourceLocation resourceLocation = ModelLocationUtils.getModelLocation(block);
    TexturedModel texturedModel = TexturedModel.CUBE.get(block);
    ResourceLocation resourceLocation2 = ModelTemplates.SLAB_BOTTOM.create(slab, texturedModel.getMapping(), blockStateModelGenerator.modelOutput);
    ResourceLocation resourceLocation3 = ModelTemplates.SLAB_TOP.create(slab, texturedModel.getMapping(), blockStateModelGenerator.modelOutput);
    blockStateModelGenerator.blockStateOutput.accept(BlockModelGenerators.createSlab(slab, resourceLocation2, resourceLocation3, resourceLocation));
  }

  private void createStairs(Block block, Block stairs, BlockModelGenerators blockStateModelGenerator) {
    TexturedModel texturedModel = TexturedModel.CUBE.get(block);
    ResourceLocation resourceLocation = ModelTemplates.STAIRS_INNER.create(stairs, texturedModel.getMapping(), blockStateModelGenerator.modelOutput);
    ResourceLocation resourceLocation2 = ModelTemplates.STAIRS_STRAIGHT.create(stairs, texturedModel.getMapping(), blockStateModelGenerator.modelOutput);
    ResourceLocation resourceLocation3 = ModelTemplates.STAIRS_OUTER.create(stairs, texturedModel.getMapping(), blockStateModelGenerator.modelOutput);
    blockStateModelGenerator.blockStateOutput.accept(BlockModelGenerators.createStairs(stairs, resourceLocation, resourceLocation2, resourceLocation3));
    blockStateModelGenerator.delegateItemModel(stairs, resourceLocation2);
  }

  public void createWoodDoor(Block doorBlock, BlockModelGenerators blockStateModelGenerator) {
    TextureMapping textureMapping = TextureMapping.door(doorBlock);
    ResourceLocation resourceLocation = ModelTemplates.DOOR_BOTTOM_LEFT.create(doorBlock, textureMapping, blockStateModelGenerator.modelOutput);
    ResourceLocation resourceLocation2 = ModelTemplates.DOOR_BOTTOM_LEFT_OPEN.create(doorBlock, textureMapping, blockStateModelGenerator.modelOutput);
    ResourceLocation resourceLocation3 = ModelTemplates.DOOR_BOTTOM_RIGHT.create(doorBlock, textureMapping, blockStateModelGenerator.modelOutput);
    ResourceLocation resourceLocation4 = ModelTemplates.DOOR_BOTTOM_RIGHT_OPEN.create(doorBlock, textureMapping, blockStateModelGenerator.modelOutput);
    ResourceLocation resourceLocation5 = ModelTemplates.DOOR_TOP_LEFT.create(doorBlock, textureMapping, blockStateModelGenerator.modelOutput);
    ResourceLocation resourceLocation6 = ModelTemplates.DOOR_TOP_LEFT_OPEN.create(doorBlock, textureMapping, blockStateModelGenerator.modelOutput);
    ResourceLocation resourceLocation7 = ModelTemplates.DOOR_TOP_RIGHT.create(doorBlock, textureMapping, blockStateModelGenerator.modelOutput);
    ResourceLocation resourceLocation8 = ModelTemplates.DOOR_TOP_RIGHT_OPEN.create(doorBlock, textureMapping, blockStateModelGenerator.modelOutput);
    blockStateModelGenerator.createSimpleFlatItemModel(doorBlock.asItem());
    blockStateModelGenerator.blockStateOutput.accept(createDoor(doorBlock, resourceLocation, resourceLocation2, resourceLocation3, resourceLocation4, resourceLocation5, resourceLocation6, resourceLocation7, resourceLocation8));
  }

  public final void createOliveBranch(Block block, BlockModelGenerators blockStateModelGenerator) {
    blockStateModelGenerator.createSimpleFlatItemModel(block.asItem());
    blockStateModelGenerator.blockStateOutput.accept(MultiVariantGenerator.multiVariant(block, Variant.variant().with(VariantProperties.MODEL, ModelLocationUtils.getModelLocation(block)))
        .with(blockStateModelGenerator.createColumnWithFacing()).with(PropertyDispatch.property(BlockStateProperties.AGE_3).generate((age) ->
            Variant.variant().with(VariantProperties.MODEL, OLIVE_BRANCH_STAGES[age].create(block, TextureMapping.cross(TextureMapping.getBlockTexture(block, "_stage" + age)), blockStateModelGenerator.modelOutput)))));
  }

  public void createWoodTrapdoor(Block orientableTrapdoorBlock, BlockModelGenerators blockStateModelGenerators) {
    TextureMapping textureMapping = TextureMapping.defaultTexture(orientableTrapdoorBlock);
    ResourceLocation resourceLocation = ModelTemplates.ORIENTABLE_TRAPDOOR_TOP.create(orientableTrapdoorBlock, textureMapping, blockStateModelGenerators.modelOutput);
    ResourceLocation resourceLocation2 = ModelTemplates.ORIENTABLE_TRAPDOOR_BOTTOM.create(orientableTrapdoorBlock, textureMapping, blockStateModelGenerators.modelOutput);
    ResourceLocation resourceLocation3 = ModelTemplates.ORIENTABLE_TRAPDOOR_OPEN.create(orientableTrapdoorBlock, textureMapping, blockStateModelGenerators.modelOutput);
    blockStateModelGenerators.blockStateOutput.accept(createOrientableTrapdoor(orientableTrapdoorBlock, resourceLocation, resourceLocation2, resourceLocation3));
    blockStateModelGenerators.delegateItemModel(orientableTrapdoorBlock, resourceLocation2);
  }

  public void createWoodFenceGate(Block planks, Block fenceGateBlock, BlockModelGenerators blockStateModelGenerator) {
    TexturedModel texturedModel = TexturedModel.CUBE.get(planks);
    ResourceLocation resourceLocation = ModelTemplates.FENCE_GATE_OPEN.create(fenceGateBlock, texturedModel.getMapping(), blockStateModelGenerator.modelOutput);
    ResourceLocation resourceLocation2 = ModelTemplates.FENCE_GATE_CLOSED.create(fenceGateBlock, texturedModel.getMapping(), blockStateModelGenerator.modelOutput);
    ResourceLocation resourceLocation3 = ModelTemplates.FENCE_GATE_WALL_OPEN.create(fenceGateBlock, texturedModel.getMapping(), blockStateModelGenerator.modelOutput);
    ResourceLocation resourceLocation4 = ModelTemplates.FENCE_GATE_WALL_CLOSED.create(fenceGateBlock, texturedModel.getMapping(), blockStateModelGenerator.modelOutput);
    blockStateModelGenerator.blockStateOutput.accept(BlockModelGenerators.createFenceGate(fenceGateBlock, resourceLocation, resourceLocation2, resourceLocation3, resourceLocation4, true));
  }

  public void createWoodFence(Block planks, Block fenceBlock, BlockModelGenerators blockStateModelGenerators) {
    TexturedModel texturedModel = TexturedModel.CUBE.get(planks);
    ResourceLocation resourceLocation = ModelTemplates.FENCE_POST.create(fenceBlock, texturedModel.getMapping(), blockStateModelGenerators.modelOutput);
    ResourceLocation resourceLocation2 = ModelTemplates.FENCE_SIDE.create(fenceBlock, texturedModel.getMapping(), blockStateModelGenerators.modelOutput);
    blockStateModelGenerators.blockStateOutput.accept(BlockModelGenerators.createFence(fenceBlock, resourceLocation, resourceLocation2));
    ResourceLocation resourceLocation3 = ModelTemplates.FENCE_INVENTORY.create(fenceBlock, texturedModel.getMapping(), blockStateModelGenerators.modelOutput);
    blockStateModelGenerators.delegateItemModel(fenceBlock, resourceLocation3);
  }

  public void createWoodPressurePlate(Block planks, Block pressurePlateBlock, BlockModelGenerators blockStateModelGenerator) {
    TexturedModel texturedModel = TexturedModel.CUBE.get(planks);
    ResourceLocation resourceLocation = ModelTemplates.PRESSURE_PLATE_UP.create(pressurePlateBlock, texturedModel.getMapping(), blockStateModelGenerator.modelOutput);
    ResourceLocation resourceLocation2 = ModelTemplates.PRESSURE_PLATE_DOWN.create(pressurePlateBlock, texturedModel.getMapping(), blockStateModelGenerator.modelOutput);
    blockStateModelGenerator.blockStateOutput.accept(BlockModelGenerators.createPressurePlate(pressurePlateBlock, resourceLocation, resourceLocation2));
  }

  public void createWoodSign(Block signBlock, Block wallSignBlock, BlockModelGenerators blockStateModelGenerator) {
    TextureMapping textureMapping = TextureMapping.defaultTexture(signBlock);
    ResourceLocation resourceLocation = ModelTemplates.PARTICLE_ONLY.create(signBlock, textureMapping, blockStateModelGenerator.modelOutput);
    blockStateModelGenerator.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(signBlock, resourceLocation));
    blockStateModelGenerator.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(wallSignBlock, resourceLocation));
    blockStateModelGenerator.createSimpleFlatItemModel(signBlock.asItem());
    blockStateModelGenerator.skipAutoItemBlock(wallSignBlock);
  }

  public void createWall(Block block, Block wallBlock, BlockModelGenerators blockStateModelGenerator) {
    TexturedModel texturedModel = TexturedModel.CUBE.get(block);
    ResourceLocation identifier = ModelTemplates.WALL_POST.create(wallBlock, texturedModel.getMapping(), blockStateModelGenerator.modelOutput);
    ResourceLocation identifier2 = ModelTemplates.WALL_LOW_SIDE.create(wallBlock, texturedModel.getMapping(), blockStateModelGenerator.modelOutput);
    ResourceLocation identifier3 = ModelTemplates.WALL_TALL_SIDE.create(wallBlock, texturedModel.getMapping(), blockStateModelGenerator.modelOutput);
    blockStateModelGenerator.blockStateOutput.accept(BlockModelGenerators.createWall(wallBlock, identifier, identifier2, identifier3));
    ResourceLocation identifier4 = ModelTemplates.WALL_INVENTORY.create(wallBlock, texturedModel.getMapping(), blockStateModelGenerator.modelOutput);
    blockStateModelGenerator.delegateItemModel(wallBlock, identifier4);
  }

  public void createWoodButton(Block planks, Block buttonBlock, BlockModelGenerators blockStateModelGenerators) {
    TexturedModel texturedModel = TexturedModel.CUBE.get(planks);
    ResourceLocation resourceLocation = ModelTemplates.BUTTON.create(buttonBlock, texturedModel.getMapping(), blockStateModelGenerators.modelOutput);
    ResourceLocation resourceLocation2 = ModelTemplates.BUTTON_PRESSED.create(buttonBlock, texturedModel.getMapping(), blockStateModelGenerators.modelOutput);
    blockStateModelGenerators.blockStateOutput.accept(BlockModelGenerators.createButton(buttonBlock, resourceLocation, resourceLocation2));
    ResourceLocation resourceLocation3 = ModelTemplates.BUTTON_INVENTORY.create(buttonBlock, texturedModel.getMapping(), blockStateModelGenerators.modelOutput);
    blockStateModelGenerators.delegateItemModel(buttonBlock, resourceLocation3);
  }

  public void createHangingSign(Block strippedLog, Block hangingSign, Block wallHangingSign, BlockModelGenerators blockStateModelGenerator) {
    TextureMapping textureMap = TextureMapping.particle(strippedLog);
    ResourceLocation identifier = ModelTemplates.PARTICLE_ONLY.create(hangingSign, textureMap, blockStateModelGenerator.modelOutput);
    blockStateModelGenerator.blockStateOutput.accept(createSimpleBlock(hangingSign, identifier));
    blockStateModelGenerator.blockStateOutput.accept(createSimpleBlock(wallHangingSign, identifier));
    blockStateModelGenerator.createSimpleFlatItemModel(hangingSign.asItem());
    blockStateModelGenerator.skipAutoItemBlock(wallHangingSign);
  }

  private void generateWoodBlockStateModels(List<AWoodSet> sets, BlockModelGenerators blockStateModelGenerator) {
    for (AWoodSet woodSet : sets) {
      if (woodSet instanceof JoshuaWoodSet joshuaWoodSet) {
        blockStateModelGenerator.woodProvider(joshuaWoodSet.getBundle().get()).logWithHorizontal(joshuaWoodSet.getBundle().get());
        blockStateModelGenerator.woodProvider(joshuaWoodSet.getStrippedBundle().get()).logWithHorizontal(joshuaWoodSet.getStrippedBundle().get());
        createHangingSign(joshuaWoodSet.getStrippedBundle().get(), woodSet.getHangingSign().get(), woodSet.getHangingWallSign().get(), blockStateModelGenerator);
      } else if (woodSet instanceof BarkWoodSet barkWoodSet) {
        blockStateModelGenerator.woodProvider(barkWoodSet.getLog().get()).logWithHorizontal(barkWoodSet.getLog().get()).wood(barkWoodSet.getWood().get());
        blockStateModelGenerator.woodProvider(barkWoodSet.getStrippedLog().get()).logWithHorizontal(barkWoodSet.getStrippedLog().get()).wood(barkWoodSet.getStrippedWood().get());
        createHangingSign(barkWoodSet.getStrippedLog().get(), woodSet.getHangingSign().get(), woodSet.getHangingWallSign().get(), blockStateModelGenerator);
      } else if (woodSet instanceof ALogWoodSet logWoodSet) {
        blockStateModelGenerator.woodProvider(logWoodSet.getLog().get()).logWithHorizontal(logWoodSet.getLog().get());
        blockStateModelGenerator.woodProvider(logWoodSet.getStrippedLog().get()).logWithHorizontal(logWoodSet.getStrippedLog().get());
        createHangingSign(logWoodSet.getStrippedLog().get(), woodSet.getHangingSign().get(), woodSet.getHangingWallSign().get(), blockStateModelGenerator);
      }
      if (woodSet instanceof Mosaic mosaic) {
        blockStateModelGenerator.createTrivialBlock(mosaic.getMosaic().get(), TexturedModel.CUBE);
        createSlab(mosaic.getMosaic().get(), mosaic.getMosaicSlab().get(), blockStateModelGenerator);
        createStairs(mosaic.getMosaic().get(), mosaic.getMosaicStairs().get(), blockStateModelGenerator);
      }
      blockStateModelGenerator.createTrivialBlock(woodSet.getPlanks().get(), TexturedModel.CUBE);
      createSlab(woodSet.getPlanks().get(), woodSet.getSlab().get(), blockStateModelGenerator);
      createStairs(woodSet.getPlanks().get(), woodSet.getStairs().get(), blockStateModelGenerator);
      createWoodDoor(woodSet.getDoor().get(), blockStateModelGenerator);
      createWoodTrapdoor(woodSet.getTrapDoor().get(), blockStateModelGenerator);
      createWoodFenceGate(woodSet.getPlanks().get(), woodSet.getFenceGate().get(), blockStateModelGenerator);
      createWoodFence(woodSet.getPlanks().get(), woodSet.getFence().get(), blockStateModelGenerator);
      createWoodButton(woodSet.getPlanks().get(), woodSet.getButton().get(), blockStateModelGenerator);
      createWoodPressurePlate(woodSet.getPlanks().get(), woodSet.getPressurePlate().get(), blockStateModelGenerator);
      createWoodSign(woodSet.getSign().get(), woodSet.getWallSign().get(), blockStateModelGenerator);
    }
  }

  private void generateFlowerSetBlockStateModels(List<FlowerSet> flowers, BlockModelGenerators blockStateModelGenerator) {
    for (FlowerSet flowerSet : flowers) {
      if (Objects.equals(flowerSet.getName(), "protea")) {
        continue;
      }
      if (flowerSet.getPreset() == FlowerSet.FlowerPreset.SMALL) {
        generateFlowerBlockStateModels(flowerSet.getFlowerBlock().get(), flowerSet.getPottedFlowerBlock().get(), blockStateModelGenerator);
      }
      if (flowerSet.getPreset() == FlowerSet.FlowerPreset.MID_SMALL) {
        generatePottedAnemone(flowerSet.getFlowerBlock().get(), flowerSet.getPottedFlowerBlock().get(), blockStateModelGenerator);
      }
      if (flowerSet.getPreset() == FlowerSet.FlowerPreset.TALL) {
        blockStateModelGenerator.createDoublePlant(flowerSet.getFlowerBlock().get(), TintState.NOT_TINTED);
      }
      if (flowerSet.getPreset() == FlowerSet.FlowerPreset.BIG_TALL) {
        generateTallLargeFlower(flowerSet.getFlowerBlock().get(), blockStateModelGenerator);
      }
      if (flowerSet.getPreset() == FlowerSet.FlowerPreset.BIG_SMALL) {
        generateLargeFlower(flowerSet.getFlowerBlock().get(), flowerSet.getPottedFlowerBlock().get(), blockStateModelGenerator);
      }
    }
  }

  private void generateStoneBlockStateModels(List<StoneSet> stones, BlockModelGenerators blockStateModelGenerator) {
    for (StoneSet stoneSet : stones) {
      if (stoneSet.hasTiles()) {
        createWall(stoneSet.getTiles().get(), stoneSet.getTilesWall().get(), blockStateModelGenerator);
        createSlab(stoneSet.getTiles().get(), stoneSet.getTilesSlab().get(), blockStateModelGenerator);
        createStairs(stoneSet.getTiles().get(), stoneSet.getTilesStairs().get(), blockStateModelGenerator);
        blockStateModelGenerator.createTrivialCube(stoneSet.getTiles().get());
        if (stoneSet.hasCracked()) {
          blockStateModelGenerator.createTrivialCube(stoneSet.getCrackedTiles().get());
        }
      }
      if (stoneSet.hasCobbled()) {
        createWall(stoneSet.getCobbled().get(), stoneSet.getCobbledWall().get(), blockStateModelGenerator);
        createSlab(stoneSet.getCobbled().get(), stoneSet.getCobbledSlab().get(), blockStateModelGenerator);
        createStairs(stoneSet.getCobbled().get(), stoneSet.getCobbledStairs().get(), blockStateModelGenerator);
        blockStateModelGenerator.createTrivialCube(stoneSet.getCobbled().get());
        if (stoneSet.hasMossy()) {
          createWall(stoneSet.getMossyCobbled().get(), stoneSet.getMossyCobbledWall().get(), blockStateModelGenerator);
          createSlab(stoneSet.getMossyCobbled().get(), stoneSet.getMossyCobbledSlab().get(), blockStateModelGenerator);
          createStairs(stoneSet.getMossyCobbled().get(), stoneSet.getMossyCobbledStairs().get(), blockStateModelGenerator);
          blockStateModelGenerator.createTrivialCube(stoneSet.getMossyCobbled().get());
        }
      }
      if (stoneSet.hasMossy()) {
        createWall(stoneSet.getMossyBricks().get(), stoneSet.getMossyBricksWall().get(), blockStateModelGenerator);
        createSlab(stoneSet.getMossyBricks().get(), stoneSet.getMossyBricksSlab().get(), blockStateModelGenerator);
        createStairs(stoneSet.getMossyBricks().get(), stoneSet.getMossyBricksStairs().get(), blockStateModelGenerator);
        blockStateModelGenerator.createTrivialCube(stoneSet.getMossyBricks().get());
      }
      if (stoneSet.hasCracked()) {
        blockStateModelGenerator.createTrivialCube(stoneSet.getCrackedBricks().get());
      }
      createWall(stoneSet.getBricks().get(), stoneSet.getBricksWall().get(), blockStateModelGenerator);
      createSlab(stoneSet.getBricks().get(), stoneSet.getBricksSlab().get(), blockStateModelGenerator);
      createStairs(stoneSet.getBricks().get(), stoneSet.getBricksStairs().get(), blockStateModelGenerator);
      blockStateModelGenerator.createTrivialCube(stoneSet.getBricks().get());

      createWall(stoneSet.getPolished().get(), stoneSet.getPolishedWall().get(), blockStateModelGenerator);
      createSlab(stoneSet.getPolished().get(), stoneSet.getPolishedSlab().get(), blockStateModelGenerator);
      createStairs(stoneSet.getPolished().get(), stoneSet.getPolishedStairs().get(), blockStateModelGenerator);
      blockStateModelGenerator.createTrivialCube(stoneSet.getPolished().get());

      createSlab(stoneSet.getBase().get(), stoneSet.getBaseSlab().get(), blockStateModelGenerator);
      createStairs(stoneSet.getBase().get(), stoneSet.getBaseStairs().get(), blockStateModelGenerator);
      if (stoneSet.isRotatable()) {
        blockStateModelGenerator.woodProvider(stoneSet.getBase().get()).logWithHorizontal(stoneSet.getBase().get());
      } else {
        blockStateModelGenerator.createTrivialCube(stoneSet.getBase().get());
      }

      blockStateModelGenerator.createTrivialCube(stoneSet.getChiseled().get());
    }
  }

  private void generateTreeBlockStateModels(List<TreeSet> sets, BlockModelGenerators blockStateModelGenerator) {
    for (TreeSet treeSet: sets) {
      if (!treeSet.getName().equals("coconut") && !treeSet.getName().equals("joshua")) {
        blockStateModelGenerator.createTrivialBlock(treeSet.getLeaves().get(), TexturedModel.LEAVES);
      }
      if (treeSet instanceof VinesTreeSet vinesTreeSet) {
        generateVineBlockStateModels(vinesTreeSet.getVines().get(), vinesTreeSet.getVinesPlant().get(), blockStateModelGenerator);
        if (vinesTreeSet instanceof WisteriaTreeSet wisteriaTreeSet) {
          blockStateModelGenerator.createTrivialBlock(wisteriaTreeSet.getPartLeaves().get(), TexturedModel.LEAVES);
        }
      }
      if (treeSet instanceof FrostyTreeSet frostyTreeSet) {
        blockStateModelGenerator.createTrivialBlock(frostyTreeSet.getFrostyLeaves().get(), TexturedModel.LEAVES);
      }

      if (treeSet.getName().equals("redwood")) {
        generatePottedAnemone(treeSet.getSapling().get(), treeSet.getSapling().getPottedBlock().get(), blockStateModelGenerator);
      } else
      if (!treeSet.getName().equals("coconut")) {
        blockStateModelGenerator.createPlant(treeSet.getSapling().get(), treeSet.getSapling().getPottedBlock().get(), TintState.NOT_TINTED);
      }
    }
    blockStateModelGenerator.createTrivialBlock(YELLOW_ASPEN_LEAVES.get(), TexturedModel.LEAVES);
    blockStateModelGenerator.createTrivialBlock(WISTERIA_LEAVES.get(), TexturedModel.LEAVES);
  }

  public final void registerTallCrossBlockState(Block block, TextureMapping crossTexture, BlockModelGenerators blockStateModelGenerators) {
    ResourceLocation identifier = TALL_CROSS.create(block, crossTexture, blockStateModelGenerators.modelOutput);
    blockStateModelGenerators.blockStateOutput.accept(createSimpleBlock(block, identifier));
  }

  public final void registerPaperLantern(Block lantern, BlockModelGenerators blockStateModelGenerator) {
    ResourceLocation identifier = TEMPLATE_PAPER_LANTERN.create(lantern, blockStateModelGenerator.modelOutput);
    ResourceLocation identifier2 = TEMPLATE_HANGING_PAPER_LANTERN.create(lantern, blockStateModelGenerator.modelOutput);
    blockStateModelGenerator.createSimpleFlatItemModel(lantern.asItem());
    blockStateModelGenerator.blockStateOutput.accept(MultiVariantGenerator.multiVariant(lantern).with(createBooleanModelDispatch(BlockStateProperties.HANGING, identifier2, identifier)));
  }

  public final void registerVineBlockState(Block block, TextureMapping crossTexture, BlockModelGenerators blockStateModelGenerators) {
    ResourceLocation identifier = CROP.create(block, crossTexture, blockStateModelGenerators.modelOutput);
    blockStateModelGenerators.blockStateOutput.accept(createSimpleBlock(block, identifier));
  }

  public final void registerTallLargeBlockState(Block block, TextureMapping crossTexture, BlockModelGenerators blockStateModelGenerators) {
    ResourceLocation identifier = TALL_LARGE_CROSS.create(block, crossTexture, blockStateModelGenerators.modelOutput);
    blockStateModelGenerators.blockStateOutput.accept(createSimpleBlock(block, identifier));
  }

  public final void registerTintedTallLargeBlockState(Block block, TextureMapping crossTexture, BlockModelGenerators blockStateModelGenerators) {
    ResourceLocation identifier = TINTED_TALL_LARGE_CROSS.create(block, crossTexture, blockStateModelGenerators.modelOutput);
    blockStateModelGenerators.blockStateOutput.accept(createSimpleBlock(block, identifier));
  }

  public final void registerSpecificFlowerItemModel(Block block, BlockModelGenerators blockStateModelGenerators) {
    Item item = block.asItem();
    ModelTemplates.FLAT_ITEM.create(ModelLocationUtils.getModelLocation(item), TextureMapping.layer0(item), blockStateModelGenerators.modelOutput);
  }

  private void generateFlowerBlockStateModels(Block block, Block block2, BlockModelGenerators blockStateModelGenerator) {
    blockStateModelGenerator.createPlant(block, block2, TintState.NOT_TINTED);
  }

  private void generateTintedFlowerBlockStateModels(Block block, Block block2, BlockModelGenerators blockStateModelGenerator) {
    blockStateModelGenerator.createPlant(block, block2, TintState.TINTED);
  }

  private void generatePottedAnemone(Block block, Block flowerPot, BlockModelGenerators blockStateModelGenerators) {
    registerSpecificFlowerItemModel(block, blockStateModelGenerators);
    TextureMapping textureMap1 = TextureMapping.cross(block);
    registerTallCrossBlockState(block, textureMap1, blockStateModelGenerators);
    TextureMapping textureMap = TextureMapping.plant(block);
    ResourceLocation identifier = FLOWER_POT_TALL_CROSS.create(flowerPot, textureMap, blockStateModelGenerators.modelOutput);
    blockStateModelGenerators.blockStateOutput.accept(createSimpleBlock(flowerPot, identifier));
  }

  public final void generateVineBlockStateModels(Block plant, Block plantStem, BlockModelGenerators blockStateModelGenerators) {
    TextureMapping textureMap1 = TextureMapping.crop(getId(plant));
    this.registerVineBlockState(plant, textureMap1, blockStateModelGenerators);
    TextureMapping textureMap2 = TextureMapping.crop(getId(plantStem));
    this.registerVineBlockState(plantStem, textureMap2, blockStateModelGenerators);
    blockStateModelGenerators.createSimpleFlatItemModel(plant, "_plant");
  }

  public final void generateTallLargeFlower(Block doubleBlock, BlockModelGenerators blockStateModelGenerators) {
    registerSpecificFlowerItemModel(doubleBlock, blockStateModelGenerators);
    ResourceLocation identifier = blockStateModelGenerators.createSuffixedVariant(doubleBlock, "_top", LARGE_CROSS, TextureMapping::cross);
    ResourceLocation identifier2 = blockStateModelGenerators.createSuffixedVariant(doubleBlock, "_bottom", LARGE_CROSS, TextureMapping::cross);
    blockStateModelGenerators.createDoubleBlock(doubleBlock, identifier, identifier2);
  }

  public final void generateTintedTallLargeFlower(Block doubleBlock, BlockModelGenerators blockStateModelGenerators) {
    registerSpecificFlowerItemModel(doubleBlock, blockStateModelGenerators);
    ResourceLocation identifier = blockStateModelGenerators.createSuffixedVariant(doubleBlock, "_top", TINTED_LARGE_CROSS, TextureMapping::cross);
    ResourceLocation identifier2 = blockStateModelGenerators.createSuffixedVariant(doubleBlock, "_bottom", TINTED_LARGE_CROSS, TextureMapping::cross);
    blockStateModelGenerators.createDoubleBlock(doubleBlock, identifier, identifier2);
  }

  public final void generateLargeFlower(Block block, Block flowerPot, BlockModelGenerators blockStateModelGenerators) {
    registerSpecificFlowerItemModel(block, blockStateModelGenerators);
    registerTallLargeBlockState(block, TextureMapping.cross(block), blockStateModelGenerators);
    TextureMapping textureMap = TextureMapping.plant(block);
    ResourceLocation identifier = FLOWER_POT_LARGE_CROSS.create(flowerPot, textureMap, blockStateModelGenerators.modelOutput);
    blockStateModelGenerators.blockStateOutput.accept(createSimpleBlock(flowerPot, identifier));
  }

  public final void generateSucculent(PottedBlockHolder<SucculentBlock> block, Block wall, BlockModelGenerators blockStateModelGenerators) {
    TexturedModel texturedModel = TEXTURED_SUCCULENT.get(block.get());
    TextureMapping textureMap = TextureMapping.plant(block.get());
    ResourceLocation identifier = texturedModel.create(block.get(), blockStateModelGenerators.modelOutput);
    blockStateModelGenerators.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(block.get(), identifier));
    ResourceLocation identifier2 = SUCCULENT_WALL.create(wall, texturedModel.getMapping(), blockStateModelGenerators.modelOutput);
    blockStateModelGenerators.blockStateOutput.accept(MultiVariantGenerator.multiVariant(wall, Variant.variant().with(VariantProperties.MODEL, identifier2)).with(BlockModelGenerators.createHorizontalFacingDispatch()));
    blockStateModelGenerators.createSimpleFlatItemModel(block.get());
    ResourceLocation identifier3 = FLOWER_POT_SUCCULENT.create(block.getPottedBlock().get(), textureMap, blockStateModelGenerators.modelOutput);
    blockStateModelGenerators.blockStateOutput.accept(createSimpleBlock(block.getPottedBlock().get(), identifier3));
  }

  public final void generatePolypore(Block wall, BlockModelGenerators blockStateModelGenerators) {
    ResourceLocation identifier2 = TEXTURED_POLYPORE.create(wall, blockStateModelGenerators.modelOutput);
    blockStateModelGenerators.blockStateOutput.accept(MultiVariantGenerator.multiVariant(wall, Variant.variant().with(VariantProperties.MODEL, identifier2))
        .with(BlockModelGenerators.createHorizontalFacingDispatch()));
    blockStateModelGenerators.createSimpleFlatItemModel(wall);
  }

  public final void generateTintedLargeFlower(Block block, Block flowerPot, BlockModelGenerators blockStateModelGenerators) {
    registerSpecificFlowerItemModel(block, blockStateModelGenerators);
    registerTintedTallLargeBlockState(block, TextureMapping.cross(block), blockStateModelGenerators);
    TextureMapping textureMap = TextureMapping.plant(block);
    ResourceLocation identifier = FLOWER_POT_TINTED_LARGE_CROSS.create(flowerPot, textureMap, blockStateModelGenerators.modelOutput);
    blockStateModelGenerators.blockStateOutput.accept(createSimpleBlock(flowerPot, identifier));
  }

  public final void generateTintedLargeFlower(Block block, BlockModelGenerators blockStateModelGenerators) {
    registerSpecificFlowerItemModel(block, blockStateModelGenerators);
    registerTintedTallLargeBlockState(block, TextureMapping.cross(block), blockStateModelGenerators);
  }

  public final void generateLargeFlower(Block block, BlockModelGenerators blockStateModelGenerators) {
    registerSpecificFlowerItemModel(block, blockStateModelGenerators);
    registerTallLargeBlockState(block, TextureMapping.cross(block), blockStateModelGenerators);
  }

  public final void registerCropWithoutItem(Block crop, Property<Integer> ageProperty, BlockModelGenerators blockStateModelGenerator, int... ageTextureIndices) {
    if (ageProperty.getPossibleValues().size() != ageTextureIndices.length) {
      throw new IllegalArgumentException();
    } else {
      Int2ObjectMap<ResourceLocation> int2ObjectMap = new Int2ObjectOpenHashMap();
      PropertyDispatch blockStateVariantMap = PropertyDispatch.property(ageProperty).generate((integer) -> {
        int i = ageTextureIndices[integer];
        ResourceLocation identifier = int2ObjectMap.computeIfAbsent(i, (j) -> blockStateModelGenerator.createSuffixedVariant(crop, "_stage" + i, ModelTemplates.CROP, TextureMapping::crop));
        return Variant.variant().with(VariantProperties.MODEL, identifier);
      });
      blockStateModelGenerator.blockStateOutput.accept(MultiVariantGenerator.multiVariant(crop).with(blockStateVariantMap));
    }
  }

  public final void registerMushroomBlock(Block mushroomBlock, BlockModelGenerators blockStateModelGenerator) {
    ResourceLocation identifier = ModelTemplates.SINGLE_FACE.create(mushroomBlock, TextureMapping.defaultTexture(mushroomBlock), blockStateModelGenerator.modelOutput);
    ResourceLocation identifier2 = ModelLocationUtils.decorateBlockModelLocation("mushroom_block_inside");
    blockStateModelGenerator.blockStateOutput.accept(MultiPartGenerator
        .multiPart(mushroomBlock)
        .with(Condition.condition().term(BlockStateProperties.NORTH, true), Variant.variant().with(VariantProperties.MODEL, identifier))
        .with(Condition.condition().term(BlockStateProperties.EAST, true), Variant
            .variant()
            .with(VariantProperties.MODEL, identifier)
            .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90)
            .with(VariantProperties.UV_LOCK, true))
        .with(Condition.condition().term(BlockStateProperties.SOUTH, true), Variant
            .variant()
            .with(VariantProperties.MODEL, identifier)
            .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180)
            .with(VariantProperties.UV_LOCK, true))
        .with(Condition.condition().term(BlockStateProperties.WEST, true), Variant
            .variant()
            .with(VariantProperties.MODEL, identifier)
            .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270)
            .with(VariantProperties.UV_LOCK, true))
        .with(Condition.condition().term(BlockStateProperties.UP, true), Variant
            .variant()
            .with(VariantProperties.MODEL, identifier)
            .with(VariantProperties.X_ROT, VariantProperties.Rotation.R270)
            .with(VariantProperties.UV_LOCK, true))
        .with(Condition.condition().term(BlockStateProperties.DOWN, true), Variant
            .variant()
            .with(VariantProperties.MODEL, identifier)
            .with(VariantProperties.X_ROT, VariantProperties.Rotation.R90)
            .with(VariantProperties.UV_LOCK, true))
        .with(Condition.condition().term(BlockStateProperties.NORTH, false), Variant.variant().with(VariantProperties.MODEL, identifier2))
        .with(Condition.condition().term(BlockStateProperties.EAST, false), Variant
            .variant()
            .with(VariantProperties.MODEL, identifier2)
            .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90)
            .with(VariantProperties.UV_LOCK, false))
        .with(Condition.condition().term(BlockStateProperties.SOUTH, false), Variant
            .variant()
            .with(VariantProperties.MODEL, identifier2)
            .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180)
            .with(VariantProperties.UV_LOCK, false))
        .with(Condition.condition().term(BlockStateProperties.WEST, false), Variant
            .variant()
            .with(VariantProperties.MODEL, identifier2)
            .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270)
            .with(VariantProperties.UV_LOCK, false))
        .with(Condition.condition().term(BlockStateProperties.UP, false), Variant
            .variant()
            .with(VariantProperties.MODEL, identifier2)
            .with(VariantProperties.X_ROT, VariantProperties.Rotation.R270)
            .with(VariantProperties.UV_LOCK, false))
        .with(Condition.condition().term(BlockStateProperties.DOWN, false), Variant
            .variant()
            .with(VariantProperties.MODEL, identifier2)
            .with(VariantProperties.X_ROT, VariantProperties.Rotation.R90)
            .with(VariantProperties.UV_LOCK, false)));
    blockStateModelGenerator.delegateItemModel(mushroomBlock, TexturedModel.CUBE.createWithSuffix(mushroomBlock, "_inventory", blockStateModelGenerator.modelOutput));
  }

  private void registerCheese(BlockModelGenerators blockStateModelGenerator) {
    blockStateModelGenerator.blockStateOutput.accept(MultiVariantGenerator.multiVariant(CHEESE_BLOCK.get()).with(
        PropertyDispatch.property(BlockStateProperties.BITES).select(0, Variant.variant().with(VariantProperties.MODEL, ModelLocationUtils.getModelLocation(CHEESE_BLOCK.get())))
            .select(1, Variant.variant().with(VariantProperties.MODEL, ModelLocationUtils.getModelLocation(CHEESE_BLOCK.get(), "_slice1")))
            .select(2, Variant.variant().with(VariantProperties.MODEL, ModelLocationUtils.getModelLocation(CHEESE_BLOCK.get(), "_slice2")))
            .select(3, Variant.variant().with(VariantProperties.MODEL, ModelLocationUtils.getModelLocation(CHEESE_BLOCK.get(), "_slice3")))
            .select(4, Variant.variant().with(VariantProperties.MODEL, ModelLocationUtils.getModelLocation(CHEESE_BLOCK.get(), "_slice4")))
            .select(5, Variant.variant().with(VariantProperties.MODEL, ModelLocationUtils.getModelLocation(CHEESE_BLOCK.get(), "_slice5")))
            .select(6, Variant.variant().with(VariantProperties.MODEL, ModelLocationUtils.getModelLocation(CHEESE_BLOCK.get(), "_slice6")))));
    blockStateModelGenerator.skipAutoItemBlock(CHEESE_BLOCK.get());
    blockStateModelGenerator.blockStateOutput.accept(createSimpleBlock(CHEESE_CAULDRON.get(),
        ModelTemplates.CAULDRON_FULL.create(CHEESE_CAULDRON.get(), TextureMapping.cauldron(TextureMapping.getBlockTexture(CHEESE_BLOCK.get()).withSuffix("_top")), blockStateModelGenerator.modelOutput)));
    blockStateModelGenerator.skipAutoItemBlock(CHEESE_CAULDRON.get());
  }

  public final void registerPaperPanels(Block block, Block paperPanel, BlockModelGenerators blockStateModelGenerator) {
    TextureMapping textureMap = TextureMapping.pane(block, paperPanel);
    ResourceLocation identifier = ModelTemplates.STAINED_GLASS_PANE_POST.create(paperPanel, textureMap, blockStateModelGenerator.modelOutput);
    ResourceLocation identifier2 = ModelTemplates.STAINED_GLASS_PANE_SIDE.create(paperPanel, textureMap, blockStateModelGenerator.modelOutput);
    ResourceLocation identifier3 = ModelTemplates.STAINED_GLASS_PANE_SIDE_ALT.create(paperPanel, textureMap, blockStateModelGenerator.modelOutput);
    ResourceLocation identifier4 = ModelTemplates.STAINED_GLASS_PANE_NOSIDE.create(paperPanel, textureMap, blockStateModelGenerator.modelOutput);
    ResourceLocation identifier5 = ModelTemplates.STAINED_GLASS_PANE_NOSIDE_ALT.create(paperPanel, textureMap, blockStateModelGenerator.modelOutput);
    Item item = paperPanel.asItem();
    ModelTemplates.FLAT_ITEM.create(ModelLocationUtils.getModelLocation(item), TextureMapping.layer0(block), blockStateModelGenerator.modelOutput);
    blockStateModelGenerator.blockStateOutput.accept(MultiPartGenerator.multiPart(paperPanel).with(Variant.variant().with(VariantProperties.MODEL, identifier))
        .with(Condition.condition().term(BlockStateProperties.NORTH, true), Variant.variant().with(VariantProperties.MODEL, identifier2))
        .with(Condition.condition().term(BlockStateProperties.EAST, true), Variant.variant().with(VariantProperties.MODEL, identifier2).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
        .with(Condition.condition().term(BlockStateProperties.SOUTH, true), Variant.variant().with(VariantProperties.MODEL, identifier3))
        .with(Condition.condition().term(BlockStateProperties.WEST, true), Variant.variant().with(VariantProperties.MODEL, identifier3).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
        .with(Condition.condition().term(BlockStateProperties.NORTH, false), Variant.variant().with(VariantProperties.MODEL, identifier4))
        .with(Condition.condition().term(BlockStateProperties.EAST, false), Variant.variant().with(VariantProperties.MODEL, identifier5))
        .with(Condition.condition().term(BlockStateProperties.SOUTH, false), Variant.variant().with(VariantProperties.MODEL, identifier5).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
        .with(Condition.condition().term(BlockStateProperties.WEST, false), Variant.variant().with(VariantProperties.MODEL, identifier4).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270)));
  }

  public final void registerNorthDefaultHorizontalFacing(TexturedModel.Provider modelFactory, Block block, BlockModelGenerators blockStateModelGenerator) {
    ResourceLocation identifier = modelFactory.create(block, blockStateModelGenerator.modelOutput);
    blockStateModelGenerator.blockStateOutput.accept(
        MultiVariantGenerator.multiVariant(block, Variant.variant().with(VariantProperties.MODEL, identifier)).with(createHorizontalFacingDispatch()));
  }

  public final void registerAzolla(Item item, Block flowerbed, BlockModelGenerators blockStateModelGenerator) {
    blockStateModelGenerator.createSimpleFlatItemModel(item);
    ResourceLocation identifier = TEXTURED_AZOLLA_1.create(flowerbed, blockStateModelGenerator.modelOutput);
    ResourceLocation identifier2 = TEXTURED_AZOLLA_2.create(flowerbed, blockStateModelGenerator.modelOutput);
    ResourceLocation identifier3 = TEXTURED_AZOLLA_3.create(flowerbed, blockStateModelGenerator.modelOutput);
    ResourceLocation identifier4 = TEXTURED_AZOLLA_4.create(flowerbed, blockStateModelGenerator.modelOutput);
    blockStateModelGenerator.blockStateOutput.accept(MultiPartGenerator.multiPart(flowerbed)
        .with(Condition.condition().term(BlockStateProperties.FLOWER_AMOUNT, 1, new Integer[]{2, 3, 4}).term(BlockStateProperties.HORIZONTAL_FACING, Direction.NORTH),
            Variant.variant().with(VariantProperties.MODEL, identifier))
        .with(Condition.condition().term(BlockStateProperties.FLOWER_AMOUNT, 1, new Integer[]{2, 3, 4}).term(BlockStateProperties.HORIZONTAL_FACING, Direction.EAST),
            Variant.variant().with(VariantProperties.MODEL, identifier).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
        .with(Condition.condition().term(BlockStateProperties.FLOWER_AMOUNT, 1, new Integer[]{2, 3, 4}).term(BlockStateProperties.HORIZONTAL_FACING, Direction.SOUTH),
            Variant.variant().with(VariantProperties.MODEL, identifier).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
        .with(Condition.condition().term(BlockStateProperties.FLOWER_AMOUNT, 1, new Integer[]{2, 3, 4}).term(BlockStateProperties.HORIZONTAL_FACING, Direction.WEST),
            Variant.variant().with(VariantProperties.MODEL, identifier).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
        .with(Condition.condition().term(BlockStateProperties.FLOWER_AMOUNT, 2, new Integer[]{3, 4}).term(BlockStateProperties.HORIZONTAL_FACING, Direction.NORTH),
            Variant.variant().with(VariantProperties.MODEL, identifier2))
        .with(Condition.condition().term(BlockStateProperties.FLOWER_AMOUNT, 2, new Integer[]{3, 4}).term(BlockStateProperties.HORIZONTAL_FACING, Direction.EAST),
            Variant.variant().with(VariantProperties.MODEL, identifier2).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
        .with(Condition.condition().term(BlockStateProperties.FLOWER_AMOUNT, 2, new Integer[]{3, 4}).term(BlockStateProperties.HORIZONTAL_FACING, Direction.SOUTH),
            Variant.variant().with(VariantProperties.MODEL, identifier2).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
        .with(Condition.condition().term(BlockStateProperties.FLOWER_AMOUNT, 2, new Integer[]{3, 4}).term(BlockStateProperties.HORIZONTAL_FACING, Direction.WEST),
            Variant.variant().with(VariantProperties.MODEL, identifier2).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
        .with(Condition.condition().term(BlockStateProperties.FLOWER_AMOUNT, 3, new Integer[]{4}).term(BlockStateProperties.HORIZONTAL_FACING, Direction.NORTH),
            Variant.variant().with(VariantProperties.MODEL, identifier3))
        .with(Condition.condition().term(BlockStateProperties.FLOWER_AMOUNT, 3, new Integer[]{4}).term(BlockStateProperties.HORIZONTAL_FACING, Direction.EAST),
            Variant.variant().with(VariantProperties.MODEL, identifier3).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
        .with(Condition.condition().term(BlockStateProperties.FLOWER_AMOUNT, 3, new Integer[]{4}).term(BlockStateProperties.HORIZONTAL_FACING, Direction.SOUTH),
            Variant.variant().with(VariantProperties.MODEL, identifier3).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
        .with(Condition.condition().term(BlockStateProperties.FLOWER_AMOUNT, 3, new Integer[]{4}).term(BlockStateProperties.HORIZONTAL_FACING, Direction.WEST),
            Variant.variant().with(VariantProperties.MODEL, identifier3).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
        .with(Condition.condition().term(BlockStateProperties.FLOWER_AMOUNT, 4).term(BlockStateProperties.HORIZONTAL_FACING, Direction.NORTH), Variant.variant().with(VariantProperties.MODEL, identifier4))
        .with(Condition.condition().term(BlockStateProperties.FLOWER_AMOUNT, 4).term(BlockStateProperties.HORIZONTAL_FACING, Direction.EAST),
            Variant.variant().with(VariantProperties.MODEL, identifier4).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
        .with(Condition.condition().term(BlockStateProperties.FLOWER_AMOUNT, 4).term(BlockStateProperties.HORIZONTAL_FACING, Direction.SOUTH),
            Variant.variant().with(VariantProperties.MODEL, identifier4).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
        .with(Condition.condition().term(BlockStateProperties.FLOWER_AMOUNT, 4).term(BlockStateProperties.HORIZONTAL_FACING, Direction.WEST),
            Variant.variant().with(VariantProperties.MODEL, identifier4).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270)));
  }

  @Override
  public void generateBlockStateModels(BlockModelGenerators blockStateModelGenerator) {
    generateWoodBlockStateModels(getWoodSets(), blockStateModelGenerator);
    generateFlowerSetBlockStateModels(getFlowerSets(), blockStateModelGenerator);
    generateStoneBlockStateModels(getStoneSets(), blockStateModelGenerator);
    generateTreeBlockStateModels(getTreeSets(), blockStateModelGenerator);

    createOliveBranch(NSBlocks.OLIVE_BRANCH.get(), blockStateModelGenerator);

    blockStateModelGenerator.createAmethystCluster(CALCITE_CLUSTER.get());
    blockStateModelGenerator.createAmethystCluster(SMALL_CALCITE_BUD.get());
    blockStateModelGenerator.createAmethystCluster(LARGE_CALCITE_BUD.get());

    registerCheese(blockStateModelGenerator);

    registerMushroomBlock(SHIITAKE_MUSHROOM_BLOCK.get(), blockStateModelGenerator);
    generatePolypore(GRAY_POLYPORE.get(), blockStateModelGenerator);
    registerMushroomBlock(GRAY_POLYPORE_BLOCK.get(), blockStateModelGenerator);
    registerCropWithoutItem(DESERT_TURNIP_STEM.get(), DesertTurnipStemBlock.AGE, blockStateModelGenerator, 0, 1, 2, 3, 4, 5, 6, 7);
    generateTallLargeFlower(TALL_SCORCHED_GRASS.get(), blockStateModelGenerator);
    generateTallLargeFlower(TALL_BEACH_GRASS.get(), blockStateModelGenerator);
    generateTallLargeFlower(TALL_FRIGID_GRASS.get(), blockStateModelGenerator);
    generateTintedTallLargeFlower(LARGE_LUSH_FERN.get(), blockStateModelGenerator);
    generateTallLargeFlower(TALL_SEDGE_GRASS.get(), blockStateModelGenerator);
    generateTallLargeFlower(TALL_OAT_GRASS.get(), blockStateModelGenerator);
    generateTallLargeFlower(TALL_MELIC_GRASS.get(), blockStateModelGenerator);

    generateFlowerBlockStateModels(FLAXEN_FERN.get(), FLAXEN_FERN.getPottedBlock().get(), blockStateModelGenerator);
    generateFlowerBlockStateModels(SHIITAKE_MUSHROOM.get(), SHIITAKE_MUSHROOM.getPottedBlock().get(), blockStateModelGenerator);
    generateLargeFlower(SCORCHED_GRASS.get(), SCORCHED_GRASS.getPottedBlock().get(), blockStateModelGenerator);
    generateLargeFlower(RED_BEARBERRIES.get(), RED_BEARBERRIES.getPottedBlock().get(), blockStateModelGenerator);
    generateLargeFlower(PURPLE_BEARBERRIES.get(), PURPLE_BEARBERRIES.getPottedBlock().get(), blockStateModelGenerator);
    generateTintedLargeFlower(GREEN_BEARBERRIES.get(), GREEN_BEARBERRIES.getPottedBlock().get(), blockStateModelGenerator);
    generateLargeFlower(BEACH_GRASS.get(), BEACH_GRASS.getPottedBlock().get(), blockStateModelGenerator);
    generateLargeFlower(SEDGE_GRASS.get(), SEDGE_GRASS.getPottedBlock().get(), blockStateModelGenerator);
    generateLargeFlower(OAT_GRASS.get(), OAT_GRASS.getPottedBlock().get(), blockStateModelGenerator);
    generateLargeFlower(FRIGID_GRASS.get(), FRIGID_GRASS.getPottedBlock().get(), blockStateModelGenerator);
    generateTintedLargeFlower(LUSH_FERN.get(), LUSH_FERN.getPottedBlock().get(), blockStateModelGenerator);
    generateTintedLargeFlower(MELIC_GRASS.get(), MELIC_GRASS.getPottedBlock().get(), blockStateModelGenerator);

    generateTintedLargeFlower(GREEN_BITTER_SPROUTS.get(), blockStateModelGenerator);
    generateLargeFlower(RED_BITTER_SPROUTS.get(), blockStateModelGenerator);
    generateLargeFlower(PURPLE_BITTER_SPROUTS.get(), blockStateModelGenerator);

//    generateVineBlockStateModels(NSBlocks.BLUE_WISTERIA_TREE_SET.getVines().get(), NSBlocks.BLUE_WISTERIA_TREE_SET.getVinesPlant().get(), blockStateModelGenerator);
//    generateVineBlockStateModels(NSBlocks.WHITE_WISTERIA_TREE_SET.getVines().get(), NSBlocks.WHITE_WISTERIA_TREE_SET.getVinesPlant().get(), blockStateModelGenerator);
//    generateVineBlockStateModels(NSBlocks.PURPLE_WISTERIA_TREE_SET.getVines().get(), NSBlocks.PURPLE_WISTERIA_TREE_SET.getVinesPlant().get(), blockStateModelGenerator);
//    generateVineBlockStateModels(NSBlocks.PINK_WISTERIA_TREE_SET.getVines().get(), NSBlocks.PINK_WISTERIA_TREE_SET.getVinesPlant().get(), blockStateModelGenerator);
    registerAzolla(AZOLLA_ITEM.get(), AZOLLA.get(), blockStateModelGenerator);

    blockStateModelGenerator.woodProvider(ALLUAUDIA_BUNDLE.get()).logWithHorizontal(ALLUAUDIA_BUNDLE.get());
    blockStateModelGenerator.woodProvider(STRIPPED_ALLUAUDIA_BUNDLE.get()).logWithHorizontal(STRIPPED_ALLUAUDIA_BUNDLE.get());

    createWoodDoor(PAPER_DOOR.get(), blockStateModelGenerator);
    createWoodTrapdoor(PAPER_TRAPDOOR.get(), blockStateModelGenerator);
    createWoodDoor(FRAMED_PAPER_DOOR.get(), blockStateModelGenerator);
    createWoodTrapdoor(FRAMED_PAPER_TRAPDOOR.get(), blockStateModelGenerator);
    createWoodDoor(BLOOMING_PAPER_DOOR.get(), blockStateModelGenerator);
    createWoodTrapdoor(BLOOMING_PAPER_TRAPDOOR.get(), blockStateModelGenerator);
    createWoodSign(PAPER_SIGN.get(), PAPER_WALL_SIGN.get(), blockStateModelGenerator);
    createHangingSign(PAPER_BLOCK.get(), PAPER_HANGING_SIGN.get(), PAPER_WALL_HANGING_SIGN.get(), blockStateModelGenerator);
    blockStateModelGenerator.createTrivialBlock(PAPER_BLOCK.get(), TexturedModel.CUBE);
    blockStateModelGenerator.createTrivialBlock(FRAMED_PAPER_BLOCK.get(), TexturedModel.CUBE);
    registerNorthDefaultHorizontalFacing(TexturedModel.GLAZED_TERRACOTTA, BLOOMING_PAPER_BLOCK.get(), blockStateModelGenerator);
    registerPaperPanels(PAPER_BLOCK.get(), PAPER_PANEL.get(), blockStateModelGenerator);
    registerPaperPanels(FRAMED_PAPER_BLOCK.get(), FRAMED_PAPER_PANEL.get(), blockStateModelGenerator);
    registerPaperPanels(BLOOMING_PAPER_BLOCK.get(), BLOOMING_PAPER_PANEL.get(), blockStateModelGenerator);

    registerPaperLantern(NSBlocks.PAPER_LANTERN.get(), blockStateModelGenerator);
    createSlab(NSBlocks.KAOLIN.get(), NSBlocks.KAOLIN_SLAB.get(), blockStateModelGenerator);
    createStairs(NSBlocks.KAOLIN.get(), NSBlocks.KAOLIN_STAIRS.get(), blockStateModelGenerator);
    blockStateModelGenerator.createTrivialBlock(NSBlocks.KAOLIN.get(), TexturedModel.CUBE);
    createSlab(NSBlocks.KAOLIN_BRICKS.get(), NSBlocks.KAOLIN_BRICK_SLAB.get(), blockStateModelGenerator);
    createStairs(NSBlocks.KAOLIN_BRICKS.get(), NSBlocks.KAOLIN_BRICK_STAIRS.get(), blockStateModelGenerator);
    blockStateModelGenerator.createTrivialBlock(NSBlocks.KAOLIN_BRICKS.get(), TexturedModel.CUBE);

    for (NSColors.Color color: NSColors.COLORS) {
      registerPaperLantern(NSBlocks.PAPER_LANTERN_COLORED_SET.getAllBlocks().get(color).get(), blockStateModelGenerator);
      createSlab(NSBlocks.KAOLIN_COLORED_SET.getAllBlocks().get(color).get(), NSBlocks.KAOLIN_SLAB_COLORED_SET.getAllBlocks().get(color).get(), blockStateModelGenerator);
      createStairs(NSBlocks.KAOLIN_COLORED_SET.getAllBlocks().get(color).get(), NSBlocks.KAOLIN_STAIRS_COLORED_SET.getAllBlocks().get(color).get(), blockStateModelGenerator);
      blockStateModelGenerator.createTrivialBlock(NSBlocks.KAOLIN_COLORED_SET.getAllBlocks().get(color).get(), TexturedModel.CUBE);
      createSlab(NSBlocks.KAOLIN_BRICKS_COLORED_SET.getAllBlocks().get(color).get(), NSBlocks.KAOLIN_BRICK_SLAB_COLORED_SET.getAllBlocks().get(color).get(), blockStateModelGenerator);
      createStairs(NSBlocks.KAOLIN_BRICKS_COLORED_SET.getAllBlocks().get(color).get(), NSBlocks.KAOLIN_BRICK_STAIRS_COLORED_SET.getAllBlocks().get(color).get(), blockStateModelGenerator);
      blockStateModelGenerator.createTrivialBlock(NSBlocks.KAOLIN_BRICKS_COLORED_SET.getAllBlocks().get(color).get(), TexturedModel.CUBE);
      createSlab(NSBlocks.CHALK_COLORED_SET.getAllBlocks().get(color).get(), NSBlocks.CHALK_SLAB_COLORED_SET.getAllBlocks().get(color).get(), blockStateModelGenerator);
      createStairs(NSBlocks.CHALK_COLORED_SET.getAllBlocks().get(color).get(), NSBlocks.CHALK_STAIRS_COLORED_SET.getAllBlocks().get(color).get(), blockStateModelGenerator);
      blockStateModelGenerator.createTrivialBlock(NSBlocks.CHALK_COLORED_SET.getAllBlocks().get(color).get(), TexturedModel.CUBE);
    }

    blockStateModelGenerator.createRotatedPillarWithHorizontalVariant(NSBlocks.DESERT_TURNIP_ROOT_BLOCK.get(), TexturedModel.COLUMN_ALT, TexturedModel.COLUMN_HORIZONTAL_ALT);
    blockStateModelGenerator.createTrivialBlock(CHERT_COAL_ORE.get(), TexturedModel.CUBE);
    blockStateModelGenerator.createTrivialBlock(CHERT_COPPER_ORE.get(), TexturedModel.CUBE);
    blockStateModelGenerator.createTrivialBlock(CHERT_DIAMOND_ORE.get(), TexturedModel.CUBE);
    blockStateModelGenerator.createTrivialBlock(CHERT_GOLD_ORE.get(), TexturedModel.CUBE);
    blockStateModelGenerator.createTrivialBlock(CHERT_EMERALD_ORE.get(), TexturedModel.CUBE);
    blockStateModelGenerator.createTrivialBlock(CHERT_IRON_ORE.get(), TexturedModel.CUBE);
    blockStateModelGenerator.createTrivialBlock(CHERT_LAPIS_ORE.get(), TexturedModel.CUBE);
    blockStateModelGenerator.createTrivialBlock(CHERT_REDSTONE_ORE.get(), TexturedModel.CUBE);

    generateSucculent(ORNATE_SUCCULENT, ORNATE_WALL_SUCCULENT.get(), blockStateModelGenerator);
    generateSucculent(DROWSY_SUCCULENT, DROWSY_WALL_SUCCULENT.get(), blockStateModelGenerator);
    generateSucculent(AUREATE_SUCCULENT, AUREATE_WALL_SUCCULENT.get(), blockStateModelGenerator);
    generateSucculent(SAGE_SUCCULENT, SAGE_WALL_SUCCULENT.get(), blockStateModelGenerator);
    generateSucculent(FOAMY_SUCCULENT, FOAMY_WALL_SUCCULENT.get(), blockStateModelGenerator);
    generateSucculent(IMPERIAL_SUCCULENT, IMPERIAL_WALL_SUCCULENT.get(), blockStateModelGenerator);
    generateSucculent(REGAL_SUCCULENT, REGAL_WALL_SUCCULENT.get(), blockStateModelGenerator);
  }

  @Override
  public void generateItemModels(ItemModelGenerators itemModelGenerator) {
    itemModelGenerator.generateFlatItem(NSBlocks.OLIVES.get(), ModelTemplates.FLAT_ITEM);
    itemModelGenerator.generateFlatItem(NSBlocks.DESERT_TURNIP.get(), ModelTemplates.FLAT_ITEM);
    itemModelGenerator.generateFlatItem(NSBlocks.COCONUT_SHELL.get(), ModelTemplates.FLAT_ITEM);
    itemModelGenerator.generateFlatItem(NSBlocks.COCONUT_HALF.get(), ModelTemplates.FLAT_ITEM);
    itemModelGenerator.generateFlatItem(CALCITE_SHARD.get(), ModelTemplates.FLAT_ITEM);
    itemModelGenerator.generateFlatItem(CHALK_POWDER.get(), ModelTemplates.FLAT_ITEM);
    itemModelGenerator.generateFlatItem(CHEESE_BUCKET.get(), ModelTemplates.FLAT_ITEM);
    itemModelGenerator.generateFlatItem(CHEESE_ARROW.get(), ModelTemplates.FLAT_ITEM);
    itemModelGenerator.generateFlatItem(HELVOLA_FLOWER_ITEM.get(), ModelTemplates.FLAT_ITEM);
    itemModelGenerator.generateFlatItem(HELVOLA_PAD_ITEM.get(), ModelTemplates.FLAT_ITEM);

    for (AWoodSet woodSet: getWoodSets()) {
      itemModelGenerator.generateFlatItem(woodSet.getBoatItem().get(), ModelTemplates.FLAT_ITEM);
      itemModelGenerator.generateFlatItem(woodSet.getChestBoatItem().get(), ModelTemplates.FLAT_ITEM);
    }
  }
}
