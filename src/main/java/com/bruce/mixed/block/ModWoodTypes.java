package com.bruce.mixed.block;

import com.bruce.mixed.MixedDelight;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;

public class ModWoodTypes {
    public static final WoodType DURIAN = WoodType.register(
            new WoodType(MixedDelight.MOD_ID + ":durian", BlockSetType.OAK));
}
