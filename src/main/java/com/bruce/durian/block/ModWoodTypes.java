package com.bruce.durian.block;

import com.bruce.durian.DurianDelight;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;

public class ModWoodTypes {
    public static final WoodType DURIAN = WoodType.register(
            new WoodType(DurianDelight.MOD_ID + ":durian", BlockSetType.OAK));
}
