package com.bruce.durian.recipe;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.minecraft.core.NonNullList;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraftforge.registries.ForgeRegistries;
import org.jetbrains.annotations.Nullable;

public class OvenRecipeSerializer implements RecipeSerializer<OvenRecipe> {

    @Override
    public OvenRecipe fromJson(ResourceLocation id, JsonObject json) {
        NonNullList<Ingredient> ingredients = NonNullList.create();

        if (json.has("ingredients")) {
            JsonArray array = json.getAsJsonArray("ingredients");
            for (JsonElement element : array) {
                ingredients.add(Ingredient.fromJson(element));
            }
        } else if (json.has("ingredient")) {
            ingredients.add(Ingredient.fromJson(json.get("ingredient")));
        }

        ItemStack output = ItemStack.EMPTY;
        JsonElement resultElement = json.get("result");
        if (resultElement != null) {
            if (resultElement.isJsonPrimitive()) {
                Item item = ForgeRegistries.ITEMS.getValue(
                        ResourceLocation.parse(resultElement.getAsString()));
                output = new ItemStack(item == null ? Items.AIR : item);
            } else if (resultElement.isJsonObject()) {
                JsonObject resultObj = resultElement.getAsJsonObject();
                Item item = ForgeRegistries.ITEMS.getValue(
                        ResourceLocation.parse(resultObj.get("item").getAsString()));
                int count = resultObj.has("count") ? resultObj.get("count").getAsInt() : 1;
                output = new ItemStack(item == null ? Items.AIR : item, count);
            }
        }

        int cookingTime = 200;
        if (json.has("cookingtime")) {
            cookingTime = json.get("cookingtime").getAsInt();
        } else if (json.has("cooking_time")) {
            cookingTime = json.get("cooking_time").getAsInt();
        }

        return new OvenRecipe(id, ingredients, output, cookingTime);
    }

    @Nullable
    @Override
    public OvenRecipe fromNetwork(ResourceLocation id, FriendlyByteBuf buf) {
        int size = buf.readVarInt();
        NonNullList<Ingredient> ingredients = NonNullList.create();
        for (int i = 0; i < size; i++) {
            ingredients.add(Ingredient.fromNetwork(buf));
        }
        ItemStack output = buf.readItem();
        int cookingTime = buf.readVarInt();
        return new OvenRecipe(id, ingredients, output, cookingTime);
    }

    @Override
    public void toNetwork(FriendlyByteBuf buf, OvenRecipe recipe) {
        buf.writeVarInt(recipe.getIngredients().size());
        for (Ingredient ingredient : recipe.getIngredients()) {
            ingredient.toNetwork(buf);
        }
        buf.writeItem(recipe.getResultItem(null));
        buf.writeVarInt(recipe.getCookingTime());
    }
}