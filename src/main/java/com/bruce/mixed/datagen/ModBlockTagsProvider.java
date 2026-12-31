package com.bruce.mixed.datagen;

import com.bruce.mixed.MixedDelight;
import com.bruce.mixed.block.ModBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraft.tags.BlockTags;
import com.bruce.mixed.util.ModTags;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends BlockTagsProvider {
    public ModBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, MixedDelight.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider pProvider) {

        tag(ModTags.Blocks.DURIAN_LOGS).add(
                ModBlocks.DURIAN_LOG.get(),
                ModBlocks.DURIAN_WOOD.get(),
                ModBlocks.STRIPPED_DURIAN_LOG.get(),
                ModBlocks.STRIPPED_DURIAN_WOOD.get()
        );
        tag(BlockTags.MINEABLE_WITH_AXE)
                .add(ModBlocks.DURIAN_CRATE.get())
                .add(ModBlocks.DURIAN_PLANKS.get())
                .add(ModBlocks.DURIAN_PLANKS_SLAB.get())
                .add(ModBlocks.DURIAN_PLANKS_FENCE_GATE.get())
                .add(ModBlocks.DURIAN_PLANKS_PRESSURE_PLATE.get())
                .add(ModBlocks.DURIAN_PLANKS_TRAPDOOR.get())
                .add(ModBlocks.DURIAN_PLANKS_STAIRS.get())
                .add(ModBlocks.DURIAN_PLANKS_FENCE.get())
                .add(ModBlocks.DURIAN_PLANKS_BUTTON.get())
                .add(ModBlocks.DURIAN_PLANKS_DOOR.get())
                .add(ModBlocks.DURIAN_LOG.get())
                .add(ModBlocks.DURIAN_WOOD.get())
                .add(ModBlocks.STRIPPED_DURIAN_LOG.get())
                .add(ModBlocks.STRIPPED_DURIAN_WOOD.get())
                .add(ModBlocks.DURIAN_SIGN.get())
                .add(ModBlocks.DURIAN_WALL_SIGN.get())
                .add(ModBlocks.DURIAN_HANGING_SIGN.get())
                .add(ModBlocks.DURIAN_WALL_HANGING_SIGN.get());
        tag(BlockTags.STANDING_SIGNS)
                .add(ModBlocks.DURIAN_SIGN.get());
        tag(BlockTags.WALL_SIGNS)
                .add(ModBlocks.DURIAN_WALL_SIGN.get());
        tag(BlockTags.CEILING_HANGING_SIGNS)
                .add(ModBlocks.DURIAN_HANGING_SIGN.get());
        tag(BlockTags.WALL_HANGING_SIGNS)
                .add(ModBlocks.DURIAN_WALL_HANGING_SIGN.get());
        tag(BlockTags.BUTTONS)
                .add(ModBlocks.DURIAN_PLANKS_BUTTON.get());
        tag(BlockTags.WOODEN_BUTTONS)
                .add(ModBlocks.DURIAN_PLANKS_BUTTON.get());
        tag(BlockTags.WOODEN_FENCES)
                .add(ModBlocks.DURIAN_PLANKS_FENCE.get());
        tag(BlockTags.STAIRS)
                .add(ModBlocks.DURIAN_PLANKS_STAIRS.get());
        tag(BlockTags.WOODEN_STAIRS)
                .add(ModBlocks.DURIAN_PLANKS_STAIRS.get());
        tag(BlockTags.WOODEN_SLABS)
                .add(ModBlocks.DURIAN_PLANKS_SLAB.get());
        tag(BlockTags.SLABS)
                .add(ModBlocks.DURIAN_PLANKS_SLAB.get());
        tag(BlockTags.FENCE_GATES)
                .add(ModBlocks.DURIAN_PLANKS_FENCE_GATE.get());
        tag(BlockTags.PLANKS)
                .add(ModBlocks.DURIAN_PLANKS.get());
        tag(BlockTags.DOORS)
                .add(ModBlocks.DURIAN_PLANKS_DOOR.get());
        tag(BlockTags.WOODEN_DOORS)
                .add(ModBlocks.DURIAN_PLANKS_DOOR.get());
        tag(BlockTags.WOODEN_PRESSURE_PLATES)
                .add(ModBlocks.DURIAN_PLANKS_PRESSURE_PLATE.get());
        tag(BlockTags.PRESSURE_PLATES)
                .add(ModBlocks.DURIAN_PLANKS_PRESSURE_PLATE.get());
        tag(BlockTags.WALL_POST_OVERRIDE)
                .add(ModBlocks.DURIAN_PLANKS_PRESSURE_PLATE.get());
        tag(BlockTags.TRAPDOORS)
                .add(ModBlocks.DURIAN_PLANKS_TRAPDOOR.get());
        tag(BlockTags.WOODEN_TRAPDOORS)
                .add(ModBlocks.DURIAN_PLANKS_TRAPDOOR.get());
        tag(BlockTags.LOGS_THAT_BURN)
                .add(ModBlocks.DURIAN_LOG.get())
                .add(ModBlocks.DURIAN_WOOD.get())
                .add(ModBlocks.STRIPPED_DURIAN_LOG.get())
                .add(ModBlocks.STRIPPED_DURIAN_WOOD.get());
        tag(BlockTags.LEAVES)
                .add(ModBlocks.DURIAN_LEAVES.get());
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.JAM_BOTTLE_EMPTY.get());
        ModBlocks.JAM_BOTTLES.values().forEach(block -> tag(BlockTags.MINEABLE_WITH_PICKAXE).add(block.get()));




    }
}
