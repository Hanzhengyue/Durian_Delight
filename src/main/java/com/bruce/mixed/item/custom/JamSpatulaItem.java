package com.bruce.mixed.item.custom;

import com.bruce.mixed.item.ModItems;
import com.bruce.mixed.jam.JamType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/**
 * 抹有某种果酱的抹刀物品（由普通抹刀在果酱瓶方块上蘸取得到）。
 * 可以食用，吃完后变回空的抹刀。
 */
public class JamSpatulaItem extends Item {
    private final JamType jam;

    public JamSpatulaItem(JamType jam, Properties properties) {
        super(properties);
        this.jam = jam;
    }

    public JamType getJam() {
        return jam;
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity livingEntity) {
        // 由父类处理饱食度、音效与数量消耗
        super.finishUsingItem(stack, level, livingEntity);
        // 吃完果酱后留下空的抹刀
        return new ItemStack(ModItems.SPATULA.get());
    }
}
