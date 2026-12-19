package net.mal.slavicpantry.datagen;

import net.mal.slavicpantry.SlavicPantry;
import net.mal.slavicpantry.block.ModBlocks;
import net.mal.slavicpantry.item.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, SlavicPantry.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        basicItem(ModItems.CUCUMBER.get());
        basicItem(ModItems.BELL_PEPPER.get());
        basicItem(ModItems.KEFIR_BOTTLE.get());
        basicItem(ModItems.KVASS.get());
        basicItem(ModItems.MINCED_PORK.get());
        basicItem(ModItems.PORK_PATTY.get());
        basicItem(ModItems.SOUR_CREAM.get());
        basicItem(ModItems.CUCUMBER_SALAD.get());
        basicItem(ModItems.BOILED_POTATO.get());
        basicItem(ModItems.MASHED_POTATOES.get());
        basicItem(ModItems.SAUSAGE.get());
        basicItem(ModItems.COTTAGE_CHEESE.get());
        basicItem(ModItems.PIEROGI.get());
        basicItem(ModItems.BOILED_EGG.get());
        basicItem(ModItems.PICKLE.get());
        basicItem(ModItems.SAUERKRAUT.get());
        basicItem(ModItems.COMPOTE.get());
        basicItem(ModItems.RADISH.get());
        basicItem(ModItems.OKROSHKA.get());
        basicItem(ModItems.BRYNDZOVE_HALUSKY.get());
        basicItem(ModItems.STUFFED_PEPPER.get());
        basicItem(ModItems.BORSCHT.get());
        basicItem(ModItems.PICKLE_BRINE_BOTTLE.get());
        basicItem(ModItems.RASSOLNIK.get());

        basicItem(ModItems.SUNDAY_DINNER_BLOCK.get());
        basicItem(ModItems.SUNDAY_DINNER.get());

        basicItem(ModItems.ZUREK_BLOCK.get());
        basicItem(ModItems.ZUREK.get());

        basicItem(ModItems.RADISH_SEEDS.get());
        basicItem(ModItems.CUCUMBER_SEEDS.get());
        basicItem(ModItems.BELL_PEPPER_SEEDS.get());

        flatBlockItem(ModBlocks.WILD_CUCUMBERS);
        flatBlockItem(ModBlocks.WILD_RADISHES);
        flatBlockItem(ModBlocks.WILD_BELL_PEPPERS);

        flatWallRugBlockItem(ModBlocks.WHITE_WALL_RUG);
        flatWallRugBlockItem(ModBlocks.LIGHT_GRAY_WALL_RUG);
        flatWallRugBlockItem(ModBlocks.GRAY_WALL_RUG);
        flatWallRugBlockItem(ModBlocks.BLACK_WALL_RUG);
        flatWallRugBlockItem(ModBlocks.BROWN_WALL_RUG);
        flatWallRugBlockItem(ModBlocks.RED_WALL_RUG);
        flatWallRugBlockItem(ModBlocks.ORANGE_WALL_RUG);
        flatWallRugBlockItem(ModBlocks.YELLOW_WALL_RUG);
        flatWallRugBlockItem(ModBlocks.LIME_WALL_RUG);
        flatWallRugBlockItem(ModBlocks.GREEN_WALL_RUG);
        flatWallRugBlockItem(ModBlocks.CYAN_WALL_RUG);
        flatWallRugBlockItem(ModBlocks.LIGHT_BLUE_WALL_RUG);
        flatWallRugBlockItem(ModBlocks.BLUE_WALL_RUG);
        flatWallRugBlockItem(ModBlocks.PURPLE_WALL_RUG);
        flatWallRugBlockItem(ModBlocks.MAGENTA_WALL_RUG);
        flatWallRugBlockItem(ModBlocks.PINK_WALL_RUG);

    }

    private void flatBlockItem(DeferredBlock<Block> block) {
        String name = block.getId().getPath();
        withExistingParent(name, "item/generated")
                .texture("layer0", ResourceLocation.fromNamespaceAndPath(SlavicPantry.MOD_ID, "block/" + name));
    }

    private void flatWallRugBlockItem(DeferredBlock<Block> block) {
        String name = block.getId().getPath();
        withExistingParent(name, "item/generated")
                .texture("layer0", ResourceLocation.fromNamespaceAndPath(SlavicPantry.MOD_ID, "block/wall_rugs/" + name));
    }
}