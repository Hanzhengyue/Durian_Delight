package com.bruce.durian.datagen;

import com.bruce.durian.DurianDelight;
import com.bruce.durian.block.ModBlocks;
import com.bruce.durian.item.ModItems;
import com.bruce.durian.util.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;
import vectorwing.farmersdelight.FarmersDelight;


import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends ItemTagsProvider {
    public ModItemTagsProvider(PackOutput pOutput, CompletableFuture<HolderLookup.Provider> pLookupProvider, CompletableFuture<TagLookup<Block>> pBlockTags, @Nullable ExistingFileHelper existingFileHelper) {
        super(pOutput, pLookupProvider, pBlockTags, DurianDelight.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider pProvider) {
        tag(ItemTags.SWORDS)
                .add(ModItems.DURIAN_SWORD.get());
        tag(ItemTags.TOOLS)
                .add(ModItems.DURIAN_SWORD.get());
        tag(ItemTags.BREAKS_DECORATED_POTS)
                .add(ModItems.DURIAN_SWORD.get());
        tag(ItemTags.TRIM_TEMPLATES)
                .add(ModItems.DURIAN_SWORD.get());
        tag(ItemTags.LOGS_THAT_BURN)
                .add(ModBlocks.DURIAN_LOG.get().asItem())
                .add(ModBlocks.DURIAN_WOOD.get().asItem())
                .add(ModBlocks.STRIPPED_DURIAN_LOG.get().asItem())
                .add(ModBlocks.STRIPPED_DURIAN_WOOD.get().asItem());
        tag(ItemTags.LEAVES)
                .add(ModBlocks.DURIAN_LEAVES.get().asItem());

        tag(ItemTags.PLANKS)
                .add(Item.byBlock(ModBlocks.DURIAN_PLANKS.get()));
        tag(ItemTags.STAIRS)
                .add(Item.byBlock(ModBlocks.DURIAN_PLANKS_STAIRS.get()));
        tag(ItemTags.WOODEN_STAIRS)
                .add(Item.byBlock(ModBlocks.DURIAN_PLANKS_STAIRS.get()));
        tag(ItemTags.SLABS)
                .add(Item.byBlock(ModBlocks.DURIAN_PLANKS_SLAB.get()));
        tag(ItemTags.WOODEN_SLABS)
                .add(Item.byBlock(ModBlocks.DURIAN_PLANKS_SLAB.get()));
        tag(ItemTags.FENCE_GATES)
                .add(Item.byBlock(ModBlocks.DURIAN_PLANKS_FENCE_GATE.get()));
        tag(ItemTags.FENCE_GATES)
                .add(Item.byBlock(ModBlocks.DURIAN_PLANKS_FENCE_GATE.get()));
        tag(ItemTags.FENCES)
                .add(Item.byBlock(ModBlocks.DURIAN_PLANKS_FENCE.get()));
        tag(ItemTags.WOODEN_FENCES)
                .add(Item.byBlock(ModBlocks.DURIAN_PLANKS_FENCE.get()));
        tag(ItemTags.WOODEN_DOORS)
                .add(Item.byBlock(ModBlocks.DURIAN_PLANKS_DOOR.get()));
        tag(ItemTags.WOODEN_BUTTONS)
                .add(Item.byBlock(ModBlocks.DURIAN_PLANKS_BUTTON.get()));
        tag(ItemTags.DOORS)
                .add(Item.byBlock(ModBlocks.DURIAN_PLANKS_DOOR.get()));
        tag(ItemTags.BUTTONS)
                .add(Item.byBlock(ModBlocks.DURIAN_PLANKS_BUTTON.get()));
        tag(ItemTags.TRAPDOORS)
                .add(Item.byBlock(ModBlocks.DURIAN_PLANKS_TRAPDOOR.get()));
        tag(ItemTags.WOODEN_TRAPDOORS)
                .add(Item.byBlock(ModBlocks.DURIAN_PLANKS_TRAPDOOR.get()));
        tag(ItemTags.WOODEN_PRESSURE_PLATES)
               .add(Item.byBlock(ModBlocks.DURIAN_PLANKS_PRESSURE_PLATE.get()));
        copy(ModTags.Blocks.DURIAN_LOGS, ModTags.Items.DURIAN_LOGS);
        tag(ItemTags.SIGNS)
                .add(ModItems.DURIAN_SIGN.get());
        tag(ItemTags.HANGING_SIGNS)
                .add(ModItems.DURIAN_HANGING_SIGN.get());


    }
}
