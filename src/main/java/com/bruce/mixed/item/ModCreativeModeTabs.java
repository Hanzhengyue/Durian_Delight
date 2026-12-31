package com.bruce.mixed.item;

import com.bruce.mixed.MixedDelight;
import com.bruce.mixed.block.ModBlocks;
import com.bruce.mixed.jam.ModJams;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

//创造模式物品栏
public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MixedDelight.MOD_ID);

    public static final RegistryObject<CreativeModeTab> MIXED_DELIGHT_TAB =
            CREATIVE_MODE_TABS.register("mixed_delight_tab",()-> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItems.DURIAN_FRUIT.get()))
                    .title(Component.translatable("itemGroup.mixed_delight_tab"))
                    .displayItems((pParameters, pOutput) -> {
                        //方块
                        pOutput.accept(ModBlocks.OVEN.get());
                        pOutput.accept(ModBlocks.DRYING_RACK.get());
                        pOutput.accept(ModBlocks.WOOD_BARREL.get());
                        pOutput.accept(ModBlocks.DURIAN_LOG.get());
                        pOutput.accept(ModBlocks.DURIAN_WOOD.get());
                        pOutput.accept(ModBlocks.STRIPPED_DURIAN_LOG.get());
                        pOutput.accept(ModBlocks.STRIPPED_DURIAN_WOOD.get());
                        pOutput.accept(ModBlocks.DURIAN_LEAVES.get());
                        pOutput.accept(ModBlocks.DURIAN_CRATE.get());
                        pOutput.accept(ModBlocks.DURIAN_PLANKS.get());
                        pOutput.accept(ModBlocks.DURIAN_PLANKS_STAIRS.get());
                        pOutput.accept(ModBlocks.DURIAN_PLANKS_BUTTON.get());
                        pOutput.accept(ModBlocks.DURIAN_PLANKS_SLAB.get());
                        pOutput.accept(ModBlocks.DURIAN_PLANKS_DOOR.get());
                        pOutput.accept(ModBlocks.DURIAN_PLANKS_FENCE.get());
                        pOutput.accept(ModBlocks.DURIAN_PLANKS_FENCE_GATE.get());
                        pOutput.accept(ModBlocks.DURIAN_PLANKS_TRAPDOOR.get());
                        pOutput.accept(ModBlocks.DURIAN_PLANKS_PRESSURE_PLATE.get());
                        pOutput.accept(ModItems.DURIAN_SIGN.get());
                        pOutput.accept(ModItems.DURIAN_HANGING_SIGN.get());
                        pOutput.accept(ModItems.DURIAN_BOAT.get());
                        pOutput.accept(ModItems.DURIAN_CHEST_BOAT.get());
                        pOutput.accept(ModBlocks.DURIAN_TREE_SAPLING.get());

                        //物品
                        pOutput.accept(ModItems.CHEESECLOTH.get());
                        pOutput.accept(ModItems.CHEESECLOTH_WRAPPED_CURD.get());
                        pOutput.accept(ModItems.RENNET_BOTTLE.get());
                        pOutput.accept(ModItems.DURIAN_FLESH.get());
                        pOutput.accept(ModItems.DURIAN_FRUIT.get());
                        pOutput.accept(ModItems.BAKED_DURIAN_FLESH.get());
                        pOutput.accept(ModItems.DURIAN_SHELL.get());
                        pOutput.accept(ModItems.DURIAN_SEED.get());
                        pOutput.accept(ModItems.HUGE_DURIAN_FLESH.get());
                        pOutput.accept(ModItems.DURIAN_INGOT.get());
                        pOutput.accept(ModItems.RAW_DURIAN_INGOT.get());
                        pOutput.accept(ModItems.DURIAN_UPGRADE_SMITHING_TEMPLATE.get());
                        pOutput.accept(ModItems.COW_STOMACH.get());
                        pOutput.accept(ModItems.DRIED_COW_STOMACH.get());

                        //工具&武器
                        pOutput.accept(ModItems.SPATULA.get());
                        pOutput.accept(ModItems.DURIAN_KNIFE.get());
                        pOutput.accept(ModItems.DURIAN_SWORD.get());
                        //食物
                        pOutput.accept(ModItems.BAKED_COW_STOMACH.get());
                        pOutput.accept(ModItems.RAW_PIZZA_CRUST.get());
                        pOutput.accept(ModItems.DRIED_CURD.get());
                        pOutput.accept(ModItems.MOZZARELLA_CHEESE.get());
                        pOutput.accept(ModItems.MOZZARELLA_CHEESE_SLICE.get());
                        pOutput.accept(ModItems.DURIAN_PASTRY.get());
                        pOutput.accept(ModItems.DURIAN_PIZZA.get());
                        pOutput.accept(ModItems.DURIAN_PIZZA_PIECE.get());
                        //果酱
                        pOutput.accept(ModItems.JAM_BOTTLE_EMPTY.get());
                        ModJams.JAMS.values().forEach(jam -> {
                            pOutput.accept(ModItems.JAM_BOTTLE_ITEMS.get(jam.id()).get());
                        });

                    })
                    .build());
    public static void register(IEventBus eventBus) {CREATIVE_MODE_TABS.register(eventBus);
    }


}
