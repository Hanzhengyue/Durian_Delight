package com.bruce.durian.datagen;

import com.bruce.durian.DurianDelight;
import com.bruce.durian.block.ModBlocks;
import com.bruce.durian.item.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.client.model.generators.ItemModelBuilder;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;

import java.lang.reflect.Modifier;

public class ModItemModelsProvider extends ItemModelProvider {
    public ModItemModelsProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, DurianDelight.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        basicItem(ModItems.DURIAN_FRUIT.get());
        basicItem(ModItems.BAKED_DURIAN_FLESH.get());
        basicItem(ModItems.DURIAN_SHELL.get());
        basicItem(ModItems.DURIAN_SEED.get());
        basicItem(ModItems.HUGE_DURIAN_FLESH.get());
        basicItem(ModItems.DURIAN_FLESH.get());
        basicItem(ModItems.DURIAN_INGOT.get());
        basicItem(ModItems.DURIAN_UPGRADE_SMITHING_TEMPLATE.get());
        basicItem(ModItems.RAW_DURIAN_INGOT.get());
        basicItem(ModItems.DURIAN_PASTRY.get());
        basicItem(ModItems.DURIAN_PIZZA.get());
        basicItem(ModItems.DURIAN_PIZZA_PIECE.get());
        basicItem(ModItems.RAW_PIZZA_CRUST.get());
        basicItem(ModItems.CHEESECLOTH.get());
        basicItem(ModItems.CHEESECLOTH_WRAPPED_CURD.get());
        basicItem(ModItems.RENNET_BOTTLE.get());
        handheldItem(ModItems.DURIAN_KNIFE);
        handheldItem(ModItems.DURIAN_SWORD);
        basicItem(ModBlocks.DURIAN_PLANKS_DOOR.get().asItem());
        buttonItem(ModBlocks.DURIAN_PLANKS_BUTTON,ModBlocks.DURIAN_PLANKS);
        fenceItem(ModBlocks.DURIAN_PLANKS_FENCE,ModBlocks.DURIAN_PLANKS);
        simpleBlockItem(ModBlocks.DURIAN_TREE_SAPLING);
        basicItem(ModItems.MOZZARELLA_CHEESE.get());
        basicItem(ModItems.MOZZARELLA_CHEESE_SLICE.get());
        basicItem(ModItems.DRIED_CURD.get());
        basicItem(ModItems.COW_STOMACH.get());
        basicItem(ModItems.DRIED_COW_STOMACH.get());
        basicItem(ModItems.BAKED_COW_STOMACH.get());
        basicItem(ModItems.DURIAN_CHEST_BOAT.get());
        basicItem(ModItems.DURIAN_BOAT.get());
        basicItem(ModItems.DURIAN_SIGN.get());
        basicItem(ModItems.DURIAN_HANGING_SIGN.get());
    }



    private ItemModelBuilder simpleBlockItem(RegistryObject<Block> block) {
        return withExistingParent(block.getId().getPath(),
                mcLoc("item/generated")).texture("layer0",
                ResourceLocation.fromNamespaceAndPath(DurianDelight.MOD_ID, "block/" + block.getId().getPath()));
    }


    private <T extends Block> void buttonItem(RegistryObject<T> block, RegistryObject<Block> base) {
        this.withExistingParent(block.getId().getPath(), mcLoc("block/button_inventory"))
                .texture("texture", ResourceLocation.fromNamespaceAndPath(DurianDelight.MOD_ID,
                        "block/" + base.getId().getPath()));
    }
    private <T extends Block> void fenceItem(RegistryObject<T> block, RegistryObject<Block> base) {
        this.withExistingParent(block.getId().getPath(), mcLoc("block/fence_inventory"))
                .texture("texture", ResourceLocation.fromNamespaceAndPath(DurianDelight.MOD_ID,
                        "block/" + base.getId().getPath()));
    }
    private <T extends Block> void wallItem(RegistryObject<T> block, RegistryObject<Block> base) {
        this.withExistingParent(block.getId().getPath(), mcLoc("block/wall_inventory"))
                .texture("wall", ResourceLocation.fromNamespaceAndPath(DurianDelight.MOD_ID,
                        "block/" + base.getId().getPath()));
    }
    private <T extends Item> ItemModelBuilder handheldItem(RegistryObject<T> item) {
        return withExistingParent(item.getId().getPath(),
                ResourceLocation.withDefaultNamespace("item/handheld")).texture("layer0",
                ResourceLocation.fromNamespaceAndPath(DurianDelight.MOD_ID,"item/" + item.getId().getPath()));
    }
}
