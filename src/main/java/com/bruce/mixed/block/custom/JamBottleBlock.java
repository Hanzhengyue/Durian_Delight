package com.bruce.mixed.block.custom;

import com.bruce.mixed.block.ModBlocks;
import com.bruce.mixed.item.ModItems;
import com.bruce.mixed.jam.JamType;
import com.bruce.mixed.jam.ModJams;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * 装满果酱的果酱瓶方块。用抹刀右键可蘸取一份果酱（抹刀变为对应果酱的抹刀），
 * 每取一份方块状态 level 减 1，模型液面随之降低；果酱耗尽后变为空果酱瓶方块。
 */
public class JamBottleBlock extends Block {
    /** 所有果酱瓶共用（Block 构造期间 createBlockStateDefinition 会被调用，不能使用尚未初始化的实例字段） */
    public static final IntegerProperty LEVEL = IntegerProperty.create("level", 0, ModJams.MAX_PORTIONS);
    /** 朝向（正面标签朝向玩家放置时的反方向，同熔炉/箱子） */
    public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;
    private static final VoxelShape SHAPE = Shapes.box(2.3 / 16, 0, 3.4 / 16, 13.7 / 16, 12.6 / 16, 12.5 / 16);

    private final JamType jam;

    public JamBottleBlock(Properties properties, JamType jam) {
        super(properties);
        this.jam = jam;
        this.registerDefaultState(this.stateDefinition.any()
                .setValue(LEVEL, jam.portions())
                .setValue(FACING, Direction.NORTH));
    }

    public JamType getJam() {
        return jam;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(LEVEL, FACING);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
    }

    @Override
    public BlockState rotate(BlockState state, Rotation rotation) {
        return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
    }

    @Override
    public BlockState mirror(BlockState state, Mirror mirror) {
        return state.rotate(mirror.getRotation(state.getValue(FACING)));
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        ItemStack held = player.getItemInHand(hand);
        if (!held.is(ModItems.SPATULA.get())) {
            return InteractionResult.PASS;
        }
        if (level.isClientSide) {
            return InteractionResult.SUCCESS;
        }
        int current = state.getValue(LEVEL);
        if (current <= 0) {
            return InteractionResult.PASS;
        }

        // 蘸取一份果酱
        int remaining = current - 1;
        if (remaining <= 0) {
            // 变为空果酱瓶时保留当前朝向
            level.setBlock(pos, ModBlocks.JAM_BOTTLE_EMPTY.get().defaultBlockState()
                    .setValue(FACING, state.getValue(FACING)), Block.UPDATE_ALL);
        } else {
            level.setBlock(pos, state.setValue(LEVEL, remaining), Block.UPDATE_ALL);
        }
        level.playSound(null, pos, SoundEvents.BOTTLE_FILL, SoundSource.BLOCKS, 1.0F, 1.2F);

        // 抹刀变为带对应果酱的抹刀
        ItemStack coated = new ItemStack(ModItems.JAM_SPATULA_ITEMS.get(jam.id()).get());
        if (held.getCount() <= 1) {
            player.setItemInHand(hand, coated);
        } else {
            held.shrink(1);
            if (!player.getInventory().add(coated)) {
                player.drop(coated, false);
            }
        }
        return InteractionResult.CONSUME;
    }
}
