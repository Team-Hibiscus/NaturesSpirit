package net.hibiscus.natures_spirit.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.hibiscus.natures_spirit.NaturesSpirit;
import net.hibiscus.natures_spirit.client.model.CoconutModel;
import net.hibiscus.natures_spirit.entity.CoconutEntity;
import net.hibiscus.natures_spirit.entity.PlatedCoconutEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;

public class PlatedCoconutRenderer<T extends PlatedCoconutEntity> extends EntityRenderer<T> {

  private CoconutModel coconutModel;

  public PlatedCoconutRenderer(EntityRendererProvider.Context context) {
    super(context);
    this.coconutModel = new CoconutModel(context.bakeLayer(CoconutModel.LAYER_LOCATION));
  }

  @Override
  public void render(T entity, float entityYaw, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight) {
    VertexConsumer vertexConsumer = bufferSource.getBuffer(RenderType.entityCutout(getTextureLocation(entity)));
    coconutModel.renderToBuffer(poseStack, vertexConsumer, packedLight, OverlayTexture.NO_OVERLAY);
    super.render(entity, entityYaw, partialTick, poseStack, bufferSource, packedLight);
  }

  @Override
  public ResourceLocation getTextureLocation(T coconutEntity) {
    return NaturesSpirit.id("textures/entity/coconut.png");
  }
}
