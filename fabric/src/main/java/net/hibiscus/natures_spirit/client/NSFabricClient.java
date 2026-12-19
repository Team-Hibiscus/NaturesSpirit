package net.hibiscus.natures_spirit.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.ColorProviderRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.hibiscus.natures_spirit.platform.FabricRegistryHelper;
import net.hibiscus.natures_spirit.util.NSBlockHolder;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;

import java.util.function.Supplier;

@Environment(EnvType.CLIENT)
public class NSFabricClient implements ClientModInitializer {

  @Override
  public void onInitializeClient() {

    NSClient.init();

    NSClient.registerBlockColors(ColorProviderRegistry.BLOCK::register);
    NSClient.registerItemColors(ColorProviderRegistry.ITEM::register);

//    for (Supplier<WoodType> woodType : NSClient.SHEET_WOOD_TYPES) {
//      Sheets.SIGN_MATERIALS.put(woodType.get(), Sheets.);
//    }

    for (NSBlockHolder<?> block : FabricRegistryHelper.CUTOUTS) {
      BlockRenderLayerMap.INSTANCE.putBlock(block.get(), RenderType.cutout());
    }

    for (NSClient.ParticleEntry<?> entry : NSClient.PARTICLE_PROVIDERS) {
      registerParticle(entry);
    }

    for (NSClient.BlockEntityRendererEntry<?> entry : NSClient.BLOCK_ENTITY_RENDERERS) {
      registerBlockEntityRenderer(entry);
    }

    for (NSClient.EntityRendererEntry<?> entry : NSClient.ENTITY_RENDERERS) {
      registerEntityRenderer(entry);
    }

    for (NSClient.LayerEntry entry : NSClient.LAYER_DEFINITIONS) {
      EntityModelLayerRegistry.registerModelLayer(entry.location(), () -> entry.definition().get());
    }
  }

  private static <T extends ParticleOptions> void registerParticle(NSClient.ParticleEntry<T> entry) {
    ParticleFactoryRegistry.getInstance().register(entry.type().get(), entry.factory()::apply);
  }

  private static <T extends Entity> void registerEntityRenderer(NSClient.EntityRendererEntry<T> entry) {
    EntityRendererRegistry.register(entry.type().get(), entry.provider());
  }

  private static <T extends BlockEntity> void registerBlockEntityRenderer(NSClient.BlockEntityRendererEntry<T> entry) {
    BlockEntityRenderers.register(entry.type().get(), entry.provider());
  }


}
