package com.bruce.durian.recipe;

import net.minecraft.core.NonNullList;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;

public class OvenRecipe implements Recipe<Container> {

    private final ResourceLocation id;
    private final NonNullList<Ingredient> ingredients;
    private final ItemStack output;
    private final int cookingTime;

    public OvenRecipe(ResourceLocation id, NonNullList<Ingredient> ingredients, ItemStack output, int cookingTime) {
        this.id = id;
        this.ingredients = ingredients;
        this.output = output;
        this.cookingTime = cookingTime;
    }

    public int getCookingTime() {
        return cookingTime;
    }

    @Override
    public NonNullList<Ingredient> getIngredients() {
        return ingredients;
    }

    @Override
    public boolean matches(Container container, Level level) {
        int size = container.getContainerSize();
        int[] counts = new int[size];
        for (int i = 0; i < size; i++) {
            counts[i] = container.getItem(i).getCount();
        }

        for (Ingredient ingredient : ingredients) {
            boolean matched = false;
            for (int i = 0; i < size; i++) {
                if (counts[i] > 0 && ingredient.test(container.getItem(i))) {
                    counts[i]--;
                    matched = true;
                    break;
                }
            }
            if (!matched) {
                return false;
            }
        }
        return true;
    }

    public void consumeInputs(Container container) {
        int size = container.getContainerSize();
        int[] counts = new int[size];
        for (int i = 0; i < size; i++) {
            counts[i] = container.getItem(i).getCount();
        }

        for (Ingredient ingredient : ingredients) {
            for (int i = 0; i < size; i++) {
                if (counts[i] > 0 && ingredient.test(container.getItem(i))) {
                    counts[i]--;
                    container.removeItem(i, 1);
                    break;
                }
            }
        }
    }

    @Override
    public ItemStack assemble(Container container, RegistryAccess registryAccess) {
        return output.copy();
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return true;
    }

    @Override
    public ItemStack getResultItem(RegistryAccess registryAccess) {
        return output.copy();
    }

    @Override
    public ResourceLocation getId() {
        return id;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return ModRecipes.OVEN_SERIALIZER.get();
    }

    @Override
    public RecipeType<?> getType() {
        return ModRecipes.OVEN_TYPE.get();
    }
}