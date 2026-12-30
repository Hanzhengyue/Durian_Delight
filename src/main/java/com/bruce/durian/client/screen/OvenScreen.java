package com.bruce.durian.client.screen;

import com.bruce.durian.block.entity.custom.OvenBlockEntity;
import com.bruce.durian.menu.OvenMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class OvenScreen extends AbstractContainerScreen<OvenMenu> {

    private static final ResourceLocation FURNACE_TEXTURE =
            ResourceLocation.parse("minecraft:textures/gui/container/furnace.png");
    private static final ResourceLocation INVENTORY_TEXTURE =
            ResourceLocation.parse("minecraft:textures/gui/container/inventory.png");

    // 输出槽放大后的尺寸（原版为 18），想更大可改成 26
    private static final int OUTPUT_SLOT_SIZE = 24;

    public OvenScreen(OvenMenu pMenu, Inventory pPlayerInventory, Component pTitle) {
        super(pMenu, pPlayerInventory, pTitle);
        this.imageWidth = 176;
        this.imageHeight = 166;
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        Slot outputSlot = this.menu.getSlot(OvenBlockEntity.OUTPUT_SLOT);
        OvenMenu.OutputSlot customSlot = (outputSlot instanceof OvenMenu.OutputSlot os) ? os : null;

        // super.render 期间隐藏输出槽物品，避免原版按 16x16 绘制
        if (customSlot != null) {
            customSlot.setHideItem(true);
        }

        super.render(guiGraphics, mouseX, mouseY, partialTick);

        if (customSlot != null) {
            customSlot.setHideItem(false);
        }

        // 恢复后手动放大渲染输出槽物品
        renderLargeOutputSlot(guiGraphics, outputSlot);
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTick, int mouseX, int mouseY) {
        int x = leftPos;
        int y = topPos;

        // 主面板
        guiGraphics.fill(x, y, x + imageWidth, y + imageHeight, 0xFFC6C6C6);
        guiGraphics.fill(x, y, x + imageWidth, y + 2, 0xFFFFFFFF);
        guiGraphics.fill(x, y, x + 2, y + imageHeight, 0xFFFFFFFF);
        guiGraphics.fill(x, y + imageHeight - 2, x + imageWidth, y + imageHeight, 0xFF555555);
        guiGraphics.fill(x + imageWidth - 2, y, x + imageWidth, y + imageHeight, 0xFF555555);

        // 槽位背景
        for (Slot slot : this.menu.slots) {
            if (!slot.isActive()) continue;

            if (slot.index == OvenBlockEntity.OUTPUT_SLOT) {
                // 输出槽：将原版 18x18 槽位贴图等比放大到 OUTPUT_SLOT_SIZE
                int delta = OUTPUT_SLOT_SIZE - 18;
                int outX = x + slot.x - 1 - delta / 2;
                int outY = y + slot.y - 1 - delta / 2;

                guiGraphics.blit(
                        INVENTORY_TEXTURE,
                        outX, outY,
                        OUTPUT_SLOT_SIZE, OUTPUT_SLOT_SIZE,
                        7.0F, 83.0F,
                        18, 18,
                        256, 256
                );
            } else {
                // 其他槽位：原版 18x18
                guiGraphics.blit(
                        INVENTORY_TEXTURE,
                        x + slot.x - 1,
                        y + slot.y - 1,
                        7, 83,
                        18, 18
                );
            }
        }

        // 箭头
        int arrowX = x + 92;
        int arrowY = y + 27;
        guiGraphics.blit(FURNACE_TEXTURE, arrowX, arrowY, 79, 34, 24, 16);

        int total = menu.getCookingTotalTime();
        if (total > 0 && menu.getCookingProgress() > 0) {
            int fill = Math.min(24, menu.getCookingProgress() * 24 / total);
            if (fill > 0) {
                guiGraphics.blit(FURNACE_TEXTURE, arrowX, arrowY, 176, 14, fill, 16);
            }
        }

        // 火焰
        int flameX = x + 50;
        int flameY = y + 56;

        // 灰色空火焰
        guiGraphics.blit(FURNACE_TEXTURE, flameX, flameY, 56, 36, 14, 14);

        // 彩色火焰，随燃料减少从下往上缩短
        if (menu.isLit()) {
            int k = menu.getLitProgress();
            if (k > 0) {
                guiGraphics.blit(
                        FURNACE_TEXTURE,
                        flameX,
                        flameY + 12 - k,
                        176,
                        12 - k,
                        14,
                        k + 1
                );
            }
        }
    }

    private void renderLargeOutputSlot(GuiGraphics guiGraphics, Slot slot) {
        ItemStack stack = slot.getItem();
        if (stack.isEmpty()) {
            return;
        }

        float scale = (float) OUTPUT_SLOT_SIZE / 18.0F;
        float centerX = leftPos + slot.x + 8.0F;
        float centerY = topPos + slot.y + 8.0F;

        guiGraphics.pose().pushPose();
        guiGraphics.pose().translate(centerX, centerY, 0.0F);
        guiGraphics.pose().scale(scale, scale, 1.0F);
        guiGraphics.pose().translate(-centerX, -centerY, 0.0F);

        // 注意：renderItem / renderItemDecorations 使用屏幕绝对坐标
        guiGraphics.renderItem(stack, leftPos + slot.x, topPos + slot.y);
        guiGraphics.renderItemDecorations(this.font, stack, leftPos + slot.x, topPos + slot.y);

        guiGraphics.pose().popPose();
    }

    @Override
    protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        guiGraphics.drawString(this.font, this.title, 8, 5, 0x404040, false);
        guiGraphics.drawString(this.font, this.playerInventoryTitle, 8, 72, 0x404040, false);
    }
}