package com.bruce.durian.block.custom;

import com.bruce.durian.block.ModBlocks;
import com.bruce.durian.item.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class ModDurianBlock extends Block {

    public static final VoxelShape SHAPE_AGE_0 = Block.box(5, 7, 5, 11, 16, 11);
    public static final VoxelShape SHAPE_AGE_1 = Block.box(2, 3, 2, 14, 16, 14);
    public static final VoxelShape SHAPE_AGE_2 = Block.box(1, 3, 1, 15, 16, 15);

    public static final int MAX_AGE = 2;
    public static final IntegerProperty AGE = BlockStateProperties.AGE_2;

    public ModDurianBlock(Properties pProperties) {
        super(pProperties);
        this.registerDefaultState(this.stateDefinition.any().setValue(AGE, 0));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> pBuilder) {
        pBuilder.add(AGE);
    }

    @Override
    public VoxelShape getShape(BlockState pState, BlockGetter pLevel, BlockPos pPos, CollisionContext pContext) {
        int age = pState.getValue(AGE);
        return switch (age) {
            case 0 -> SHAPE_AGE_0;
            case 1 -> SHAPE_AGE_1;
            default -> SHAPE_AGE_2;
        };
    }

    // ⭐️ 1. 存活条件：上方必须是树叶
    @Override
    public boolean canSurvive(BlockState pState, LevelReader pLevel, BlockPos pPos) {
        BlockState aboveState = pLevel.getBlockState(pPos.above());

        return aboveState.is(ModBlocks.DURIAN_LEAVES.get()) || aboveState.is(BlockTags.LEAVES);
    }

    // ⭐️ 2. 刚放置时检查一次
    @Override
    public void onPlace(BlockState pState, Level pLevel, BlockPos pPos, BlockState pOldState, boolean pIsMoving) {
        if (!pLevel.isClientSide && !canSurvive(pState, pLevel, pPos)) {
            pLevel.destroyBlock(pPos, false);
        }
    }

    // ⭐️ 3. 上方树叶被破坏或消失时，立即触发检查
    @Override
    public void neighborChanged(BlockState pState, Level pLevel, BlockPos pPos, Block pBlock, BlockPos pFromPos, boolean pIsMoving) {
        if (!pLevel.isClientSide && !canSurvive(pState, pLevel, pPos)) {
            pLevel.destroyBlock(pPos, false);
        }
    }

    @Override
    public boolean isRandomlyTicking(BlockState pState) {
        return true;
    }

    @Override
    public void randomTick(BlockState pState, ServerLevel pLevel, BlockPos pPos, RandomSource pRandom) {
        if (!canSurvive(pState, pLevel, pPos)) {
            pLevel.destroyBlock(pPos, false);
            return;
        }

        int currentAge = pState.getValue(AGE);

        if (currentAge >= MAX_AGE) {
            pLevel.setBlockAndUpdate(pPos, ModBlocks.RIPE_DURIAN_FRUIT_BLOCK.get().defaultBlockState());
            return;
        }

        if (pRandom.nextInt(5) != 0) {
            return;
        }

        pLevel.setBlockAndUpdate(pPos, pState.setValue(AGE, currentAge + 1));
    }
    @Override
    public ItemStack getCloneItemStack(BlockGetter pLevel, BlockPos pPos, BlockState pState) {
        return new ItemStack(ModItems.DURIAN_FRUIT.get());
    }
}