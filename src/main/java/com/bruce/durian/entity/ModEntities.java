package com.bruce.durian.entity;

import com.bruce.durian.DurianDelight;
import com.bruce.durian.entity.custom.ModBoatEntity;
import com.bruce.durian.entity.custom.ModChestBoatEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {

    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, DurianDelight.MOD_ID);

    public static final RegistryObject<EntityType<ModBoatEntity>> DURIAN_BOAT =
            ENTITY_TYPES.register("durian_boat", () ->
                    EntityType.Builder.<ModBoatEntity>of(ModBoatEntity::new, MobCategory.MISC)
                            .sized(1.375F, 0.5625F)
                            .clientTrackingRange(10)
                            .build("durian_boat")
            );

    public static final RegistryObject<EntityType<ModChestBoatEntity>> DURIAN_CHEST_BOAT =
            ENTITY_TYPES.register("durian_chest_boat", () ->
                    EntityType.Builder.<ModChestBoatEntity>of(ModChestBoatEntity::new, MobCategory.MISC)
                            .sized(1.375F, 0.5625F)
                            .clientTrackingRange(10)
                            .build("durian_boat")
            );
}