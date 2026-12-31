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
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraftforge.items.ItemHandlerHelper;


public class JamBottleBlock extends AbstractJamBottleBlock {

    public static final IntegerProperty LEVEL = IntegerProperty.create("level", 0, ModJams.MAX_PORTIONS);

    private final JamType jam;

    public JamBottleBlock(Properties properties, JamType jam) {
        super(properties);
        this.jam = jam;
        this.registerDefaultState(this.stateDefinition.any()
                .setValue(FACING, Direction.NORTH)
                .setValue(LEVEL, jam.portions()));
    }

    public JamType getJam() {
        return jam;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(LEVEL);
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
            ItemHandlerHelper.giveItemToPlayer(player, coated);
        }
        return InteractionResult.CONSUME;
    }
}
