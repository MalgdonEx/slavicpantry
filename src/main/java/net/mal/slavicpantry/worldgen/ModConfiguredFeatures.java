package net.mal.slavicpantry.worldgen;

import net.mal.slavicpantry.SlavicPantry;
import net.mal.slavicpantry.block.ModBlocks;
import net.minecraft.core.Holder;
import net.minecraft.core.Vec3i;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.SimpleBlockConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.placement.BlockPredicateFilter;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;
import vectorwing.farmersdelight.common.registry.ModBiomeFeatures;
import vectorwing.farmersdelight.common.world.configuration.WildCropConfiguration;

import java.util.List;

public class ModConfiguredFeatures {
    public static final ResourceKey<ConfiguredFeature<?, ?>> PATCH_WILD_CUCUMBERS = registerKey("patch_wild_cucumbers");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PATCH_WILD_RADISHES = registerKey("patch_wild_radishes");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PATCH_WILD_BELL_PEPPERS = registerKey("patch_wild_bell_peppers");

    public static void bootstrap(BootstrapContext<ConfiguredFeature<?, ?>> context) {
        register(
                context,
                PATCH_WILD_CUCUMBERS,
                ModBiomeFeatures.WILD_CROP.get(),
                new WildCropConfiguration(
                        64,
                        6,
                        3,
                        plantPlacedFeature(ModBlocks.WILD_CUCUMBERS.get(), BlockTags.DIRT),
                        plantPlacedFeature(Blocks.SHORT_GRASS, BlockTags.DIRT),
                        null
                )
        );

        register(
                context,
                PATCH_WILD_RADISHES,
                ModBiomeFeatures.WILD_CROP.get(),
                new WildCropConfiguration(
                        64,
                        6,
                        3,
                        plantPlacedFeature(ModBlocks.WILD_RADISHES.get(), BlockTags.DIRT),
                        plantPlacedFeature(Blocks.SHORT_GRASS, BlockTags.DIRT),
                        null
                )
        );

        register(
                context,
                PATCH_WILD_BELL_PEPPERS,
                ModBiomeFeatures.WILD_CROP.get(),
                new WildCropConfiguration(
                        64,
                        6,
                        3,
                        plantPlacedFeature(ModBlocks.WILD_BELL_PEPPERS.get(), BlockTags.DIRT),
                        plantPlacedFeature(Blocks.SHORT_GRASS, BlockTags.DIRT),
                        null
                )
        );
    }

    private static Holder<PlacedFeature> plantPlacedFeature(Block block, TagKey<Block> groundTag) {
        List<PlacementModifier> modifiers = List.of(
                BlockPredicateFilter.forPredicate(BlockPredicate.allOf(
                        BlockPredicate.matchesBlocks(Blocks.AIR),
                        BlockPredicate.matchesTag(new Vec3i(0, -1, 0), groundTag)
                ))
        );
        return Holder.direct(new PlacedFeature(
                Holder.direct(new ConfiguredFeature<>(
                        Feature.SIMPLE_BLOCK,
                        new SimpleBlockConfiguration(BlockStateProvider.simple(block))
                )),
                modifiers
        ));
    }

    public static ResourceKey<ConfiguredFeature<?, ?>> registerKey(String name) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(SlavicPantry.MOD_ID, name));
    }

    private static <FC extends FeatureConfiguration, F extends Feature<FC>> void register(
            BootstrapContext<ConfiguredFeature<?, ?>> context,
            ResourceKey<ConfiguredFeature<?, ?>> key,
            F feature,
            FC configuration
    ) {
        context.register(key, new ConfiguredFeature<>(feature, configuration));
    }
}