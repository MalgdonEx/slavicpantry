package net.mal.slavicpantry.advancement;

import net.mal.slavicpantry.SlavicPantry;
import net.minecraft.advancements.CriterionTrigger;
import net.minecraft.core.registries.Registries;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModTriggers {

    public static final DeferredRegister<CriterionTrigger<?>> TRIGGER_TYPES =
            DeferredRegister.create(Registries.TRIGGER_TYPE, SlavicPantry.MOD_ID);

    public static final Supplier<ScaredCatTrigger> SCARED_CAT =
            TRIGGER_TYPES.register("scared_cat", ScaredCatTrigger::new);

    public static final Supplier<BrineEffectsClearedTrigger> BRINE_EFFECTS_CLEARED =
            TRIGGER_TYPES.register("brine_effects_cleared", BrineEffectsClearedTrigger::new);

    public static void register(IEventBus modEventBus) {
        TRIGGER_TYPES.register(modEventBus);
    }
}