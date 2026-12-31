package com.bruce.mixed.datagen;

import com.bruce.mixed.block.ModBlocks;
import com.bruce.mixed.block.custom.JamBottleBlock;
import com.bruce.mixed.block.custom.ModDurianBlock;
import com.bruce.mixed.item.ModItems;
import com.bruce.mixed.jam.JamType;
import net.minecraft.advancements.critereon.StatePropertiesPredicate;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraftforge.registries.RegistryObject;

import java.util.Set;

public class ModBlockLootTablesProvider extends BlockLootSubProvider {

    public ModBlockLootTablesProvider() {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags());
    }

    @Override
    protected void generate() {
        dropSelf(ModBlocks.DURIAN_CRATE.get());
        dropSelf(ModBlocks.DURIAN_PLANKS.get());
        dropSelf(ModBlocks.DURIAN_PLANKS_STAIRS.get());
        add(ModBlocks.DURIAN_PLANKS_SLAB.get(),
                block -> createSlabItemTable(ModBlocks.DURIAN_PLANKS_SLAB.get()));
        dropSelf(ModBlocks.DURIAN_PLANKS_BUTTON.get());
        dropSelf(ModBlocks.DURIAN_PLANKS_FENCE.get());
        dropSelf(ModBlocks.DURIAN_PLANKS_TRAPDOOR.get());
        dropSelf(ModBlocks.DURIAN_PLANKS_PRESSURE_PLATE.get());
        dropSelf(ModBlocks.DURIAN_PLANKS_FENCE_GATE.get());
        // 告示牌物品不是 BlockItem，dropSelf 会取到空气，这里直接指定掉落物品；墙面告示牌通过 lootFrom 共用该表
        add(ModBlocks.DURIAN_SIGN.get(), block -> createSingleItemTable(ModItems.DURIAN_SIGN.get()));
        add(ModBlocks.DURIAN_HANGING_SIGN.get(), block -> createSingleItemTable(ModItems.DURIAN_HANGING_SIGN.get()));
        add(ModBlocks.DURIAN_PLANKS_DOOR.get(),
                block -> createDoorTable(ModBlocks.DURIAN_PLANKS_DOOR.get()));
        dropSelf(ModBlocks.WOOD_BARREL.get());
        dropSelf(ModBlocks.DRYING_RACK.get());
        dropSelf(ModBlocks.DURIAN_LOG.get());
        dropSelf(ModBlocks.DURIAN_WOOD.get());
        dropSelf(ModBlocks.OVEN.get());
        dropSelf(ModBlocks.STRIPPED_DURIAN_WOOD.get());
        dropSelf(ModBlocks.STRIPPED_DURIAN_LOG.get());
        add(ModBlocks.DURIAN_LEAVES.get(),
                createLeavesDrops(ModBlocks.DURIAN_LEAVES.get(),ModBlocks.DURIAN_TREE_SAPLING.get(),NORMAL_LEAVES_SAPLING_CHANCES));
        dropSelf(ModBlocks.DURIAN_TREE_SAPLING.get());
        add(ModBlocks.RIPE_DURIAN_FRUIT_BLOCK.get(),
                block -> createSingleItemTable(ModItems.DURIAN_FRUIT.get()));
        this.add(ModBlocks.DURIAN_FRUIT_BLOCK.get(), this::createDurianLootTable);
        dropSelf(ModBlocks.JAM_BOTTLE_EMPTY.get());
        // 果酱瓶只有满瓶时破坏才掉落果酱瓶物品，舀过的只掉落空果酱瓶
        ModBlocks.JAM_BOTTLES.values().forEach(block ->
                add(block.get(), b -> createJamBottleLootTable((JamBottleBlock) b)));
    }

    private LootTable.Builder createJamBottleLootTable(JamBottleBlock block) {
        JamType jam = block.getJam();
        LootItemCondition.Builder full = LootItemBlockStatePropertyCondition
                .hasBlockStateProperties(block)
                .setProperties(StatePropertiesPredicate.Builder.properties()
                        .hasProperty(JamBottleBlock.LEVEL, jam.portions()));
        return LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .add(LootItem.lootTableItem(ModItems.JAM_BOTTLE_ITEMS.get(jam.id()).get()).when(full))
                        .add(LootItem.lootTableItem(ModItems.JAM_BOTTLE_EMPTY.get()).when(full.invert())));
    }






    private LootTable.Builder createDurianLootTable(Block block) {
        // 1. 定义各个生长阶段的条件
        LootItemCondition.Builder age1Condition = LootItemBlockStatePropertyCondition
                .hasBlockStateProperties(block)
                .setProperties(StatePropertiesPredicate.Builder.properties()
                        .hasProperty(ModDurianBlock.AGE, 1));

        LootItemCondition.Builder age2Condition = LootItemBlockStatePropertyCondition
                .hasBlockStateProperties(block)
                .setProperties(StatePropertiesPredicate.Builder.properties()
                        .hasProperty(ModDurianBlock.AGE, 2));

        return LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .add(LootItem.lootTableItem(ModItems.DURIAN_FRUIT.get())
                                .when(age2Condition)
                        )

                );
    }

        @Override
    protected Iterable<Block> getKnownBlocks() {

        return ModBlocks.BLOCKS.getEntries().stream().map(RegistryObject::get)::iterator;
    }
    }

