package com.bruce.durian.worldgen;

import com.bruce.durian.DurianDelight;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraftforge.common.world.BiomeModifier;
import net.minecraftforge.common.world.ForgeBiomeModifiers;
import net.minecraftforge.registries.ForgeRegistries;

public class ModBiomeModifiers {

    public static final ResourceKey<BiomeModifier> ADD_MEGA_DURIAN_TREE =
            ResourceKey.create(
                    ForgeRegistries.Keys.BIOME_MODIFIERS,
                    ResourceLocation.parse(DurianDelight.MOD_ID + ":add_mega_durian_tree")
            );

    public static void bootstrap(BootstapContext<BiomeModifier> context) {
        HolderGetter<Biome> biomes = context.lookup(Registries.BIOME);
        HolderGetter<PlacedFeature> placedFeatures = context.lookup(Registries.PLACED_FEATURE);

        context.register(ADD_MEGA_DURIAN_TREE,
                new ForgeBiomeModifiers.AddFeaturesBiomeModifier(
                        biomes.getOrThrow(BiomeTags.IS_JUNGLE),
                        HolderSet.direct(placedFeatures.getOrThrow(ModPlacedFeatures.MEGA_DURIAN_TREE_PLACED_KEY)),
                        GenerationStep.Decoration.VEGETAL_DECORATION
                ));
    }
}