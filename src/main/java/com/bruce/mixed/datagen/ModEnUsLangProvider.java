package com.bruce.mixed.datagen;

import com.bruce.mixed.MixedDelight;
import com.bruce.mixed.block.ModBlocks;
import com.bruce.mixed.entity.ModEntities;
import com.bruce.mixed.item.ModItems;
import com.bruce.mixed.jam.ModJams;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.LanguageProvider;

public class ModEnUsLangProvider extends LanguageProvider {
    public ModEnUsLangProvider(PackOutput output) {
        super(output, MixedDelight.MOD_ID, "en_us");

    }

    @Override
    protected void addTranslations() {
        add(ModItems.DURIAN_FRUIT.get(),"Durian Fruit");
        add(ModBlocks.DURIAN_CRATE.get(),"Durian Crate");
        add(ModItems.BAKED_DURIAN_FLESH.get(),"Baked Durian Flesh");
        add(ModItems.DURIAN_FLESH.get(),"Durian Flesh");
        add(ModItems.HUGE_DURIAN_FLESH.get(),"Huge Durian Flesh");
        add(ModItems.DURIAN_SHELL.get(),"Durian Shell");
        add(ModItems.DURIAN_SEED.get(),"Durian Seed");

        add(ModBlocks.DURIAN_PLANKS.get(),"Durian Planks");
        add(ModBlocks.DURIAN_PLANKS_BUTTON.get(),"Durian Planks Button");
        add(ModBlocks.DURIAN_PLANKS_DOOR.get(),"Durian Planks Door");
        add(ModBlocks.DURIAN_PLANKS_FENCE.get(),"Durian Planks Fence");
        add(ModBlocks.DURIAN_PLANKS_FENCE_GATE.get(),"Durian Planks Fence Gate");
        add(ModBlocks.DURIAN_PLANKS_PRESSURE_PLATE.get(),"Durian Planks Pressure Plate");
        add(ModBlocks.DURIAN_PLANKS_SLAB.get(),"Durian Planks Slab");
        add(ModBlocks.DURIAN_PLANKS_STAIRS.get(),"Durian Planks Stairs");
        add(ModBlocks.DURIAN_PLANKS_TRAPDOOR.get(),"Durian Planks Trapdoor");
        add(ModBlocks.DURIAN_LOG.get(),"Durian Log");
        add(ModBlocks.DURIAN_LEAVES.get(), "Durian Leaves");
        add(ModBlocks.DURIAN_WOOD.get(), "Durian Wood");
        add(ModBlocks.STRIPPED_DURIAN_WOOD.get(), "Stripped Durian Wood");
        add(ModBlocks.STRIPPED_DURIAN_LOG.get(), "Stripped Durian Log");
        add(ModBlocks.DURIAN_TREE_SAPLING.get(), "Durian Tree Sapling");
        add(ModBlocks.DURIAN_FRUIT_BLOCK.get(),"Durian");
        add(ModBlocks.RIPE_DURIAN_FRUIT_BLOCK.get(),"Ripe Durian");
        add(ModBlocks.DURIAN_PIZZA_BLOCK.get(),"Durian Pizza");
        add(ModItems.DURIAN_PASTRY.get(),"Durian Pastry");
        add(ModItems.DURIAN_PIZZA.get(),"Durian Pizza");
        add(ModItems.DURIAN_PIZZA_PIECE.get(),"Durian Pizza piece");
        add(ModItems.COW_STOMACH.get(), "Cow Stomach");
        add(ModItems.DRIED_COW_STOMACH.get(),  "Dried Cow Stomach");
        add(ModItems.BAKED_COW_STOMACH.get(),  "Baked Cow Stomach");
        add(ModItems.CHEESECLOTH.get(), "Cheesecloth");
        add(ModBlocks.WOOD_BARREL.get(),"Rennet Barrel" );
        add(ModItems.RAW_DURIAN_INGOT.get(),"Raw Durian Ingot");
        add(ModItems.DURIAN_INGOT.get(),"Durian Ingot");
        add(ModItems.DURIAN_SWORD.get(),"Durian Sword");
        add(ModItems.DURIAN_KNIFE.get(),"Durian Flesh");
        add(ModItems.RAW_PIZZA_CRUST.get(),"Raw Pizza Crust");
        add(ModItems.CHEESECLOTH_WRAPPED_CURD.get(),"Cheesecloth-Wrapped Curd");
        add(ModItems.RENNET_BOTTLE.get(),"Rennet Bottle");
        add(ModBlocks.DRYING_RACK.get(), "Drying Rack");
        add(ModItems.MOZZARELLA_CHEESE.get(),  "Mozzarella Cheese");
        add(ModItems.MOZZARELLA_CHEESE_SLICE.get(),   "Mozzarella Cheese Slice");
        add(ModItems.DRIED_CURD.get(), "Dried Curd" );
        add(ModItems.DURIAN_CHEST_BOAT.get(), "Durian Chest Boat");
        add(ModItems.DURIAN_BOAT.get(), "Durian Boat");
        add(ModEntities.DURIAN_BOAT.get(),"Durian Boat");
        add(ModEntities.DURIAN_CHEST_BOAT.get(),"Durian Chest Boat" );

        add(ModBlocks.OVEN.get(),  "Oven");
        add(ModItems.DURIAN_SIGN.get(), "Durian Sign");
        add(ModItems.DURIAN_HANGING_SIGN.get(), "Durian Hanging Sign");
        add(ModItems.SPATULA.get(), "Spatula");
        add(ModItems.JAM_BOTTLE_EMPTY.get(), "Empty Jam Bottle");
        ModJams.JAMS.values().forEach(jam -> {
            add("jam." + jam.namespace() + "." + jam.path(), jam.name("en_us"));
            add(ModItems.JAM_BOTTLE_ITEMS.get(jam.id()).get(), jam.name("en_us") + " Bottle");
            add(ModItems.JAM_SPATULA_ITEMS.get(jam.id()).get(), "Spatula with " + jam.name("en_us"));
        });
        add("itemGroup.mixed_delight_tab","Mixed Delight");
        add("item.mixed_delight.durian_upgrade_smithing_template.applies_to","Durian Upgrade Smithing Template");
        add("item.mixed_delight.durian_upgrade_smithing_template.ingredients","Iron Equipment");
        add("item.mixed_delight.durian_upgrade_smithing_template.upgrade_description","Durian Ingot");
        add("item.mixed_delight.durian_upgrade_smithing_template.base_slot_description","Put the equipment to upgrade");
        add("item.mixed_delight.durian_upgrade_smithing_template.additions_slot_description","Put Durian Ingot");
        add("config.jade.plugin_mixed_delight.barrel_progress","Barrel Progress");
        add("tooltip.mixed_delight.curdling","Curdling Progress");
        add("jei.mixed_delight.barrel_curdling","Curdling");
        add("jei.mixed_delight.curdling.time","2min");
        add("tooltip.mixed_delight.durian_fruit","Placeable");
        add("config.jade.plugin_mixed_delight.oven_info","Oven Info");
        add("tooltip.mixed_delight.oven.cooking","Cooking");
        add("tooltip.mixed_delight.oven.fuel","Fuel");
        add("container.mixed_delight.oven","Oven");
        add("jei.mixed_delight.oven","Oven");
        add("jei.mixed_delight.curdling","Curdling");
        //advancement
        add("advancements.mixed_delight.get_durian_log.title","Stinky Log");
        add("advancements.mixed_delight.root.title","Mixed Delight");
        add("advancements.mixed_delight.root.description","It all starts with mixed - yet it is so much more!");
        add("advancements.mixed_delight.get_huge_durian_flesh.title","Huuuuuuuuuge!");
        add("advancements.mixed_delight.get_huge_durian_flesh.description","It's so Huuuuuuuuuge!!!!!");
    }
}
