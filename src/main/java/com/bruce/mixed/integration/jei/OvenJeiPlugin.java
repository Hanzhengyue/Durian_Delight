package com.bruce.mixed.integration.jei;

import com.bruce.mixed.MixedDelight;
import com.bruce.mixed.block.ModBlocks;
import com.bruce.mixed.client.screen.OvenScreen;
import com.bruce.mixed.recipe.ModRecipes;
import com.bruce.mixed.recipe.OvenRecipe;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.registration.IGuiHandlerRegistration;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeManager;

import java.util.List;

@JeiPlugin
public class OvenJeiPlugin implements IModPlugin {

    @Override
    public ResourceLocation getPluginUid() {
        return ResourceLocation.parse(MixedDelight.MOD_ID + ":oven_jei_plugin");
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        IGuiHelper helper = registration.getJeiHelpers().getGuiHelper();
        registration.addRecipeCategories(new OvenRecipeCategory(helper));
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        Minecraft mc = Minecraft.getInstance();

        RecipeManager manager = null;
        if (mc.level != null) {
            manager = mc.level.getRecipeManager();
        } else if (mc.getSingleplayerServer() != null) {
            manager = mc.getSingleplayerServer().getRecipeManager();
        }

        if (manager == null) {
            return;
        }

        List<OvenRecipe> recipes = manager.getAllRecipesFor(ModRecipes.OVEN_TYPE.get());
        registration.addRecipes(OvenRecipeCategory.TYPE, recipes);
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        registration.addRecipeCatalyst(
                new ItemStack(ModBlocks.OVEN.get()),
                OvenRecipeCategory.TYPE
        );
    }
    @Override
    public void registerGuiHandlers(IGuiHandlerRegistration registration) {
        // 注册点击区域：烤炉Screen、箭头在GUI内的相对坐标X/Y、宽度、高度、配方类型
        registration.addRecipeClickArea(
                OvenScreen.class,
                92, 27,   // 箭头左上角在GUI内的相对坐标（与你OvenScreen中arrowX/Y一致）
                24, 16,   // 箭头宽度和高度
                OvenRecipeCategory.TYPE
        );
    }
}