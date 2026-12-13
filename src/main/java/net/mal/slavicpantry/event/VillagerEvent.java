package net.mal.slavicpantry.event;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.entity.npc.VillagerTrades;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.BasicItemListing;
import net.neoforged.neoforge.event.village.VillagerTradesEvent;
import net.neoforged.neoforge.event.village.WandererTradesEvent;
import net.mal.slavicpantry.SlavicPantry;
import net.mal.slavicpantry.Config;
import net.mal.slavicpantry.item.ModItems;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.List;

@EventBusSubscriber(modid = SlavicPantry.MOD_ID)
@ParametersAreNonnullByDefault
public class VillagerEvent
{
    @SubscribeEvent
    public static void onVillagerTrades(VillagerTradesEvent event) {
        if (!Config.ENABLE_FARMER_SLAVIC_TRADES.get()) return;

        Int2ObjectMap<List<VillagerTrades.ItemListing>> trades = event.getTrades();
        VillagerProfession profession = event.getType();
        ResourceLocation professionKey = BuiltInRegistries.VILLAGER_PROFESSION.getKey(profession);
        if (professionKey == null) return;
        if (professionKey.getPath().equals("farmer")) {
            trades.get(1).add(emeraldForItemsTrade(ModItems.CUCUMBER.get(), 26, 16, 2));
            trades.get(1).add(emeraldForItemsTrade(ModItems.RADISH.get(), 26, 16, 2));
            trades.get(2).add(emeraldForItemsTrade(ModItems.BELL_PEPPER.get(), 16, 16, 5));
        }
    }

    @SubscribeEvent
    public static void onWandererTrades(WandererTradesEvent event) {
        if (Config.ENABLE_WANDERING_TRADER_SLAVIC_TRADES.get()) {
            List<VillagerTrades.ItemListing> trades = event.getGenericTrades();
            trades.add(itemForEmeraldTrade(ModItems.CUCUMBER_SEEDS.get(), 1, 12));
            trades.add(itemForEmeraldTrade(ModItems.RADISH_SEEDS.get(), 1, 12));
            trades.add(itemForEmeraldTrade(ModItems.BELL_PEPPER_SEEDS.get(), 1, 12));
        }
    }

    public static BasicItemListing emeraldForItemsTrade(ItemLike item, int count, int maxTrades, int xp) {
        return new BasicItemListing(new ItemStack(item, count), new ItemStack(Items.EMERALD), maxTrades, xp, 0.05F);
    }

    public static BasicItemListing itemForEmeraldTrade(ItemLike item, int maxTrades, int xp) {
        return new BasicItemListing(1, new ItemStack(item), maxTrades, xp, 0.05F);
    }
}