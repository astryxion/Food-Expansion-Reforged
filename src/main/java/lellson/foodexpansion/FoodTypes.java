package lellson.foodexpansion;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;

public class FoodTypes {
    public static final Consumable FAST = Consumables.defaultFood().consumeSeconds(0.8F).build();
    public static final Consumable DEFAULT = Consumables.DEFAULT_FOOD;

    public static final FoodProperties JELLY = food(4, 0.6F, true);
    public static final Consumable JELLY_CONSUMABLE = Consumables.defaultFood()
            .consumeSeconds(3.2F)
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.NAUSEA, 200, 0), 1.0F))
            .build();

    public static final FoodProperties BACON = food(1, 0.2F, false);
    public static final FoodProperties COOKED_BACON = food(4, 0.4F, false);
    public static final FoodProperties FRIED_EGG = food(3, 0.3F, false);
    public static final FoodProperties BACON_AND_EGG = food(7, 0.8F, false);
    public static final FoodProperties CARROT_SEED_SOUP = food(8, 0.8F, false);
    public static final FoodProperties SQUID = food(1, 0.2F, false);
    public static final FoodProperties COOKED_SQUID = food(3, 0.5F, false);
    public static final FoodProperties COMPRESSED_FLESH = food(6, 0.2F, false);
    public static final FoodProperties CHOCOLATE_BAR = food(8, 1.0F, false);

    public static final FoodProperties SPIDER_SOUP = food(3, 0.4F, true);
    public static final Consumable SPIDER_SOUP_CONSUMABLE = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 200, 0), 1.0F))
            .build();

    public static final FoodProperties NETHER_WART_SOUP = food(4, 0.4F, true);
    public static final FoodProperties CACTUS_FRUIT = food(1, 0.1F, false);
    public static final FoodProperties HORSE_MEAT = food(3, 0.3F, false);
    public static final FoodProperties COOKED_HORSE_MEAT = food(8, 0.8F, false);
    public static final FoodProperties COOKED_MUSHROOM = food(2, 0.2F, false);
    public static final FoodProperties CARROT_PIE = food(8, 0.8F, false);

    public static final FoodProperties BAT_WING = food(1, 0.1F, false);
    public static final Consumable BAT_WING_CONSUMABLE = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.HUNGER, 200, 0), 0.5F))
            .build();

    public static final FoodProperties COOKED_BAT_WING = food(3, 0.2F, false);
    public static final Consumable COOKED_BAT_WING_CONSUMABLE = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.HUNGER, 200, 0), 0.14F))
            .build();

    public static final FoodProperties BLAZE_CREAM = food(4, 0.4F, true);
    public static final Consumable BLAZE_CREAM_CONSUMABLE = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 300, 0), 1.0F))
            .build();

    public static final FoodProperties MELON_SALAD = food(6, 0.6F, false);
    public static final FoodProperties ROASTED_SEED = food(1, 0.1F, false);
    public static final FoodProperties WOLF_MEAT = food(2, 0.3F, false);
    public static final FoodProperties COOKED_WOLF_MEAT = food(6, 0.7F, false);
    public static final FoodProperties OCELOT_MEAT = food(2, 0.3F, false);
    public static final FoodProperties COOKED_OCELOT_MEAT = food(6, 0.7F, false);
    public static final FoodProperties LOLLIPOP = food(4, 0.5F, false);
    public static final FoodProperties BEETROOT_NOODLES = food(6, 0.6F, false);
    public static final FoodProperties PARROT_MEAT = food(2, 0.3F, false);
    public static final FoodProperties COOKED_PARROT_MEAT = food(6, 0.7F, false);
    public static final FoodProperties LLAMA_MEAT = food(2, 0.3F, false);
    public static final FoodProperties COOKED_LLAMA_MEAT = food(7, 0.8F, false);
    public static final FoodProperties POLAR_BEAR_MEAT = food(3, 0.3F, false);
    public static final FoodProperties COOKED_POLAR_BEAR_MEAT = food(8, 0.8F, false);

    public static final FoodProperties VEGGIE_STEW = food(10, 1.0F, false);

    public static final FoodProperties BAT_SOUP = food(6, 0.6F, true);
    public static final Consumable BAT_SOUP_CONSUMABLE = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 300, 0), 1.0F))
            .build();

    public static final FoodProperties GOLDEN_FEAST = food(14, 1.0F, true);
    public static final Consumable GOLDEN_FEAST_CONSUMABLE = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.SATURATION, 2400, 0), 1.0F))
            .build();

    private static FoodProperties food(int nutrition, float saturation, boolean alwaysEdible) {
        FoodProperties.Builder builder = new FoodProperties.Builder().nutrition(nutrition).saturationModifier(saturation);
        if (alwaysEdible) {
            builder.alwaysEdible();
        }
        return builder.build();
    }
}
