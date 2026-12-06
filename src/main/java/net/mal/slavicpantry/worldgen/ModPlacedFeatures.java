package net.mal.slavicpantry.worldgen;

import net.mal.slavicpantry.SlavicPantry;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.BiomeFilter;
import net.minecraft.world.level.levelgen.placement.HeightmapPlacement;
import net.minecraft.world.level.levelgen.placement.InSquarePlacement;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;
import net.minecraft.world.level.levelgen.placement.RarityFilter;

import java.util.List;

public class ModPlacedFeatures {
    public static final ResourceKey<PlacedFeature> WILD_CUCUMBERS_PLACED = registerKey("wild_cucumbers_placed");
    public static final ResourceKey<PlacedFeature> WILD_RADISHES_PLACED = registerKey("wild_radishes_placed");
    public static final ResourceKey<PlacedFeature> WILD_BELL_PEPPERS_PLACED = registerKey("wild_bell_peppers_placed");

    public static void bootstrap(BootstrapContext<PlacedFeature> context) {
        var configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE);

        register(
                context,
                WILD_CUCUMBERS_PLACED,
                configuredFeatures.getOrThrow(ModConfiguredFeatures.PATCH_WILD_CUCUMBERS),
                commonPatchModifiers(70)
        );

        register(
                context,
                WILD_RADISHES_PLACED,
                configuredFeatures.getOrThrow(ModConfiguredFeatures.PATCH_WILD_RADISHES),
                commonPatchModifiers(70)
        );

        register(
                context,
                WILD_BELL_PEPPERS_PLACED,
                configuredFeatures.getOrThrow(ModConfiguredFeatures.PATCH_WILD_BELL_PEPPERS),
                commonPatchModifiers(70)
        );
    }

    private static List<PlacementModifier> commonPatchModifiers(int rarity) {
        return List.of(
                RarityFilter.onAverageOnceEvery(rarity),
                InSquarePlacement.spread(),
                HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING),
                BiomeFilter.biome()
        );
    }

    private static ResourceKey<PlacedFeature> registerKey(String name) {
        return ResourceKey.create(Registries.PLACED_FEATURE, ResourceLocation.fromNamespaceAndPath(SlavicPantry.MOD_ID, name));
    }

    private static void register(
            BootstrapContext<PlacedFeature> context,
            ResourceKey<PlacedFeature> key,
            Holder<ConfiguredFeature<?, ?>> configuration,
            List<PlacementModifier> modifiers
    ) {
        context.register(key, new PlacedFeature(configuration, List.copyOf(modifiers)));
    }
}