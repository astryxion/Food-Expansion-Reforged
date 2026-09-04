package lellson.foodexpansion;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;

public class FoodTabs {
    public static final CreativeModeTab FOOD_TAB = Registry.register(
            BuiltInRegistries.CREATIVE_MODE_TAB,
            ResourceLocation.fromNamespaceAndPath(Reference.MODID, "foodexpansion_tab"),
            CreativeModeTab.builder(CreativeModeTab.Row.TOP, 0)
                    .title(Component.translatable("itemGroup.foodexpansion_tab"))
                    .icon(FoodItems.BACON_AND_EGG::getDefaultInstance)
                    .displayItems((params, output) -> {
                        FoodItems.ITEMS.forEach(output::accept);
                        output.accept(FoodBlocks.CHOCOLATE_CAKE_ITEM);
                    })
                    .build()
    );

    public static void init() {
        // Static init
    }
}
