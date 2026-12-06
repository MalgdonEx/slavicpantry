package net.mal.slavicpantry.datagen;

import net.mal.slavicpantry.block.ModBlocks;
import net.mal.slavicpantry.item.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DataMapProvider;
import net.neoforged.neoforge.registries.datamaps.builtin.Compostable;
import net.neoforged.neoforge.registries.datamaps.builtin.NeoForgeDataMaps;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

public class ModDataMapProvider extends DataMapProvider {
    protected ModDataMapProvider(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(packOutput, lookupProvider);
    }

    @Override
    protected void gather(HolderLookup.@NotNull Provider provider) {
        this.builder(NeoForgeDataMaps.COMPOSTABLES)
                .add(ModItems.CUCUMBER.getId(), new Compostable(0.65f), false)
                .add(ModItems.RADISH.getId(), new Compostable(0.65f), false)
                .add(ModItems.BELL_PEPPER.getId(), new Compostable(0.65f), false)

                .add(ModBlocks.WILD_CUCUMBERS.getId(), new Compostable(0.65f), false)
                .add(ModBlocks.WILD_RADISHES.getId(), new Compostable(0.65f), false)
                .add(ModBlocks.WILD_BELL_PEPPERS.getId(), new Compostable(0.65f), false)

                .add(ModItems.RADISH_SEEDS.getId(), new Compostable(0.30f), false)
                .add(ModItems.CUCUMBER_SEEDS.getId(), new Compostable(0.30f), false)
                .add(ModItems.BELL_PEPPER_SEEDS.getId(), new Compostable(0.30f), false);
    }
}