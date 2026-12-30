package com.bruce.durian.event;

import com.bruce.durian.DurianDelight;
import com.bruce.durian.item.ModItems;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.monster.CaveSpider;
import net.minecraft.world.entity.monster.Spider;
import net.minecraft.world.entity.monster.piglin.AbstractPiglin;
import net.minecraft.world.entity.monster.piglin.Piglin;
import net.minecraft.world.entity.monster.piglin.PiglinBrute;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.Optional;
import java.util.UUID;

@Mod.EventBusSubscriber(modid = DurianDelight.MOD_ID)
public class FearEvents {

    @SubscribeEvent
    public static void onEntityJoin(EntityJoinLevelEvent event) {
        if (event.getLevel().isClientSide()) {
            return;
        }

        Entity entity = event.getEntity();

        // 蜘蛛 & 洞穴蜘蛛
        if (entity instanceof Spider || entity instanceof CaveSpider) {
            if (entity instanceof PathfinderMob pathfinderMob) {
                pathfinderMob.goalSelector.addGoal(1, new AvoidHoldingGoal(pathfinderMob, 2)); // 榴莲剑：强
                pathfinderMob.goalSelector.addGoal(2, new AvoidHoldingGoal(pathfinderMob, 1)); // 榴莲刀：中
            }
            return;
        }

        // 猪灵 & 猪灵蛮兵
        if (entity instanceof AbstractPiglin piglin) {
            piglin.goalSelector.addGoal(1, new AvoidHoldingGoal(piglin, 2)); // 榴莲剑：强
            piglin.goalSelector.addGoal(2, new AvoidHoldingGoal(piglin, 1)); // 榴莲刀：中
        }
    }

    public static class AvoidHoldingGoal extends AvoidEntityGoal<Player> {

        private final PathfinderMob mob;
        private final int weaponLevel;

        public AvoidHoldingGoal(PathfinderMob mob, int weaponLevel) {
            super(mob, Player.class, getDistance(weaponLevel, mob), 1.0D, getSpeed(weaponLevel, mob));
            this.mob = mob;
            this.weaponLevel = weaponLevel;
        }

        @Override
        public boolean canUse() {
            if (!super.canUse() || this.toAvoid == null) {
                return false;
            }

            Player player = this.toAvoid;

            if (getPlayerWeaponLevel(player) != this.weaponLevel) {
                return false;
            }

            if (this.mob instanceof Piglin piglin) {
                if (!isHostilePiglin(piglin, player)) {
                    return false;
                }
            }

            return true;
        }

        private static boolean isHostilePiglin(Piglin piglin, Player player) {
            if (piglin.getTarget() == player) {
                return true;
            }

            Optional<LivingEntity> attackTarget =
                    piglin.getBrain().getMemory(MemoryModuleType.ATTACK_TARGET);
            if (attackTarget.isPresent() && attackTarget.get() == player) {
                return true;
            }


            Optional<UUID> angryAt =
                    piglin.getBrain().getMemory(MemoryModuleType.ANGRY_AT);
            return angryAt.isPresent() && angryAt.get().equals(player.getUUID());
        }

        private static int getPlayerWeaponLevel(Player player) {
            ItemStack main = player.getMainHandItem();
            ItemStack off = player.getOffhandItem();

            if (main.is(ModItems.DURIAN_SWORD.get()) || off.is(ModItems.DURIAN_SWORD.get())) {
                return 2;
            }
            if (main.is(ModItems.DURIAN_KNIFE.get()) || off.is(ModItems.DURIAN_KNIFE.get())) {
                return 1;
            }
            return 0;
        }

        private static float getDistance(int level, PathfinderMob mob) {
            float base = (level == 2) ? 16.0F : 8.0F;
            return base;
        }

        private static double getSpeed(int level, PathfinderMob mob) {
            double base = (level == 2) ? 2.2D : 1.6D;
            return base;
        }
    }
}