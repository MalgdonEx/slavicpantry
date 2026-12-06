package net.mal.slavicpantry.datagen;

import net.mal.slavicpantry.SlavicPantry;
import net.mal.slavicpantry.block.ModBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends BlockTagsProvider {
    public ModBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, SlavicPantry.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(BlockTags.MINEABLE_WITH_AXE)
                .add(ModBlocks.CUCUMBER_CRATE.get())
                .add(ModBlocks.RADISH_CRATE.get())
                .add(ModBlocks.BELL_PEPPER_CRATE.get())

                .add(ModBlocks.SUNDAY_DINNER_BLOCK.get())
                .add(ModBlocks.ZUREK_BLOCK.get());


        //tag(BlockTags.NEEDS_STONE_TOOL)
        //        .add(ModBlocks.BISMUTH_DEEPSLATE_ORE.get());

    }
}