package net.hibiscus.natures_spirit.client;

import net.hibiscus.natures_spirit.NaturesSpirit;
import net.hibiscus.natures_spirit.client.model.CoconutModel;
import net.hibiscus.natures_spirit.client.model.PizzaToppingModel;
import net.hibiscus.natures_spirit.client.model.WallCoconutModel;
import net.hibiscus.natures_spirit.client.render.*;
import net.hibiscus.natures_spirit.entity.NSBoatEntity;
import net.hibiscus.natures_spirit.registration.NSBlocks;
import net.hibiscus.natures_spirit.registration.NSEntityTypes;
import net.hibiscus.natures_spirit.registration.NSParticleTypes;
import net.hibiscus.natures_spirit.registration.sets.wood_sets.AWoodSet;
import net.minecraft.client.color.block.BlockColor;
import net.minecraft.client.color.item.ItemColor;
import net.minecraft.client.model.BoatModel;
import net.minecraft.client.model.ChestBoatModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.particle.SuspendedTownParticle;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.FoliageColor;
import net.minecraft.world.level.GrassColor;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.block.state.properties.WoodType;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Supplier;

public class NSClient {

  public static final ModelLayerLocation PIZZA_TOPPING = new ModelLayerLocation(NaturesSpirit.id( "pizza"), "toppings");
  public static final List<LayerEntry> LAYER_DEFINITIONS = new ArrayList<>();
  public static final List<ParticleEntry<?>> PARTICLE_PROVIDERS = new ArrayList<>();
  public static final List<EntityRendererEntry<?>> ENTITY_RENDERERS = new ArrayList<>();
  public static final List<BlockEntityRendererEntry<?>> BLOCK_ENTITY_RENDERERS = new ArrayList<>();
  public static final List<Supplier<WoodType>> SHEET_WOOD_TYPES = new ArrayList<>();

  static {
    registerSheetWoodTypes();
    registerParticles();
    registerEntityRenderers();
    registerLayerDefinitions();
  }

  public static void init() {}

  private static void registerSheetWoodTypes() {
    for(AWoodSet woodSet: NSBlocks.getWoodSets()) {
      SHEET_WOOD_TYPES.add(woodSet.getWoodType());
    }
    SHEET_WOOD_TYPES.add(NSBlocks.PAPER_WOOD_TYPE);
  }

  private static void registerParticles() {
    particle(NSParticleTypes.RED_MAPLE_LEAVES_PARTICLE, NSClient::mapleLeavesProvider);
    particle(NSParticleTypes.ORANGE_MAPLE_LEAVES_PARTICLE, NSClient::mapleLeavesProvider);
    particle(NSParticleTypes.YELLOW_MAPLE_LEAVES_PARTICLE, NSClient::mapleLeavesProvider);
    particle(NSParticleTypes.MILK_PARTICLE, SuspendedTownParticle.ComposterFillProvider::new);
  }

  private static void registerEntityRenderers() {
    blockEntityRenderer(NSBlocks.PIZZA_BLOCK_ENTITY_TYPE, PizzaBlockEntityRenderer::new);
    entityRenderer(NSEntityTypes.CHEESE_ARROW, CheeseArrowEntityRenderer::new);
    entityRenderer(NSEntityTypes.NS_BOAT, context -> new NSBoatRenderer(context, false));
    entityRenderer(NSEntityTypes.NS_CHEST_BOAT, context -> new NSBoatRenderer(context, true));

    entityRenderer(NSEntityTypes.COCONUT, context -> CoconutRenderer::new);
    entityRenderer(NSEntityTypes.WALL_COCONUT, context -> WallCoconutRenderer::new);
  }

  private static void registerLayerDefinitions() {

    layer(PIZZA_TOPPING, PizzaToppingModel::getTexturedModelData);

    for (NSBoatEntity.Type type : NSBoatEntity.Type.values()) {
      layer(NSBoatRenderer.createBoatModelName(type), BoatModel::createBodyModel);
      layer(NSBoatRenderer.createChestBoatModelName(type), ChestBoatModel::createBodyModel);
    }

    layer(CoconutModel.LAYER_LOCATION, CoconutModel::createBodyLayer);
    layer(WallCoconutModel.LAYER_LOCATION, WallCoconutModel::createBodyLayer);

  }

  public static void registerBlockColors(BiConsumer<BlockColor, Block> consumer) {
    BlockColor leavesColor = (blockState, blockAndTintGetter, blockPos, i) -> blockAndTintGetter != null && blockPos != null ? BiomeColors.getAverageFoliageColor(blockAndTintGetter, blockPos) : -1;
    consumer.accept(leavesColor, NSBlocks.SUGI_TREE_SET.getLeaves().get());
    consumer.accept(leavesColor, NSBlocks.COCONUT_TREE_SET.getLeaves().get());
    consumer.accept(leavesColor, NSBlocks.MAHOGANY_TREE_SET.getLeaves().get());
    consumer.accept(leavesColor, NSBlocks.LARCH_TREE_SET.getLeaves().get());
    consumer.accept(leavesColor, NSBlocks.ASPEN_TREE_SET.getLeaves().get());

    BlockColor grassColor = (blockState, blockAndTintGetter, blockPos, i) -> blockAndTintGetter != null && blockPos != null ? BiomeColors.getAverageGrassColor(blockAndTintGetter, blockPos) : -1;
    consumer.accept(grassColor, NSBlocks.GREEN_BITTER_SPROUTS.get());
    consumer.accept(grassColor, NSBlocks.GREEN_BEARBERRIES.get());
    consumer.accept(grassColor, NSBlocks.GREEN_BEARBERRIES.getPottedBlock().get());
    consumer.accept(grassColor, NSBlocks.LUSH_FERN.get());
    consumer.accept(grassColor, NSBlocks.LUSH_FERN.getPottedBlock().get());
    consumer.accept(grassColor, NSBlocks.LOTUS_STEM.get());

    BlockColor doubleGrassColor = (blockState, blockAndTintGetter, blockPos, i) -> blockAndTintGetter != null && blockPos != null ? BiomeColors.getAverageGrassColor(blockAndTintGetter, blockState.getValue(DoublePlantBlock.HALF) == DoubleBlockHalf.UPPER ? blockPos.below() : blockPos) : -1;
    consumer.accept(doubleGrassColor, NSBlocks.LARGE_LUSH_FERN.get());
    consumer.accept(doubleGrassColor, NSBlocks.CATTAIL.get());

    consumer.accept((blockState, blockAndTintGetter, blockPos, i) -> blockAndTintGetter != null && blockPos != null ? BiomeColors.getAverageGrassColor(blockAndTintGetter, new BlockPos(blockPos.getX(), -64, blockPos.getZ())) : -1, NSBlocks.LOTUS_FLOWER.get());
  }

  public static void registerItemColors(BiConsumer<ItemColor, ItemLike> consumer) {
    consumer.accept((stack, tintIndex) -> FoliageColor.getDefaultColor(), NSBlocks.SUGI_TREE_SET.getLeaves().get());
    consumer.accept((stack, tintIndex) -> FoliageColor.getDefaultColor(), NSBlocks.COCONUT_TREE_SET.getLeaves().get());
    consumer.accept((stack, tintIndex) -> FoliageColor.getDefaultColor(), NSBlocks.LARCH_TREE_SET.getLeaves().get());
    consumer.accept((stack, tintIndex) -> FoliageColor.getDefaultColor(), NSBlocks.MAHOGANY_TREE_SET.getLeaves().get());
    consumer.accept((stack, tintIndex) -> FoliageColor.getDefaultColor(), NSBlocks.ASPEN_TREE_SET.getLeaves().get());
    consumer.accept((stack, tintIndex) -> GrassColor.getDefaultColor(), NSBlocks.LUSH_FERN.get());
    consumer.accept((stack, tintIndex) -> GrassColor.getDefaultColor(), NSBlocks.LARGE_LUSH_FERN.get());
    consumer.accept((stack, tintIndex) -> GrassColor.getDefaultColor(), NSBlocks.GREEN_BEARBERRIES.get());
    consumer.accept((stack, tintIndex) -> GrassColor.getDefaultColor(), NSBlocks.GREEN_BITTER_SPROUTS.get());
  }

  private static ParticleProvider<SimpleParticleType> mapleLeavesProvider(SpriteSet spriteSet) {
    return (parameters, world, x, y, z, velocityX, velocityY, velocityZ) -> new MapleLeavesParticle(world, x, y, z, spriteSet);
  }

  private static void layer(ModelLayerLocation location, Supplier<LayerDefinition> definition) {
    LAYER_DEFINITIONS.add(new LayerEntry(location, definition));
  }

  private static <T extends ParticleOptions> void particle(Supplier<? extends ParticleType<T>> type, Function<SpriteSet, ParticleProvider<T>> factory) {
    PARTICLE_PROVIDERS.add(new ParticleEntry<>(type, factory));
  }

  private static <T extends Entity> void entityRenderer(Supplier<? extends EntityType<? extends T>> type, EntityRendererProvider<T> provider) {
    ENTITY_RENDERERS.add(new EntityRendererEntry<>(type, provider));
  }

  private static <T extends BlockEntity> void blockEntityRenderer(Supplier<? extends BlockEntityType<? extends T>> type, BlockEntityRendererProvider<T> provider) {
    BLOCK_ENTITY_RENDERERS.add(new BlockEntityRendererEntry<>(type, provider));
  }

  public record LayerEntry(ModelLayerLocation location, Supplier<LayerDefinition> definition) {}
  public record ParticleEntry<T extends ParticleOptions>(Supplier<? extends ParticleType<T>> type, Function<SpriteSet, ParticleProvider<T>> factory) {}
  public record EntityRendererEntry<T extends Entity>(Supplier<? extends EntityType<? extends T>> type, EntityRendererProvider<T> provider) {}
  public record BlockEntityRendererEntry<T extends BlockEntity>(Supplier<? extends BlockEntityType<? extends T>> type, BlockEntityRendererProvider<T> provider) {}

}
