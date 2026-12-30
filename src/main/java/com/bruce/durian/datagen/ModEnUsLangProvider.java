package com.bruce.durian.datagen;

import com.bruce.durian.DurianDelight;
import com.bruce.durian.block.ModBlocks;
import com.bruce.durian.entity.ModEntities;
import com.bruce.durian.item.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.LanguageProvider;

public class ModEnUsLangProvider extends LanguageProvider {
    public ModEnUsLangProvider(PackOutput output) {
        super(output, DurianDelight.MOD_ID, "en_us");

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
        add("itemGroup.durian_delight_tab","Durian Delight");
        add("item.durian_delight.durian_upgrade_smithing_template.applies_to","Durian Upgrade Smithing Template");
        add("item.durian_delight.durian_upgrade_smithing_template.ingredients","Iron Equipment");
        add("item.durian_delight.durian_upgrade_smithing_template.upgrade_description","Durian Ingot");
        add("item.durian_delight.durian_upgrade_smithing_template.base_slot_description","Put the equipment to upgrade");
        add("item.durian_delight.durian_upgrade_smithing_template.additions_slot_description","Put Durian Ingot");
        add("config.jade.plugin_durian_delight.barrel_progress","Barrel Progress");
        add("tooltip.durian_delight.curdling","Curdling Progress");
        add("jei.durian_delight.barrel_curdling","Curdling");
        add("jei.durian_delight.curdling.time","2min");
        add("tooltip.durian_delight.durian_fruit","Placeable");
        add("config.jade.plugin_durian_delight.oven_info","Oven Info");
        add("tooltip.durian_delight.oven.cooking","Cooking");
        add("tooltip.durian_delight.oven.fuel","Fuel");
        add("container.durian_delight.oven","Oven");
        add("jei.durian_delight.oven","Oven");
        add("jei.durian_delight.curdling","Curdling");
        //advancement
        add("advancements.durian_delight.get_durian_log.title","Stinky Log");
        add("advancements.durian_delight.root.title","Durian Delight");
        add("advancements.durian_delight.root.description","It all starts with durian - yet it is so much more!");
        add("advancements.durian_delight.get_huge_durian_flesh.title","Huuuuuuuuuge!");
        add("advancements.durian_delight.get_huge_durian_flesh.description","It's so Huuuuuuuuuge!!!!!");
    }
}
