package net.hibiscus.natures_spirit.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.hibiscus.natures_spirit.NaturesSpirit;
import net.hibiscus.natures_spirit.client.model.WallCoconutModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;

public class WallCoconutRenderer extends EntityRenderer<WallCoconutEntity> {

  private WallCoconutModel wallCoconutModel;

  protected WallCoconutRenderer(EntityRendererProvider.Context context) {
    super(context);
    this.wallCoconutModel = new WallCoconutModel(context.bakeLayer(WallCoconutModel.LAYER_LOCATION));
  }

  @Override
  public void render(WallCoconutEntity entity, float entityYaw, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight) {
    VertexConsumer vertexConsumer = bufferSource.getBuffer(RenderType.entityCutout(getTextureLocation(entity)));
    wallCoconutModel.renderToBuffer(poseStack, vertexConsumer, packedLight, OverlayTexture.NO_OVERLAY);
    super.render(entity, entityYaw, partialTick, poseStack, bufferSource, packedLight);
  }

  @Override
  public ResourceLocation getTextureLocation(WallCoconutEntity wallCoconutEntity) {
    return NaturesSpirit.id("textures/entity/coconut.png");
  }
}
