package com.bruce.durian.item.custom;

import com.bruce.durian.item.ModItems;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class DriedCurdItem extends Item {

    // 拉伸时长：40 tick = 2 秒
    public static final int STRETCH_DURATION = 60;

    public DriedCurdItem(Properties pProperties) {
        super(pProperties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level pLevel, Player pPlayer, InteractionHand pHand) {
        ItemStack stack = pPlayer.getItemInHand(pHand);
        pPlayer.startUsingItem(pHand);
        return InteractionResultHolder.consume(stack);
    }

    @Override
    public int getUseDuration(ItemStack pStack) {
        return STRETCH_DURATION;
    }

    @Override
    public UseAnim getUseAnimation(ItemStack pStack) {
        return UseAnim.BOW; // 类似刷子的反复拉伸动作
    }



    @Override
    public ItemStack finishUsingItem(ItemStack pStack, Level pLevel, LivingEntity pLivingEntity) {
        if (!pLevel.isClientSide && pLivingEntity instanceof Player player) {
            // 消耗 1 个脱水乳酪
            if (!player.isCreative()) {
                pStack.shrink(1);
            }

            // 给玩家 1 个马苏里拉芝士
            ItemStack mozzarella = new ItemStack(ModItems.MOZZARELLA_CHEESE.get());
            if (!player.getInventory().add(mozzarella)) {
                player.drop(mozzarella, false);
            }

            // 拉伸完成音效
            if (pLevel instanceof ServerLevel serverLevel) {
                serverLevel.playSound(
                        null,
                        player.blockPosition(),
                        SoundEvents.ITEM_PICKUP,
                        SoundSource.PLAYERS,
                        1.0F,
                        0.9F
                );
            }
        }
        return pStack;
    }
}