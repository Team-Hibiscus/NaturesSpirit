package net.hibiscus.natures_spirit.client;

import net.hibiscus.natures_spirit.NaturesSpirit;
import net.hibiscus.natures_spirit.registration.NSBlocks;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.FoliageColor;
import net.minecraft.world.level.GrassColor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;

import java.util.List;
import java.util.function.Supplier;

@EventBusSubscriber(modid = NaturesSpirit.MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class NSNeoClient {

  @SubscribeEvent
  public static void registerBlockColors(RegisterColorHandlersEvent.Block event) {
    event.register((blockState, blockAndTintGetter, blockPos, i) -> blockAndTintGetter != null && blockPos != null ? BiomeColors.getAverageGrassColor(blockAndTintGetter, blockState.getValue(DoublePlantBlock.HALF) == DoubleBlockHalf.UPPER ? blockPos.below() : blockPos) : -1, NSBlocks.CATTAIL.get());
    event.register((blockState, blockAndTintGetter, blockPos, i) -> blockAndTintGetter != null && blockPos != null ? BiomeColors.getAverageFoliageColor(blockAndTintGetter, blockPos) : -1, NSBlocks.SUGI_TREE_SET.getLeaves().get());
    event.register((blockState, blockAndTintGetter, blockPos, i) -> blockAndTintGetter != null && blockPos != null ? BiomeColors.getAverageFoliageColor(blockAndTintGetter, blockPos) : -1, NSBlocks.COCONUT_TREE_SET.getLeaves().get());
    event.register((blockState, blockAndTintGetter, blockPos, i) -> blockAndTintGetter != null && blockPos != null ? BiomeColors.getAverageFoliageColor(blockAndTintGetter, blockPos) : -1, NSBlocks.MAHOGANY_TREE_SET.getLeaves().get());
    event.register((blockState, blockAndTintGetter, blockPos, i) -> blockAndTintGetter != null && blockPos != null ? BiomeColors.getAverageFoliageColor(blockAndTintGetter, blockPos) : -1, NSBlocks.LARCH_TREE_SET.getLeaves().get());
    event.register((blockState, blockAndTintGetter, blockPos, i) -> blockAndTintGetter != null && blockPos != null ? BiomeColors.getAverageFoliageColor(blockAndTintGetter, blockPos) : -1, NSBlocks.ASPEN_TREE_SET.getLeaves().get());
    event.register((blockState, blockAndTintGetter, blockPos, i) -> blockAndTintGetter != null && blockPos != null ? BiomeColors.getAverageGrassColor(blockAndTintGetter, blockPos) : -1, NSBlocks.LOTUS_STEM.get());
    event.register((blockState, blockAndTintGetter, blockPos, i) -> blockAndTintGetter != null && blockPos != null ? BiomeColors.getAverageGrassColor(blockAndTintGetter, blockPos) : -1, NSBlocks.LARGE_LUSH_FERN.get());
    event.register((blockState, blockAndTintGetter, blockPos, i) -> blockAndTintGetter != null && blockPos != null ? BiomeColors.getAverageGrassColor(blockAndTintGetter, blockPos) : -1, NSBlocks.LUSH_FERN.get());
    event.register((blockState, blockAndTintGetter, blockPos, i) -> blockAndTintGetter != null && blockPos != null ? BiomeColors.getAverageGrassColor(blockAndTintGetter, blockPos) : -1, NSBlocks.POTTED_LUSH_FERN.get());
    event.register((blockState, blockAndTintGetter, blockPos, i) -> blockAndTintGetter != null && blockPos != null ? BiomeColors.getAverageGrassColor(blockAndTintGetter, blockPos) : -1, NSBlocks.LOTUS_STEM.get());
    event.register((blockState, blockAndTintGetter, blockPos, i) -> blockAndTintGetter != null && blockPos != null ? BiomeColors.getAverageGrassColor(blockAndTintGetter, new BlockPos(blockPos.getX(), -64, blockPos.getZ())) : -1, NSBlocks.LOTUS_FLOWER.get());
  }

  @SubscribeEvent
  public static void registerItemColors(RegisterColorHandlersEvent.Item event) {
    event.register((stack, tintIndex) -> FoliageColor.getDefaultColor(), NSBlocks.SUGI_TREE_SET.getLeaves().get());
    event.register((stack, tintIndex) -> FoliageColor.getDefaultColor(), NSBlocks.COCONUT_TREE_SET.getLeaves().get());
    event.register((stack, tintIndex) -> FoliageColor.getDefaultColor(), NSBlocks.LARCH_TREE_SET.getLeaves().get());
    event.register((stack, tintIndex) -> FoliageColor.getDefaultColor(), NSBlocks.MAHOGANY_TREE_SET.getLeaves().get());
    event.register((stack, tintIndex) -> FoliageColor.getDefaultColor(), NSBlocks.ASPEN_TREE_SET.getLeaves().get());
    event.register((stack, tintIndex) -> GrassColor.getDefaultColor(), NSBlocks.LUSH_FERN.get());
    event.register((stack, tintIndex) -> GrassColor.getDefaultColor(), NSBlocks.LARGE_LUSH_FERN.get());
  }


  @SubscribeEvent
  public static void onClientSetup(FMLClientSetupEvent event) {
    event.enqueueWork(() -> {
      for (Supplier<WoodType> woodType : NSClient.SHEET_WOOD_TYPES) {
        Sheets.addWoodType(woodType.get());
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

  private static Block[] blocks(List<Supplier<? extends Block>> suppliers) {
    return suppliers.stream().map(Supplier::get).toArray(Block[]::new);
  }

}
