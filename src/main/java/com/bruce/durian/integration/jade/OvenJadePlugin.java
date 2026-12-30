package com.bruce.durian.integration.jade;

import com.bruce.durian.block.custom.OvenBlock;
import com.bruce.durian.block.entity.custom.OvenBlockEntity;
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
public class OvenJadePlugin implements IWailaPlugin {

    public static final ResourceLocation OVEN_INFO =
            ResourceLocation.parse("durian_delight:oven_info");

    @Override
    public void register(IWailaCommonRegistration registration) {
        registration.registerBlockDataProvider(OvenDataProvider.INSTANCE, OvenBlockEntity.class);
    }

    @Override
    public void registerClient(IWailaClientRegistration registration) {
        registration.registerBlockComponent(OvenComponentProvider.INSTANCE, OvenBlock.class);
    }

    public enum OvenDataProvider implements IServerDataProvider<BlockAccessor> {
        INSTANCE;

        @Override
        public void appendServerData(CompoundTag data, BlockAccessor accessor) {
            if (accessor.getBlockEntity() instanceof OvenBlockEntity oven) {
                if (oven.getLitTime() > 0) {
                    data.putInt("OvenLitTime", oven.getLitTime());
                    data.putInt("OvenLitDuration", Math.max(1, oven.getLitDuration()));
                }
                if (oven.getCookingProgress() > 0) {
                    data.putInt("OvenCookProgress", oven.getCookingProgress());
                    data.putInt("OvenCookTotal", Math.max(1, oven.getCookingTotalTime()));
                }
            }
        }

        @Override
        public ResourceLocation getUid() {
            return OVEN_INFO;
        }
    }

    public enum OvenComponentProvider implements IBlockComponentProvider {
        INSTANCE;

        @Override
        public void appendTooltip(ITooltip tooltip, BlockAccessor accessor, IPluginConfig config) {
            CompoundTag data = accessor.getServerData();
            IElementHelper helper = tooltip.getElementHelper();

            // 燃料条
            if (data.contains("OvenLitTime") && data.contains("OvenLitDuration")) {
                int lit = data.getInt("OvenLitTime");
                int duration = Math.max(1, data.getInt("OvenLitDuration"));
                float fuelProgress = Math.max(0.01f, Math.min(0.99f, (float) lit / duration));

                IProgressStyle fuelStyle = helper.progressStyle()
                        .color(0xFFFF7A00, 0xFF555555);

                tooltip.add(helper.progress(
                        fuelProgress,
                        Component.translatable("tooltip.durian_delight.oven.fuel"),
                        fuelStyle,
                        new BoxStyle(),
                        true
                ));
            }

            // 烤制进度条
            if (data.contains("OvenCookProgress") && data.contains("OvenCookTotal")) {
                int prog = data.getInt("OvenCookProgress");
                int total = Math.max(1, data.getInt("OvenCookTotal"));
                float cookProgress = Math.max(0.01f, Math.min(0.99f, (float) prog / total));

                IProgressStyle cookStyle = helper.progressStyle()
                        .color(0xFFFFFFFF, 0xFFAAAAAA);

                tooltip.add(helper.progress(
                        cookProgress,
                        Component.translatable("tooltip.durian_delight.oven.cooking"),
                        cookStyle,
                        new BoxStyle(),
                        true
                ));
            }
        }

        @Override
        public ResourceLocation getUid() {
            return OVEN_INFO;
        }
    }
}