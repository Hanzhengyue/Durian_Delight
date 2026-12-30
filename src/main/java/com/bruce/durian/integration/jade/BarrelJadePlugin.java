package com.bruce.durian.integration.jade;

import com.bruce.durian.block.ModBlocks;
import com.bruce.durian.block.custom.BarrelBlock;
import com.bruce.durian.block.entity.custom.BarrelBlockEntity;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IBlockComponentProvider;
import snownee.jade.api.IServerDataProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.IWailaCommonRegistration;
import snownee.jade.api.IWailaPlugin;
import snownee.jade.api.WailaPlugin;
import snownee.jade.api.config.IPluginConfig;
import snownee.jade.api.ui.BoxStyle;
import snownee.jade.api.ui.IElementHelper;
import snownee.jade.api.ui.IProgressStyle;

@WailaPlugin
public class BarrelJadePlugin implements IWailaPlugin {

    // Forge 1.20.1 中双参数构造器是有效的
    public static final ResourceLocation BARREL_PROGRESS =
            ResourceLocation.parse("durian_delight:barrel_progress");

    @Override
    public void register(IWailaCommonRegistration registration) {
        registration.registerBlockDataProvider(BarrelDataProvider.INSTANCE, BarrelBlockEntity.class);
    }

    @Override
    public void registerClient(IWailaClientRegistration registration) {
        // 客户端组件提供者，针对 Block 类注册
        registration.registerBlockComponent(BarrelComponentProvider.INSTANCE, BarrelBlock.class);
    }

    public enum BarrelDataProvider implements IServerDataProvider<BlockAccessor> {
        INSTANCE;

        @Override
        public void appendServerData(CompoundTag data, BlockAccessor accessor) {
            if (accessor.getBlockEntity() instanceof BarrelBlockEntity barrel) {
                long gameTime = accessor.getLevel().getGameTime();
                float progress = barrel.getProgress(gameTime);
                if (progress > 0.0f && progress < 1.0f) {
                    data.putFloat("CurdleProgress", progress);
                }
            }
        }

        @Override
        public ResourceLocation getUid() {
            return BARREL_PROGRESS;
        }
    }

    public enum BarrelComponentProvider implements IBlockComponentProvider {
        INSTANCE;

        @Override
        public void appendTooltip(ITooltip tooltip, BlockAccessor accessor, IPluginConfig config) {
            CompoundTag data = accessor.getServerData();
            if (!data.contains("CurdleProgress")) {
                return;
            }

            float progress = Math.max(0.01f, Math.min(data.getFloat("CurdleProgress"), 0.99f));

            IElementHelper helper = tooltip.getElementHelper();
            IProgressStyle style = helper.progressStyle()
                    .color(0xFFFFFFFF, 0xFFAAAAAA);

            tooltip.add(helper.progress(
                    progress,
                    Component.translatable("tooltip.durian_delight.curdling"),
                    style,
                    new BoxStyle(),
                    true
            ));
        }

        @Override
        public ResourceLocation getUid() {
            return BARREL_PROGRESS;
        }
    }
}