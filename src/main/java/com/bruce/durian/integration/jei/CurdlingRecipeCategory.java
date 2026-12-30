package com.bruce.durian.integration.jei;

import com.bruce.durian.DurianDelight;
import com.bruce.durian.block.ModBlocks;
import com.bruce.durian.recipe.CurdlingRecipe;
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

public class CurdlingRecipeCategory implements IRecipeCategory<CurdlingRecipe> {

    public static final RecipeType<CurdlingRecipe> TYPE =
            RecipeType.create(DurianDelight.MOD_ID, "curdling", CurdlingRecipe.class);

    private static final ResourceLocation FURNACE_TEXTURE =
            ResourceLocation.parse("minecraft:textures/gui/container/furnace.png");

    private final IDrawable icon;
    private final IDrawable slotDrawable;

    public CurdlingRecipeCategory(IGuiHelper helper) {
        this.icon = helper.createDrawableItemStack(new ItemStack(ModBlocks.WOOD_BARREL.get()));
        this.slotDrawable = helper.getSlotDrawable();
    }

    @Override
    public RecipeType<CurdlingRecipe> getRecipeType() {
        return TYPE;
    }

    @Override
    public Component getTitle() {
        return Component.translatable("jei.durian_delight.curdling");
    }

    @Override
    public IDrawable getIcon() {
        return icon;
    }

    @Override
    public int getWidth() {
        return 154;
    }

    @Override
    public int getHeight() {
        return 70;
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, CurdlingRecipe recipe, IFocusGroup focuses) {
        // 原料
        builder.addSlot(RecipeIngredientRole.INPUT, 8, 26)
                .setBackground(slotDrawable, -1, -1)
                .addIngredients(recipe.getInput());

        // 凝固剂
        builder.addSlot(RecipeIngredientRole.INPUT, 66, 4)
                .setBackground(slotDrawable, -1, -1)
                .addIngredients(recipe.getCatalyst());

        // 凝固产物
        builder.addSlot(RecipeIngredientRole.OUTPUT, 98, 26)
                .setBackground(slotDrawable, -1, -1)
                .addItemStack(recipe.getResultItem(null));

        // 取出工具
        if (recipe.getTool().getItems().length > 0) {
            builder.addSlot(RecipeIngredientRole.CATALYST, 124, 26)
                    .setBackground(slotDrawable, -1, -1)
                    .addIngredients(recipe.getTool());
        }

        // 倒入后返还的容器
        if (!recipe.getContainer().isEmpty()) {
            builder.addSlot(RecipeIngredientRole.RENDER_ONLY, 8, 48)
                    .setBackground(slotDrawable, -1, -1)
                    .addItemStack(recipe.getContainer());
        }
    }

    @Override
    public void draw(CurdlingRecipe recipe, IRecipeSlotsView recipeSlotsView,
                     GuiGraphics guiGraphics, double mouseX, double mouseY) {
        // 中间的木桶图标
        ItemStack barrelStack = new ItemStack(ModBlocks.WOOD_BARREL.get());
        guiGraphics.renderItem(barrelStack, 40, 26);

        // 原版熔炉箭头
        int arrowX = 64;
        int arrowY = 26;
        int arrowW = 24;
        int arrowH = 16;

        guiGraphics.blit(FURNACE_TEXTURE, arrowX, arrowY, 79, 34, arrowW, arrowH);

        // 动态进度箭头
        long periodNanos = 2_400_000_000L;
        float progress = (System.nanoTime() % periodNanos) / (float) periodNanos;
        int fillWidth = Math.min(arrowW, (int) (arrowW * progress));
        if (fillWidth > 0) {
            guiGraphics.blit(FURNACE_TEXTURE, arrowX, arrowY, 176, 14, fillWidth, arrowH);
        }

        // 箭头下方显示时间
        int totalTicks = Math.max(1, recipe.getCurdlingTime());
        int totalSeconds = totalTicks / 20;
        String timeStr;
        if (totalSeconds >= 60) {
            int min = totalSeconds / 60;
            int sec = totalSeconds % 60;
            timeStr = sec == 0 ? min + "min" : min + "m" + sec + "s";
        } else {
            timeStr = totalSeconds + "s";
        }

        Component timeText = Component.literal(timeStr);
        var font = Minecraft.getInstance().font;
        int textX = arrowX + (arrowW - font.width(timeText)) / 2;
        guiGraphics.drawString(font, timeText, textX, arrowY + arrowH + 3, 0xFFAAAAAA, false);

        //上方液体颜色，下方凝乳颜色
        int liquidColor = applyOpacity(recipe.getLiquidColor(), recipe.getLiquidOpacity());
        int curdColor = applyOpacity(recipe.getCurdColor(), recipe.getCurdOpacity());

        guiGraphics.fill(40, 44, 56, 47, liquidColor);
        guiGraphics.fill(40, 49, 56, 52, curdColor);
        guiGraphics.renderOutline(40, 44, 16, 8, 0xFF555555);
    }
    private static int applyOpacity(int color, float opacity) {
        int a = (color >> 24) & 0xFF;
        a = Math.max(0, Math.min(255, (int) (a * opacity)));
        return (a << 24) | (color & 0x00FFFFFF);
    }
}