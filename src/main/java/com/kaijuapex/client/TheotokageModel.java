package com.kaijuapex.client;

import com.kaijuapex.KaijuApex;
import com.kaijuapex.entity.TheotokageEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public final class TheotokageModel extends GeoModel<TheotokageEntity> {
    private static final ResourceLocation MODEL = ResourceLocation.fromNamespaceAndPath(KaijuApex.MOD_ID, "geo/theotokage.geo.json");
    private static final ResourceLocation TEXTURE = ResourceLocation.withDefaultNamespace("textures/entity/zombie/zombie.png");
    private static final ResourceLocation ANIMATION = ResourceLocation.fromNamespaceAndPath(KaijuApex.MOD_ID, "animations/theotokage.animation.json");

    @Override public ResourceLocation getModelResource(TheotokageEntity entity) { return MODEL; }
    @Override public ResourceLocation getTextureResource(TheotokageEntity entity) { return TEXTURE; }
    @Override public ResourceLocation getAnimationResource(TheotokageEntity entity) { return ANIMATION; }
}