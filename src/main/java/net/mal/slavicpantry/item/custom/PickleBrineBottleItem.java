package net.mal.slavicpantry.item.custom;

import net.mal.slavicpantry.advancement.ModTriggers;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import vectorwing.farmersdelight.common.item.DrinkableItem;

import java.util.List;

public class PickleBrineBottleItem extends DrinkableItem {
    public PickleBrineBottleItem(Properties properties, boolean hasCustomUseAnim) {
        super(properties, hasCustomUseAnim);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        if (!level.isClientSide) {
            List<Holder<MobEffect>> harmfulEffects = entity.getActiveEffects().stream()
                    .map(MobEffectInstance::getEffect)
                    .filter(holder -> holder.value().getCategory() == MobEffectCategory.HARMFUL)
                    .toList();

            if (harmfulEffects.size() >= 8 && entity instanceof ServerPlayer serverPlayer) {
                ModTriggers.BRINE_EFFECTS_CLEARED.get().trigger(serverPlayer);
            }

            harmfulEffects.forEach(entity::removeEffect);
        }

        return super.finishUsingItem(stack, level, entity);
    }
}