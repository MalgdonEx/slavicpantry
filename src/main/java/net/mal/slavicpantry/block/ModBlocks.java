package net.mal.slavicpantry.block;

import net.mal.slavicpantry.SlavicPantry;
import net.mal.slavicpantry.block.custom.*;
import net.mal.slavicpantry.item.ModItems;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import vectorwing.farmersdelight.common.block.FeastBlock;
import vectorwing.farmersdelight.common.block.WildCropBlock;

import java.util.function.Supplier;

public class ModBlocks
{
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(SlavicPantry.MOD_ID);

    //NORMAL BLOCKS
    public static final DeferredBlock<Block> CUCUMBER_CRATE = registerBlock("cucumber_crate",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(2f)
                    .sound(SoundType.WOOD)
            ));

    public static final DeferredBlock<Block> RADISH_CRATE = registerBlock("radish_crate",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(2f)
                    .sound(SoundType.WOOD)
            ));

    public static final DeferredBlock<Block> BELL_PEPPER_CRATE = registerBlock("bell_pepper_crate",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(2f)
                    .sound(SoundType.WOOD)
            ));



    //FEAST BLOCKS
    public static final DeferredBlock<Block> SUNDAY_DINNER_BLOCK = BLOCKS.register("sunday_dinner_block",
            () -> new FeastBlock(
                    BlockBehaviour.Properties.of()
                            .strength(2f)
                            .sound(SoundType.WOOD)
                            .noOcclusion(),
                    ModItems.SUNDAY_DINNER,
                    true,
                    true
            ));

    public static final DeferredBlock<Block> ZUREK_BLOCK = BLOCKS.register("zurek_block",
            () -> new FeastBlock(
                    BlockBehaviour.Properties.of()
                            .strength(2f)
                            .sound(SoundType.WOOD)
                            .noOcclusion(),
                    ModItems.ZUREK,
                    false,
                    true
            ));


    //CROP BLOCKS
    public static final DeferredBlock<Block> RADISH_CROP = BLOCKS.register("radish_crop",
            () -> new RadishCropBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHEAT)));

    public static final DeferredBlock<Block> BELL_PEPPER_CROP = BLOCKS.register("bell_pepper_crop",
            () -> new BellPepperCropBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHEAT)));

    public static final DeferredBlock<Block> CUCUMBER_CROP = BLOCKS.register("cucumber_crop",
            () -> new CucumberCropBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHEAT)));

    public static final DeferredBlock<Block> BUDDING_CUCUMBER_CROP = BLOCKS.register("budding_cucumber_crop",
            () -> new BuddingCucumberCropBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHEAT)));


    //WILD CROP BLOCK
    public static final DeferredBlock<Block> WILD_CUCUMBERS = registerBlock("wild_cucumbers",
            () -> new WildCropBlock(MobEffects.MOVEMENT_SPEED, 6, Block.Properties.ofFullCopy(Blocks.TALL_GRASS)));

    public static final DeferredBlock<Block> WILD_RADISHES = registerBlock("wild_radishes",
            () -> new WildCropBlock(MobEffects.DIG_SPEED, 6, Block.Properties.ofFullCopy(Blocks.TALL_GRASS)));

    public static final DeferredBlock<Block> WILD_BELL_PEPPERS = registerBlock("wild_bell_peppers",
            () -> new WildCropBlock(MobEffects.REGENERATION, 6, Block.Properties.ofFullCopy(Blocks.TALL_GRASS)));


    //WALL RUG BLOCKS
    public static final DeferredBlock<Block> WHITE_WALL_RUG = registerBlock("white_wall_rug",
            () -> new WallRugBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_CARPET)));
    public static final DeferredBlock<Block> LIGHT_GRAY_WALL_RUG = registerBlock("light_gray_wall_rug",
            () -> new WallRugBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_CARPET)));
    public static final DeferredBlock<Block> GRAY_WALL_RUG = registerBlock("gray_wall_rug",
            () -> new WallRugBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_CARPET)));
    public static final DeferredBlock<Block> BLACK_WALL_RUG = registerBlock("black_wall_rug",
            () -> new WallRugBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_CARPET)));
    public static final DeferredBlock<Block> BROWN_WALL_RUG = registerBlock("brown_wall_rug",
            () -> new WallRugBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_CARPET)));
    public static final DeferredBlock<Block> RED_WALL_RUG = registerBlock("red_wall_rug",
            () -> new WallRugBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_CARPET)));
    public static final DeferredBlock<Block> ORANGE_WALL_RUG = registerBlock("orange_wall_rug",
            () -> new WallRugBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_CARPET)));
    public static final DeferredBlock<Block> YELLOW_WALL_RUG = registerBlock("yellow_wall_rug",
            () -> new WallRugBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_CARPET)));
    public static final DeferredBlock<Block> LIME_WALL_RUG = registerBlock("lime_wall_rug",
            () -> new WallRugBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_CARPET)));
    public static final DeferredBlock<Block> GREEN_WALL_RUG = registerBlock("green_wall_rug",
            () -> new WallRugBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_CARPET)));
    public static final DeferredBlock<Block> CYAN_WALL_RUG = registerBlock("cyan_wall_rug",
            () -> new WallRugBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_CARPET)));
    public static final DeferredBlock<Block> LIGHT_BLUE_WALL_RUG = registerBlock("light_blue_wall_rug",
            () -> new WallRugBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_CARPET)));
    public static final DeferredBlock<Block> BLUE_WALL_RUG = registerBlock("blue_wall_rug",
            () -> new WallRugBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_CARPET)));
    public static final DeferredBlock<Block> PURPLE_WALL_RUG = registerBlock("purple_wall_rug",
            () -> new WallRugBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_CARPET)));
    public static final DeferredBlock<Block> MAGENTA_WALL_RUG = registerBlock("magenta_wall_rug",
            () -> new WallRugBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_CARPET)));
    public static final DeferredBlock<Block> PINK_WALL_RUG = registerBlock("pink_wall_rug",
            () -> new WallRugBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_CARPET)));



    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block)
    {
        DeferredBlock<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block)
    {
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }


    public static void register(IEventBus eventBus)
    {
        BLOCKS.register(eventBus);
    }
}
