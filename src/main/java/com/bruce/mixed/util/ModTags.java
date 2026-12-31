package com.bruce.mixed.util;

import com.bruce.mixed.MixedDelight;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class ModTags {

    public static class Blocks {
        public static final TagKey<Block> DURIAN_LOGS = TagKey.create(
                Registries.BLOCK,
                ResourceLocation.parse(MixedDelight.MOD_ID + ":durian_logs")
        );
    }

    public static class Items {
        public static final TagKey<Item> DURIAN_LOGS = TagKey.create(
                Registries.ITEM,
                ResourceLocation.parse(MixedDelight.MOD_ID + ":durian_logs")
        );
    }
}