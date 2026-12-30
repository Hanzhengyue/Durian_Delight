package com.bruce.durian.entity.custom;

import com.bruce.durian.item.ModItems;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

import java.util.function.Supplier;

public class ModBoatEntity extends Boat {

    public ModBoatEntity(EntityType<? extends Boat> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    @Override
    public Boat.Type getVariant() {
        return Boat.Type.OAK; // 内部占位，纹理由 ModBoatRenderer 覆盖
    }

    private static final Supplier<Item> DROP_ITEM = () -> ModItems.DURIAN_BOAT.get();

    @Override
    public Item getDropItem() {
        return DROP_ITEM.get();
    }
}