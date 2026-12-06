package net.mal.slavicpantry.datagen;

import net.mal.slavicpantry.SlavicPantry;
import net.mal.slavicpantry.item.ModItems;
import net.mal.slavicpantry.util.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends ItemTagsProvider {
    public ModItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider,
                              CompletableFuture<TagLookup<Block>> blockTags, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, blockTags, SlavicPantry.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(ModTags.Items.MASHED_POTATOES_DAIRY)
                .add(ModItems.KEFIR_BOTTLE.get())
                .add(Items.MILK_BUCKET)
                .add(vectorwing.farmersdelight.common.registry.ModItems.MILK_BOTTLE.get());

    }
}