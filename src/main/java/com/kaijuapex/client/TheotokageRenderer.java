package com.kaijuapex.client;

import com.kaijuapex.entity.TheotokageEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public final class TheotokageRenderer extends GeoEntityRenderer<TheotokageEntity> {
    public TheotokageRenderer(EntityRendererProvider.Context context) {
        super(context, new TheotokageModel());
        this.shadowRadius = 2.5F;
    }
}