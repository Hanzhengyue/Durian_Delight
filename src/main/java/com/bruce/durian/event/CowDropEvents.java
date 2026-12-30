package com.bruce.durian.event;

import com.bruce.durian.DurianDelight;
import com.bruce.durian.item.ModItems;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.animal.Cow;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = DurianDelight.MOD_ID)
public class CowDropEvents {

    // 农夫乐事与 Forge 通用刀标签
    private static final TagKey<Item> FARMERS_KNIVES =
            ItemTags.create(ResourceLocation.parse("farmersdelight:tools/knives"));
    private static final TagKey<Item> FORGE_KNIVES =
            ItemTags.create(ResourceLocation.parse("forge:tools/knives"));

    @SubscribeEvent
    public static void onLivingDrops(LivingDropsEvent event) {
        // 1. 只处理牛
        if (!(event.getEntity() instanceof Cow cow)) {
            return;
        }

        // 2. 必须是被玩家击杀
        if (!(event.getSource().getEntity() instanceof Player player)) {
            return;
        }

        // 3. 玩家手持（主手或副手）农夫乐事的厨刀
        if (!isHoldingKnife(player)) {
            return;
        }

        Item dropItem = cow.isOnFire()
                ? ModItems.BAKED_COW_STOMACH.get()
                : ModItems.COW_STOMACH.get();

        ItemEntity drop = new ItemEntity(
                cow.level(),
                cow.getX(),
                cow.getY(),
                cow.getZ(),
                new ItemStack(dropItem)
        );
        event.getDrops().add(drop);
    }

    private static boolean isHoldingKnife(Player player) {
        return isKnife(player.getMainHandItem()) || isKnife(player.getOffhandItem());
    }

    private static boolean isKnife(ItemStack stack) {
        return stack.is(FARMERS_KNIVES) || stack.is(FORGE_KNIVES);
    }
}