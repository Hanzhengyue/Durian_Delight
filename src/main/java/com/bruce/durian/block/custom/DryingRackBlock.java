package com.bruce.durian.block.custom;

import com.bruce.durian.block.entity.custom.DryingRackBlockEntity;
import com.bruce.durian.recipe.DryingRecipe;
import com.bruce.durian.recipe.ModRecipes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

import javax.annotation.Nullable;
import java.util.List;
import java.util.Optional;

public class DryingRackBlock extends Block implements EntityBlock {

    public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;
    public static final BooleanProperty HAS_ITEM = BooleanProperty.create("has_item");

    private static final VoxelShape SHAPE = Block.box(1, 0, 1, 15, 16, 15);

    public DryingRackBlock(Properties pProperties) {
        super(pProperties);
        this.registerDefaultState(this.stateDefinition.any()
                .setValue(FACING, Direction.NORTH)
                .setValue(HAS_ITEM, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> pBuilder) {
        pBuilder.add(FACING, HAS_ITEM);
    }

    @Nullable
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext pContext) {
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

    @Override
    public VoxelShape getShape(BlockState pState, BlockGetter pLevel, BlockPos pPos, CollisionContext pContext) {
        return SHAPE;
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pPos, BlockState pState) {
        return new DryingRackBlockEntity(pPos, pState);
    }

    @Override
    public InteractionResult use(BlockState pState, Level pLevel, BlockPos pPos,
                                 Player pPlayer, InteractionHand pHand, BlockHitResult pHit) {
        if (pLevel.isClientSide) {
            return InteractionResult.SUCCESS;
        }

        BlockEntity be = pLevel.getBlockEntity(pPos);
        if (!(be instanceof DryingRackBlockEntity rack)) {
            return InteractionResult.PASS;
        }

        ItemStack held = pPlayer.getItemInHand(pHand);
        long gameTime = pLevel.getGameTime();

        // 1. 空手右键：取下当前物品
        if (held.isEmpty()) {
            if (!rack.hasItem()) {
                return InteractionResult.PASS;
            }

            ItemStack result = rack.getDisplayItem(gameTime).copy();
            if (result.isEmpty()) {
                return InteractionResult.PASS;
            }

            rack.clear();
            pLevel.setBlock(pPos, pState.setValue(HAS_ITEM, false), 3);
            rack.syncToClient();

            giveItem(pPlayer, result);
            pLevel.playSound(null, pPos, SoundEvents.ITEM_PICKUP, SoundSource.BLOCKS, 1.0F, 1.0F);
            return InteractionResult.CONSUME;
        }

        // 2. 手持物品右键：查找晾干配方并挂上
        if (!pState.getValue(HAS_ITEM)) {
            SimpleContainer container = new SimpleContainer(held.copyWithCount(1));
            Optional<DryingRecipe> recipeOpt = pLevel.getRecipeManager()
                    .getRecipeFor(ModRecipes.DRYING_TYPE.get(), container, pLevel);

            if (recipeOpt.isEmpty()) {
                return InteractionResult.PASS;
            }

            DryingRecipe recipe = recipeOpt.get();
            ItemStack input = held.copyWithCount(1);
            ItemStack output = recipe.getResultItem(pLevel.registryAccess()).copy();
            int dryingTime = Math.max(1, recipe.getDryingTime());

            rack.startDrying(input, output, dryingTime, gameTime);
            pLevel.setBlock(pPos, pState.setValue(HAS_ITEM, true), 3);
            rack.syncToClient();

            // 计划刻：到时播放完成音效并再同步一次
            pLevel.scheduleTick(pPos, this, dryingTime);

            pLevel.playSound(null, pPos, SoundEvents.ARMOR_EQUIP_LEATHER, SoundSource.BLOCKS, 1.0F, 1.0F);

            if (!pPlayer.isCreative()) {
                held.shrink(1);
            }
            return InteractionResult.CONSUME;
        }

        return InteractionResult.PASS;
    }

    @Override
    public void tick(BlockState pState, ServerLevel pLevel, BlockPos pPos, RandomSource pRandom) {
        BlockEntity be = pLevel.getBlockEntity(pPos);
        if (be instanceof DryingRackBlockEntity rack && rack.hasItem()) {
            // 如果已经风干，播放完成音效并同步
            if (rack.isDried(pLevel.getGameTime())) {
                pLevel.playSound(null, pPos, SoundEvents.COMPOSTER_READY,
                        SoundSource.BLOCKS, 0.8F, 1.0F);
                rack.syncToClient();
            }
        }
    }

    @Override
    public void animateTick(BlockState pState, Level pLevel, BlockPos pPos, RandomSource pRandom) {
        if (!pState.getValue(HAS_ITEM)) {
            return;
        }

        BlockEntity be = pLevel.getBlockEntity(pPos);
        if (!(be instanceof DryingRackBlockEntity rack)) {
            return;
        }

        // 未风干时滴水
        if (!rack.isDrying(pLevel.getGameTime())) {
            return;
        }

        if (pRandom.nextInt(6) == 0) {
            double x = pPos.getX() + 0.35D + pRandom.nextDouble() * 0.3D;
            double y = pPos.getY() + 0.65D;
            double z = pPos.getZ() + 0.35D + pRandom.nextDouble() * 0.3D;

            pLevel.addParticle(
                    ParticleTypes.FALLING_WATER,
                    x, y, z,
                    0.0D, -0.05D, 0.0D
            );
        }
    }

    @Override
    public List<ItemStack> getDrops(BlockState pState, LootParams.Builder pParams) {
        List<ItemStack> drops = super.getDrops(pState, pParams);

        BlockEntity be = pParams.getOptionalParameter(LootContextParams.BLOCK_ENTITY);
        if (be instanceof DryingRackBlockEntity rack && rack.hasItem()) {
            long gameTime = rack.getLevel() != null ? rack.getLevel().getGameTime() : 0L;
            ItemStack item = rack.getDisplayItem(gameTime);
            if (!item.isEmpty()) {
                drops.add(item.copy());
            }
        }
        return drops;
    }

    private void giveItem(Player player, ItemStack stack) {
        if (!player.getInventory().add(stack)) {
            player.drop(stack, false);
        }
    }
}