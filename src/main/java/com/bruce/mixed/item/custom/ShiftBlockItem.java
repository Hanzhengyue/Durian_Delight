package com.bruce.mixed.item.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

/**
 * 需要潜行右键才能放置对应方块的 BlockItem（与榴莲果实等物品的放置方式一致）。
 */
public class ShiftBlockItem extends BlockItem {
    public ShiftBlockItem(Block block, Properties properties) {
        super(block, properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Player player = context.getPlayer();
        if (player == null || !player.isShiftKeyDown()) {
            return InteractionResult.PASS;
        }
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos().relative(context.getClickedFace());
        // 使用放置上下文获取状态（朝向等属性会根据玩家方向设置）
        BlockPlaceContext placeContext = new BlockPlaceContext(context);
        BlockState placeState = getBlock().getStateForPlacement(placeContext);
        if (placeState == null) {
            return InteractionResult.FAIL;
        }
        if (!level.getBlockState(pos).canBeReplaced(placeContext)) {
            return InteractionResult.FAIL;
        }
        if (!placeState.canSurvive(level, pos)) {
            return InteractionResult.FAIL;
        }
        if (level.isClientSide) {
            return InteractionResult.SUCCESS;
        }
        level.setBlock(pos, placeState, Block.UPDATE_ALL);
        level.playSound(null, pos, SoundEvents.GLASS_PLACE, SoundSource.BLOCKS, 1.0F, 1.0F);
        if (!player.getAbilities().instabuild) {
            context.getItemInHand().shrink(1);
        }
        return InteractionResult.SUCCESS;
    }
}
