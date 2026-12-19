package net.mal.slavicpantry.datagen;

import net.mal.slavicpantry.SlavicPantry;
import net.mal.slavicpantry.block.ModBlocks;
import net.mal.slavicpantry.block.custom.BellPepperCropBlock;
import net.mal.slavicpantry.block.custom.BuddingCucumberCropBlock;
import net.mal.slavicpantry.block.custom.CucumberCropBlock;
import net.mal.slavicpantry.block.custom.RadishCropBlock;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.FaceAttachedHorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.AttachFace;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ConfiguredModel;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;
import vectorwing.farmersdelight.common.block.FeastBlock;

public class ModBlockStateProvider extends BlockStateProvider {
    private static final int DEFAULT_ANGLE_OFFSET = 180;

    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, SlavicPantry.MOD_ID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        //CRATES
        crateWithItem(ModBlocks.CUCUMBER_CRATE, "cucumber_crate_side", "crate_bottom", "cucumber_crate_top");
        crateWithItem(ModBlocks.RADISH_CRATE, "radish_crate_side", "crate_bottom", "radish_crate_top");
        crateWithItem(ModBlocks.BELL_PEPPER_CRATE, "bell_pepper_crate_side", "crate_bottom", "bell_pepper_crate_top");

        //FEASTS
        feastBlock((FeastBlock) ModBlocks.SUNDAY_DINNER_BLOCK.get());
        feastBlock((FeastBlock) ModBlocks.ZUREK_BLOCK.get());

        //CROPS
        makeCrop(((CropBlock) ModBlocks.RADISH_CROP.get()), RadishCropBlock.AGE, "radish_crop_stage", "radish_crop_stage");

        makeCrop(((CropBlock) ModBlocks.BELL_PEPPER_CROP.get()), BellPepperCropBlock.AGE, "bell_pepper_crop_stage", "bell_pepper_crop_stage");

        makeCrossCrop(((CropBlock) ModBlocks.CUCUMBER_CROP.get()), CucumberCropBlock.AGE, "cucumber_crop_stage", "cucumber_crop_stage");

        makeCrossCrop(((CropBlock) ModBlocks.BUDDING_CUCUMBER_CROP.get()), BuddingCucumberCropBlock.AGE, "budding_cucumber_crop_stage", "budding_cucumber_crop_stage");

        //WILD CROPS
        wildCropBlock(ModBlocks.WILD_CUCUMBERS.get());
        wildCropBlock(ModBlocks.WILD_RADISHES.get());
        wildCropBlock(ModBlocks.WILD_BELL_PEPPERS.get());

        //WALL RUGS
        wallRugBlock(ModBlocks.WHITE_WALL_RUG, "white_wall_rug", "white_wall_rug");
        wallRugBlock(ModBlocks.LIGHT_GRAY_WALL_RUG, "light_gray_wall_rug", "light_gray_wall_rug");
        wallRugBlock(ModBlocks.GRAY_WALL_RUG, "gray_wall_rug", "gray_wall_rug");
        wallRugBlock(ModBlocks.BLACK_WALL_RUG, "black_wall_rug", "black_wall_rug");
        wallRugBlock(ModBlocks.BROWN_WALL_RUG, "brown_wall_rug", "brown_wall_rug");
        wallRugBlock(ModBlocks.RED_WALL_RUG, "red_wall_rug", "red_wall_rug");
        wallRugBlock(ModBlocks.ORANGE_WALL_RUG, "orange_wall_rug", "orange_wall_rug");
        wallRugBlock(ModBlocks.YELLOW_WALL_RUG, "yellow_wall_rug", "yellow_wall_rug");
        wallRugBlock(ModBlocks.LIME_WALL_RUG, "lime_wall_rug", "lime_wall_rug");
        wallRugBlock(ModBlocks.GREEN_WALL_RUG, "green_wall_rug", "green_wall_rug");
        wallRugBlock(ModBlocks.CYAN_WALL_RUG, "cyan_wall_rug", "cyan_wall_rug");
        wallRugBlock(ModBlocks.LIGHT_BLUE_WALL_RUG, "light_blue_wall_rug", "light_blue_wall_rug");
        wallRugBlock(ModBlocks.BLUE_WALL_RUG, "blue_wall_rug", "blue_wall_rug");
        wallRugBlock(ModBlocks.PURPLE_WALL_RUG, "purple_wall_rug", "purple_wall_rug");
        wallRugBlock(ModBlocks.MAGENTA_WALL_RUG, "magenta_wall_rug", "magenta_wall_rug");
        wallRugBlock(ModBlocks.PINK_WALL_RUG, "pink_wall_rug", "pink_wall_rug");
    }

    private void wildCropBlock(Block block) {
        String name = blockName(block);
        simpleBlock(block, models().cross(name, ResourceLocation.fromNamespaceAndPath(SlavicPantry.MOD_ID, "block/" + name)).renderType("cutout"));
    }

    public void makeCrop(CropBlock block, IntegerProperty ageProperty, String modelName, String textureName) {
        getVariantBuilder(block).forAllStates(state -> states(state, ageProperty, modelName, textureName));
    }

    public void makeCrossCrop(CropBlock block, IntegerProperty ageProperty, String modelName, String textureName) {
        getVariantBuilder(block).forAllStates(state -> {
            int age = state.getValue(ageProperty);
            String stageName = modelName + age;
            ResourceLocation texture = ResourceLocation.fromNamespaceAndPath(
                    SlavicPantry.MOD_ID,
                    "block/" + textureName + age
            );
            return new ConfiguredModel[]{
                    new ConfiguredModel(models().cross(stageName, texture).renderType("cutout"))
            };
        });
    }

    private void crateWithItem(DeferredBlock<?> deferredBlock, String side, String bottom, String top) {
        String name = deferredBlock.getId().getPath();
        ModelFile model = models().cubeBottomTop(
                name,
                modLoc("block/" + side),
                modLoc("block/" + bottom),
                modLoc("block/" + top)
        );
        simpleBlock(deferredBlock.get(), model);
        simpleBlockItem(deferredBlock.get(), model);
    }

    private void blockWithItem(DeferredBlock<?> deferredBlock) {
        simpleBlockWithItem(deferredBlock.get(), cubeAll(deferredBlock.get()));
    }

    public void feastBlock(FeastBlock block) {
        getVariantBuilder(block).forAllStates(state -> {
            IntegerProperty servingsProperty = block.getServingsProperty();
            int servings = state.getValue(servingsProperty);

            String suffix = "_stage" + (block.getMaxServings() - servings);

            if (servings == 0) {
                suffix = block.hasLeftovers
                        ? "_leftovers"
                        : "_stage" + (servingsProperty.getPossibleValues().toArray().length - 2);
            }

            return ConfiguredModel.builder()
                    .modelFile(existingModel(blockName(block) + suffix))
                    .rotationY(((int) state.getValue(FeastBlock.FACING).toYRot() + DEFAULT_ANGLE_OFFSET) % 360)
                    .build();
        });
    }

    private void wallRugBlock(DeferredBlock<?> deferredBlock, String modelName, String textureName) {
        Block block = deferredBlock.get();
        String name = deferredBlock.getId().getPath();

        ModelFile model = models().withExistingParent(name, modLoc("block/wall_rug_base"))
                .texture("rug", modLoc("block/wall_rugs/" + textureName))
                .renderType("cutout");

        getVariantBuilder(block).forAllStates(state -> {
            AttachFace face = state.getValue(FaceAttachedHorizontalDirectionalBlock.FACE);
            Direction facing = state.getValue(FaceAttachedHorizontalDirectionalBlock.FACING);

            int rotX = switch (face) {
                case WALL -> 0;
                case FLOOR -> 270;
                case CEILING -> 90;
            };

            int rotY = ((int) facing.toYRot() + 180) % 360;

            return ConfiguredModel.builder()
                    .modelFile(model)
                    .rotationX(rotX)
                    .rotationY(rotY)
                    .build();
        });
    }



    private ConfiguredModel[] states(BlockState state, IntegerProperty ageProperty, String modelName, String textureName) {
        int age = state.getValue(ageProperty);
        String stageName = modelName + age;
        ResourceLocation texture = ResourceLocation.fromNamespaceAndPath(
                SlavicPantry.MOD_ID,
                "block/" + textureName + age
        );

        return new ConfiguredModel[]{
                new ConfiguredModel(models().crop(stageName, texture).renderType("cutout"))
        };
    }


    private String blockName(Block block) {
        return BuiltInRegistries.BLOCK.getKey(block).getPath();
    }

    private ModelFile existingModel(String path) {
        return models().getExistingFile(
                ResourceLocation.fromNamespaceAndPath(SlavicPantry.MOD_ID, "block/" + path)
        );
    }
}