package com.bruce.durian.worldgen;

import com.bruce.durian.DurianDelight;
import com.bruce.durian.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.data.worldgen.features.FeatureUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.featuresize.ThreeLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.CherryFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.trunkplacers.GiantTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.MegaJungleTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.StraightTrunkPlacer;

import java.util.OptionalInt;

public class ModConfiguredFeatures {

    // 小型树：树苗生长使用
    public static final ResourceKey<ConfiguredFeature<?, ?>> DURIAN_TREE_KEY =
            createKey("durian_tree");

    // ⭐ 巨型树：丛林自然生成使用
    public static final ResourceKey<ConfiguredFeature<?, ?>> MEGA_DURIAN_TREE_KEY =
            createKey("mega_durian_tree");

    public static void bootstrap(BootstapContext<ConfiguredFeature<?, ?>> context) {
        // 小型榴莲树：保持原有树苗生长形态
        FeatureUtils.register(context, DURIAN_TREE_KEY, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(ModBlocks.DURIAN_LOG.get()),
                        new StraightTrunkPlacer(6, 2, 1),
                        BlockStateProvider.simple(ModBlocks.DURIAN_LEAVES.get()),
                        new CherryFoliagePlacer(
                                ConstantInt.of(3),
                                ConstantInt.of(0),
                                ConstantInt.of(6),
                                0.3F, 0.3F, 0.0F, 0.0F
                        ),
                        new TwoLayersFeatureSize(1, 0, 1)
                ).build());

        // ⭐ 巨型榴莲树：2×2 笔直粗树干 + 宽大伞状树冠（区别于丛林木的侧枝分层树冠）
        FeatureUtils.register(context, MEGA_DURIAN_TREE_KEY, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(ModBlocks.DURIAN_LOG.get()),
                        // GiantTrunkPlacer 会生成 2x2 笔直粗树干，没有丛林树那种侧枝
                        new MegaJungleTrunkPlacer(8, 2, 18),
                        BlockStateProvider.simple(ModBlocks.DURIAN_LEAVES.get()),
                        // 宽大圆润/伞状树冠，无藤蔓、无下垂藤条
                        new CherryFoliagePlacer(
                                ConstantInt.of(4),
                                ConstantInt.of(1),
                                ConstantInt.of(6),
                                0.25F, 0.25F, 0.0F, 0.0F
                        ),
                        // 三层树冠尺寸，让树冠更宽更厚实
                        new ThreeLayersFeatureSize(1, 0, 2, 1, 2, OptionalInt.empty())
                )
                        .dirt(BlockStateProvider.simple(Blocks.DIRT))
                        .ignoreVines()
                        .build());
    }

    public static ResourceKey<ConfiguredFeature<?, ?>> createKey(String pName) {
        return ResourceKey.create(
                Registries.CONFIGURED_FEATURE,
                ResourceLocation.parse(DurianDelight.MOD_ID + ":" + pName)
        );
    }
}