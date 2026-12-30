package com.kaijuapex.registry;

import com.kaijuapex.KaijuApex;
import com.kaijuapex.entity.TheotokageEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public final class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(Registries.ENTITY_TYPE, KaijuApex.MOD_ID);

    public static final Supplier<EntityType<TheotokageEntity>> THEOTOKAGE =
            ENTITY_TYPES.register("theotokage", () ->
                    EntityType.Builder.of(TheotokageEntity::new, MobCategory.MONSTER)
                            .sized(4.0F, 7.0F)
                            .clientTrackingRange(12)
                            .build("theotokage"));

    private ModEntities() {
    }
}
