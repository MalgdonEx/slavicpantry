package net.mal.slavicpantry.item;

import net.mal.slavicpantry.SlavicPantry;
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
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.CUCUMBER.get())) //ZMIENIĆ NA CO INNEGO KIEDYŚ
                    .title(Component.translatable("creativetab.slavicpantry.slavic_pantry"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModItems.CUCUMBER);


                    }).build());

    public static void register(IEventBus eventBus)
    {
        CREATIVE_MODE_TAB.register(eventBus);
    }
}
