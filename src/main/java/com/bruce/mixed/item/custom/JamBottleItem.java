package com.bruce.mixed.item.custom;

import com.bruce.mixed.jam.JamType;
import net.minecraft.world.level.block.Block;

/**
 * 果酱瓶物品。潜行右键放置对应的果酱瓶方块。
 */
public class JamBottleItem extends ShiftBlockItem {
    private final JamType jam;

    public JamBottleItem(Block block, JamType jam, Properties properties) {
        super(block, properties);
        this.jam = jam;
    }

    public JamType getJam() {
        return jam;
    }
}
