package com.bruce.durian.datagen;

import com.bruce.durian.DurianDelight;
import com.bruce.durian.block.ModBlocks;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.fml.earlydisplay.ElementShader;
import net.minecraftforge.registries.RegistryObject;

public class ModBlockStateProvider extends BlockStateProvider {
    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, DurianDelight.MOD_ID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        simpleBlockWithItem(ModBlocks.DURIAN_PLANKS.get(),cubeAll(ModBlocks.DURIAN_PLANKS.get()));
        stairsBlock(ModBlocks.DURIAN_PLANKS_STAIRS.get(),blockTexture(ModBlocks.DURIAN_PLANKS.get()));
        slabBlock(ModBlocks.DURIAN_PLANKS_SLAB.get(),blockTexture(ModBlocks.DURIAN_PLANKS.get()),blockTexture(ModBlocks.DURIAN_PLANKS.get()));
        buttonBlock(ModBlocks.DURIAN_PLANKS_BUTTON.get(),blockTexture(ModBlocks.DURIAN_PLANKS.get()));
        pressurePlateBlock(ModBlocks.DURIAN_PLANKS_PRESSURE_PLATE.get(),blockTexture(ModBlocks.DURIAN_PLANKS.get()));
        fenceBlock(ModBlocks.DURIAN_PLANKS_FENCE.get(),blockTexture(ModBlocks.DURIAN_PLANKS.get()));
        fenceGateBlock(ModBlocks.DURIAN_PLANKS_FENCE_GATE.get(),blockTexture(ModBlocks.DURIAN_PLANKS.get()));
        doorBlock(ModBlocks.DURIAN_PLANKS_DOOR.get(),modLoc("block/durian_planks_door_bottom"),modLoc("block/durian_planks_door_top"));
        trapdoorBlockWithRenderType(ModBlocks.DURIAN_PLANKS_TRAPDOOR.get(),modLoc("block/durian_planks_trapdoor"), true,"cutout");
        //告示牌：模型只带粒子纹理，方块实体由 SignRenderer / HangingSignRenderer 渲染
        signBlock(ModBlocks.DURIAN_SIGN.get(), ModBlocks.DURIAN_WALL_SIGN.get(), blockTexture(ModBlocks.DURIAN_PLANKS.get()));
        ModelFile hangingSignModel = models().sign("durian_hanging_sign", modLoc("block/stripped_durian_log"));
        simpleBlock(ModBlocks.DURIAN_HANGING_SIGN.get(), hangingSignModel);
        simpleBlock(ModBlocks.DURIAN_WALL_HANGING_SIGN.get(), hangingSignModel);
        simpleBlock(ModBlocks.DURIAN_TREE_SAPLING.get(),models().cross("durian_tree_sapling",modLoc("block/durian_tree_sapling")).renderType("cutout"));
        blockItem(ModBlocks.DURIAN_PLANKS_STAIRS);
        blockItem(ModBlocks.DURIAN_PLANKS_SLAB);
        blockItem(ModBlocks.DURIAN_PLANKS_FENCE_GATE);
        blockItem(ModBlocks.DURIAN_PLANKS_PRESSURE_PLATE);
        blockItem(ModBlocks.DURIAN_PLANKS_TRAPDOOR,"_bottom");

        logBlock((RotatedPillarBlock) ModBlocks.DURIAN_LOG.get());
        axisBlock((RotatedPillarBlock) ModBlocks.DURIAN_WOOD.get(),blockTexture(ModBlocks.DURIAN_LOG.get()),blockTexture(ModBlocks.DURIAN_LOG.get()));
        axisBlock((RotatedPillarBlock) ModBlocks.STRIPPED_DURIAN_LOG.get(),ResourceLocation.fromNamespaceAndPath(DurianDelight.MOD_ID,"block/stripped_durian_log"),
                ResourceLocation.fromNamespaceAndPath(DurianDelight.MOD_ID,"block/stripped_durian_log_top"));
        axisBlock((RotatedPillarBlock) ModBlocks.STRIPPED_DURIAN_WOOD.get(),ResourceLocation.fromNamespaceAndPath(DurianDelight.MOD_ID,"block/stripped_durian_log"),
                ResourceLocation.fromNamespaceAndPath(DurianDelight.MOD_ID,"block/stripped_durian_log"));
        blockItem(ModBlocks.DURIAN_LOG);
        blockItem(ModBlocks.STRIPPED_DURIAN_LOG);
        blockItem(ModBlocks.STRIPPED_DURIAN_WOOD);
        blockItem(ModBlocks.DURIAN_WOOD);
        simpleBlock(ModBlocks.DURIAN_LEAVES.get(), models().cubeAll("durian_leaves",modLoc("block/durian_leaves")).renderType("cutout"));
        blockItem(ModBlocks.DURIAN_LEAVES);
        simpleBlock(ModBlocks.CURD_BARREL_FLUID.get());
        simpleBlock(ModBlocks.CURD_BARREL_SOLID.get());
    }

    private <T extends Block> void blockItem(RegistryObject<T> block) {
        simpleBlockItem(block.get(), new ModelFile.UncheckedModelFile(DurianDelight.MOD_ID + ":block/" + block.getId().getPath()));
    }
    private <T extends Block> void blockItem(RegistryObject<T> block, String append) {
        simpleBlockItem(block.get(), new ModelFile.UncheckedModelFile(DurianDelight.MOD_ID + ":block/" + block.getId().getPath() + append));
    }
    private <T extends Block> void simpleBlockWithoutBlockModel (RegistryObject<T> block) {
        ResourceLocation model =modLoc("block/" + block.getId().getPath());
        simpleBlockItem(block.get(), models().getExistingFile(model));
        simpleBlock(block.get(), models().getExistingFile(model));
    }

}

