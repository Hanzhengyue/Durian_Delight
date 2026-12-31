package com.bruce.mixed.client;

import com.bruce.mixed.MixedDelight;
import com.bruce.mixed.block.ModWoodTypes;
import com.bruce.mixed.block.entity.ModBlockEntities;
import com.bruce.mixed.client.renderer.BarrelRenderer;
import com.bruce.mixed.client.renderer.DryingRackRenderer;
import com.bruce.mixed.client.renderer.ModBoatRenderer;
import com.bruce.mixed.client.screen.OvenScreen;
import com.bruce.mixed.entity.ModEntities;
import com.bruce.mixed.item.ModItems;
import com.bruce.mixed.item.custom.JamSpatulaItem;
import com.bruce.mixed.menu.ModMenus;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.model.BoatModel;
import net.minecraft.client.model.ChestBoatModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.blockentity.HangingSignRenderer;
import net.minecraft.client.renderer.blockentity.SignRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@Mod.EventBusSubscriber(modid = MixedDelight.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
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
            registerItemColors();
        });
    }

    /** 带果酱的抹刀叠加层按果酱定义的颜色染色 */
    private static void registerItemColors() {
        Item[] spatulas = ModItems.JAM_SPATULA_ITEMS.values().stream()
                .map(ro -> (Item) ro.get())
                .toArray(Item[]::new);
        if (spatulas.length == 0) {
            return;
        }
        Minecraft.getInstance().getItemColors().register((stack, tintIndex) -> {
            if (tintIndex == 1 && stack.getItem() instanceof JamSpatulaItem spatula) {
                return spatula.getJam().color();
            }
            return 0xFFFFFF;
        }, spatulas);
    }

    @SubscribeEvent
    public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(
                new ModelLayerLocation(ResourceLocation.parse("mixed_delight:boat/durian"), "main"),
                BoatModel::createBodyModel
        );

        event.registerLayerDefinition(
                new ModelLayerLocation(ResourceLocation.parse("mixed_delight:chest_boat/durian"), "main"),
                ChestBoatModel::createBodyModel
        );
    }
}