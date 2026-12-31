package com.bruce.mixed.datagen;

import com.bruce.mixed.MixedDelight;
import com.bruce.mixed.block.ModBlocks;
import com.bruce.mixed.entity.ModEntities;
import com.bruce.mixed.item.ModItems;
import com.bruce.mixed.jam.ModJams;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.LanguageProvider;

public class ModZhCnLangProvider extends LanguageProvider {
    public ModZhCnLangProvider(PackOutput output) {
        super(output, MixedDelight.MOD_ID, "zh_cn");
    }

    @Override
    protected void addTranslations() {
        add(ModItems.DURIAN_FRUIT.get(),"榴莲果实");
        add(ModBlocks.DURIAN_CRATE.get(),"箱装榴莲果实");
        add(ModItems.BAKED_DURIAN_FLESH.get(),"烤榴莲肉");
        add(ModItems.DURIAN_FLESH.get(),"榴莲肉");
        add(ModItems.HUGE_DURIAN_FLESH.get(),"§6至尊巨型大榴莲肉");
        add(ModItems.DURIAN_SHELL.get(),"榴莲壳");
        add(ModItems.DURIAN_SEED.get(),"榴莲种子");
        add(ModBlocks.DURIAN_PLANKS.get(),"榴莲木板");
        add(ModBlocks.DURIAN_FRUIT_BLOCK.get(),"榴莲");
        add(ModBlocks.RIPE_DURIAN_FRUIT_BLOCK.get(),"成熟榴莲");
        add(ModItems.DURIAN_PASTRY.get(),"榴莲酥 ");

        add(ModBlocks.DURIAN_PLANKS_BUTTON.get(),"榴莲木按钮");
        add(ModBlocks.DURIAN_PLANKS_DOOR.get(),"榴莲木门");
        add(ModBlocks.DURIAN_PLANKS_FENCE.get(),"榴莲木栅栏");
        add(ModBlocks.DURIAN_PLANKS_FENCE_GATE.get(),"榴莲木栅栏门");
        add(ModBlocks.DURIAN_PLANKS_PRESSURE_PLATE.get(),"榴莲木压力板");
        add(ModBlocks.DURIAN_PLANKS_SLAB.get(),"榴莲木台阶");
        add(ModBlocks.DURIAN_PLANKS_STAIRS.get(),"榴莲木楼梯");
        add(ModBlocks.DURIAN_PLANKS_TRAPDOOR.get(),"榴莲木活板门");
        add(ModBlocks.DURIAN_LOG.get(),"榴莲原木");
        add(ModBlocks.DURIAN_LEAVES.get(), "榴莲树叶");
        add(ModBlocks.DURIAN_WOOD.get(), "榴莲木");
        add(ModBlocks.STRIPPED_DURIAN_WOOD.get(), "去皮榴莲木");
        add(ModBlocks.STRIPPED_DURIAN_LOG.get(), "去皮榴莲原木");
        add(ModItems.RAW_DURIAN_INGOT.get(),"生杜瑞安锭");
        add(ModBlocks.DURIAN_TREE_SAPLING.get(), "榴莲树苗");
        add(ModItems.DURIAN_INGOT.get(),"杜瑞安锭");
        add(ModItems.DURIAN_SWORD.get(),"杜瑞安剑");
        add(ModItems.DURIAN_KNIFE.get(),"杜瑞安厨刀");
        add(ModItems.DURIAN_PIZZA.get(),"榴莲披萨");
        add(ModItems.DURIAN_PIZZA_PIECE.get(),"榴莲披萨片");
        add(ModItems.RAW_PIZZA_CRUST.get(),"生披萨面饼");
        add(ModBlocks.DURIAN_PIZZA_BLOCK.get(),"榴莲披萨");
        add(ModBlocks.WOOD_BARREL.get(),"凝乳桶");
        add(ModItems.CHEESECLOTH.get(), "纱布");
        add(ModItems.CHEESECLOTH_WRAPPED_CURD.get(),"被纱布包裹的凝乳");
        add(ModItems.COW_STOMACH.get(), "牛皱胃");
        add(ModItems.DRIED_COW_STOMACH.get(),  "干的牛皱胃");
        add(ModItems.BAKED_COW_STOMACH.get(),  "烤制牛皱胃");
        add(ModItems.RENNET_BOTTLE.get(),"凝乳酶瓶");
        add(ModBlocks.DRYING_RACK.get(), "晾干架");
        add(ModItems.MOZZARELLA_CHEESE.get(),  "马苏里拉芝士");
        add(ModItems.MOZZARELLA_CHEESE_SLICE.get(),   "马苏里拉芝士片");
        add(ModItems.DRIED_CURD.get(), "脱水凝乳" );
        add(ModBlocks.OVEN.get(),  "烤炉");
        add(ModItems.DURIAN_SIGN.get(), "榴莲木告示牌");
        add(ModItems.DURIAN_HANGING_SIGN.get(), "榴莲木悬挂式告示牌");
        add(ModItems.SPATULA.get(), "抹刀");
        add(ModItems.JAM_BOTTLE_EMPTY.get(), "空果酱瓶");
        ModJams.JAMS.values().forEach(jam -> {
            add("jam." + jam.namespace() + "." + jam.path(), jam.name("zh_cn"));
            add(ModItems.JAM_BOTTLE_ITEMS.get(jam.id()).get(), jam.name("zh_cn") + "瓶");
            add(ModItems.JAM_SPATULA_ITEMS.get(jam.id()).get(), jam.name("zh_cn") + "抹刀");
        });
        add(ModItems.DURIAN_CHEST_BOAT.get(), "榴莲木箱船");
        add(ModItems.DURIAN_BOAT.get(), "榴莲木船");
        add(ModEntities.DURIAN_BOAT.get(),"榴莲木船");
        add(ModEntities.DURIAN_CHEST_BOAT.get(),"榴莲木箱船");

        add("jei.mixed_delight.curdling","凝乳桶");
        add("itemGroup.mixed_delight_tab","杂芳乐事");

        add("item.mixed_delight.durian_upgrade_smithing_template.applies_to","度瑞安升级锻造模板");
        add("item.mixed_delight.durian_upgrade_smithing_template.ingredients","杜瑞安升级");
        add("item.mixed_delight.durian_upgrade_smithing_template.upgrade_description","铁装备");
        add("item.mixed_delight.durian_upgrade_smithing_template.base_slot_description","放入要升级的装备");
        add("item.mixed_delight.durian_upgrade_smithing_template.additions_slot_description","放入杜瑞安锭");
        add("config.jade.plugin_mixed_delight.barrel_progress","凝固进度");
        add("tooltip.mixed_delight.curdling","凝固进度");
        add("jei.mixed_delight.barrel_curdling","凝固");
        add("jei.mixed_delight.curdling.time","2分钟");
        add("tooltip.mixed_delight.durian_fruit","潜行右键以放置");
        add("config.jade.plugin_mixed_delight.oven_info","烤炉状态");
        add("tooltip.mixed_delight.oven.cooking","烤制中");
        add("tooltip.mixed_delight.oven.fuel","燃料剩余");
        add("container.mixed_delight.oven","烤炉");
        add("jei.mixed_delight.oven","烤炉");

        //成就
        add("advancements.mixed_delight.root.title","杂芳乐事");
        add("advancements.mixed_delight.root.description","始于榴莲，但是不只是榴莲！");
        add("advancements.mixed_delight.get_durian_log.title","臭木三分");
        add("advancements.mixed_delight.get_huge_durian_flesh.title","至尊巨型大榴莲肉！！！");
        add("advancements.mixed_delight.get_huge_durian_flesh.description","天呐，它真大啊！");

    }
}
