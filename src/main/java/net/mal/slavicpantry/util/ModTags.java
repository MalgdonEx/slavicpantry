package net.mal.slavicpantry.util;

import net.mal.slavicpantry.SlavicPantry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class ModTags {
    public static class Blocks {

        private static TagKey<Block> createTag(String name) {
            return BlockTags.create(ResourceLocation.fromNamespaceAndPath(SlavicPantry.MOD_ID, name));
        }
    }

    public static class Items {
        public static final TagKey<Item> MASHED_POTATOES_DAIRY = createTag("mashed_potatoes_dairy");

        public static final TagKey<Item> BELL_PEPPER_FOOD_TAG = ItemTags.create(ResourceLocation.fromNamespaceAndPath("c", "foods/bell_pepper"));

        private static TagKey<Item> createTag(String name) {
            return ItemTags.create(ResourceLocation.fromNamespaceAndPath(SlavicPantry.MOD_ID, name));
        }
    }
}