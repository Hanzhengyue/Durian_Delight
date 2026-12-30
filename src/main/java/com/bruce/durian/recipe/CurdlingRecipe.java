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

public class CurdlingRecipe implements Recipe<Container> {

    private final ResourceLocation id;
    private final Ingredient input;
    private final Ingredient catalyst;
    private final Ingredient tool;
    private final ItemStack result;
    private final ItemStack container;
    private final int curdlingTime;

    // 渲染信息
    private final int liquidColor;
    private final ResourceLocation liquidTexture;
    private final int curdColor;
    private final ResourceLocation curdTexture;

    // ⭐ 新增
    private final float liquidOpacity;
    private final float curdOpacity;
    private final boolean renderCatalyst;

    public CurdlingRecipe(ResourceLocation id,
                          Ingredient input,
                          Ingredient catalyst,
                          Ingredient tool,
                          ItemStack result,
                          ItemStack container,
                          int curdlingTime,
                          int liquidColor,
                          ResourceLocation liquidTexture,
                          int curdColor,
                          ResourceLocation curdTexture,
                          float liquidOpacity,
                          float curdOpacity,
                          boolean renderCatalyst) {
        this.id = id;
        this.input = input;
        this.catalyst = catalyst;
        this.tool = tool;
        this.result = result;
        this.container = container;
        this.curdlingTime = curdlingTime;
        this.liquidColor = liquidColor;
        this.liquidTexture = liquidTexture;
        this.curdColor = curdColor;
        this.curdTexture = curdTexture;
        this.liquidOpacity = liquidOpacity;
        this.curdOpacity = curdOpacity;
        this.renderCatalyst = renderCatalyst;
    }

    public Ingredient getInput() { return input; }
    public Ingredient getCatalyst() { return catalyst; }
    public Ingredient getTool() { return tool; }
    public ItemStack getContainer() { return container.copy(); }
    public int getCurdlingTime() { return curdlingTime; }

    public int getLiquidColor() { return liquidColor; }
    public ResourceLocation getLiquidTexture() { return liquidTexture; }
    public int getCurdColor() { return curdColor; }
    public ResourceLocation getCurdTexture() { return curdTexture; }

    public float getLiquidOpacity() { return liquidOpacity; }
    public float getCurdOpacity() { return curdOpacity; }
    public boolean isRenderCatalyst() { return renderCatalyst; }

    @Override
    public boolean matches(Container container, Level level) {
        return input.test(container.getItem(0));
    }

    @Override
    public ItemStack assemble(Container container, RegistryAccess registryAccess) {
        return result.copy();
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return true;
    }

    @Override
    public ItemStack getResultItem(RegistryAccess registryAccess) {
        return result.copy();
    }

    @Override
    public NonNullList<Ingredient> getIngredients() {
        NonNullList<Ingredient> list = NonNullList.create();
        list.add(input);
        return list;
    }

    @Override
    public boolean isSpecial() {
        return true;
    }

    @Override
    public ResourceLocation getId() {
        return id;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return ModRecipes.CURDLING_SERIALIZER.get();
    }

    @Override
    public RecipeType<?> getType() {
        return ModRecipes.CURDLING_TYPE.get();
    }
}