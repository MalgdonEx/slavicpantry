package net.mal.slavicpantry.datagen;

import net.mal.slavicpantry.block.ModBlocks;
import net.mal.slavicpantry.block.custom.BellPepperCropBlock;
import net.mal.slavicpantry.block.custom.CucumberCropBlock;
import net.mal.slavicpantry.block.custom.RadishCropBlock;
import net.mal.slavicpantry.item.ModItems;
import net.minecraft.advancements.critereon.StatePropertiesPredicate;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import java.util.Map;
import java.util.Set;

public class ModBlockLootTableProvider extends BlockLootSubProvider {
    protected ModBlockLootTableProvider(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    protected void generate() {
        dropSelf(ModBlocks.CUCUMBER_CRATE.get());
        dropSelf(ModBlocks.RADISH_CRATE.get());
        dropSelf(ModBlocks.BELL_PEPPER_CRATE.get());

        dropSelf(ModBlocks.WHITE_WALL_RUG.get());
        dropSelf(ModBlocks.LIGHT_GRAY_WALL_RUG.get());
        dropSelf(ModBlocks.GRAY_WALL_RUG.get());
        dropSelf(ModBlocks.BLACK_WALL_RUG.get());
        dropSelf(ModBlocks.BROWN_WALL_RUG.get());
        dropSelf(ModBlocks.RED_WALL_RUG.get());
        dropSelf(ModBlocks.ORANGE_WALL_RUG.get());
        dropSelf(ModBlocks.YELLOW_WALL_RUG.get());
        dropSelf(ModBlocks.LIME_WALL_RUG.get());
        dropSelf(ModBlocks.GREEN_WALL_RUG.get());
        dropSelf(ModBlocks.CYAN_WALL_RUG.get());
        dropSelf(ModBlocks.LIGHT_BLUE_WALL_RUG.get());
        dropSelf(ModBlocks.BLUE_WALL_RUG.get());
        dropSelf(ModBlocks.PURPLE_WALL_RUG.get());
        dropSelf(ModBlocks.MAGENTA_WALL_RUG.get());
        dropSelf(ModBlocks.PINK_WALL_RUG.get());


        add(ModBlocks.SUNDAY_DINNER_BLOCK.get(),
                block -> createSingleItemTable(Items.BOWL));

        add(ModBlocks.ZUREK_BLOCK.get(),
                block -> createSingleItemTable(Items.BREAD));

        //CROPS
        addCropDrops(ModBlocks.RADISH_CROP.get(), ModItems.RADISH.get(), ModItems.RADISH_SEEDS.get(), RadishCropBlock.AGE, 3);
        addCropDrops(ModBlocks.CUCUMBER_CROP.get(), ModItems.CUCUMBER.get(), ModItems.CUCUMBER_SEEDS.get(), CucumberCropBlock.AGE, 3);
        addCropDrops(ModBlocks.BELL_PEPPER_CROP.get(), ModItems.BELL_PEPPER.get(), ModItems.BELL_PEPPER_SEEDS.get(), BellPepperCropBlock.AGE, 3);

        add(ModBlocks.BUDDING_CUCUMBER_CROP.get(),
                block -> applyExplosionDecay(block, createSingleItemTable(ModItems.CUCUMBER_SEEDS.get())));


        //WILD CROPS
        this.add(ModBlocks.WILD_CUCUMBERS.get(), block ->
                createShearsDispatchTable(block, applyExplosionDecay(block,
                        LootItem.lootTableItem(ModItems.CUCUMBER_SEEDS.get()))));

        this.add(ModBlocks.WILD_RADISHES.get(), block ->
                createShearsDispatchTable(block, applyExplosionDecay(block,
                        LootItem.lootTableItem(ModItems.RADISH_SEEDS.get()))));

        this.add(ModBlocks.WILD_BELL_PEPPERS.get(), block ->
                createShearsDispatchTable(block, applyExplosionDecay(block,
                        LootItem.lootTableItem(ModItems.BELL_PEPPER_SEEDS.get()))));


    }


    protected void addCropDrops(Block cropBlock, Item dropItem, Item seedItem, IntegerProperty ageProperty, int matureAge) {
        LootItemCondition.Builder matureCondition = LootItemBlockStatePropertyCondition
                .hasBlockStateProperties(cropBlock)
                .setProperties(StatePropertiesPredicate.Builder.properties()
                        .hasProperty(ageProperty, matureAge));

        this.add(cropBlock, this.createCropDrops(cropBlock, dropItem, seedItem, matureCondition));
    }

    protected LootTable.Builder createMultipleOreDrops(Block pBlock, Item item, float minDrops, float maxDrops) {
        HolderLookup.RegistryLookup<Enchantment> registrylookup = this.registries.lookupOrThrow(Registries.ENCHANTMENT);
        return this.createSilkTouchDispatchTable(pBlock,
                this.applyExplosionDecay(pBlock, LootItem.lootTableItem(item)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(minDrops, maxDrops)))
                        .apply(ApplyBonusCount.addOreBonusCount(registrylookup.getOrThrow(Enchantments.FORTUNE)))));
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }
}