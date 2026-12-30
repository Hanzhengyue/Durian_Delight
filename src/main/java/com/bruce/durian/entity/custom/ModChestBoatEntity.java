package com.bruce.durian.entity.custom;

import com.bruce.durian.item.ModItems;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.entity.vehicle.ChestBoat;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

public class ModChestBoatEntity extends ChestBoat {

    public ModChestBoatEntity(EntityType<? extends ChestBoat> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    @Override
    public Boat.Type getVariant() {
        return Boat.Type.OAK; // 内部占位，纹理由 ModBoatRenderer 覆盖
    }

    @Override
    public Item getDropItem() {
        return ModItems.DURIAN_CHEST_BOAT.get();
    }
}