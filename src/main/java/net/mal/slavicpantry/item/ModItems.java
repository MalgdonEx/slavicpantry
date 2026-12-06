package net.mal.slavicpantry.item;

import net.mal.slavicpantry.SlavicPantry;
import net.mal.slavicpantry.block.ModBlocks;
import net.mal.slavicpantry.item.custom.PickleBrineBottleItem;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import vectorwing.farmersdelight.common.item.ConsumableItem;
import vectorwing.farmersdelight.common.item.DrinkableItem;
import vectorwing.farmersdelight.common.item.PlaceableItem;
import vectorwing.farmersdelight.common.registry.ModEffects;

public class ModItems
{
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(SlavicPantry.MOD_ID);

    public static final int BRIEF_DURATION = 600;    // 30 seconds
    public static final int SHORT_DURATION = 1200;    // 1 minute
    public static final int MEDIUM_DURATION = 3600;    // 3 minutes
    public static final int LONG_DURATION = 6000;    // 5 minutes

    //NORMAL ITEMS
    public static final DeferredItem<Item> CUCUMBER = ITEMS.register("cucumber",
            () -> new Item(new Item.Properties()
                    .food(new FoodProperties.Builder()
                            .nutrition(2)
                            .saturationModifier(0.3f)

                            .build())));

    public static final DeferredItem<Item> RADISH = ITEMS.register("radish",
            () -> new Item(new Item.Properties()
                    .food(new FoodProperties.Builder()
                            .nutrition(1)
                            .saturationModifier(0.3f)

                            .build())));

    public static final DeferredItem<Item> BELL_PEPPER = ITEMS.register("bell_pepper",
            () -> new Item(new Item.Properties()
                    .food(new FoodProperties.Builder()
                            .nutrition(2)
                            .saturationModifier(0.4f)

                            .build())));

    public static final DeferredItem<Item> COTTAGE_CHEESE = ITEMS.register("cottage_cheese",
            () -> new Item(new Item.Properties()
                    .craftRemainder(Items.BOWL)
                    .food(new FoodProperties.Builder()
                            .nutrition(4)
                            .saturationModifier(0.5f)
                            .usingConvertsTo(Items.BOWL)

                            .build())));

    public static final DeferredItem<Item> BRYNDZOVE_HALUSKY = ITEMS.register("bryndzove_halusky",
            () -> new Item(new Item.Properties()
                    .food(new FoodProperties.Builder()
                            .nutrition(8)
                            .saturationModifier(0.5f)
                            .usingConvertsTo(Items.BOWL)

                            .build())));

    public static final DeferredItem<Item> STUFFED_PEPPER = ITEMS.register("stuffed_pepper",
            () -> new Item(new Item.Properties()
                    .food(new FoodProperties.Builder()
                            .nutrition(6)
                            .saturationModifier(0.6f)

                            .build())));

    public static final DeferredItem<Item> PIEROGI = ITEMS.register("pierogi",
            () -> new Item(new Item.Properties()
                    .food(new FoodProperties.Builder()
                            .nutrition(5)
                            .saturationModifier(0.8f)

                            .build())));

    public static final DeferredItem<Item> MINCED_PORK = ITEMS.register("minced_pork",
            () -> new Item(new Item.Properties()
                    .food(new FoodProperties.Builder()
                            .nutrition(2)
                            .saturationModifier(0.3f)

                            .build()))
    );

    public static final DeferredItem<Item> PORK_PATTY = ITEMS.register("pork_patty",
            () -> new Item(new Item.Properties()
                    .food(new FoodProperties.Builder()
                            .nutrition(4)
                            .saturationModifier(0.8f)

                            .build())));

    public static final DeferredItem<Item> CUCUMBER_SALAD = ITEMS.register("cucumber_salad",
            () -> new Item(new Item.Properties()
                    .craftRemainder(Items.BOWL)
                    .food(new FoodProperties.Builder()
                            .nutrition(4)
                            .saturationModifier(0.6f)
                            .usingConvertsTo(Items.BOWL)

                            .build())));

    public static final DeferredItem<Item> BOILED_POTATO = ITEMS.register("boiled_potato",
            () -> new Item(new Item.Properties()
                    .food(new FoodProperties.Builder()
                            .nutrition(1)
                            .saturationModifier(0.6f)

                            .build())));

    public static final DeferredItem<Item> MASHED_POTATOES = ITEMS.register("mashed_potatoes",
            () -> new Item(new Item.Properties()
                    .craftRemainder(Items.BOWL)
                    .food(new FoodProperties.Builder()
                            .nutrition(5)
                            .saturationModifier(0.8f)
                            .usingConvertsTo(Items.BOWL)

                            .build())));

    public static final DeferredItem<Item> SAUSAGE = ITEMS.register("sausage",
        () -> new Item(new Item.Properties()
                .food(new FoodProperties.Builder()
                        .nutrition(5)
                        .saturationModifier(0.8f)

                        .build())));

    public static final DeferredItem<Item> BOILED_EGG = ITEMS.register("boiled_egg",
            () -> new Item(new Item.Properties()
                    .food(new FoodProperties.Builder()
                            .nutrition(3)
                            .saturationModifier(0.7f)

                            .build())));

    public static final DeferredItem<Item> PICKLE = ITEMS.register("pickle",
            () -> new Item(new Item.Properties()
                    .food(new FoodProperties.Builder()
                            .nutrition(4)
                            .saturationModifier(0.4f)

                            .build())));

    public static final DeferredItem<Item> SAUERKRAUT = ITEMS.register("sauerkraut",
            () -> new Item(new Item.Properties()
                    .food(new FoodProperties.Builder()
                            .nutrition(4)
                            .saturationModifier(0.4f)

                            .build())));

    public static final DeferredItem<Item> OKROSHKA = ITEMS.register("okroshka",
            () -> new Item(new Item.Properties()
                    .stacksTo(1)
                    .food(new FoodProperties.Builder()
                            .nutrition(14)
                            .saturationModifier(0.5f)
                            .usingConvertsTo(Items.BOWL)
                            .effect(new MobEffectInstance(ModEffects.COMFORT, MEDIUM_DURATION, 0), 1.0f)

                            .build())));

    public static final DeferredItem<Item> BORSCHT = ITEMS.register("borscht",
            () -> new Item(new Item.Properties()
                    .stacksTo(1)
                    .food(new FoodProperties.Builder()
                            .nutrition(14)
                            .saturationModifier(0.5f)
                            .usingConvertsTo(Items.BOWL)
                            .effect(new MobEffectInstance(ModEffects.COMFORT, MEDIUM_DURATION, 0), 1.0f)

                            .build())));

    public static final DeferredItem<Item> RASSOLNIK = ITEMS.register("rassolnik",
            () -> new Item(new Item.Properties()
                    .stacksTo(1)
                    .food(new FoodProperties.Builder()
                            .nutrition(14)
                            .saturationModifier(0.5f)
                            .usingConvertsTo(Items.BOWL)
                            .effect(new MobEffectInstance(ModEffects.COMFORT, MEDIUM_DURATION, 0), 1.0f)

                            .build())));


    //DRINKABLE ITEMS
    public static final DeferredItem<Item> PICKLE_BRINE_BOTTLE = ITEMS.register("pickle_brine_bottle",
            () -> new PickleBrineBottleItem(new Item.Properties()
                    .stacksTo(16)
                    .craftRemainder(Items.GLASS_BOTTLE)
                    .food(new FoodProperties.Builder()
                            .alwaysEdible()
                            .usingConvertsTo(Items.GLASS_BOTTLE)
                            .build()),
                    true
            ));

    public static final DeferredItem<Item> COMPOTE = ITEMS.register("compote",
            () -> new DrinkableItem(new Item.Properties()
                    .stacksTo(16)
                    .craftRemainder(Items.GLASS_BOTTLE)
                    .food(new FoodProperties.Builder()
                            .alwaysEdible()
                            .usingConvertsTo(Items.GLASS_BOTTLE)
                            .effect(new MobEffectInstance(ModEffects.COMFORT, BRIEF_DURATION, 0), 1.0f)
                            .build()),
                    true
            ));

    public static final DeferredItem<Item> KVASS = ITEMS.register("kvass",
            () -> new DrinkableItem(new Item.Properties()
                    .stacksTo(16)
                    .craftRemainder(Items.GLASS_BOTTLE)
                    .food(new FoodProperties.Builder()
                            .alwaysEdible()
                            .usingConvertsTo(Items.GLASS_BOTTLE)
                            .effect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, BRIEF_DURATION, 0), 1.0f)
                            .build()),
                    true
            ));

    public static final DeferredItem<Item> KEFIR_BOTTLE = ITEMS.register("kefir_bottle",
            () -> new DrinkableItem(new Item.Properties()
                    .stacksTo(16)
                    .craftRemainder(Items.GLASS_BOTTLE)
                    .food(new FoodProperties.Builder()
                            .alwaysEdible()
                            .usingConvertsTo(Items.GLASS_BOTTLE)
                            .effect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, BRIEF_DURATION, 0), 1.0f)
                            .build()),
                    true
            ));

    public static final DeferredItem<Item> SOUR_CREAM = ITEMS.register("sour_cream",
            () -> new DrinkableItem(new Item.Properties()
                    .food(new FoodProperties.Builder()
                            .nutrition(3)
                            .saturationModifier(0.9f)
                            .usingConvertsTo(Items.GLASS_BOTTLE)
                            .build()),
                    true
            ));


    //FEAST ITEMS
    public static final DeferredItem<Item> SUNDAY_DINNER_BLOCK = ITEMS.register("sunday_dinner_block",
            () -> new PlaceableItem(ModBlocks.SUNDAY_DINNER_BLOCK.get(), new Item.Properties().stacksTo(1)));

    public static final DeferredItem<Item> SUNDAY_DINNER = ITEMS.register("sunday_dinner",
            () -> new ConsumableItem(new Item.Properties()
                    .stacksTo(16)
                    .craftRemainder(Items.BOWL)
                    .food(new FoodProperties.Builder()
                            .nutrition(14)
                            .saturationModifier(0.8f)
                            .usingConvertsTo(Items.BOWL)
                            .effect(new MobEffectInstance(ModEffects.NOURISHMENT, LONG_DURATION, 0), 1.0f)
                            .build()),
                    true));

    public static final DeferredItem<Item> ZUREK_BLOCK = ITEMS.register("zurek_block",
            () -> new PlaceableItem(ModBlocks.ZUREK_BLOCK.get(), new Item.Properties().stacksTo(1)));

    public static final DeferredItem<Item> ZUREK = ITEMS.register("zurek",
            () -> new ConsumableItem(new Item.Properties()
                    .stacksTo(16)
                    .craftRemainder(Items.BOWL)
                    .food(new FoodProperties.Builder()
                            .nutrition(14)
                            .saturationModifier(0.8f)
                            .usingConvertsTo(Items.BOWL)
                            .effect(new MobEffectInstance(ModEffects.NOURISHMENT, LONG_DURATION, 0), 1.0f)
                            .build()),
                    true));

    //SEEDS ITEMS
    public static final DeferredItem<Item> RADISH_SEEDS = ITEMS.register("radish_seeds",
            () -> new ItemNameBlockItem(ModBlocks.RADISH_CROP.get(), new Item.Properties()));

    public static final DeferredItem<Item> CUCUMBER_SEEDS = ITEMS.register("cucumber_seeds",
            () -> new ItemNameBlockItem(ModBlocks.BUDDING_CUCUMBER_CROP.get(), new Item.Properties()));

    public static final DeferredItem<Item> BELL_PEPPER_SEEDS = ITEMS.register("bell_pepper_seeds",
            () -> new ItemNameBlockItem(ModBlocks.BELL_PEPPER_CROP.get(), new Item.Properties()));




    public static void register(IEventBus eventBus)
    {
        ITEMS.register(eventBus);
    }
}
