package net.mal.slavicpantry.item;

import net.mal.slavicpantry.SlavicPantry;
import net.mal.slavicpantry.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeModeTabs
{
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, SlavicPantry.MOD_ID);

    public static final Supplier<CreativeModeTab> SLAVIC_PANTRY = CREATIVE_MODE_TAB.register("slavic_pantry_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.PIEROGI.get()))
                    .title(Component.translatable("creativetab.slavicpantry.slavic_pantry"))
                    .displayItems((itemDisplayParameters, output) -> {

                        output.accept(ModBlocks.WILD_CUCUMBERS);
                        output.accept(ModBlocks.WILD_RADISHES);
                        output.accept(ModBlocks.WILD_BELL_PEPPERS);

                        output.accept(ModBlocks.CUCUMBER_CRATE);
                        output.accept(ModBlocks.RADISH_CRATE);
                        output.accept(ModBlocks.BELL_PEPPER_CRATE);

                        output.accept(ModBlocks.WHITE_WALL_RUG);
                        output.accept(ModBlocks.LIGHT_GRAY_WALL_RUG);
                        output.accept(ModBlocks.GRAY_WALL_RUG);
                        output.accept(ModBlocks.BLACK_WALL_RUG);
                        output.accept(ModBlocks.BROWN_WALL_RUG);
                        output.accept(ModBlocks.RED_WALL_RUG);
                        output.accept(ModBlocks.ORANGE_WALL_RUG);
                        output.accept(ModBlocks.YELLOW_WALL_RUG);
                        output.accept(ModBlocks.LIME_WALL_RUG);
                        output.accept(ModBlocks.GREEN_WALL_RUG);
                        output.accept(ModBlocks.CYAN_WALL_RUG);
                        output.accept(ModBlocks.LIGHT_BLUE_WALL_RUG);
                        output.accept(ModBlocks.BLUE_WALL_RUG);
                        output.accept(ModBlocks.PURPLE_WALL_RUG);
                        output.accept(ModBlocks.MAGENTA_WALL_RUG);
                        output.accept(ModBlocks.PINK_WALL_RUG);

                        output.accept(ModItems.CUCUMBER);
                        output.accept(ModItems.RADISH);
                        output.accept(ModItems.BELL_PEPPER);

                        output.accept(ModItems.RADISH_SEEDS);
                        output.accept(ModItems.CUCUMBER_SEEDS);
                        output.accept(ModItems.BELL_PEPPER_SEEDS);

                        output.accept(ModItems.PICKLE);
                        output.accept(ModItems.SAUERKRAUT);
                        output.accept(ModItems.STUFFED_PEPPER);
                        output.accept(ModItems.BOILED_EGG);
                        output.accept(ModItems.BOILED_POTATO);
                        output.accept(ModItems.MASHED_POTATOES);

                        output.accept(ModItems.PICKLE_BRINE_BOTTLE);
                        output.accept(ModItems.COMPOTE);
                        output.accept(ModItems.KVASS);
                        output.accept(ModItems.KEFIR_BOTTLE);

                        output.accept(ModItems.SOUR_CREAM);
                        output.accept(ModItems.CUCUMBER_SALAD);
                        output.accept(ModItems.COTTAGE_CHEESE);

                        output.accept(ModItems.MINCED_PORK);
                        output.accept(ModItems.PORK_PATTY);
                        output.accept(ModItems.SAUSAGE);

                        output.accept(ModItems.PIEROGI);
                        output.accept(ModItems.BRYNDZOVE_HALUSKY);

                        output.accept(ModItems.OKROSHKA);
                        output.accept(ModItems.BORSCHT);
                        output.accept(ModItems.RASSOLNIK);

                        output.accept(ModItems.SUNDAY_DINNER_BLOCK);
                        output.accept(ModItems.SUNDAY_DINNER);

                        output.accept(ModItems.ZUREK_BLOCK);
                        output.accept(ModItems.ZUREK);


                    }).build());

    public static void register(IEventBus eventBus)
    {
        CREATIVE_MODE_TAB.register(eventBus);
    }
}
