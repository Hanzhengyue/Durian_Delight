package com.bruce.durian.worldgen;

import com.bruce.durian.DurianDelight;
import com.bruce.durian.block.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.BiomeFilter;
import net.minecraft.world.level.levelgen.placement.BlockPredicateFilter;
import net.minecraft.world.level.levelgen.placement.CountPlacement;
import net.minecraft.world.level.levelgen.placement.HeightmapPlacement;
import net.minecraft.world.level.levelgen.placement.InSquarePlacement;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;
import net.minecraft.world.level.levelgen.placement.RarityFilter;

import java.util.List;

public class ModPlacedFeatures {

    // 巨型榴莲树自然生成
    public static final ResourceKey<PlacedFeature> MEGA_DURIAN_TREE_PLACED_KEY =
            createKey("mega_durian_tree_placed");

    public static void bootstrap(BootstapContext<PlacedFeature> context) {
        HolderGetter<ConfiguredFeature<?, ?>> configuredFeatures =
                context.lookup(Registries.CONFIGURED_FEATURE);

        Holder<ConfiguredFeature<?, ?>> megaDurianTree =
                configuredFeatures.getOrThrow(ModConfiguredFeatures.MEGA_DURIAN_TREE_KEY);

        register(context, MEGA_DURIAN_TREE_PLACED_KEY, megaDurianTree, List.of(
                CountPlacement.of(1),                      // 每区块尝试 1 次
                RarityFilter.onAverageOnceEvery(8),        // 平均 8 个区块生成 1 棵，可按需要改 5~16
                InSquarePlacement.spread(),
                HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES),
                BlockPredicateFilter.forPredicate(BlockPredicate.wouldSurvive(
                        ModBlocks.DURIAN_TREE_SAPLING.get().defaultBlockState(),
                        BlockPos.ZERO
                )),
                BiomeFilter.biome()
        ));
    }

    private static void register(BootstapContext<PlacedFeature> context,
                                 ResourceKey<PlacedFeature> key,
                                 Holder<ConfiguredFeature<?, ?>> configuration,
                                 List<PlacementModifier> modifiers) {
        context.register(key, new PlacedFeature(configuration, modifiers));
    }

    public static ResourceKey<PlacedFeature> createKey(String pName) {
        return ResourceKey.create(
                Registries.PLACED_FEATURE,
                ResourceLocation.parse(DurianDelight.MOD_ID + ":" + pName)
        );
    }
}