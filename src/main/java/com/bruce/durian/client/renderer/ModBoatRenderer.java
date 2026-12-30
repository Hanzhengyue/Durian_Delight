package com.bruce.durian.client.renderer;

import com.mojang.datafixers.util.Pair;
import net.minecraft.client.model.BoatModel;
import net.minecraft.client.model.ChestBoatModel;
import net.minecraft.client.model.ListModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.BoatRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.vehicle.Boat;

public class ModBoatRenderer extends BoatRenderer {

    private final Pair<ResourceLocation, ListModel<Boat>> boatResources;

    public ModBoatRenderer(EntityRendererProvider.Context context, boolean chest) {
        super(context, chest);

        ModelLayerLocation layer = chest
                ? new ModelLayerLocation(ResourceLocation.parse("durian_delight:chest_boat/durian"), "main")
                : new ModelLayerLocation(ResourceLocation.parse("durian_delight:boat/durian"), "main");

        this.boatResources = Pair.of(
                chest
                        ? ResourceLocation.parse("durian_delight:textures/entity/chest_boat/durian.png")
                        : ResourceLocation.parse("durian_delight:textures/entity/boat/durian.png"),
                chest
                        ? new ChestBoatModel(context.bakeLayer(layer))
                        : new BoatModel(context.bakeLayer(layer))
        );
    }

    @Override
    public Pair<ResourceLocation, ListModel<Boat>> getModelWithLocation(Boat boat) {
        return boatResources;
    }
}