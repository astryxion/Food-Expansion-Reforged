package lellson.foodexpansion;

import lellson.foodexpansion.items.BasicFoodItem;
import lellson.foodexpansion.items.ForbiddenFruitItem;
import lellson.foodexpansion.items.LollipopItem;
import lellson.foodexpansion.items.NetherWartSoupItem;
import net.fabricmc.fabric.api.item.v1.DefaultItemComponentEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import org.apache.logging.log4j.LogManager;

import java.util.ArrayList;
import java.util.List;

public class FoodItems {
    public static final List<Item> ITEMS = new ArrayList<>();

    public static final Item JELLY = register("jelly", new BasicFoodItem(FoodTypes.JELLY));
    public static final Item BACON = register("bacon", new BasicFoodItem(FoodTypes.BACON));
    public static final Item COOKED_BACON = register("cooked_bacon", new BasicFoodItem(FoodTypes.COOKED_BACON));
    public static final Item FRIED_EGG = register("fried_egg", new BasicFoodItem(FoodTypes.FRIED_EGG));
    public static final Item BACON_AND_EGG = register("bacon_and_egg", new BasicFoodItem(FoodTypes.BACON_AND_EGG));
    public static final Item CARROT_SEED_SOUP = register("carrot_seed_soup", new BasicFoodItem(FoodTypes.CARROT_SEED_SOUP, true));
    public static final Item SQUID = register("squid", new BasicFoodItem(FoodTypes.SQUID));
    public static final Item COOKED_SQUID = register("cooked_squid", new BasicFoodItem(FoodTypes.COOKED_SQUID));
    public static final Item COMPRESSED_FLESH = register("compressed_flesh", new BasicFoodItem(FoodTypes.COMPRESSED_FLESH));
    public static final Item CHOCOLATE_BAR = register("chocolate_bar", new BasicFoodItem(FoodTypes.CHOCOLATE_BAR));
    public static final Item SPIDER_SOUP = register("spider_soup", new BasicFoodItem(FoodTypes.SPIDER_SOUP, true));
    public static final Item NETHER_WART_SOUP = register("nether_wart_soup", new NetherWartSoupItem());
    public static final Item CACTUS_FRUIT = register("cactus_fruit", new BasicFoodItem(FoodTypes.CACTUS_FRUIT));
    public static final Item HORSE_MEAT = register("horse_meat", new BasicFoodItem(FoodTypes.HORSE_MEAT));
    public static final Item COOKED_HORSE_MEAT = register("cooked_horse_meat", new BasicFoodItem(FoodTypes.COOKED_HORSE_MEAT));
    public static final Item COOKED_MUSHROOM = register("cooked_mushroom", new BasicFoodItem(FoodTypes.COOKED_MUSHROOM));
    public static final Item CARROT_PIE = register("carrot_pie", new BasicFoodItem(FoodTypes.CARROT_PIE));
    public static final Item BAT_WING = register("bat_wing", new BasicFoodItem(FoodTypes.BAT_WING));
    public static final Item COOKED_BAT_WING = register("cooked_bat_wing", new BasicFoodItem(FoodTypes.COOKED_BAT_WING));
    public static final Item BLAZE_CREAM = register("blaze_cream", new BasicFoodItem(FoodTypes.BLAZE_CREAM, true));
    public static final Item MELON_SALAD = register("melon_salad", new BasicFoodItem(FoodTypes.MELON_SALAD, true));
    public static final Item ROASTED_SEED = register("roasted_seed", new BasicFoodItem(FoodTypes.ROASTED_SEED));
    public static final Item DOUGH = register("dough", new Item(new Item.Properties()));
    public static final Item WOLF_MEAT = register("wolf_meat", new BasicFoodItem(FoodTypes.WOLF_MEAT));
    public static final Item COOKED_WOLF_MEAT = register("cooked_wolf_meat", new BasicFoodItem(FoodTypes.COOKED_WOLF_MEAT));
    public static final Item OCELOT_MEAT = register("ocelot_meat", new BasicFoodItem(FoodTypes.OCELOT_MEAT));
    public static final Item COOKED_OCELOT_MEAT = register("cooked_ocelot_meat", new BasicFoodItem(FoodTypes.COOKED_OCELOT_MEAT));
    public static final Item LOLLIPOP = register("lollipop", new LollipopItem());
    public static final Item BEETROOT_NOODLES = register("beetroot_noodles", new BasicFoodItem(FoodTypes.BEETROOT_NOODLES, true));
    public static final Item PARROT_MEAT = register("parrot_meat", new BasicFoodItem(FoodTypes.PARROT_MEAT));
    public static final Item COOKED_PARROT_MEAT = register("cooked_parrot_meat", new BasicFoodItem(FoodTypes.COOKED_PARROT_MEAT));
    public static final Item LLAMA_MEAT = register("llama_meat", new BasicFoodItem(FoodTypes.LLAMA_MEAT));
    public static final Item COOKED_LLAMA_MEAT = register("cooked_llama_meat", new BasicFoodItem(FoodTypes.COOKED_LLAMA_MEAT));
    public static final Item POLAR_BEAR_MEAT = register("polar_bear_meat", new BasicFoodItem(FoodTypes.POLAR_BEAR_MEAT));
    public static final Item COOKED_POLAR_BEAR_MEAT = register("cooked_polar_bear_meat", new BasicFoodItem(FoodTypes.COOKED_POLAR_BEAR_MEAT));

    //NEW FOOD ITEMS
    public static final Item VEGGIE_STEW = register("veggie_stew", new BasicFoodItem(FoodTypes.VEGGIE_STEW, true));
    public static final Item BAT_SOUP = register("bat_soup", new BasicFoodItem(FoodTypes.BAT_SOUP, true));
    public static final Item GOLDEN_FEAST = register("golden_feast", new BasicFoodItem(FoodTypes.GOLDEN_FEAST));

    public static final Item FORBIDDEN_FRUIT = register("forbidden_fruit", new ForbiddenFruitItem(true));
    public static final Item STARVING_FRUIT = register("starving_fruit", new ForbiddenFruitItem(false));

    private static Item register(String name, Item item) {
        Item registered = Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(Reference.MODID, name), item);
        ITEMS.add(registered);
        return registered;
    }

    public static void init() {
        // Static init
    }

    public static void increaseStackSizes(DefaultItemComponentEvents.ModifyContext context) {
        for (String s : FoodExpansionConfig.bowlStackSizeItems) {
            Item item = BuiltInRegistries.ITEM.get(ResourceLocation.parse(s));
            if (item != null && item != Items.AIR) {
                LogManager.getLogger(Reference.MODID).info("Food Expansion (Reborn): Increasing stack of " + s + "...");
                context.modify(item, builder -> builder.set(DataComponents.MAX_STACK_SIZE, 64));
            } else {
                LogManager.getLogger(Reference.MODID).warn("Food Expansion (Reborn): Couldn't increase stack size. " + s + " is not a valid item!");
            }
        }
    }
}
