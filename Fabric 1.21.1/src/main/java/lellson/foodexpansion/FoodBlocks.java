package lellson.foodexpansion;

import lellson.foodexpansion.blocks.ChocolateCakeBlock;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class FoodBlocks {
    public static final Block CHOCOLATE_CAKE = register("chocolate_cake", new ChocolateCakeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CAKE).strength(0.5F).sound(SoundType.WOOL)));
    public static final Item CHOCOLATE_CAKE_ITEM = Registry.register(BuiltInRegistries.ITEM, id("chocolate_cake"), new BlockItem(CHOCOLATE_CAKE, new Item.Properties()));

    private static Block register(String name, Block block) {
        return Registry.register(BuiltInRegistries.BLOCK, id(name), block);
    }

    private static ResourceLocation id(String name) {
        return ResourceLocation.fromNamespaceAndPath(Reference.MODID, name);
    }

    public static void init() {
        // Static init
    }
}
