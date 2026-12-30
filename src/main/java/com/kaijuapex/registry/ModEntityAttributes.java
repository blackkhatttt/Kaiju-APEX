package com.kaijuapex.registry;

import com.kaijuapex.entity.TheotokageEntity;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;

public final class ModEntityAttributes {
    private ModEntityAttributes() {
    }

    public static void createAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.THEOTOKAGE.get(), TheotokageEntity.createAttributes().build());
    }
}
