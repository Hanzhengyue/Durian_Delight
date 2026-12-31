package com.bruce.mixed.entity.custom;

import com.bruce.mixed.item.ModItems;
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
        return Boat.Type.OAK;
    }

    private static final Supplier<Item> DROP_ITEM = () -> ModItems.DURIAN_BOAT.get();

    @Override
    public Item getDropItem() {
        return DROP_ITEM.get();
    }
}