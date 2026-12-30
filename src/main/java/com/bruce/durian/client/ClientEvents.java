package com.bruce.durian.client;

import com.bruce.durian.DurianDelight;
import com.bruce.durian.block.ModWoodTypes;
import com.bruce.durian.block.entity.ModBlockEntities;
import com.bruce.durian.client.renderer.BarrelRenderer;
import com.bruce.durian.client.renderer.DryingRackRenderer;
import com.bruce.durian.client.renderer.ModBoatRenderer;
import com.bruce.durian.client.screen.OvenScreen;
import com.bruce.durian.entity.ModEntities;
import com.bruce.durian.menu.ModMenus;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.model.BoatModel;
import net.minecraft.client.model.ChestBoatModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.blockentity.HangingSignRenderer;
import net.minecraft.client.renderer.blockentity.SignRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@Mod.EventBusSubscriber(modid = DurianDelight.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientEvents {
    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(ModBlockEntities.DRYING_RACK.get(), DryingRackRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.BARREL.get(), BarrelRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.DURIAN_SIGN.get(), SignRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.DURIAN_HANGING_SIGN.get(), HangingSignRenderer::new);
        event.registerEntityRenderer(ModEntities.DURIAN_BOAT.get(),
                ctx -> new ModBoatRenderer(ctx, false));
        event.registerEntityRenderer(ModEntities.DURIAN_CHEST_BOAT.get(),
                ctx -> new ModBoatRenderer(ctx, true));

    }

    @SubscribeEvent
    public static void clientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            MenuScreens.register(ModMenus.OVEN_MENU.get(), OvenScreen::new);
            Sheets.addWoodType(ModWoodTypes.DURIAN);
        });
    }

    @SubscribeEvent
    public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(
                new ModelLayerLocation(ResourceLocation.parse("durian_delight:boat/durian"), "main"),
                BoatModel::createBodyModel
        );

        event.registerLayerDefinition(
                new ModelLayerLocation(ResourceLocation.parse("durian_delight:chest_boat/durian"), "main"),
                ChestBoatModel::createBodyModel
        );
    }
}