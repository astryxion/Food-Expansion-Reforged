package lellson.foodexpansion;

import lellson.foodexpansion.items.BasicFoodItem;
import lellson.foodexpansion.items.ForbiddenFruitItem;
import lellson.foodexpansion.items.LollipopItem;
import lellson.foodexpansion.items.NetherWartSoupItem;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.food.FoodProperties;
import net.neoforged.neoforge.event.ModifyDefaultComponentsEvent;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.apache.logging.log4j.LogManager;

import java.util.function.UnaryOperator;

public class FoodItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Reference.MODID);

    public static final DeferredItem<Item> JELLY = food("jelly", FoodTypes.JELLY, FoodTypes.JELLY_CONSUMABLE);
    public static final DeferredItem<Item> BACON = food("bacon", FoodTypes.BACON, FoodTypes.FAST);
    public static final DeferredItem<Item> COOKED_BACON = food("cooked_bacon", FoodTypes.COOKED_BACON, FoodTypes.FAST);
    public static final DeferredItem<Item> FRIED_EGG = food("fried_egg", FoodTypes.FRIED_EGG);
    public static final DeferredItem<Item> BACON_AND_EGG = food("bacon_and_egg", FoodTypes.BACON_AND_EGG);
    public static final DeferredItem<Item> CARROT_SEED_SOUP = soup("carrot_seed_soup", FoodTypes.CARROT_SEED_SOUP);
    public static final DeferredItem<Item> SQUID = food("squid", FoodTypes.SQUID);
    public static final DeferredItem<Item> COOKED_SQUID = food("cooked_squid", FoodTypes.COOKED_SQUID);
    public static final DeferredItem<Item> COMPRESSED_FLESH = food("compressed_flesh", FoodTypes.COMPRESSED_FLESH);
    public static final DeferredItem<Item> CHOCOLATE_BAR = food("chocolate_bar", FoodTypes.CHOCOLATE_BAR);
    public static final DeferredItem<Item> SPIDER_SOUP = soup("spider_soup", FoodTypes.SPIDER_SOUP, FoodTypes.SPIDER_SOUP_CONSUMABLE);
    public static final DeferredItem<Item> NETHER_WART_SOUP = ITEMS.registerItem("nether_wart_soup", NetherWartSoupItem::new, soupProps(FoodTypes.NETHER_WART_SOUP));
    public static final DeferredItem<Item> CACTUS_FRUIT = food("cactus_fruit", FoodTypes.CACTUS_FRUIT);
    public static final DeferredItem<Item> HORSE_MEAT = food("horse_meat", FoodTypes.HORSE_MEAT);
    public static final DeferredItem<Item> COOKED_HORSE_MEAT = food("cooked_horse_meat", FoodTypes.COOKED_HORSE_MEAT);
    public static final DeferredItem<Item> COOKED_MUSHROOM = food("cooked_mushroom", FoodTypes.COOKED_MUSHROOM);
    public static final DeferredItem<Item> CARROT_PIE = food("carrot_pie", FoodTypes.CARROT_PIE);
    public static final DeferredItem<Item> BAT_WING = food("bat_wing", FoodTypes.BAT_WING, FoodTypes.BAT_WING_CONSUMABLE);
    public static final DeferredItem<Item> COOKED_BAT_WING = food("cooked_bat_wing", FoodTypes.COOKED_BAT_WING, FoodTypes.COOKED_BAT_WING_CONSUMABLE);
    public static final DeferredItem<Item> BLAZE_CREAM = soup("blaze_cream", FoodTypes.BLAZE_CREAM, FoodTypes.BLAZE_CREAM_CONSUMABLE);
    public static final DeferredItem<Item> MELON_SALAD = soup("melon_salad", FoodTypes.MELON_SALAD);
    public static final DeferredItem<Item> ROASTED_SEED = food("roasted_seed", FoodTypes.ROASTED_SEED);
    public static final DeferredItem<Item> DOUGH = ITEMS.registerSimpleItem("dough");
    public static final DeferredItem<Item> WOLF_MEAT = food("wolf_meat", FoodTypes.WOLF_MEAT);
    public static final DeferredItem<Item> COOKED_WOLF_MEAT = food("cooked_wolf_meat", FoodTypes.COOKED_WOLF_MEAT);
    public static final DeferredItem<Item> OCELOT_MEAT = food("ocelot_meat", FoodTypes.OCELOT_MEAT);
    public static final DeferredItem<Item> COOKED_OCELOT_MEAT = food("cooked_ocelot_meat", FoodTypes.COOKED_OCELOT_MEAT);
    public static final DeferredItem<Item> LOLLIPOP = ITEMS.registerItem("lollipop", LollipopItem::new, props -> props.food(FoodTypes.LOLLIPOP));
    public static final DeferredItem<Item> BEETROOT_NOODLES = soup("beetroot_noodles", FoodTypes.BEETROOT_NOODLES);
    public static final DeferredItem<Item> PARROT_MEAT = food("parrot_meat", FoodTypes.PARROT_MEAT);
    public static final DeferredItem<Item> COOKED_PARROT_MEAT = food("cooked_parrot_meat", FoodTypes.COOKED_PARROT_MEAT);
    public static final DeferredItem<Item> LLAMA_MEAT = food("llama_meat", FoodTypes.LLAMA_MEAT);
    public static final DeferredItem<Item> COOKED_LLAMA_MEAT = food("cooked_llama_meat", FoodTypes.COOKED_LLAMA_MEAT);
    public static final DeferredItem<Item> POLAR_BEAR_MEAT = food("polar_bear_meat", FoodTypes.POLAR_BEAR_MEAT);
    public static final DeferredItem<Item> COOKED_POLAR_BEAR_MEAT = food("cooked_polar_bear_meat", FoodTypes.COOKED_POLAR_BEAR_MEAT);

    public static final DeferredItem<Item> VEGGIE_STEW = soup("veggie_stew", FoodTypes.VEGGIE_STEW);
    public static final DeferredItem<Item> BAT_SOUP = soup("bat_soup", FoodTypes.BAT_SOUP, FoodTypes.BAT_SOUP_CONSUMABLE);
    public static final DeferredItem<Item> GOLDEN_FEAST = food("golden_feast", FoodTypes.GOLDEN_FEAST, FoodTypes.GOLDEN_FEAST_CONSUMABLE);

    public static final DeferredItem<Item> FORBIDDEN_FRUIT = ITEMS.registerItem("forbidden_fruit", props -> new ForbiddenFruitItem(props, true));
    public static final DeferredItem<Item> STARVING_FRUIT = ITEMS.registerItem("starving_fruit", props -> new ForbiddenFruitItem(props, false));

    public static final DeferredItem<BlockItem> CHOCOLATE_CAKE = ITEMS.registerSimpleBlockItem(FoodBlocks.CHOCOLATE_CAKE);

    private static DeferredItem<Item> food(String name, FoodProperties food) {
        return ITEMS.registerItem(name, BasicFoodItem::new, props -> props.food(food));
    }

    private static DeferredItem<Item> food(String name, FoodProperties food, Consumable consumable) {
        return ITEMS.registerItem(name, BasicFoodItem::new, props -> props.food(food, consumable));
    }

    private static DeferredItem<Item> soup(String name, FoodProperties food) {
        return ITEMS.registerItem(name, BasicFoodItem::new, soupProps(food));
    }

    private static DeferredItem<Item> soup(String name, FoodProperties food, Consumable consumable) {
        return ITEMS.registerItem(name, BasicFoodItem::new, soupProps(food, consumable));
    }

    private static UnaryOperator<Item.Properties> soupProps(FoodProperties food) {
        return props -> props.food(food).stacksTo(1).usingConvertsTo(Items.BOWL);
    }

    private static UnaryOperator<Item.Properties> soupProps(FoodProperties food, Consumable consumable) {
        return props -> props.food(food, consumable).stacksTo(1).usingConvertsTo(Items.BOWL);
    }

    public static void increaseStackSizes(ModifyDefaultComponentsEvent event) {
        for (String s : FoodExpansionConfig.bowlStackSizeItems) {
            Item item = BuiltInRegistries.ITEM.getValue(Identifier.parse(s));
            if (item != null && item != Items.AIR) {
                LogManager.getLogger(Reference.MODID).info("Food Expansion (Reborn): Increasing stack of " + s + "...");
                event.modify(item, (components, context, modifiedItem) -> components.set(DataComponents.MAX_STACK_SIZE, 64));
            } else {
                LogManager.getLogger(Reference.MODID).warn("Food Expansion (Reborn): Couldn't increase stack size. " + s + " is not a valid item!");
            }
        }
    }
}
