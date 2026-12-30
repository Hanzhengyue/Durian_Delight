package com.bruce.durian.client.renderer;

import com.bruce.durian.block.custom.BarrelBlock;
import com.bruce.durian.block.entity.custom.BarrelBlockEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import org.joml.Matrix3f;
import org.joml.Matrix4f;

public class BarrelRenderer implements BlockEntityRenderer<BarrelBlockEntity> {

    private static final ResourceLocation FALLBACK_TEX =
            ResourceLocation.parse("minecraft:block/water_still");

    public BarrelRenderer(BlockEntityRendererProvider.Context context) {
    }

    @Override
    public void render(BarrelBlockEntity be, float partialTick, PoseStack poseStack,
                       MultiBufferSource buffer, int packedLight, int packedOverlay) {
        BlockState state = be.getBlockState();
        if (!(state.getBlock() instanceof BarrelBlock)) {
            return;
        }

        int stage = state.getValue(BarrelBlock.STAGE);
        if (stage == BarrelBlock.STAGE_EMPTY) {
            return;
        }

        boolean ready = stage == BarrelBlock.STAGE_READY;
        ResourceLocation texture = ready ? be.getCurdTexture() : be.getLiquidTexture();
        int color = ready ? be.getCurdColor() : be.getLiquidColor();
        float opacity = ready ? be.getCurdOpacity() : be.getLiquidOpacity();

        opacity = Math.max(0.0F, Math.min(1.0F, opacity));
        boolean translucent = opacity < 0.999F;

        TextureAtlasSprite sprite = Minecraft.getInstance()
                .getTextureAtlas(InventoryMenu.BLOCK_ATLAS)
                .apply(texture == null ? FALLBACK_TEX : texture);

        float y = ready ? 0.70F : 0.75F;
        float x1 = 0.14F;
        float x2 = 0.86F;
        float z1 = 0.14F;
        float z2 = 0.86F;

        VertexConsumer consumer = buffer.getBuffer(
                translucent
                        ? RenderType.entityTranslucent(InventoryMenu.BLOCK_ATLAS)
                        : RenderType.entitySolid(InventoryMenu.BLOCK_ATLAS)
        );

        PoseStack.Pose pose = poseStack.last();
        Matrix4f matrix4f = pose.pose();
        Matrix3f matrix3f = pose.normal();

        int r = (color >> 16) & 0xFF;
        int g = (color >> 8) & 0xFF;
        int b = color & 0xFF;
        int a = translucent ? Math.max(0, Math.min(255, (int) (255 * opacity))) : 255;

        float u0 = sprite.getU0();
        float u1 = sprite.getU1();
        float v0 = sprite.getV0();
        float v1 = sprite.getV1();

        // 顶面
        consumer.vertex(matrix4f, x1, y, z1).color(r, g, b, a).uv(u0, v0)
                .overlayCoords(packedOverlay).uv2(packedLight).normal(matrix3f, 0, 1, 0).endVertex();
        consumer.vertex(matrix4f, x1, y, z2).color(r, g, b, a).uv(u0, v1)
                .overlayCoords(packedOverlay).uv2(packedLight).normal(matrix3f, 0, 1, 0).endVertex();
        consumer.vertex(matrix4f, x2, y, z2).color(r, g, b, a).uv(u1, v1)
                .overlayCoords(packedOverlay).uv2(packedLight).normal(matrix3f, 0, 1, 0).endVertex();
        consumer.vertex(matrix4f, x2, y, z1).color(r, g, b, a).uv(u1, v0)
                .overlayCoords(packedOverlay).uv2(packedLight).normal(matrix3f, 0, 1, 0).endVertex();

        // 四个侧面
        float yBottom = 0.35F;

        // 北面
        consumer.vertex(matrix4f, x1, y, z1).color(r, g, b, a).uv(u0, v0)
                .overlayCoords(packedOverlay).uv2(packedLight).normal(matrix3f, 0, 0, -1).endVertex();
        consumer.vertex(matrix4f, x1, yBottom, z1).color(r, g, b, a).uv(u0, v1)
                .overlayCoords(packedOverlay).uv2(packedLight).normal(matrix3f, 0, 0, -1).endVertex();
        consumer.vertex(matrix4f, x2, yBottom, z1).color(r, g, b, a).uv(u1, v1)
                .overlayCoords(packedOverlay).uv2(packedLight).normal(matrix3f, 0, 0, -1).endVertex();
        consumer.vertex(matrix4f, x2, y, z1).color(r, g, b, a).uv(u1, v0)
                .overlayCoords(packedOverlay).uv2(packedLight).normal(matrix3f, 0, 0, -1).endVertex();

        // 南面
        consumer.vertex(matrix4f, x2, y, z2).color(r, g, b, a).uv(u0, v0)
                .overlayCoords(packedOverlay).uv2(packedLight).normal(matrix3f, 0, 0, 1).endVertex();
        consumer.vertex(matrix4f, x2, yBottom, z2).color(r, g, b, a).uv(u0, v1)
                .overlayCoords(packedOverlay).uv2(packedLight).normal(matrix3f, 0, 0, 1).endVertex();
        consumer.vertex(matrix4f, x1, yBottom, z2).color(r, g, b, a).uv(u1, v1)
                .overlayCoords(packedOverlay).uv2(packedLight).normal(matrix3f, 0, 0, 1).endVertex();
        consumer.vertex(matrix4f, x1, y, z2).color(r, g, b, a).uv(u1, v0)
                .overlayCoords(packedOverlay).uv2(packedLight).normal(matrix3f, 0, 0, 1).endVertex();

        // 西面
        consumer.vertex(matrix4f, x1, y, z2).color(r, g, b, a).uv(u0, v0)
                .overlayCoords(packedOverlay).uv2(packedLight).normal(matrix3f, -1, 0, 0).endVertex();
        consumer.vertex(matrix4f, x1, yBottom, z2).color(r, g, b, a).uv(u0, v1)
                .overlayCoords(packedOverlay).uv2(packedLight).normal(matrix3f, -1, 0, 0).endVertex();
        consumer.vertex(matrix4f, x1, yBottom, z1).color(r, g, b, a).uv(u1, v1)
                .overlayCoords(packedOverlay).uv2(packedLight).normal(matrix3f, -1, 0, 0).endVertex();
        consumer.vertex(matrix4f, x1, y, z1).color(r, g, b, a).uv(u1, v0)
                .overlayCoords(packedOverlay).uv2(packedLight).normal(matrix3f, -1, 0, 0).endVertex();

        // 东面
        consumer.vertex(matrix4f, x2, y, z1).color(r, g, b, a).uv(u0, v0)
                .overlayCoords(packedOverlay).uv2(packedLight).normal(matrix3f, 1, 0, 0).endVertex();
        consumer.vertex(matrix4f, x2, yBottom, z1).color(r, g, b, a).uv(u0, v1)
                .overlayCoords(packedOverlay).uv2(packedLight).normal(matrix3f, 1, 0, 0).endVertex();
        consumer.vertex(matrix4f, x2, yBottom, z2).color(r, g, b, a).uv(u1, v1)
                .overlayCoords(packedOverlay).uv2(packedLight).normal(matrix3f, 1, 0, 0).endVertex();
        consumer.vertex(matrix4f, x2, y, z2).color(r, g, b, a).uv(u1, v0)
                .overlayCoords(packedOverlay).uv2(packedLight).normal(matrix3f, 1, 0, 0).endVertex();

        // 凝固等待阶段，且配方允许时，平放渲染催化剂
        if (stage == BarrelBlock.STAGE_WAITING && be.isRenderCatalyst()) {
            ItemStack catalyst = be.getCatalystUsed();
            if (!catalyst.isEmpty() && be.getLevel() != null) {
                poseStack.pushPose();

                float time = (be.getLevel().getGameTime() % 3600) + partialTick;
                double bob = Math.sin(time * 0.1D) * 0.01D;

                poseStack.translate(0.5D, y + 0.015D + bob, 0.5D);

                poseStack.mulPose(Axis.YP.rotationDegrees(time * 0.5f));
                poseStack.mulPose(Axis.XP.rotationDegrees(-90.0F));

                poseStack.scale(0.55F, 0.55F, 0.55F);

                Minecraft.getInstance().getItemRenderer().renderStatic(
                        catalyst,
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
    }
}