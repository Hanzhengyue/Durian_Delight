package com.bruce.durian.integration.jei;

import com.bruce.durian.DurianDelight;
import com.bruce.durian.block.ModBlocks;
import com.bruce.durian.recipe.OvenRecipe;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;

public class OvenRecipeCategory implements IRecipeCategory<OvenRecipe> {

    public static final RecipeType<OvenRecipe> TYPE =
            RecipeType.create(DurianDelight.MOD_ID, "oven", OvenRecipe.class);

    private static final ResourceLocation FURNACE_TEXTURE =
            ResourceLocation.parse("minecraft:textures/gui/container/furnace.png");

    private final IDrawable icon;
    private final IDrawable slotDrawable;

    public OvenRecipeCategory(IGuiHelper helper) {
        this.icon = helper.createDrawableItemStack(new ItemStack(ModBlocks.OVEN.get()));
        this.slotDrawable = helper.getSlotDrawable();
    }

    @Override
    public RecipeType<OvenRecipe> getRecipeType() {
        return TYPE;
    }

    @Override
    public Component getTitle() {
        return Component.translatable("jei.durian_delight.oven");
    }

    @Override
    public IDrawable getIcon() {
        return icon;
    }

    @Override
    public int getWidth() {
        return 130;
    }

    @Override
    public int getHeight() {
        return 74;
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, OvenRecipe recipe, IFocusGroup focuses) {
        // 输入槽：3 列 2 行，最多 6 个食材
        int index = 0;
        for (Ingredient ingredient : recipe.getIngredients()) {
            if (index >= 6) break;
            int col = index % 3;
            int row = index / 3;
            builder.addSlot(RecipeIngredientRole.INPUT, 8 + col * 18, 8 + row * 18)
                    .setBackground(slotDrawable, -1, -1)
                    .addIngredients(ingredient);
            index++;
        }

        // 燃料示例
        builder.addSlot(RecipeIngredientRole.CATALYST, 70, 48)
                .setBackground(slotDrawable, -1, -1)
                .addItemStack(new ItemStack(Items.COAL));

        // 输出
        builder.addSlot(RecipeIngredientRole.OUTPUT, 100, 22)
                .setBackground(slotDrawable, -1, -1)
                .addItemStack(recipe.getResultItem(null));
    }

    @Override
    public void draw(OvenRecipe recipe, IRecipeSlotsView recipeSlotsView,
                     GuiGraphics guiGraphics, double mouseX, double mouseY) {
        int arrowX = 70;
        int arrowY = 22;
        int arrowW = 24;
        int arrowH = 16;

        guiGraphics.blit(FURNACE_TEXTURE, arrowX, arrowY, 79, 34, arrowW, arrowH);

        long periodNanos = 2_400_000_000L;
        float progress = (System.nanoTime() % periodNanos) / (float) periodNanos;
        int fillWidth = Math.min(arrowW, (int) (arrowW * progress));
        if (fillWidth > 0) {
            guiGraphics.blit(FURNACE_TEXTURE, arrowX, arrowY, 176, 14, fillWidth, arrowH);
        }

        int seconds = Math.max(1, recipe.getCookingTime() / 20);
        Component timeText = Component.literal(seconds + "s");
        var font = Minecraft.getInstance().font;
        int textX = arrowX + (arrowW - font.width(timeText)) / 2;
        guiGraphics.drawString(font, timeText, textX, arrowY + arrowH + 2, 0xFFAAAAAA, false);
    }
}