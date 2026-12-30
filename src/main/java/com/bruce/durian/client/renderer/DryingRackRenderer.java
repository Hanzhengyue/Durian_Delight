package com.bruce.durian.client.renderer;

import com.bruce.durian.block.custom.DryingRackBlock;
import com.bruce.durian.block.entity.custom.DryingRackBlockEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

public class DryingRackRenderer implements BlockEntityRenderer<DryingRackBlockEntity> {

    public DryingRackRenderer(BlockEntityRendererProvider.Context context) {
    }

    @Override
    public void render(DryingRackBlockEntity be, float partialTick, PoseStack poseStack,
                       MultiBufferSource buffer, int packedLight, int packedOverlay) {
        if (be.getLevel() == null || !be.hasItem()) {
            return;
        }

        // ⭐ 根据是否风干自动显示输入或输出物品
        ItemStack stack = be.getDisplayItem(be.getLevel().getGameTime());
        if (stack.isEmpty()) {
            return;
        }

        // 跟随晾干架朝向
        Direction facing = be.getBlockState().getValue(DryingRackBlock.FACING);
        int yRot = switch (facing) {
            case EAST -> 90;
            case SOUTH -> 180;
            case WEST -> 270;
            default -> 0;
        };

        poseStack.pushPose();

        // 架子中心
        poseStack.translate(0.5D, 0.75D, 0.5D);
        poseStack.mulPose(Axis.YP.rotationDegrees(-yRot));

        // 物品缩放
        poseStack.scale(0.5F, 0.5F, 0.5F);

        Minecraft.getInstance().getItemRenderer().renderStatic(
                stack,
                ItemDisplayContext.FIXED,
                packedLight,
                packedOverlay,
                poseStack,
                buffer,
                be.getLevel(),
                0
        );

        poseStack.popPose();
    }
}