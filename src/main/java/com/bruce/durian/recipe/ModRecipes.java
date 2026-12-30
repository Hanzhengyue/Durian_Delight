package com.bruce.durian.recipe;

import com.bruce.durian.DurianDelight;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModRecipes {

    public static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS =
            DeferredRegister.create(ForgeRegistries.RECIPE_SERIALIZERS, DurianDelight.MOD_ID);

    public static final DeferredRegister<RecipeType<?>> TYPES =
            DeferredRegister.create(ForgeRegistries.RECIPE_TYPES, DurianDelight.MOD_ID);

    // 烤炉
    public static final RegistryObject<RecipeSerializer<OvenRecipe>> OVEN_SERIALIZER =
            SERIALIZERS.register("oven", OvenRecipeSerializer::new);

    public static final RegistryObject<RecipeType<OvenRecipe>> OVEN_TYPE =
            TYPES.register("oven", () -> new RecipeType<>() {
                @Override
                public String toString() {
                    return DurianDelight.MOD_ID + ":oven";
                }
            });

    //  晾干架
    public static final RegistryObject<RecipeSerializer<DryingRecipe>> DRYING_SERIALIZER =
            SERIALIZERS.register("drying", DryingRecipeSerializer::new);

    public static final RegistryObject<RecipeType<DryingRecipe>> DRYING_TYPE =
            TYPES.register("drying", () -> new RecipeType<>() {
                @Override
                public String toString() {
                    return DurianDelight.MOD_ID + ":drying";
                }
            });
    //凝乳桶
    public static final RegistryObject<RecipeSerializer<CurdlingRecipe>> CURDLING_SERIALIZER =
            SERIALIZERS.register("curdling",CurdlingRecipeSerializer::new);

    public static final RegistryObject<RecipeType<CurdlingRecipe>> CURDLING_TYPE =
            TYPES.register("curdling", () -> new RecipeType<>() {
                @Override
                public String toString() {
                    return DurianDelight.MOD_ID + ":curdling";
                }
            });
}