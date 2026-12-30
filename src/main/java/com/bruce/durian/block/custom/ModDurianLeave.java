package com.bruce.durian.block.custom;

import com.bruce.durian.block.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;

public class ModDurianLeave extends LeavesBlock {
    public static final BooleanProperty NATURAL = BooleanProperty.create("natural");
    public ModDurianLeave(Properties pProperties) {
        super(pProperties);
        this.registerDefaultState(this.stateDefinition.any()
                .setValue(DISTANCE, 7)
                .setValue(PERSISTENT, false)
                .setValue(WATERLOGGED, false)
                .setValue(NATURAL, true));
    }
    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> pBuilder) {
        super.createBlockStateDefinition(pBuilder);
        pBuilder.add(NATURAL);
    }
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext pContext) {
        BlockState state = super.getStateForPlacement(pContext);
        if (state == null) {
            return null;
        }
        return state.setValue(NATURAL, false)
                .setValue(PERSISTENT, true);
    }
    @Override
    public boolean isRandomlyTicking(BlockState pState) {
        return true;
    }
    public void randomTick(BlockState pState, ServerLevel pLevel, BlockPos pPos, RandomSource pRandom) {
        super.randomTick(pState, pLevel, pPos, pRandom);
        if (!pState.getValue(NATURAL)) {
            return;
        }
        if (pState.getValue(DISTANCE) >= 7) {
            return;
        }
        if (pRandom.nextInt(80) != 0) {
            return;
        }
        BlockPos fruitPos = pPos.below();
       if (!pLevel.isEmptyBlock(fruitPos)) {
           return;
       }
        int existingFruits = countNearbyFruits(pLevel, fruitPos, 4);
        if (existingFruits >= 4) {
            return;
        }
        pLevel.setBlockAndUpdate(fruitPos, ModBlocks.DURIAN_FRUIT_BLOCK.get().defaultBlockState());
    }
    private int countNearbyFruits(ServerLevel level, BlockPos centerPos, int radius) {
        int count = 0;
        for (BlockPos pos : BlockPos.betweenClosed(
                centerPos.offset(-radius, -radius, -radius),
                centerPos.offset(radius, radius, radius))) {
            if (level.getBlockState(pos).is(ModBlocks.DURIAN_FRUIT_BLOCK.get())) {
                count++;
                if (count >= 4) {
                    return count;
                }
            }
        }
        return count;

}
    @Override
    public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return true;
    }

    @Override
    public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return 60;
    }

    @Override
    public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return 30;
    }
}


