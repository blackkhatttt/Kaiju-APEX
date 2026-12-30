package com.kaijuapex;

import com.kaijuapex.registry.ModEntities;
import com.kaijuapex.registry.ModEntityAttributes;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(KaijuApex.MOD_ID)
public final class KaijuApex {
    public static final String MOD_ID = "kaijuapex";

    public KaijuApex(IEventBus modEventBus) {
        ModEntities.ENTITY_TYPES.register(modEventBus);
        modEventBus.addListener(ModEntityAttributes::createAttributes);
    }
}
