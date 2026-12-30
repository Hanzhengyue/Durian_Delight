package com.bruce.durian.item.custom;

import com.bruce.durian.entity.custom.ModBoatEntity;
import com.bruce.durian.entity.custom.ModChestBoatEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.entity.vehicle.ChestBoat;
import net.minecraft.world.item.BoatItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

import java.util.List;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class ModBoatItem extends BoatItem {

    private static final Predicate<Entity> ENTITY_PREDICATE =
            EntitySelector.NO_SPECTATORS.and(Entity::isPickable);

    private final boolean isChest;
    private final Supplier<EntityType<? extends Boat>> entityTypeSupplier;

    public ModBoatItem(boolean pChest, Supplier<EntityType<? extends Boat>> pEntityTypeSupplier, Item.Properties pProperties) {
        super(pChest, Boat.Type.OAK, pProperties);
        this.isChest = pChest;
        this.entityTypeSupplier = pEntityTypeSupplier;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level pLevel, Player pPlayer, InteractionHand pHand) {
        ItemStack itemstack = pPlayer.getItemInHand(pHand);
        HitResult hitresult = getPlayerPOVHitResult(pLevel, pPlayer, ClipContext.Fluid.ANY);

        if (hitresult.getType() == HitResult.Type.MISS) {
            return InteractionResultHolder.pass(itemstack);
        }

        Vec3 vec3 = pPlayer.getViewVector(1.0F);
        List<Entity> list = pLevel.getEntities(
                pPlayer,
                pPlayer.getBoundingBox().expandTowards(vec3.scale(5.0D)).inflate(1.0D),
                ENTITY_PREDICATE
        );

        if (!list.isEmpty()) {
            Vec3 eyePos = pPlayer.getEyePosition();
            for (Entity entity : list) {
                AABB aabb = entity.getBoundingBox().inflate(entity.getPickRadius());
                if (aabb.contains(eyePos)) {
                    return InteractionResultHolder.pass(itemstack);
                }
            }
        }

        if (hitresult.getType() != HitResult.Type.BLOCK) {
            return InteractionResultHolder.pass(itemstack);
        }

        Boat boat;
        if (this.isChest) {
            @SuppressWarnings("unchecked")
            EntityType<? extends ChestBoat> type =
                    (EntityType<? extends ChestBoat>) this.entityTypeSupplier.get();
            boat = new ModChestBoatEntity(type, pLevel);
        } else {
            @SuppressWarnings("unchecked")
            EntityType<? extends Boat> type =
                    (EntityType<? extends Boat>) this.entityTypeSupplier.get();
            boat = new ModBoatEntity(type, pLevel);
        }

        boat.setVariant(Boat.Type.OAK);
        boat.setYRot(pPlayer.getYRot());
        boat.setPos(hitresult.getLocation().x, hitresult.getLocation().y, hitresult.getLocation().z);

        if (!pLevel.noCollision(boat, boat.getBoundingBox())) {
            return InteractionResultHolder.fail(itemstack);
        }

        if (!pLevel.isClientSide) {
            pLevel.addFreshEntity(boat);
            pLevel.gameEvent(pPlayer, GameEvent.ENTITY_PLACE, BlockPos.containing(hitresult.getLocation()));
            if (!pPlayer.getAbilities().instabuild) {
                itemstack.shrink(1);
            }
        }

        pPlayer.awardStat(Stats.ITEM_USED.get(this));
        return InteractionResultHolder.sidedSuccess(itemstack, pLevel.isClientSide());
    }
}