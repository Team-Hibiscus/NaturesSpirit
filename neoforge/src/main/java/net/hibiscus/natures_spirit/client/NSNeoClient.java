package net.hibiscus.natures_spirit.client;

import net.hibiscus.natures_spirit.NaturesSpirit;
import net.hibiscus.natures_spirit.platform.NeoForgeRegistryHelper;
import net.hibiscus.natures_spirit.util.NSBlockHolder;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;

import java.util.function.Supplier;

@EventBusSubscriber(modid = NaturesSpirit.MOD_ID, value = Dist.CLIENT)
public class NSNeoClient {

  @SubscribeEvent
  public static void registerBlockColors(RegisterColorHandlersEvent.Block event) {
    NSClient.registerBlockColors(event::register);
  }

  @SubscribeEvent
  public static void registerItemColors(RegisterColorHandlersEvent.Item event) {
    NSClient.registerItemColors(event::register);
  }

  @SubscribeEvent
  public static void onClientSetup(FMLClientSetupEvent event) {
    event.enqueueWork(() -> {
      for (Supplier<WoodType> woodType : NSClient.SHEET_WOOD_TYPES) {
        Sheets.addWoodType(woodType.get());
      }
      for (NSBlockHolder<? extends Block> block : NeoForgeRegistryHelper.CUTOUTS) {
        ItemBlockRenderTypes.setRenderLayer(block.get(), RenderType.cutout());
      }
    });
  }

  @SubscribeEvent
  public static void onRegisterParticles(RegisterParticleProvidersEvent event) {
    for (NSClient.ParticleEntry<?> entry : NSClient.PARTICLE_PROVIDERS) {
      registerParticle(event, entry);
    }
  }

  @SubscribeEvent
  public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
    for (NSClient.BlockEntityRendererEntry<?> entry : NSClient.BLOCK_ENTITY_RENDERERS) {
      registerBlockEntityRenderer(event, entry);
    }
    for (NSClient.EntityRendererEntry<?> entry : NSClient.ENTITY_RENDERERS) {
      registerEntityRenderer(event, entry);
    }
  }

  @SubscribeEvent
  public static void onRegisterLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
    for (NSClient.LayerEntry entry : NSClient.LAYER_DEFINITIONS) {
      event.registerLayerDefinition(entry.location(), entry.definition());
    }
  }

  private static <T extends ParticleOptions> void registerParticle(RegisterParticleProvidersEvent event, NSClient.ParticleEntry<T> entry) {
    event.registerSpriteSet(entry.type().get(), entry.factory()::apply);
  }

  private static <T extends Entity> void registerEntityRenderer(EntityRenderersEvent.RegisterRenderers event, NSClient.EntityRendererEntry<T> entry) {
    event.registerEntityRenderer(entry.type().get(), entry.provider());
  }

  private static <T extends BlockEntity> void registerBlockEntityRenderer(EntityRenderersEvent.RegisterRenderers event, NSClient.BlockEntityRendererEntry<T> entry) {
    event.registerBlockEntityRenderer(entry.type().get(), entry.provider());
  }

}
