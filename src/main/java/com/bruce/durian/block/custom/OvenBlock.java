package com.bruce.durian.block.custom;

import com.bruce.durian.block.ModBlocks;
import com.bruce.durian.block.entity.custom.OvenBlockEntity;
import com.bruce.durian.menu.OvenMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraftforge.network.NetworkHooks;
import org.jetbrains.annotations.Nullable;

public class OvenBlock extends Block implements EntityBlock {

    public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;
    public static final BooleanProperty LIT = BlockStateProperties.LIT;

    public OvenBlock(Properties pProperties) {
        super(pProperties);
        this.registerDefaultState(this.stateDefinition.any()
                .setValue(FACING, Direction.NORTH)
                .setValue(LIT, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> pBuilder) {
        pBuilder.add(FACING, LIT);
    }

    @Nullable
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext pContext) {
        // 正面朝向玩家
        return this.defaultBlockState()
                .setValue(FACING, pContext.getHorizontalDirection().getOpposite());
    }

    @Override
    public BlockState rotate(BlockState pState, Rotation pRot) {
        return pState.setValue(FACING, pRot.rotate(pState.getValue(FACING)));
    }

    @Override
    public BlockState mirror(BlockState pState, Mirror pMirror) {
        return pState.rotate(pMirror.getRotation(pState.getValue(FACING)));
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pPos, BlockState pState) {
        return new OvenBlockEntity(pPos, pState);
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level pLevel, BlockState pState, BlockEntityType<T> pType) {
        if (pLevel.isClientSide) return null;
        return (lvl, pos, state, be) -> {
            if (be instanceof OvenBlockEntity oven && state.is(ModBlocks.OVEN.get())) {
                oven.serverTick(state);
            }
        };
    }

    @Override
    public InteractionResult use(BlockState pState, Level pLevel, BlockPos pPos,
                                 Player pPlayer, InteractionHand pHand, BlockHitResult pHit) {
        if (pLevel.isClientSide) {
            return InteractionResult.SUCCESS;
        }

        if (pPlayer instanceof ServerPlayer serverPlayer) {
            BlockEntity be = pLevel.getBlockEntity(pPos);
            if (be instanceof OvenBlockEntity oven) {
                NetworkHooks.openScreen(serverPlayer, new SimpleMenuProvider(
                        (id, inv, player) -> new OvenMenu(id, inv, oven),
                        Component.translatable("container.durian_delight.oven")
                ), pPos);
            }
        }
        return InteractionResult.CONSUME;
    }

    @Override
    public void onRemove(BlockState pState, Level pLevel, BlockPos pPos, BlockState pNewState, boolean pIsMoving) {
        if (!pState.is(pNewState.getBlock())) {
            BlockEntity be = pLevel.getBlockEntity(pPos);
            if (be instanceof OvenBlockEntity oven) {
                for (int i = 0; i < oven.getInventory().getSlots(); i++) {
                    ItemStack stack = oven.getInventory().getStackInSlot(i);
                    if (!stack.isEmpty()) {
                        Block.popResource(pLevel, pPos, stack);
                    }
                }
            }
        }
        super.onRemove(pState, pLevel, pPos, pNewState, pIsMoving);
    }

    /**
     * 燃烧时在正面下半部分生成火焰粒子
     */
    @Override
    public void animateTick(BlockState pState, Level pLevel, BlockPos pPos, RandomSource pRandom) {
        if (!pState.getValue(LIT)) {
            return;
        }

        Direction facing = pState.getValue(FACING);

        // 控制粒子频率，0.35 大约每秒 7 次左右，可按喜好调整
        if (pRandom.nextDouble() < 0.35D) {
            double x = pPos.getX() + 0.5D + facing.getStepX() * 0.52D;
            double z = pPos.getZ() + 0.5D + facing.getStepZ() * 0.52D;

            // 沿正面宽度方向随机偏移
            if (facing.getAxis() == Direction.Axis.Z) {
                x += (pRandom.nextDouble() - 0.5D) * 0.5D;
            } else {
                z += (pRandom.nextDouble() - 0.5D) * 0.5D;
            }

            // 正面下半部分，约 0.15 ~ 0.4 高度
            double y = pPos.getY() + 0.15D + pRandom.nextDouble() * 0.25D;

            // 火焰粒子，略微向上并朝正面外侧飘
            pLevel.addParticle(
                    ParticleTypes.FLAME,
                    x, y, z,
                    facing.getStepX() * 0.005D,
                    0.015D,
                    facing.getStepZ() * 0.005D
            );
        }

        // 偶尔补一点烟，更像真实燃烧
        if (pRandom.nextDouble() < 0.15D) {
            double x = pPos.getX() + 0.5D + facing.getStepX() * 0.55D;
            double z = pPos.getZ() + 0.5D + facing.getStepZ() * 0.55D;

            if (facing.getAxis() == Direction.Axis.Z) {
                x += (pRandom.nextDouble() - 0.5D) * 0.35D;
            } else {
                z += (pRandom.nextDouble() - 0.5D) * 0.35D;
            }

            double y = pPos.getY() + 0.3D + pRandom.nextDouble() * 0.2D;

            pLevel.addParticle(
                    ParticleTypes.SMOKE,
                    x, y, z,
                    facing.getStepX() * 0.01D,
                    0.02D,
                    facing.getStepZ() * 0.01D
            );
        }
    }
}