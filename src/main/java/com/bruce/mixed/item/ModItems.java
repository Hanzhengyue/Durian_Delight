package com.bruce.mixed.item;
import com.bruce.mixed.MixedDelight;
import com.bruce.mixed.block.ModBlocks;
import com.bruce.mixed.entity.ModEntities;
import com.bruce.mixed.item.custom.DriedCurdItem;
import com.bruce.mixed.item.custom.DurianFruitItem;
import com.bruce.mixed.item.custom.DurianPizzaItem;
import com.bruce.mixed.item.custom.JamBottleItem;
import com.bruce.mixed.item.custom.JamSpatulaItem;
import com.bruce.mixed.item.custom.ModBoatItem;
import com.bruce.mixed.item.custom.ShiftBlockItem;
import com.bruce.mixed.jam.ModJams;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.*;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import vectorwing.farmersdelight.common.item.KnifeItem;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;


public class ModItems {

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS,MixedDelight.MOD_ID);
    //所有物品
    public static final RegistryObject<DurianFruitItem> DURIAN_FRUIT =
            ITEMS.register("durian_fruit", () -> new DurianFruitItem(new Item.Properties()));
    public static final RegistryObject<Item> DURIAN_FLESH =
            ITEMS.register("durian_flesh", () -> new Item(new Item.Properties().food(ModFoods.DURIAN_FLESH)));
    public static final RegistryObject<Item> BAKED_DURIAN_FLESH =
            ITEMS.register("baked_durian_flesh", () -> new Item(new Item.Properties().food(ModFoods.BAKED_DURIAN_FLESH)));
    public static final RegistryObject<Item> DURIAN_SHELL =
            ITEMS.register("durian_shell", () -> new ModFuelItem(new Item.Properties(), 160));
    public static final RegistryObject<Item> DURIAN_SEED =
            ITEMS.register("durian_seed",()-> new Item(new Item.Properties()));
    public static final RegistryObject<Item> HUGE_DURIAN_FLESH =
            ITEMS.register("huge_durian_flesh", () -> new Item(new Item.Properties().food(ModFoods.HUGE_DURIAN_FLESH)));
    public static final RegistryObject<Item> DURIAN_INGOT =
            ITEMS.register("durian_ingot",()-> new Item(new Item.Properties()));
    public static final RegistryObject<Item> RAW_DURIAN_INGOT =
            ITEMS.register("raw_durian_ingot",()-> new Item(new Item.Properties()));
    public static final RegistryObject<Item> DURIAN_PASTRY =
            ITEMS.register("durian_pastry",()-> new Item(new Item.Properties().food(ModFoods.DURIAN_PASTRY)));
    public static final RegistryObject<Item> DURIAN_PIZZA =
            ITEMS.register("durian_pizza",()-> new DurianPizzaItem(new Item.Properties()));
    public static final RegistryObject<Item> DURIAN_PIZZA_PIECE =
            ITEMS.register("durian_pizza_piece",()-> new Item(new Item.Properties().food(ModFoods.DURIAN_PIZZA_PIECE)));
    public static final RegistryObject<Item> RAW_PIZZA_CRUST =
            ITEMS.register("raw_pizza_crust",()-> new Item(new Item.Properties()));
    public static final RegistryObject<Item> CHEESECLOTH =
            ITEMS.register("cheesecloth",()-> new Item(new Item.Properties()));
    public static final RegistryObject<Item> CHEESECLOTH_WRAPPED_CURD =
            ITEMS.register("cheesecloth_wrapped_curd",()-> new Item(new Item.Properties()));
    public static final RegistryObject<Item> RENNET_BOTTLE =
            ITEMS.register("rennet_bottle",()-> new Item(new Item.Properties()));
    public static final RegistryObject<Item> DRIED_CURD=
            ITEMS.register("dried_curd",()-> new DriedCurdItem(new Item.Properties()));
    public static final RegistryObject<Item> MOZZARELLA_CHEESE =
            ITEMS.register("mozzarella_cheese",()-> new Item(new Item.Properties()));
    public static final RegistryObject<Item> MOZZARELLA_CHEESE_SLICE=
            ITEMS.register("mozzarella_cheese_slice",()-> new Item(new Item.Properties()));
    public static final RegistryObject<Item> COW_STOMACH =
            ITEMS.register("cow_stomach",()-> new Item(new Item.Properties()));
    public static final RegistryObject<Item> DRIED_COW_STOMACH =
            ITEMS.register("dried_cow_stomach", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> BAKED_COW_STOMACH =
            ITEMS.register("baked_cow_stomach", () -> new Item(new Item.Properties().food(ModFoods.BAKED_COW_STOMACH)));

    public static final RegistryObject<Item> DURIAN_BOAT =
            ITEMS.register("durian_boat", () -> new ModBoatItem(
                    false,
                    ModEntities.DURIAN_BOAT::get,
                    new Item.Properties().stacksTo(1)
            ));

    public static final RegistryObject<Item> DURIAN_CHEST_BOAT =
            ITEMS.register("durian_chest_boat", () -> new ModBoatItem(
                    true,
                    ModEntities.DURIAN_CHEST_BOAT::get,
                    new Item.Properties().stacksTo(1)
            ));

    public static final RegistryObject<SignItem> DURIAN_SIGN =
            ITEMS.register("durian_sign", () -> new SignItem(
                    new Item.Properties().stacksTo(16),
                    ModBlocks.DURIAN_SIGN.get(),
                    ModBlocks.DURIAN_WALL_SIGN.get()
            ));

    public static final RegistryObject<HangingSignItem> DURIAN_HANGING_SIGN =
            ITEMS.register("durian_hanging_sign", () -> new HangingSignItem(
                    ModBlocks.DURIAN_HANGING_SIGN.get(),
                    ModBlocks.DURIAN_WALL_HANGING_SIGN.get(),
                    new Item.Properties().stacksTo(16)
            ));
    //锻造模板
    public static final RegistryObject<SmithingTemplateItem> DURIAN_UPGRADE_SMITHING_TEMPLATE =
            ITEMS.register("durian_upgrade_smithing_template",
                    ()->{
                Component applesTo = Component.translatable("item.mixed_delight.durian_upgrade_smithing_template.applies_to").withStyle(ChatFormatting.BLUE);
                Component ingredients = Component.translatable("item.mixed_delight.durian_upgrade_smithing_template.ingredients").withStyle(ChatFormatting.BLUE);
                Component upgradeDescription = Component.translatable("item.mixed_delight.durian_upgrade_smithing_template.upgrade_description").withStyle(ChatFormatting.GRAY);
                Component baseSlotDescription = Component.translatable("item.mixed_delight.durian_upgrade_smithing_template.base_slot_description");
                Component additionsSlotDescription = Component.translatable("item.mixed_delight.durian_upgrade_smithing_template.additions_slot_description");
                List<ResourceLocation> baseSlotEmptyIcons =
                        ((SmithingTemplateItem) Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE).getBaseSlotEmptyIcons();
                List<ResourceLocation> additionalSlotEmptyIcons =
                        ((SmithingTemplateItem) Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE).getAdditionalSlotEmptyIcons();
                return new SmithingTemplateItem(applesTo,ingredients,upgradeDescription,baseSlotDescription,additionsSlotDescription,baseSlotEmptyIcons,additionalSlotEmptyIcons);
                    });






    //工具&武器
    public static final RegistryObject<SwordItem> DURIAN_SWORD =
            ITEMS.register("durian_sword",
                    ()-> new SwordItem(ModToolTIers.DURIAN_INGOT,2,-2.2F,new Item.Properties()));
    public static final RegistryObject<KnifeItem> DURIAN_KNIFE =
            ITEMS.register("durian_knife",()-> new KnifeItem(ModToolTIers.DURIAN_INGOT,0,-2.4f,new Item.Properties()));

    //果酱 & 抹刀
    public static final RegistryObject<Item> SPATULA =
            ITEMS.register("spatula", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<ShiftBlockItem> JAM_BOTTLE_EMPTY =
            ITEMS.register("jam_bottle_empty", () -> new ShiftBlockItem(ModBlocks.JAM_BOTTLE_EMPTY.get(), new Item.Properties()));
    public static final Map<ResourceLocation, RegistryObject<JamBottleItem>> JAM_BOTTLE_ITEMS = new LinkedHashMap<>();
    public static final Map<ResourceLocation, RegistryObject<JamSpatulaItem>> JAM_SPATULA_ITEMS = new LinkedHashMap<>();

    static {
        //每种果酱自动注册 果酱瓶物品 与 带果酱的抹刀物品
        ModJams.JAMS.values().forEach(jam -> {
            JAM_BOTTLE_ITEMS.put(jam.id(), ITEMS.register(jam.bottleItemName(),
                    () -> new JamBottleItem(ModBlocks.JAM_BOTTLES.get(jam.id()).get(), jam, new Item.Properties())));
            JAM_SPATULA_ITEMS.put(jam.id(), ITEMS.register(jam.spatulaItemName(),
                    () -> new JamSpatulaItem(jam, new Item.Properties().stacksTo(1).food(ModFoods.JAM_SPATULA))));
        });
    }

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }



}
