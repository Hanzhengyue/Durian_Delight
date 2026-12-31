package com.bruce.mixed.jam;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

import java.util.Map;

/**
 * 一种果酱的定义，由 data/mixed_delight/jam/&lt;name&gt;.json 解析而来。
 * 每种果酱会自动注册：
 *  - 方块 / 物品 jam_bottle_&lt;name&gt;（果酱瓶，可潜行右键放置）
 *  - 物品 spatula_&lt;name&gt;（抹有该果酱的抹刀）
 */
public record JamType(
        ResourceLocation id,
        Map<String, String> names,
        int color,
        int portions,
        ResourceLocation jamTexture,
        ResourceLocation labelTexture,
        ResourceLocation bottleTexture,
        ResourceLocation itemTexture
) {
    public String namespace() {
        return id.getNamespace();
    }

    public String path() {
        return id.getPath();
    }

    public String bottleBlockName() {
        return "jam_bottle_" + path();
    }

    public String bottleItemName() {
        return "jam_bottle_" + path();
    }

    public String spatulaItemName() {
        return "spatula_" + path();
    }

    /** 按语言代码取显示名，找不到时回退到 en_us，再回退到注册名 */
    public String name(String language) {
        String name = names.get(language);
        if (name != null) {
            return name;
        }
        name = names.get("en_us");
        return name != null ? name : path();
    }

    public Component displayName() {
        return Component.translatable("jam." + namespace() + "." + path());
    }
}
