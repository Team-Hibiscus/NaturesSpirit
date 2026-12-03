package net.hibiscus.natures_spirit.client;

import net.hibiscus.natures_spirit.NaturesSpirit;
import net.hibiscus.natures_spirit.client.render.CheeseArrowEntityRenderer;
import net.hibiscus.natures_spirit.client.render.NSBoatRenderer;
import net.hibiscus.natures_spirit.client.render.PizzaBlockEntityRenderer;
import net.hibiscus.natures_spirit.client.render.PizzaToppingModel;
import net.hibiscus.natures_spirit.entity.NSBoatEntity;
import net.hibiscus.natures_spirit.registration.NSBlocks;
import net.hibiscus.natures_spirit.registration.NSEntityTypes;
import net.hibiscus.natures_spirit.registration.NSParticleTypes;
import net.hibiscus.natures_spirit.registration.sets.wood_sets.WoodSet;
import net.minecraft.client.model.BoatModel;
import net.minecraft.client.model.ChestBoatModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.particle.SuspendedTownParticle;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.properties.WoodType;

import java.util.ArrayList;
import java.util.List;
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
    for(WoodSet woodSet: NSBlocks.getWoodSets()) {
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
  }

  private static void registerLayerDefinitions() {
    layer(PIZZA_TOPPING, PizzaToppingModel::getTexturedModelData);
    for (NSBoatEntity.Type type : NSBoatEntity.Type.values()) {
      layer(NSBoatRenderer.createBoatModelName(type), BoatModel::createBodyModel);
      layer(NSBoatRenderer.createChestBoatModelName(type), ChestBoatModel::createBodyModel);
    }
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
  public record BlockEntityRendererEntry<T extends BlockEntity>(Supplier<? extends BlockEntityType<? extends T>> type, BlockEntityRendererProvider<T> provider) {
  }

}
