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

public class CurdlingRecipeSerializer implements RecipeSerializer<CurdlingRecipe> {

    private static final ResourceLocation DEFAULT_LIQUID_TEX =
            ResourceLocation.parse("minecraft:block/water_still");
    private static final ResourceLocation DEFAULT_CURD_TEX =
            ResourceLocation.parse("minecraft:block/snow");

    @Override
    public CurdlingRecipe fromJson(ResourceLocation id, JsonObject json) {
        Ingredient input = Ingredient.fromJson(json.get("input"));
        Ingredient catalyst = Ingredient.fromJson(json.get("catalyst"));
        Ingredient tool = json.has("tool") ? Ingredient.fromJson(json.get("tool")) : Ingredient.EMPTY;

        ItemStack result = readItemStack(json.get("result"));
        ItemStack container = json.has("container") ? readItemStack(json.get("container")) : ItemStack.EMPTY;

        int time = 2400;
        if (json.has("curdling_time")) {
            time = json.get("curdling_time").getAsInt();
        } else if (json.has("curdlingtime")) {
            time = json.get("curdlingtime").getAsInt();
        }

        int liquidColor = parseColor(json, "liquid_color", 0xFFFFFFFF);
        ResourceLocation liquidTexture = parseTexture(json, "liquid_texture", DEFAULT_LIQUID_TEX);

        int curdColor = parseColor(json, "curd_color", 0xFFF5F0DC);
        ResourceLocation curdTexture = parseTexture(json, "curd_texture", DEFAULT_CURD_TEX);

        float liquidOpacity = clamp(json.has("liquid_opacity")
                ? json.get("liquid_opacity").getAsFloat() : 1.0F, 0.0F, 1.0F);
        float curdOpacity = clamp(json.has("curd_opacity")
                ? json.get("curd_opacity").getAsFloat() : 1.0F, 0.0F, 1.0F);
        boolean renderCatalyst = true;
        if (json.has("render_catalyst")) {
            renderCatalyst = json.get("render_catalyst").getAsBoolean();
        }

        return new CurdlingRecipe(id, input, catalyst, tool, result, container, time,
                liquidColor, liquidTexture, curdColor, curdTexture,
                liquidOpacity, curdOpacity, renderCatalyst);
    }

    private ItemStack readItemStack(JsonElement element) {
        if (element == null) return ItemStack.EMPTY;

        if (element.isJsonPrimitive()) {
            Item item = ForgeRegistries.ITEMS.getValue(ResourceLocation.parse(element.getAsString()));
            return new ItemStack(item == null ? Items.AIR : item);
        }

        if (element.isJsonObject()) {
            JsonObject obj = element.getAsJsonObject();
            Item item = ForgeRegistries.ITEMS.getValue(
                    ResourceLocation.parse(obj.get("item").getAsString()));
            int count = obj.has("count") ? obj.get("count").getAsInt() : 1;
            return new ItemStack(item == null ? Items.AIR : item, count);
        }

        return ItemStack.EMPTY;
    }

    private int parseColor(JsonObject json, String key, int defaultValue) {
        if (!json.has(key)) return defaultValue;
        JsonElement el = json.get(key);

        if (el.isJsonPrimitive() && el.getAsJsonPrimitive().isString()) {
            String s = el.getAsString().replace("#", "");
            if (s.length() == 6) s = "FF" + s;
            if (s.length() == 8) {
                try {
                    return (int) Long.parseLong(s, 16);
                } catch (NumberFormatException ignored) {
                }
            }
            return defaultValue;
        }

        if (el.isJsonPrimitive() && el.getAsJsonPrimitive().isNumber()) {
            return el.getAsInt();
        }

        return defaultValue;
    }

    private ResourceLocation parseTexture(JsonObject json, String key, ResourceLocation defaultValue) {
        if (!json.has(key)) return defaultValue;
        try {
            return ResourceLocation.parse(json.get(key).getAsString());
        } catch (Exception e) {
            return defaultValue;
        }
    }

    private static float clamp(float value, float min, float max) {
        return Math.max(min, Math.min(max, value));
    }

    @Nullable
    @Override
    public CurdlingRecipe fromNetwork(ResourceLocation id, FriendlyByteBuf buf) {
        Ingredient input = Ingredient.fromNetwork(buf);
        Ingredient catalyst = Ingredient.fromNetwork(buf);
        Ingredient tool = Ingredient.fromNetwork(buf);
        ItemStack result = buf.readItem();
        ItemStack container = buf.readItem();
        int time = buf.readVarInt();
        int liquidColor = buf.readInt();
        ResourceLocation liquidTexture = buf.readResourceLocation();
        int curdColor = buf.readInt();
        ResourceLocation curdTexture = buf.readResourceLocation();
        float liquidOpacity = buf.readFloat();
        float curdOpacity = buf.readFloat();
        boolean renderCatalyst = buf.readBoolean();

        return new CurdlingRecipe(id, input, catalyst, tool, result, container, time,
                liquidColor, liquidTexture, curdColor, curdTexture,
                liquidOpacity, curdOpacity, renderCatalyst);
    }

    @Override
    public void toNetwork(FriendlyByteBuf buf, CurdlingRecipe recipe) {
        recipe.getInput().toNetwork(buf);
        recipe.getCatalyst().toNetwork(buf);
        recipe.getTool().toNetwork(buf);
        buf.writeItem(recipe.getResultItem(null));
        buf.writeItem(recipe.getContainer());
        buf.writeVarInt(recipe.getCurdlingTime());
        buf.writeInt(recipe.getLiquidColor());
        buf.writeResourceLocation(recipe.getLiquidTexture());
        buf.writeInt(recipe.getCurdColor());
        buf.writeResourceLocation(recipe.getCurdTexture());
        buf.writeFloat(recipe.getLiquidOpacity());
        buf.writeFloat(recipe.getCurdOpacity());
        buf.writeBoolean(recipe.isRenderCatalyst());
    }
}