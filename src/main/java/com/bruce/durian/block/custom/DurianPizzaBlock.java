package com.bruce.durian.block.custom;

import com.bruce.durian.item.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

public class DurianPizzaBlock extends Block {

    // 剩余片数：1 ~ 4，默认 4
    public static final IntegerProperty SLICES = IntegerProperty.create("slices", 1, 4);

    private static final VoxelShape SHAPE_4 = Block.box(1, 0, 1, 15, 4, 15);
    private static final VoxelShape SHAPE_3 = Block.box(1, 0, 1, 15, 4, 15);
    private static final VoxelShape SHAPE_2 = Block.box(1, 0, 1, 15, 4, 10);
    private static final VoxelShape SHAPE_1 = Block.box(1, 0, 1, 10, 4, 10);

    private static final TagKey<Item> KNIVES = ItemTags.create(
            ResourceLocation.parse("farmersdelight:tools/knives")
    );

    public DurianPizzaBlock(Properties pProperties) {
        super(pProperties);
        this.registerDefaultState(this.stateDefinition.any().setValue(SLICES, 4));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> pBuilder) {
        pBuilder.add(SLICES);
    }

    @Override
    public VoxelShape getShape(BlockState pState, BlockGetter pLevel, BlockPos pPos, CollisionContext pContext) {
        return switch (pState.getValue(SLICES)) {
            case 1 -> SHAPE_1;
            case 2 -> SHAPE_2;
            case 3 -> SHAPE_3;
            default -> SHAPE_4;
        };
    }

    /**
     * ⭐ 只有下方为完整碰撞箱方块时才能存活/放置
     */
    @Override
    public boolean canSurvive(BlockState pState, LevelReader pLevel, BlockPos pPos) {
        BlockPos belowPos = pPos.below();
        BlockState belowState = pLevel.getBlockState(belowPos);
        return belowState.isFaceSturdy(pLevel, belowPos, Direction.UP);
    }

    /**
     * ⭐ 下方方块被破坏/变化时，重新检查，不满足直接变成空气（不掉落物品）
     */
    @Override
    public BlockState updateShape(BlockState pState, Direction pFacing, BlockState pFacingState,
                                  LevelAccessor pLevel, BlockPos pCurrentPos, BlockPos pFacingPos) {
        if (pFacing == Direction.DOWN && !pState.canSurvive(pLevel, pCurrentPos)) {
            return Blocks.AIR.defaultBlockState();
        }
        return super.updateShape(pState, pFacing, pFacingState, pLevel, pCurrentPos, pFacingPos);
    }

    /**
     * 如果用普通 BlockItem 放置，也阻止非法位置放置
     */
    @Nullable
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext pContext) {
        BlockPos pos = pContext.getClickedPos();
        if (!this.canSurvive(this.defaultBlockState(), pContext.getLevel(), pos)) {
            return null;
        }
        return this.defaultBlockState();
    }

    @Override
    public InteractionResult use(BlockState pState, Level pLevel, BlockPos pPos, Player pPlayer,
                                 InteractionHand pHand, BlockHitResult pHit) {
        ItemStack heldStack = pPlayer.getItemInHand(pHand);
        if (!isKnife(heldStack)) {
            return InteractionResult.PASS;
        }

        if (!pLevel.isClientSide) {
            int currentSlices = pState.getValue(SLICES);

            ItemStack sliceStack = new ItemStack(ModItems.DURIAN_PIZZA_PIECE.get());
            if (!pPlayer.getInventory().add(sliceStack)) {
                pPlayer.drop(sliceStack, false);
            }
            if (currentSlices <= 1) {
                pLevel.removeBlock(pPos, false);
            } else {
                pLevel.setBlock(pPos, pState.setValue(SLICES, currentSlices - 1), 3);
            }
            pLevel.playSound(null, pPos, SoundEvents.PUMPKIN_CARVE, SoundSource.BLOCKS, 1.0F, 1.0F);
        }

        return InteractionResult.sidedSuccess(pLevel.isClientSide);
    }

    private boolean isKnife(ItemStack stack) {
        TagKey<Item> forgeKnives = ItemTags.create(
                ResourceLocation.parse("forge:tools/knives")
        );
        return stack.is(KNIVES) || stack.is(forgeKnives);
    }

    @Override
    public ItemStack getCloneItemStack(BlockGetter pLevel, BlockPos pPos, BlockState pState) {
        return new ItemStack(ModItems.DURIAN_PIZZA.get());
    }
}