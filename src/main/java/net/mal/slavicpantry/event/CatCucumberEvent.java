package net.mal.slavicpantry.event;

import net.mal.slavicpantry.advancement.ModTriggers;
import net.mal.slavicpantry.Config;
import net.minecraft.server.level.ServerPlayer;
import net.mal.slavicpantry.SlavicPantry;
import net.mal.slavicpantry.item.ModItems;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Cat;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.EntityTickEvent;


import java.util.Comparator;
import java.util.List;

@EventBusSubscriber(modid = SlavicPantry.MOD_ID)
public class CatCucumberEvent
{

    private static final double DETECT_RADIUS = 2.5;
    private static final int COOLDOWN_TICKS = 120;

    @SubscribeEvent
    public static void onEntityTick(EntityTickEvent.Post event) {
        if (!Config.ARE_CATS_SCARED.get()) {
            return;
        }

        if (!(event.getEntity() instanceof Cat cat)) {
            return;
        }

        Level level = cat.level();
        if (level.isClientSide || !cat.isAlive()) {
            return;
        }

        if (cat.tickCount % 5 != 0) {
            return;
        }

        int cooldown = cat.getPersistentData().getInt("slavicpantry_snek_cooldown");
        if (cooldown > 0) {
            cat.getPersistentData().putInt("slavicpantry_snek_cooldown", Math.max(0, cooldown - 5));
            return;
        }

        Vec3 threatPos = findNearbyCucumberBehindCat(cat, level);
        if (threatPos != null) {
            triggerCatFreakout(cat, threatPos);
            cat.getPersistentData().putInt("slavicpantry_snek_cooldown", COOLDOWN_TICKS);
        }
    }

    private static Vec3 findNearbyCucumberBehindCat(Cat cat, Level level) {
        AABB box = cat.getBoundingBox().inflate(DETECT_RADIUS);

        List<ItemEntity> droppedCucumbers = level.getEntitiesOfClass(
                ItemEntity.class,
                box,
                item -> item.isAlive() && item.getItem().is(ModItems.CUCUMBER.get())
        );

        Vec3 closestBehind = null;
        double bestDistSq = Double.MAX_VALUE;

        for (ItemEntity item : droppedCucumbers) {
            if (isBehindCat(cat, item.position())) {
                double distSq = cat.distanceToSqr(item);
                if (distSq < bestDistSq) {
                    bestDistSq = distSq;
                    closestBehind = item.position();
                }
            }
        }

        if (closestBehind != null) {
            return closestBehind;
        }

        List<Player> nearbyPlayers = level.getEntitiesOfClass(
                Player.class,
                box,
                player -> !player.isSpectator() && isHoldingCucumber(player)
        );

        for (Player player : nearbyPlayers) {
            if (isBehindCat(cat, player.position())) {
                double distSq = cat.distanceToSqr(player);
                if (distSq < bestDistSq) {
                    bestDistSq = distSq;
                    closestBehind = player.position();
                }
            }
        }

        return closestBehind;
    }

    private static boolean isHoldingCucumber(Player player) {
        return player.getMainHandItem().is(ModItems.CUCUMBER.get())
                || player.getOffhandItem().is(ModItems.CUCUMBER.get());
    }

    private static boolean isBehindCat(Cat cat, Vec3 targetPos) {
        Vec3 look = cat.getLookAngle();
        Vec3 flatLook = new Vec3(look.x, 0.0, look.z);
        if (flatLook.lengthSqr() < 1.0e-6) {
            return false;
        }
        flatLook = flatLook.normalize();

        Vec3 toTarget = targetPos.subtract(cat.position());
        Vec3 flatToTarget = new Vec3(toTarget.x, 0.0, toTarget.z);
        if (flatToTarget.lengthSqr() < 1.0e-6) {
            return false;
        }
        flatToTarget = flatToTarget.normalize();

        return flatLook.dot(flatToTarget) < -0.15;
    }

    private static void triggerCatFreakout(Cat cat, Vec3 threatPos) {
        if (cat.isOrderedToSit()) {
            cat.setOrderedToSit(false);
        }

        Vec3 away = cat.position().subtract(threatPos);
        Vec3 flatAway = new Vec3(away.x, 0.0, away.z);
        if (flatAway.lengthSqr() < 1.0e-6) {
            flatAway = new Vec3(cat.getRandom().nextDouble() - 0.5, 0.0, cat.getRandom().nextDouble() - 0.5);
        }
        flatAway = flatAway.normalize();

        cat.hasImpulse = true;
        cat.setDeltaMovement(
                flatAway.x * 0.45,
                Config.CAT_JUMP_HEIGHT.get(),
                flatAway.z * 0.45
        );

        Vec3 runTarget = cat.position().add(flatAway.scale(8.0));
        cat.getNavigation().moveTo(runTarget.x, runTarget.y, runTarget.z, 1.45);

        cat.playSound(SoundEvents.CAT_HISS, 1.0f, 0.9f + cat.getRandom().nextFloat() * 0.25f);

        List<ServerPlayer> nearbyPlayers = cat.level().getEntitiesOfClass(
                ServerPlayer.class,
                cat.getBoundingBox().inflate(8.0),
                player -> !player.isSpectator()
        );
        for (ServerPlayer serverPlayer : nearbyPlayers) {
            ModTriggers.SCARED_CAT.get().trigger(serverPlayer);
        }
    }
}