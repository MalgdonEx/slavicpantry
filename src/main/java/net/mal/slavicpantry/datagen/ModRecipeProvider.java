package net.mal.slavicpantry.datagen;

import net.mal.slavicpantry.SlavicPantry;
import net.mal.slavicpantry.block.ModBlocks;
import net.mal.slavicpantry.item.ModItems;
import net.mal.slavicpantry.util.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;
import vectorwing.farmersdelight.client.recipebook.CookingPotRecipeBookTab;
import vectorwing.farmersdelight.common.tag.CommonTags;
import vectorwing.farmersdelight.data.builder.CookingPotRecipeBuilder;
import vectorwing.farmersdelight.data.builder.CuttingBoardRecipeBuilder;

//USUNĄĆ W RAZIE CO
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredBlock;
import java.util.Map;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public ModRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {
        //SHAPED CRAFTING
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.CUCUMBER_CRATE.get())
                .pattern("CCC")
                .pattern("CCC")
                .pattern("CCC")
                .define('C', ModItems.CUCUMBER.get())
                .unlockedBy("has_cucumber", has(ModItems.CUCUMBER))
                .save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.RADISH_CRATE.get())
                .pattern("RRR")
                .pattern("RRR")
                .pattern("RRR")
                .define('R', ModItems.RADISH.get())
                .unlockedBy("has_radish", has(ModItems.RADISH))
                .save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.BELL_PEPPER_CRATE.get())
                .pattern("BBB")
                .pattern("BBB")
                .pattern("BBB")
                .define('B', ModItems.BELL_PEPPER.get())
                .unlockedBy("has_bell_pepper", has(ModItems.BELL_PEPPER))
                .save(recipeOutput);

        //SHAPELESS CRAFTING
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ModItems.CUCUMBER.get(), 9)
                .requires(ModBlocks.CUCUMBER_CRATE)
                .unlockedBy("has_cucumber_crate", has(ModBlocks.CUCUMBER_CRATE))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ModItems.RADISH.get(), 9)
                .requires(ModBlocks.RADISH_CRATE)
                .unlockedBy("has_radish_crate", has(ModBlocks.RADISH_CRATE))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ModItems.BELL_PEPPER.get(), 9)
                .requires(ModBlocks.BELL_PEPPER_CRATE)
                .unlockedBy("has_bell_pepper_crate", has(ModBlocks.BELL_PEPPER_CRATE))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.CUCUMBER_SEEDS.get(), 1)
                .requires(ModItems.CUCUMBER)
                .unlockedBy("has_cucumber", has(ModItems.CUCUMBER))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.RADISH_SEEDS.get(), 1)
                .requires(ModItems.RADISH)
                .unlockedBy("has_radish", has(ModItems.RADISH))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.BELL_PEPPER_SEEDS.get(), 1)
                .requires(ModItems.BELL_PEPPER)
                .unlockedBy("has_bell_pepper", has(ModItems.BELL_PEPPER))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ModItems.CUCUMBER_SALAD.get())
                .requires(ModItems.CUCUMBER)
                .requires(ModItems.SOUR_CREAM)
                .requires(Items.BOWL)
                .unlockedBy("has_cucumber", has(ModItems.CUCUMBER))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ModItems.MASHED_POTATOES.get())
                .requires(ModItems.BOILED_POTATO)
                .requires(ModTags.Items.MASHED_POTATOES_DAIRY)
                .requires(Items.BOWL)
                .unlockedBy("has_boiled_potato", has(ModItems.BOILED_POTATO))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ModItems.SUNDAY_DINNER_BLOCK.get())
                .requires(ModItems.MASHED_POTATOES)
                .requires(ModItems.PORK_PATTY)
                .requires(ModItems.CUCUMBER_SALAD)
                .unlockedBy("has_mashed_potatoes", has(ModItems.MASHED_POTATOES))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ModItems.STUFFED_PEPPER.get(), 1)
                .requires(ModTags.Items.BELL_PEPPER_FOOD_TAG)
                .requires(ModItems.MINCED_PORK)
                .requires(vectorwing.farmersdelight.common.registry.ModItems.COOKED_RICE.get())
                .unlockedBy("has_bell_pepper", has(ModItems.BELL_PEPPER))
                .save(recipeOutput);

        List<ItemLike> porkPattyIngredients = List.of(ModItems.MINCED_PORK.get());

        smelting(recipeOutput, porkPattyIngredients, RecipeCategory.FOOD, ModItems.PORK_PATTY.get(), 0.25f, 200, "pork_patty");
        campfireCooking(recipeOutput, porkPattyIngredients, RecipeCategory.FOOD, ModItems.PORK_PATTY.get(), 0.25f, 200, "pork_patty");
        smoking(recipeOutput, porkPattyIngredients, RecipeCategory.FOOD, ModItems.SAUSAGE.get(), 0.35f, 100, "sausage");

        //COOKING POT CRAFTING
        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.BOILED_POTATO.get(), 1, 200, 0.35f)
                .addIngredient(Items.POTATO)
                .unlockedBy("has_potato", has(Items.POTATO))
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(SlavicPantry.MOD_ID, "boiled_potato"));

        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.BOILED_EGG.get(), 1, 200, 0.35f)
                .addIngredient(Items.EGG)
                .unlockedBy("has_egg", has(Items.EGG))
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(SlavicPantry.MOD_ID, "boiled_egg"));


        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.COTTAGE_CHEESE.get(), 1, 200, 0.35f, Items.BOWL)
                .addIngredient(ModItems.KEFIR_BOTTLE.get())
                .unlockedBy("has_kefir_bottle", has(ModItems.KEFIR_BOTTLE))
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(SlavicPantry.MOD_ID, "cottage_cheese"));

        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.PIEROGI.get(), 1, 200, 0.35f)
                .addIngredient(ModItems.COTTAGE_CHEESE.get())
                .addIngredient(ModItems.BOILED_POTATO.get())
                .addIngredient(vectorwing.farmersdelight.common.registry.ModItems.WHEAT_DOUGH.get())
                .addIngredient(vectorwing.farmersdelight.common.registry.ModItems.ONION.get())
                .unlockedBy("has_cottage_cheese", has(ModItems.COTTAGE_CHEESE))
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(SlavicPantry.MOD_ID, "pierogi"));

        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.COMPOTE.get(), 1, 200, 0.35f, Items.GLASS_BOTTLE)
                .addIngredient(Items.APPLE)
                .addIngredient(Items.SWEET_BERRIES)
                .addIngredient(Items.SUGAR)
                .unlockedBy("has_sweet_berries", has(Items.SWEET_BERRIES))
                .setRecipeBookTab(CookingPotRecipeBookTab.DRINKS)
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(SlavicPantry.MOD_ID, "compote"));

        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.OKROSHKA.get(), 1, 200, 0.35f, Items.BOWL)
                .addIngredient(ModItems.RADISH.get())
                .addIngredient(ModItems.CUCUMBER.get())
                .addIngredient(ModItems.BOILED_POTATO.get())
                .addIngredient(ModItems.BOILED_EGG.get())
                .addIngredient(ModItems.SAUSAGE.get())
                .addIngredient(ModItems.KVASS.get())
                .unlockedBy("has_kvass", has(ModItems.KVASS))
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(SlavicPantry.MOD_ID, "okroshka"));

        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.BORSCHT.get(), 1, 300, 0.35f, Items.BOWL)
                .addIngredient(Items.BEETROOT)
                .addIngredient(Items.POTATO)
                .addIngredient(Items.CARROT)
                .addIngredient(vectorwing.farmersdelight.common.registry.ModItems.CABBAGE.get())
                .addIngredient(ModItems.SOUR_CREAM.get())
                .unlockedBy("has_beetroot", has(Items.BEETROOT))
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(SlavicPantry.MOD_ID, "borscht"));

        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.ZUREK_BLOCK.get(), 1, 200, 0.35f, Items.BREAD)
                .addIngredient(Items.WHEAT)
                .addIngredient(ModItems.SAUSAGE.get())
                .addIngredient(ModItems.BOILED_EGG.get())
                .addIngredient(ModItems.BOILED_POTATO.get())
                .addIngredient(Tags.Items.DRINKS_MILK)
                .unlockedBy("has_sausage", has(ModItems.SAUSAGE))
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(SlavicPantry.MOD_ID, "zurek_block"));

        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.BRYNDZOVE_HALUSKY.get(), 1, 200, 0.35f, Items.BOWL)
                .addIngredient(ModItems.BOILED_POTATO)
                .addIngredient(vectorwing.farmersdelight.common.registry.ModItems.WHEAT_DOUGH.get())
                .addIngredient(ModItems.COTTAGE_CHEESE.get())
                .addIngredient(vectorwing.farmersdelight.common.registry.ModItems.COOKED_BACON.get())
                .unlockedBy("has_boiled_potato", has(ModItems.BOILED_POTATO))
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(SlavicPantry.MOD_ID, "bryndzove_halusky"));

        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.RASSOLNIK.get(), 1, 200, 0.35f, Items.BOWL)
                .addIngredient(Items.POTATO)
                .addIngredient(Items.BEEF)
                .addIngredient(Items.CARROT)
                .addIngredient(vectorwing.farmersdelight.common.registry.ModItems.RICE.get())
                .addIngredient(ModItems.PICKLE_BRINE_BOTTLE)
                .unlockedBy("has_pickle_brine_bottle", has(ModItems.PICKLE_BRINE_BOTTLE))
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(SlavicPantry.MOD_ID, "rassolnik"));

        //CUTTING BOARD CRAFTING
        CuttingBoardRecipeBuilder.cuttingRecipe(
                        Ingredient.of(vectorwing.farmersdelight.common.registry.ModItems.BACON.get()),
                        Ingredient.of(CommonTags.Items.TOOLS_KNIFE),
                        ModItems.MINCED_PORK.get(),
                        1
                )
                .unlockedBy("has_bacon", has(vectorwing.farmersdelight.common.registry.ModItems.BACON.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(SlavicPantry.MOD_ID, "minced_pork"));

        //WALL RUG CRAFTING
        Map<DyeColor, DeferredBlock<Block>> wallRugs = Map.ofEntries(
                Map.entry(DyeColor.WHITE, ModBlocks.WHITE_WALL_RUG),
                Map.entry(DyeColor.LIGHT_GRAY, ModBlocks.LIGHT_GRAY_WALL_RUG),
                Map.entry(DyeColor.GRAY, ModBlocks.GRAY_WALL_RUG),
                Map.entry(DyeColor.BLACK, ModBlocks.BLACK_WALL_RUG),
                Map.entry(DyeColor.BROWN, ModBlocks.BROWN_WALL_RUG),
                Map.entry(DyeColor.RED, ModBlocks.RED_WALL_RUG),
                Map.entry(DyeColor.ORANGE, ModBlocks.ORANGE_WALL_RUG),
                Map.entry(DyeColor.YELLOW, ModBlocks.YELLOW_WALL_RUG),
                Map.entry(DyeColor.LIME, ModBlocks.LIME_WALL_RUG),
                Map.entry(DyeColor.GREEN, ModBlocks.GREEN_WALL_RUG),
                Map.entry(DyeColor.CYAN, ModBlocks.CYAN_WALL_RUG),
                Map.entry(DyeColor.LIGHT_BLUE, ModBlocks.LIGHT_BLUE_WALL_RUG),
                Map.entry(DyeColor.BLUE, ModBlocks.BLUE_WALL_RUG),
                Map.entry(DyeColor.PURPLE, ModBlocks.PURPLE_WALL_RUG),
                Map.entry(DyeColor.MAGENTA, ModBlocks.MAGENTA_WALL_RUG),
                Map.entry(DyeColor.PINK, ModBlocks.PINK_WALL_RUG)
        );
        wallRugs.forEach((color, block) -> wallRugRecipe(recipeOutput, color, block));


        //PLACEHOLDERY DO WYJEBANIA GDY ZROBIE BECZKE DO PRZETWARZANIA I SŁOIKI
        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.KVASS.get(), 1, 200, 0.35f, Items.GLASS_BOTTLE)
                .addIngredient(Items.BREAD)
                .addIngredient(Items.BREAD)
                .addIngredient(Items.BREAD)
                .addIngredient(Items.BREAD)
                .unlockedBy("has_bread", has(Items.BREAD))
                .setRecipeBookTab(CookingPotRecipeBookTab.DRINKS)
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(SlavicPantry.MOD_ID, "bread"));

        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.KEFIR_BOTTLE.get(), 1, 200, 0.35f, Items.GLASS_BOTTLE)
                .addIngredient(vectorwing.farmersdelight.common.registry.ModItems.MILK_BOTTLE.get())
                .addIngredient(Items.BROWN_MUSHROOM)
                .unlockedBy("has_milk_bottle", has(vectorwing.farmersdelight.common.registry.ModItems.MILK_BOTTLE.get()))
                .setRecipeBookTab(CookingPotRecipeBookTab.DRINKS)
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(SlavicPantry.MOD_ID, "milk_bottle"));

        CookingPotRecipeBuilder.cookingPotRecipe(ModItems.SOUR_CREAM.get(), 1, 200, 0.35f, Items.GLASS_BOTTLE)
                .addIngredient(ModItems.KEFIR_BOTTLE)
                .addIngredient(vectorwing.farmersdelight.common.registry.ModItems.MILK_BOTTLE.get())
                .unlockedBy("has_kefir_bottle", has(ModItems.KEFIR_BOTTLE))
                .setRecipeBookTab(CookingPotRecipeBookTab.DRINKS)
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(SlavicPantry.MOD_ID, "kefir_bottle"));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ModItems.PICKLE.get())
                .requires(ModItems.CUCUMBER)
                .unlockedBy("has_cucumber", has(ModItems.CUCUMBER))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ModItems.PICKLE_BRINE_BOTTLE.get())
                .requires(ModItems.PICKLE)
                .requires(Items.GLASS_BOTTLE)
                .unlockedBy("has_pickle", has(ModItems.PICKLE))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ModItems.SAUERKRAUT.get())
                .requires(vectorwing.farmersdelight.common.registry.ModItems.CABBAGE.get())
                .unlockedBy("has_cabbage", has(vectorwing.farmersdelight.common.registry.ModItems.CABBAGE.get()))
                .save(recipeOutput);



    }

    private void wallRugRecipe(RecipeOutput recipeOutput, DyeColor color, DeferredBlock<Block> wallRug) {
        Item wool = switch (color) {
            case WHITE -> Items.WHITE_WOOL;
            case ORANGE -> Items.ORANGE_WOOL;
            case MAGENTA -> Items.MAGENTA_WOOL;
            case LIGHT_BLUE -> Items.LIGHT_BLUE_WOOL;
            case YELLOW -> Items.YELLOW_WOOL;
            case LIME -> Items.LIME_WOOL;
            case PINK -> Items.PINK_WOOL;
            case GRAY -> Items.GRAY_WOOL;
            case LIGHT_GRAY -> Items.LIGHT_GRAY_WOOL;
            case CYAN -> Items.CYAN_WOOL;
            case PURPLE -> Items.PURPLE_WOOL;
            case BLUE -> Items.BLUE_WOOL;
            case BROWN -> Items.BROWN_WOOL;
            case GREEN -> Items.GREEN_WOOL;
            case RED -> Items.RED_WOOL;
            case BLACK -> Items.BLACK_WOOL;
        };

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, wallRug.get(), 3)
                .pattern("   ")
                .pattern("R  ")
                .pattern("R  ")
                .define('R', wool)
                .group("wall_rugs")
                .unlockedBy("has_" + color.getName() + "_wool", has(wool))
                .save(recipeOutput);
    }

    protected static void smelting(RecipeOutput recipeOutput, List<ItemLike> ingredients, RecipeCategory category,
                                   ItemLike result, float experience, int cookingTime, String group) {
        cooking(recipeOutput, RecipeSerializer.SMELTING_RECIPE, SmeltingRecipe::new, ingredients, category,
                result, experience, cookingTime, group, "_from_smelting");
    }

    protected static void campfireCooking(RecipeOutput recipeOutput, List<ItemLike> ingredients, RecipeCategory category,
                                          ItemLike result, float experience, int cookingTime, String group) {
        cooking(recipeOutput, RecipeSerializer.CAMPFIRE_COOKING_RECIPE, CampfireCookingRecipe::new, ingredients, category,
                result, experience, cookingTime, group, "_from_campfire_cooking");
    }

    protected static void smoking(RecipeOutput recipeOutput, List<ItemLike> ingredients, RecipeCategory category,
                                  ItemLike result, float experience, int cookingTime, String group) {
        cooking(recipeOutput, RecipeSerializer.SMOKING_RECIPE, SmokingRecipe::new, ingredients, category,
                result, experience, cookingTime, group, "_from_smoking");
    }



    protected static <T extends AbstractCookingRecipe> void cooking(RecipeOutput recipeOutput, RecipeSerializer<T> serializer,
                                                                    AbstractCookingRecipe.Factory<T> factory,
                                                                    List<ItemLike> ingredients, RecipeCategory category,
                                                                    ItemLike result, float experience, int cookingTime,
                                                                    String group, String suffix) {
        for (ItemLike ingredient : ingredients) {
            SimpleCookingRecipeBuilder.generic(Ingredient.of(ingredient), category, result, experience, cookingTime, serializer, factory)
                    .group(group)
                    .unlockedBy(getHasName(ingredient), has(ingredient))
                    .save(recipeOutput, SlavicPantry.MOD_ID + ":" + getItemName(result) + suffix + "_" + getItemName(ingredient));
        }
    }
}