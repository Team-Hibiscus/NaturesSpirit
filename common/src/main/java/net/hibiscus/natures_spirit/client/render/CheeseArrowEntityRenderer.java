package net.hibiscus.natures_spirit.client.render;

import net.hibiscus.natures_spirit.NaturesSpirit;
import net.hibiscus.natures_spirit.entity.CheeseArrowEntity;
import net.minecraft.client.renderer.entity.ArrowRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class CheeseArrowEntityRenderer extends ArrowRenderer<CheeseArrowEntity> {

  public static final ResourceLocation TEXTURE = NaturesSpirit.id( "textures/entity/projectiles/cheese_arrow.png");

  public CheeseArrowEntityRenderer(EntityRendererProvider.Context context) {
    super(context);
  }

  @Override
  public ResourceLocation getTextureLocation(CheeseArrowEntity cheeseArrowEntity) {
    return TEXTURE;
  }
}
