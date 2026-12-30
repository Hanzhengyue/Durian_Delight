package com.bruce.durian.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.event.entity.EntityLeaveLevelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import com.bruce.durian.block.ModBlocks;
import com.bruce.durian.item.ModItems;

@Mod.EventBusSubscriber(modid = "durian_delight")
public class ModRipeDurianBlock extends FallingBlock {
    public static final VoxelShape SHAPE = Block.box(2, 0, 2, 14, 13, 14);
    public ModRipeDurianBlock(Properties pProperties) {
        super(pProperties);
    }

    public VoxelShape getShape(BlockState pState, BlockGetter pLevel, BlockPos pPos, CollisionContext pContext) {
        return SHAPE;
    }
    @Override
    public void onPlace(BlockState pState, Level pLevel, BlockPos pPos, BlockState pOldState, boolean pIsMoving) {
        pLevel.scheduleTick(pPos, this, 2);
    }
    @Override
    public void neighborChanged(BlockState pState, Level pLevel, BlockPos pPos, Block pBlock, BlockPos pFromPos, boolean pIsMoving) {
        pLevel.scheduleTick(pPos, this, 2);
    }
    @Override
    public void tick(BlockState pState, ServerLevel pLevel, BlockPos pPos, RandomSource pRandom) {
        if (!pLevel.isClientSide) {
            BlockPos belowPos = pPos.below();
            BlockState belowState = pLevel.getBlockState(belowPos);

            if (!belowState.isCollisionShapeFullBlock(pLevel, belowPos)) {
                FallingBlockEntity.fall(pLevel, pPos, pState);
            }
        }
    }
    @SubscribeEvent
    public static void onEntityJoinLevel(EntityJoinLevelEvent event) {
        if (event.getLevel().isClientSide() || !(event.getEntity() instanceof ItemEntity itemEntity)) {
            return;
        }


        if (itemEntity.getItem().is(ModBlocks.RIPE_DURIAN_FRUIT_BLOCK.get().asItem())) {

            double x = itemEntity.getX();
            double z = itemEntity.getZ();
            boolean isCentered = (Math.abs(x - Math.floor(x) - 0.5) < 0.01) && (Math.abs(z - Math.floor(z) - 0.5) < 0.01);

            if (isCentered) {
                ItemStack customDrop = new ItemStack(ModItems.DURIAN_FLESH.get(), 1);
                itemEntity.setItem(customDrop);
                itemEntity.setDeltaMovement((Math.random() - 0.5) * 0.1, 0.1, (Math.random() - 0.5) * 0.1);
            }
        }
    }
    @Override
    public ItemStack getCloneItemStack(BlockGetter pLevel, BlockPos pPos, BlockState pState) {
        // 返回榴莲果肉，而不是方块本身
        // 如果想让玩家直接获取对应阶段的果实，也可以根据 pState.getValue(AGE) 返回不同的物品
        return new ItemStack(ModItems.DURIAN_FRUIT.get());
    }
    }
