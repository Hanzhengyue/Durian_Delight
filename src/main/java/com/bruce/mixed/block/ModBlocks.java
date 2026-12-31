package com.bruce.mixed.block;

import com.bruce.mixed.MixedDelight;
import com.bruce.mixed.block.custom.*;
import com.bruce.mixed.block.custom.BarrelBlock;
import com.bruce.mixed.item.ModItems;
import com.bruce.mixed.jam.ModJams;
import com.bruce.mixed.worldgen.tree.DurianTreeGrower;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, MixedDelight.MOD_ID);
    public static final RegistryObject<Block> CURD_BARREL_SOLID =
            registerBlocks("curd_barrel_solid",()-> new Block(BlockBehaviour.Properties.copy(Blocks.JUNGLE_PLANKS).noLootTable()));
    public static final RegistryObject<Block> CURD_BARREL_FLUID =
            registerBlocks("curd_barrel_fluid",()-> new Block(BlockBehaviour.Properties.copy(Blocks.JUNGLE_PLANKS).noLootTable()));
    public static final RegistryObject<Block> WOOD_BARREL =
            registerBlocks("wood_barrel",()-> new BarrelBlock(BlockBehaviour.Properties.of().strength(1.0F,2.0F).noOcclusion()));
    public static final RegistryObject<Block> DURIAN_CRATE =
            registerBlocks("durian_crate", ()-> new ComposterBlock(BlockBehaviour.Properties.copy(Blocks.JUNGLE_PLANKS)));
    public static final RegistryObject<Block> DURIAN_FRUIT_BLOCK =
            registerBlocks("durian_fruit_block",()-> new ModDurianBlock(BlockBehaviour.Properties.of().strength(1.0F, 3.0F).noOcclusion()));
    public static final RegistryObject<Block> RIPE_DURIAN_FRUIT_BLOCK =
            registerBlocks("ripe_durian_fruit_block",()->new ModRipeDurianBlock(BlockBehaviour.Properties.of().strength(1.0F, 3.0F).noOcclusion()));
    public static final RegistryObject<Block> DRYING_RACK =
            registerBlocks("drying_rack", () -> new DryingRackBlock(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS).strength(1.0F, 2.0F).noOcclusion()));
    public static final RegistryObject<Block> OVEN =
            registerBlocks("oven", () -> new OvenBlock(BlockBehaviour.Properties.copy(Blocks.FURNACE).noOcclusion()));
    //榴莲木
    public static final RegistryObject<Block> DURIAN_TREE_SAPLING =
            registerBlocks("durian_tree_sapling",()-> new SaplingBlock(new DurianTreeGrower(),BlockBehaviour.Properties.copy(Blocks.OAK_SAPLING)));
    public static final RegistryObject<Block> DURIAN_LOG =
            registerBlocks("durian_log",()-> new ModRotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.JUNGLE_LOG)));
    public static final RegistryObject<Block> DURIAN_WOOD =
            registerBlocks("durian_wood",()->new ModRotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.JUNGLE_WOOD)));
    public static final RegistryObject<Block> STRIPPED_DURIAN_LOG =
            registerBlocks("stripped_durian_log",()->new ModRotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.STRIPPED_JUNGLE_LOG)));
    public static final RegistryObject<Block> STRIPPED_DURIAN_WOOD =
            registerBlocks("stripped_durian_wood",()->new ModRotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.STRIPPED_JUNGLE_WOOD)));
    public static final RegistryObject<ModDurianLeave> DURIAN_LEAVES =
            registerBlocks("durian_leaves",()->new ModDurianLeave(BlockBehaviour.Properties.copy(Blocks.JUNGLE_LEAVES)));
    public static final RegistryObject<Block> DURIAN_PLANKS =
            registerBlocks("durian_planks",()->new ModPlanksBlock(BlockBehaviour.Properties.copy(Blocks.JUNGLE_PLANKS)));
    public static final RegistryObject<StairBlock> DURIAN_PLANKS_STAIRS =
            registerBlocks("durian_planks_stairs",
                    () ->new StairBlock(()-> DURIAN_PLANKS.get().defaultBlockState(),BlockBehaviour.Properties.copy(Blocks.OAK_STAIRS)));
    public static final RegistryObject<SlabBlock> DURIAN_PLANKS_SLAB =
            registerBlocks("durian_planks_slab",
                    ()->new SlabBlock(BlockBehaviour.Properties.copy(Blocks.OAK_SLAB)));
    public static final RegistryObject<ButtonBlock> DURIAN_PLANKS_BUTTON =
            registerBlocks("durian_planks_button",
                    ()->new ButtonBlock(BlockBehaviour.Properties.copy(Blocks.OAK_BUTTON), BlockSetType.OAK,40,false));
    public static final RegistryObject<PressurePlateBlock> DURIAN_PLANKS_PRESSURE_PLATE =
            registerBlocks("durian_planks_pressure_plate",
                    ()->new PressurePlateBlock(PressurePlateBlock.Sensitivity.EVERYTHING,BlockBehaviour.Properties.copy(Blocks.OAK_PRESSURE_PLATE),BlockSetType.OAK));
    public static final RegistryObject<FenceGateBlock> DURIAN_PLANKS_FENCE_GATE =
            registerBlocks("durian_planks_fence_gate",
                    ()->new FenceGateBlock(BlockBehaviour.Properties.copy(Blocks.OAK_FENCE_GATE), WoodType.OAK));
    public static final RegistryObject<FenceBlock> DURIAN_PLANKS_FENCE =
            registerBlocks("durian_planks_fence",
                    ()->new FenceBlock(BlockBehaviour.Properties.copy(Blocks.OAK_FENCE)));
    public static final RegistryObject<DoorBlock> DURIAN_PLANKS_DOOR =
            registerBlocks("durian_planks_door",
                    ()->new DoorBlock(BlockBehaviour.Properties.copy(Blocks.OAK_DOOR).noOcclusion(),BlockSetType.OAK));
    public static final RegistryObject<TrapDoorBlock> DURIAN_PLANKS_TRAPDOOR =
            registerBlocks("durian_planks_trapdoor",
                    ()->new TrapDoorBlock(BlockBehaviour.Properties.copy(Blocks.OAK_TRAPDOOR).noOcclusion(), BlockSetType.OAK));
    //告示牌
    public static final RegistryObject<StandingSignBlock> DURIAN_SIGN =
            BLOCKS.register("durian_sign",
                    ()->new ModStandingSignBlock(BlockBehaviour.Properties.copy(Blocks.JUNGLE_SIGN), ModWoodTypes.DURIAN));
    public static final RegistryObject<WallSignBlock> DURIAN_WALL_SIGN =
            BLOCKS.register("durian_wall_sign",
                    ()->new ModWallSignBlock(BlockBehaviour.Properties.copy(Blocks.JUNGLE_WALL_SIGN)
                            .lootFrom(()->ModBlocks.DURIAN_SIGN.get()), ModWoodTypes.DURIAN));
    public static final RegistryObject<CeilingHangingSignBlock> DURIAN_HANGING_SIGN =
            BLOCKS.register("durian_hanging_sign",
                    ()->new ModCeilingHangingSignBlock(BlockBehaviour.Properties.copy(Blocks.JUNGLE_HANGING_SIGN), ModWoodTypes.DURIAN));
    public static final RegistryObject<WallHangingSignBlock> DURIAN_WALL_HANGING_SIGN =
            BLOCKS.register("durian_wall_hanging_sign",
                    ()->new ModWallHangingSignBlock(BlockBehaviour.Properties.copy(Blocks.JUNGLE_WALL_HANGING_SIGN)
                            .lootFrom(()->ModBlocks.DURIAN_HANGING_SIGN.get()), ModWoodTypes.DURIAN));
//食物
    public static final RegistryObject<Block> DURIAN_PIZZA_BLOCK =
        BLOCKS.register("durian_pizza_block", () -> new DurianPizzaBlock(BlockBehaviour.Properties.copy(Blocks.CAKE).noOcclusion().noLootTable()));
//果酱
    public static final RegistryObject<Block> JAM_BOTTLE_EMPTY =
            BLOCKS.register("jam_bottle_empty", () -> new EmptyJamBottleBlock(BlockBehaviour.Properties.copy(Blocks.GLASS)
                    .noOcclusion().isViewBlocking(((pState, pLevel, pPos) -> false))));
    public static final Map<ResourceLocation, RegistryObject<JamBottleBlock>> JAM_BOTTLES = new LinkedHashMap<>();
    static {
        ModJams.JAMS.values().forEach(jam -> JAM_BOTTLES.put(jam.id(),
                BLOCKS.register(jam.bottleBlockName(), () -> new JamBottleBlock(BlockBehaviour.Properties.copy(Blocks.GLASS)
                        .noOcclusion().isViewBlocking(((pState, pLevel, pPos) -> false)), jam))));
    }

//注册器
    private static <T extends Block> void registerBlockItems(String name, RegistryObject<T> block) {
        ModItems.ITEMS.register(name,()-> new BlockItem(block.get(),new Item.Properties()));
    }

    private static <T extends Block> RegistryObject<T> registerBlocks(String name, Supplier<T> block) {
        RegistryObject<T> blocks = BLOCKS.register(name, block);
        registerBlockItems(name, blocks);
        return blocks;
    }

    public static void register(IEventBus bus) {
        BLOCKS.register(bus);
    }
}
