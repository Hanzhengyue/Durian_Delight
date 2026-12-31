package com.bruce.mixed.item;

import net.minecraft.world.food.FoodProperties;

public class ModFoods {
    public static final FoodProperties DURIAN_FLESH = new FoodProperties.Builder().nutrition(4).saturationMod(0.5F).build();
    public static final FoodProperties BAKED_DURIAN_FLESH = new FoodProperties.Builder().nutrition(8).saturationMod(0.6F).build();
    public static final FoodProperties HUGE_DURIAN_FLESH = new FoodProperties.Builder().nutrition(16).saturationMod(1.2F).build();
    public static final FoodProperties DURIAN_PASTRY = new FoodProperties.Builder().nutrition(6).saturationMod(0.6F).build();
    public static final FoodProperties DURIAN_PIZZA_PIECE = new FoodProperties.Builder().nutrition(5).saturationMod(0.6F).build();
    public static final FoodProperties BAKED_COW_STOMACH = new FoodProperties.Builder().nutrition(4).saturationMod(0.5F).build();
    public static final FoodProperties JAM_SPATULA = new FoodProperties.Builder().nutrition(4).saturationMod(0.3F).fast().build();

}
