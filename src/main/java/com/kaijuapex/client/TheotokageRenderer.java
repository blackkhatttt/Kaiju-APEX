package com.kaijuapex.client;

import com.kaijuapex.entity.TheotokageEntity;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public final class TheotokageRenderer extends MobRenderer<TheotokageEntity, HumanoidModel<TheotokageEntity>> {
    private static final ResourceLocation TEXTURE =
            ResourceLocation.withDefaultNamespace("textures/entity/zombie/zombie.png");

    public TheotokageRenderer(EntityRendererProvider.Context context) {
        super(context, new HumanoidModel<>(context.bakeLayer(ModelLayers.PLAYER)), 2.5F);
    }

    @Override
    public ResourceLocation getTextureLocation(TheotokageEntity entity) {
        return TEXTURE;
    }
}
