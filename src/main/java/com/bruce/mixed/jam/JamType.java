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
    public static final String EMPTY_BOTTLE_NAME = "jam_bottle_empty";
    public static final String BOTTLE_MODEL_DIR = "block/jam/";

    public String namespace() {
        return id.getNamespace();
    }

    public String path() {
        return id.getPath();
    }

    /** 满瓶方块与果酱瓶物品共用的注册名：jam_bottle_&lt;name&gt; */
    public String bottleName() {
        return "jam_bottle_" + path();
    }

    public String spatulaItemName() {
        return "spatula_" + path();
    }

    /** 用于语言文件的翻译键 */
    public String translationKey() {
        return "jam." + namespace() + "." + path();
    }

    /**
     * 果酱瓶方块模型路径（不含命名空间）：
     * remaining &lt;= 0 使用空瓶模型，remaining &gt;= portions 使用满瓶模型，
     * 其余使用对应剩余份数的液面模型。
     */
    public String bottleModelPath(int remaining) {
        if (remaining <= 0) {
            return BOTTLE_MODEL_DIR + EMPTY_BOTTLE_NAME;
        }
        if (remaining >= portions) {
            return BOTTLE_MODEL_DIR + bottleName();
        }
        return BOTTLE_MODEL_DIR + bottleName() + "_" + remaining;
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
        return Component.translatable(translationKey());
    }
}
