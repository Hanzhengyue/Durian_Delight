package com.bruce.durian.recipe;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraftforge.registries.ForgeRegistries;
import org.jetbrains.annotations.Nullable;

public class DryingRecipeSerializer implements RecipeSerializer<DryingRecipe> {

    @Override
    public DryingRecipe fromJson(ResourceLocation id, JsonObject json) {
        Ingredient ingredient = Ingredient.fromJson(json.get("ingredient"));

        ItemStack result = ItemStack.EMPTY;
        JsonElement resultElement = json.get("result");
        if (resultElement != null) {
            if (resultElement.isJsonPrimitive()) {
                Item item = ForgeRegistries.ITEMS.getValue(
                        ResourceLocation.parse(resultElement.getAsString()));
                result = new ItemStack(item == null ? Items.AIR : item);
            } else if (resultElement.isJsonObject()) {
                JsonObject resultObj = resultElement.getAsJsonObject();
                Item item = ForgeRegistries.ITEMS.getValue(
                        ResourceLocation.parse(resultObj.get("item").getAsString()));
                int count = resultObj.has("count") ? resultObj.get("count").getAsInt() : 1;
                result = new ItemStack(item == null ? Items.AIR : item, count);
            }
        }

        int dryingTime = 2400;
        if (json.has("drying_time")) {
            dryingTime = json.get("drying_time").getAsInt();
        } else if (json.has("dryingtime")) {
            dryingTime = json.get("dryingtime").getAsInt();
        }

        return new DryingRecipe(id, ingredient, result, dryingTime);
    }

    @Nullable
    @Override
    public DryingRecipe fromNetwork(ResourceLocation id, FriendlyByteBuf buf) {
        Ingredient ingredient = Ingredient.fromNetwork(buf);
        ItemStack result = buf.readItem();
        int dryingTime = buf.readVarInt();
        return new DryingRecipe(id, ingredient, result, dryingTime);
    }

    @Override
    public void toNetwork(FriendlyByteBuf buf, DryingRecipe recipe) {
        recipe.getIngredient().toNetwork(buf);
        buf.writeItem(recipe.getResultItem(null));
        buf.writeVarInt(recipe.getDryingTime());
    }
}