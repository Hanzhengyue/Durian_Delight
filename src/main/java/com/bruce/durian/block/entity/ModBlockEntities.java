package com.bruce.durian.block.entity;

import com.bruce.durian.DurianDelight;
import com.bruce.durian.block.ModBlocks;
import com.bruce.durian.block.entity.custom.BarrelBlockEntity;
import com.bruce.durian.block.entity.custom.DryingRackBlockEntity;
import com.bruce.durian.block.entity.custom.OvenBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.HangingSignBlockEntity;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlockEntities {

    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, DurianDelight.MOD_ID);

    public static final RegistryObject<BlockEntityType<BarrelBlockEntity>> BARREL =
            BLOCK_ENTITIES.register("wood_barrel", () ->
                    BlockEntityType.Builder.of(BarrelBlockEntity::new,
                            ModBlocks.WOOD_BARREL.get()).build(null));

    public static final RegistryObject<BlockEntityType<DryingRackBlockEntity>> DRYING_RACK =
            BLOCK_ENTITIES.register("drying_rack", () ->
                    BlockEntityType.Builder.of(DryingRackBlockEntity::new,
                            ModBlocks.DRYING_RACK.get()).build(null));

    public static final RegistryObject<BlockEntityType<OvenBlockEntity>> OVEN =
            BLOCK_ENTITIES.register("oven", () ->
                    BlockEntityType.Builder.of(OvenBlockEntity::new,
                            ModBlocks.OVEN.get()).build(null));

    public static final RegistryObject<BlockEntityType<SignBlockEntity>> DURIAN_SIGN =
            BLOCK_ENTITIES.register("durian_sign", () ->
                    BlockEntityType.Builder.of((pos, state) -> new SignBlockEntity(ModBlockEntities.DURIAN_SIGN.get(), pos, state),
                            ModBlocks.DURIAN_SIGN.get(), ModBlocks.DURIAN_WALL_SIGN.get()).build(null));

    public static final RegistryObject<BlockEntityType<HangingSignBlockEntity>> DURIAN_HANGING_SIGN =
            BLOCK_ENTITIES.register("durian_hanging_sign", () ->
                    BlockEntityType.Builder.of((pos, state) -> new HangingSignBlockEntity(ModBlockEntities.DURIAN_HANGING_SIGN.get(), pos, state),
                            ModBlocks.DURIAN_HANGING_SIGN.get(), ModBlocks.DURIAN_WALL_HANGING_SIGN.get()).build(null));
}