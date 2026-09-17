package lellson.foodexpansion;

import lellson.foodexpansion.items.BasicFoodItem;
import lellson.foodexpansion.items.ForbiddenFruitItem;
import lellson.foodexpansion.items.LollipopItem;
import lellson.foodexpansion.items.NetherWartSoupItem;
import net.fabricmc.fabric.api.item.v1.DefaultItemComponentEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import org.apache.logging.log4j.LogManager;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class FoodItems {
    public static final List<Item> ITEMS = new ArrayList<>();

    public static final Item JELLY = food("jelly", FoodTypes.JELLY, FoodTypes.JELLY_CONSUMABLE);
    public static final Item BACON = food("bacon", FoodTypes.BACON, FoodTypes.FAST);
    public static final Item COOKED_BACON = food("cooked_bacon", FoodTypes.COOKED_BACON, FoodTypes.FAST);
    public static final Item FRIED_EGG = food("fried_egg", FoodTypes.FRIED_EGG);
    public static final Item BACON_AND_EGG = food("bacon_and_egg", FoodTypes.BACON_AND_EGG);
    public static final Item CARROT_SEED_SOUP = soup("carrot_seed_soup", FoodTypes.CARROT_SEED_SOUP);
    public static final Item SQUID = food("squid", FoodTypes.SQUID);
    public static final Item COOKED_SQUID = food("cooked_squid", FoodTypes.COOKED_SQUID);
    public static final Item COMPRESSED_FLESH = food("compressed_flesh", FoodTypes.COMPRESSED_FLESH);
    public static final Item CHOCOLATE_BAR = food("chocolate_bar", FoodTypes.CHOCOLATE_BAR);
    public static final Item SPIDER_SOUP = soup("spider_soup", FoodTypes.SPIDER_SOUP, FoodTypes.SPIDER_SOUP_CONSUMABLE);
    public static final Item NETHER_WART_SOUP = register("nether_wart_soup", NetherWartSoupItem::new, soupProps(FoodTypes.NETHER_WART_SOUP));
    public static final Item CACTUS_FRUIT = food("cactus_fruit", FoodTypes.CACTUS_FRUIT);
    public static final Item HORSE_MEAT = food("horse_meat", FoodTypes.HORSE_MEAT);
    public static final Item COOKED_HORSE_MEAT = food("cooked_horse_meat", FoodTypes.COOKED_HORSE_MEAT);
    public static final Item COOKED_MUSHROOM = food("cooked_mushroom", FoodTypes.COOKED_MUSHROOM);
    public static final Item CARROT_PIE = food("carrot_pie", FoodTypes.CARROT_PIE);
    public static final Item BAT_WING = food("bat_wing", FoodTypes.BAT_WING, FoodTypes.BAT_WING_CONSUMABLE);
    public static final Item COOKED_BAT_WING = food("cooked_bat_wing", FoodTypes.COOKED_BAT_WING, FoodTypes.COOKED_BAT_WING_CONSUMABLE);
    public static final Item BLAZE_CREAM = soup("blaze_cream", FoodTypes.BLAZE_CREAM, FoodTypes.BLAZE_CREAM_CONSUMABLE);
    public static final Item MELON_SALAD = soup("melon_salad", FoodTypes.MELON_SALAD);
    public static final Item ROASTED_SEED = food("roasted_seed", FoodTypes.ROASTED_SEED);
    public static final Item DOUGH = register("dough", Item::new, new Item.Properties());
    public static final Item WOLF_MEAT = food("wolf_meat", FoodTypes.WOLF_MEAT);
    public static final Item COOKED_WOLF_MEAT = food("cooked_wolf_meat", FoodTypes.COOKED_WOLF_MEAT);
    public static final Item OCELOT_MEAT = food("ocelot_meat", FoodTypes.OCELOT_MEAT);
    public static final Item COOKED_OCELOT_MEAT = food("cooked_ocelot_meat", FoodTypes.COOKED_OCELOT_MEAT);
    public static final Item LOLLIPOP = register("lollipop", LollipopItem::new, new Item.Properties().food(FoodTypes.LOLLIPOP));
    public static final Item BEETROOT_NOODLES = soup("beetroot_noodles", FoodTypes.BEETROOT_NOODLES);
    public static final Item PARROT_MEAT = food("parrot_meat", FoodTypes.PARROT_MEAT);
    public static final Item COOKED_PARROT_MEAT = food("cooked_parrot_meat", FoodTypes.COOKED_PARROT_MEAT);
    public static final Item LLAMA_MEAT = food("llama_meat", FoodTypes.LLAMA_MEAT);
    public static final Item COOKED_LLAMA_MEAT = food("cooked_llama_meat", FoodTypes.COOKED_LLAMA_MEAT);
    public static final Item POLAR_BEAR_MEAT = food("polar_bear_meat", FoodTypes.POLAR_BEAR_MEAT);
    public static final Item COOKED_POLAR_BEAR_MEAT = food("cooked_polar_bear_meat", FoodTypes.COOKED_POLAR_BEAR_MEAT);

    public static final Item VEGGIE_STEW = soup("veggie_stew", FoodTypes.VEGGIE_STEW);
    public static final Item BAT_SOUP = soup("bat_soup", FoodTypes.BAT_SOUP, FoodTypes.BAT_SOUP_CONSUMABLE);
    public static final Item GOLDEN_FEAST = food("golden_feast", FoodTypes.GOLDEN_FEAST, FoodTypes.GOLDEN_FEAST_CONSUMABLE);

    public static final Item FORBIDDEN_FRUIT = register("forbidden_fruit", p -> new ForbiddenFruitItem(p, true), new Item.Properties());
    public static final Item STARVING_FRUIT = register("starving_fruit", p -> new ForbiddenFruitItem(p, false), new Item.Properties());

    private static Item food(String name, net.minecraft.world.food.FoodProperties food) {
        return register(name, BasicFoodItem::new, new Item.Properties().food(food));
    }

    private static Item food(String name, net.minecraft.world.food.FoodProperties food, net.minecraft.world.item.component.Consumable consumable) {
        return register(name, BasicFoodItem::new, new Item.Properties().food(food, consumable));
    }

    private static Item soup(String name, net.minecraft.world.food.FoodProperties food) {
        return register(name, BasicFoodItem::new, soupProps(food));
    }

    private static Item soup(String name, net.minecraft.world.food.FoodProperties food, net.minecraft.world.item.component.Consumable consumable) {
        return register(name, BasicFoodItem::new, soupProps(food, consumable));
    }

    private static Item.Properties soupProps(net.minecraft.world.food.FoodProperties food) {
        return new Item.Properties().food(food).stacksTo(1).usingConvertsTo(Items.BOWL);
    }

    private static Item.Properties soupProps(net.minecraft.world.food.FoodProperties food, net.minecraft.world.item.component.Consumable consumable) {
        return new Item.Properties().food(food, consumable).stacksTo(1).usingConvertsTo(Items.BOWL);
    }

    public static <T extends Item> T register(String name, Function<Item.Properties, T> itemFactory, Item.Properties settings) {
        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Reference.MODID, name));
        T item = itemFactory.apply(settings.setId(itemKey));
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);
        ITEMS.add(item);
        return item;
    }

    public static void init() {
        // Static init
    }

    public static void increaseStackSizes(DefaultItemComponentEvents.ModifyContext context) {
        for (String s : FoodExpansionConfig.bowlStackSizeItems) {
            Item item = BuiltInRegistries.ITEM.getValue(Identifier.parse(s));
            if (item != null && item != Items.AIR) {
                LogManager.getLogger(Reference.MODID).info("Food Expansion (Reborn): Increasing stack of " + s + "...");
                context.modify(item, builder -> builder.set(DataComponents.MAX_STACK_SIZE, 64));
            } else {
                LogManager.getLogger(Reference.MODID).warn("Food Expansion (Reborn): Couldn't increase stack size. " + s + " is not a valid item!");
            }
        }
    }
}
