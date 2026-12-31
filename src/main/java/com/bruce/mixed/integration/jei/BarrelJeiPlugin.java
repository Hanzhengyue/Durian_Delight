package com.bruce.mixed.integration.jei;

import com.bruce.mixed.MixedDelight;
import com.bruce.mixed.block.ModBlocks;
import com.bruce.mixed.recipe.CurdlingRecipe;
import com.bruce.mixed.recipe.ModRecipes;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeManager;

import java.util.List;

@JeiPlugin
public class BarrelJeiPlugin implements IModPlugin {

    @Override
    public ResourceLocation getPluginUid() {
        return ResourceLocation.parse(MixedDelight.MOD_ID + ":barrel_jei_plugin");
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        IGuiHelper helper = registration.getJeiHelpers().getGuiHelper();
        registration.addRecipeCategories(new CurdlingRecipeCategory(helper));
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

        List<CurdlingRecipe> recipes = manager.getAllRecipesFor(ModRecipes.CURDLING_TYPE.get());
        registration.addRecipes(CurdlingRecipeCategory.TYPE, recipes);
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        registration.addRecipeCatalyst(
                new ItemStack(ModBlocks.WOOD_BARREL.get()),
                CurdlingRecipeCategory.TYPE
        );
    }
}