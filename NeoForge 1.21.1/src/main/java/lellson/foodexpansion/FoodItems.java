package lellson.foodexpansion;

import lellson.foodexpansion.items.BasicFoodItem;
import lellson.foodexpansion.items.ForbiddenFruitItem;
import lellson.foodexpansion.items.LollipopItem;
import lellson.foodexpansion.items.NetherWartSoupItem;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.event.ModifyDefaultComponentsEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.apache.logging.log4j.LogManager;

public class FoodItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Reference.MODID);

    public static final DeferredHolder<Item, Item> JELLY = ITEMS.register("jelly", () -> new BasicFoodItem(FoodTypes.JELLY));
    public static final DeferredHolder<Item, Item> BACON = ITEMS.register("bacon", () -> new BasicFoodItem(FoodTypes.BACON));
    public static final DeferredHolder<Item, Item> COOKED_BACON = ITEMS.register("cooked_bacon", () -> new BasicFoodItem(FoodTypes.COOKED_BACON));
    public static final DeferredHolder<Item, Item> FRIED_EGG = ITEMS.register("fried_egg", () -> new BasicFoodItem(FoodTypes.FRIED_EGG));
    public static final DeferredHolder<Item, Item> BACON_AND_EGG = ITEMS.register("bacon_and_egg", () -> new BasicFoodItem(FoodTypes.BACON_AND_EGG));
    public static final DeferredHolder<Item, Item> CARROT_SEED_SOUP = ITEMS.register("carrot_seed_soup", () -> new BasicFoodItem(FoodTypes.CARROT_SEED_SOUP, true));
    public static final DeferredHolder<Item, Item> SQUID = ITEMS.register("squid", () -> new BasicFoodItem(FoodTypes.SQUID));
    public static final DeferredHolder<Item, Item> COOKED_SQUID = ITEMS.register("cooked_squid", () -> new BasicFoodItem(FoodTypes.COOKED_SQUID));
    public static final DeferredHolder<Item, Item> COMPRESSED_FLESH = ITEMS.register("compressed_flesh", () -> new BasicFoodItem(FoodTypes.COMPRESSED_FLESH));
    public static final DeferredHolder<Item, Item> CHOCOLATE_BAR = ITEMS.register("chocolate_bar", () -> new BasicFoodItem(FoodTypes.CHOCOLATE_BAR));
    public static final DeferredHolder<Item, Item> SPIDER_SOUP = ITEMS.register("spider_soup", () -> new BasicFoodItem(FoodTypes.SPIDER_SOUP, true));
    public static final DeferredHolder<Item, Item> NETHER_WART_SOUP = ITEMS.register("nether_wart_soup", NetherWartSoupItem::new);
    public static final DeferredHolder<Item, Item> CACTUS_FRUIT = ITEMS.register("cactus_fruit", () -> new BasicFoodItem(FoodTypes.CACTUS_FRUIT));
    public static final DeferredHolder<Item, Item> HORSE_MEAT = ITEMS.register("horse_meat", () -> new BasicFoodItem(FoodTypes.HORSE_MEAT));
    public static final DeferredHolder<Item, Item> COOKED_HORSE_MEAT = ITEMS.register("cooked_horse_meat", () -> new BasicFoodItem(FoodTypes.COOKED_HORSE_MEAT));
    public static final DeferredHolder<Item, Item> COOKED_MUSHROOM = ITEMS.register("cooked_mushroom", () -> new BasicFoodItem(FoodTypes.COOKED_MUSHROOM));
    public static final DeferredHolder<Item, Item> CARROT_PIE = ITEMS.register("carrot_pie", () -> new BasicFoodItem(FoodTypes.CARROT_PIE));
    public static final DeferredHolder<Item, Item> BAT_WING = ITEMS.register("bat_wing", () -> new BasicFoodItem(FoodTypes.BAT_WING));
    public static final DeferredHolder<Item, Item> COOKED_BAT_WING = ITEMS.register("cooked_bat_wing", () -> new BasicFoodItem(FoodTypes.COOKED_BAT_WING));
    public static final DeferredHolder<Item, Item> BLAZE_CREAM = ITEMS.register("blaze_cream", () -> new BasicFoodItem(FoodTypes.BLAZE_CREAM, true));
    public static final DeferredHolder<Item, Item> MELON_SALAD = ITEMS.register("melon_salad", () -> new BasicFoodItem(FoodTypes.MELON_SALAD, true));
    public static final DeferredHolder<Item, Item> ROASTED_SEED = ITEMS.register("roasted_seed", () -> new BasicFoodItem(FoodTypes.ROASTED_SEED));
    public static final DeferredHolder<Item, Item> DOUGH = ITEMS.register("dough", () -> new Item(new Item.Properties()));
    public static final DeferredHolder<Item, Item> WOLF_MEAT = ITEMS.register("wolf_meat", () -> new BasicFoodItem(FoodTypes.WOLF_MEAT));
    public static final DeferredHolder<Item, Item> COOKED_WOLF_MEAT = ITEMS.register("cooked_wolf_meat", () -> new BasicFoodItem(FoodTypes.COOKED_WOLF_MEAT));
    public static final DeferredHolder<Item, Item> OCELOT_MEAT = ITEMS.register("ocelot_meat", () -> new BasicFoodItem(FoodTypes.OCELOT_MEAT));
    public static final DeferredHolder<Item, Item> COOKED_OCELOT_MEAT = ITEMS.register("cooked_ocelot_meat", () -> new BasicFoodItem(FoodTypes.COOKED_OCELOT_MEAT));
    public static final DeferredHolder<Item, Item> LOLLIPOP = ITEMS.register("lollipop", LollipopItem::new);
    public static final DeferredHolder<Item, Item> BEETROOT_NOODLES = ITEMS.register("beetroot_noodles", () -> new BasicFoodItem(FoodTypes.BEETROOT_NOODLES, true));
    public static final DeferredHolder<Item, Item> PARROT_MEAT = ITEMS.register("parrot_meat", () -> new BasicFoodItem(FoodTypes.PARROT_MEAT));
    public static final DeferredHolder<Item, Item> COOKED_PARROT_MEAT = ITEMS.register("cooked_parrot_meat", () -> new BasicFoodItem(FoodTypes.COOKED_PARROT_MEAT));
    public static final DeferredHolder<Item, Item> LLAMA_MEAT = ITEMS.register("llama_meat", () -> new BasicFoodItem(FoodTypes.LLAMA_MEAT));
    public static final DeferredHolder<Item, Item> COOKED_LLAMA_MEAT = ITEMS.register("cooked_llama_meat", () -> new BasicFoodItem(FoodTypes.COOKED_LLAMA_MEAT));
    public static final DeferredHolder<Item, Item> POLAR_BEAR_MEAT = ITEMS.register("polar_bear_meat", () -> new BasicFoodItem(FoodTypes.POLAR_BEAR_MEAT));
    public static final DeferredHolder<Item, Item> COOKED_POLAR_BEAR_MEAT = ITEMS.register("cooked_polar_bear_meat", () -> new BasicFoodItem(FoodTypes.COOKED_POLAR_BEAR_MEAT));

    //NEW FOOD ITEMS
    public static final DeferredHolder<Item, Item> VEGGIE_STEW = ITEMS.register("veggie_stew", () -> new BasicFoodItem(FoodTypes.VEGGIE_STEW, true));
    public static final DeferredHolder<Item, Item> BAT_SOUP = ITEMS.register("bat_soup", () -> new BasicFoodItem(FoodTypes.BAT_SOUP, true));
    public static final DeferredHolder<Item, Item> GOLDEN_FEAST = ITEMS.register("golden_feast", () -> new BasicFoodItem(FoodTypes.GOLDEN_FEAST));

    public static final DeferredHolder<Item, Item> FORBIDDEN_FRUIT = ITEMS.register("forbidden_fruit", () -> new ForbiddenFruitItem(true));
    public static final DeferredHolder<Item, Item> STARVING_FRUIT = ITEMS.register("starving_fruit", () -> new ForbiddenFruitItem(false));

    public static void increaseStackSizes(ModifyDefaultComponentsEvent event) {
        for (String s : FoodExpansionConfig.bowlStackSizeItems) {
            Item item = BuiltInRegistries.ITEM.get(ResourceLocation.parse(s));
            if (item != null) {
                LogManager.getLogger(Reference.MODID).info("Food Expansion (Reborn): Increasing stack of " + s + "...");
                event.modify(item, builder -> builder.set(DataComponents.MAX_STACK_SIZE, 64));
            } else {
                LogManager.getLogger(Reference.MODID).warn("Food Expansion (Reborn): Couldn't increase stack size. " + s + " is not a valid item!");
            }
        }
    }
}
