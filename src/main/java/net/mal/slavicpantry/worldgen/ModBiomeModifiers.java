package net.mal.slavicpantry.worldgen;

import net.mal.slavicpantry.SlavicPantry;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.BiomeModifiers;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class ModBiomeModifiers {
    public static final ResourceKey<BiomeModifier> ADD_WILD_CUCUMBERS = registerKey("add_wild_cucumbers");
    public static final ResourceKey<BiomeModifier> ADD_WILD_RADISHES = registerKey("add_wild_radishes");
    public static final ResourceKey<BiomeModifier> ADD_WILD_BELL_PEPPERS = registerKey("add_wild_bell_peppers");

    public static void bootstrap(BootstrapContext<BiomeModifier> context) {
        var placedFeatures = context.lookup(Registries.PLACED_FEATURE);
        var biomes = context.lookup(Registries.BIOME);

        HolderSet<Biome> plainsBiomes = biomes.getOrThrow(BiomeTags.IS_OVERWORLD);

        context.register(
                ADD_WILD_CUCUMBERS,
                new BiomeModifiers.AddFeaturesBiomeModifier(
                        plainsBiomes,
                        HolderSet.direct(placedFeatures.getOrThrow(ModPlacedFeatures.WILD_CUCUMBERS_PLACED)),
                        GenerationStep.Decoration.VEGETAL_DECORATION
                )
        );

        context.register(
                ADD_WILD_RADISHES,
                new BiomeModifiers.AddFeaturesBiomeModifier(
                        plainsBiomes,
                        HolderSet.direct(placedFeatures.getOrThrow(ModPlacedFeatures.WILD_RADISHES_PLACED)),
                        GenerationStep.Decoration.VEGETAL_DECORATION
                )
        );

        context.register(
                ADD_WILD_BELL_PEPPERS,
                new BiomeModifiers.AddFeaturesBiomeModifier(
                        plainsBiomes,
                        HolderSet.direct(placedFeatures.getOrThrow(ModPlacedFeatures.WILD_BELL_PEPPERS_PLACED)),
                        GenerationStep.Decoration.VEGETAL_DECORATION
                )
        );
    }

    private static ResourceKey<BiomeModifier> registerKey(String name) {
        return ResourceKey.create(NeoForgeRegistries.Keys.BIOME_MODIFIERS, ResourceLocation.fromNamespaceAndPath(SlavicPantry.MOD_ID, name));
    }
}