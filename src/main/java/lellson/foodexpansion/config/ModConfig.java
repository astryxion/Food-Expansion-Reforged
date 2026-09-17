package lellson.foodexpansion.config;

import com.electronwill.nightconfig.core.file.CommentedFileConfig;
import com.electronwill.nightconfig.core.io.WritingMode;
import com.google.common.collect.Lists;
import lellson.foodexpansion.FoodExpansionConfig;
import net.fabricmc.loader.api.FabricLoader;

import java.nio.file.Path;
import java.util.List;

public final class ModConfig {
    private static final List<String> DEFAULT_BOWL_ITEMS = Lists.newArrayList(
            "minecraft:mushroom_stew",
            "minecraft:rabbit_stew",
            "minecraft:beetroot_soup",
            "foodexpansion:melon_salad",
            "foodexpansion:carrot_seed_soup",
            "foodexpansion:blaze_cream",
            "foodexpansion:nether_wart_soup",
            "foodexpansion:spider_soup",
            "foodexpansion:beetroot_noodles",
            "foodexpansion:veggie_stew",
            "foodexpansion:bat_soup",
            "foodexpansion:golden_feast"
    );

    private ModConfig() {
    }

    public static void load() {
        Path path = FabricLoader.getInstance().getConfigDir().resolve("foodexpansion-common.toml");
        CommentedFileConfig config = CommentedFileConfig.builder(path)
                .sync()
                .autosave()
                .writingMode(WritingMode.REPLACE)
                .build();
        config.load();

        config.setComment("general", "General Settings");
        FoodExpansionConfig.bowlStackSizeItems = getList(config, "general.bowlStackSizeItems", DEFAULT_BOWL_ITEMS, "Items defined here have their stacksize increased to 64");

        config.setComment("general.disable_recipes", "Set to true, to disable the Recipes");
        FoodExpansionConfig.disableRecipeBacon = getBoolean(config, "general.disable_recipes.disableRecipeBacon", false, "Disable Bacon Recipe");
        FoodExpansionConfig.disableRecipeCookedBacon = getBoolean(config, "general.disable_recipes.disableRecipeCookedBacon", false, "Disable Cooked Bacon Smelting Recipe");
        FoodExpansionConfig.disableRecipeBaconAndEgg = getBoolean(config, "general.disable_recipes.disableRecipeBaconAndEgg", false, "Disable Bacon And Egg Recipe");
        FoodExpansionConfig.disableRecipeBlazeCream = getBoolean(config, "general.disable_recipes.disableRecipeBlazeCream", false, "Disable Blaze Cream Recipe");
        FoodExpansionConfig.disableRecipeCactusFruit = getBoolean(config, "general.disable_recipes.disableRecipeCactusFruit", false, "Disable Cactus Fruit Recipe");
        FoodExpansionConfig.disableRecipeCarrotSeedSoup = getBoolean(config, "general.disable_recipes.disableRecipeCarrotSeedSoup", false, "Disable Carrot Seed Soup Recipe");
        FoodExpansionConfig.disableRecipeChocolateBar = getBoolean(config, "general.disable_recipes.disableRecipeChocolateBar", false, "Disable Chocolate Bar Recipe");
        FoodExpansionConfig.disableRecipeCompressedFlesh = getBoolean(config, "general.disable_recipes.disableRecipeCompressedFlesh", false, "Disable Compressed Flesh Recipe");
        FoodExpansionConfig.disableRecipeCookedBatWing = getBoolean(config, "general.disable_recipes.disableRecipeCookedBatWing", false, "Disable Cooked Bat Wing Smelting Recipe");
        FoodExpansionConfig.disableRecipeCookedHorseMeat = getBoolean(config, "general.disable_recipes.disableRecipeCookedHorseMeat", false, "Disable Cooked Horse Meat Smelting Recipe");
        FoodExpansionConfig.disableRecipeCookedMushroom = getBoolean(config, "general.disable_recipes.disableRecipeCookedMushroom", false, "Disable Cooked Mushroom Smelting Recipe");
        FoodExpansionConfig.disableRecipeCookedSquid = getBoolean(config, "general.disable_recipes.disableRecipeCookedSquid", false, "Disable Cooked Squid Smelting Recipe");
        FoodExpansionConfig.disableRecipeCookedWolfMeat = getBoolean(config, "general.disable_recipes.disableRecipeCookedWolfMeat", false, "Disable Cooked Wolf Meat Smelting Recipe");
        FoodExpansionConfig.disableRecipeCookedOcelotMeat = getBoolean(config, "general.disable_recipes.disableRecipeCookedOcelotMeat", false, "Disable Cooked Ocelot Meat Smelting Recipe");
        FoodExpansionConfig.disableRecipeFriedEgg = getBoolean(config, "general.disable_recipes.disableRecipeFriedEgg", false, "Disable Fried Egg Smelting Recipe");
        FoodExpansionConfig.disableRecipeJelly = getBoolean(config, "general.disable_recipes.disableRecipeJelly", false, "Disable Jelly Recipe");
        FoodExpansionConfig.disableRecipeNetherWartStew = getBoolean(config, "general.disable_recipes.disableRecipeNetherWartStew", false, "Disable Nether Wart Stew Recipe");
        FoodExpansionConfig.disableRecipeCarrotPie = getBoolean(config, "general.disable_recipes.disableRecipeCarrotPie", false, "Disable Carrot Pie Recipe");
        FoodExpansionConfig.disableRecipeSpiderSoup = getBoolean(config, "general.disable_recipes.disableRecipeSpiderSoup", false, "Disable Spider Soup Recipe");
        FoodExpansionConfig.disableRecipeCompressedToLeather = getBoolean(config, "general.disable_recipes.disableRecipeCompressedToLeather", false, "Disable Compressed Flesh to Leather Smelting Recipe");
        FoodExpansionConfig.disableRecipeBatToLeather = getBoolean(config, "general.disable_recipes.disableRecipeBatToLeather", false, "Disable Bat Wing to Leather Recipe");
        FoodExpansionConfig.disableForbiddenFruit = getBoolean(config, "general.disable_recipes.disableForbiddenFruit", true, "Disable Recipe for the Forbidden Fruit (8 Notch Apples + 1 Diamond Block)");
        FoodExpansionConfig.disableMelonSalad = getBoolean(config, "general.disable_recipes.disableMelonSalad", false, "Disable Melon Salad Recipe");
        FoodExpansionConfig.disableRoastedSeed = getBoolean(config, "general.disable_recipes.disableRoastedSeed", false, "Disable Roasted Seed Recipe");
        FoodExpansionConfig.disableDough = getBoolean(config, "general.disable_recipes.disableDough", false, "Disable Dough Recipe");
        FoodExpansionConfig.disableStarvingFruit = getBoolean(config, "general.disable_recipes.disableStarvingFruit", true, "Disable Recipe for the Starving Fruit (8 Rotten Flesh + 1 Diamond Block)");
        FoodExpansionConfig.disableLollipop = getBoolean(config, "general.disable_recipes.disableLollipop", false, "Disable Lollipop Recipe");
        FoodExpansionConfig.disableBeetrootNoodles = getBoolean(config, "general.disable_recipes.disableBeetrootNoodles", false, "Disable Beetroot Noodles Recipe");
        FoodExpansionConfig.disableRecipeCookedParrotMeat = getBoolean(config, "general.disable_recipes.disableRecipeCookedParrotMeat", false, "Disable Cooked Parrot Meat Smelting Recipe");
        FoodExpansionConfig.disableRecipeCookedLlamaMeat = getBoolean(config, "general.disable_recipes.disableRecipeCookedLlamaMeat", false, "Disable Llama Steak Smelting Recipe");
        FoodExpansionConfig.disableRecipeCookedPolarBearMeat = getBoolean(config, "general.disable_recipes.disableRecipeCookedPolarBearMeat", false, "Disable Polar Bear Steak Smelting Recipe");
        FoodExpansionConfig.disableRecipeVeggieStew = getBoolean(config, "general.disable_recipes.disableRecipeVeggieStew", false, "Disable Veggie Stew Recipe");
        FoodExpansionConfig.disableRecipeBatSoup = getBoolean(config, "general.disable_recipes.disableRecipeBatSoup", false, "Disable Bat Soup Recipe");
        FoodExpansionConfig.disableRecipeGoldenFeast = getBoolean(config, "general.disable_recipes.disableRecipeGoldenFeast", false, "Disable Golden Feast Recipe");
        FoodExpansionConfig.disableRecipeChocolateCake = getBoolean(config, "general.disable_recipes.disableRecipeChocolateCake", false, "Disable Chocolate Cake Recipe");

        config.setComment("disable_mobdrops", "Set to true, to disable the Mobdrops");
        FoodExpansionConfig.disableSquidDrop = getBoolean(config, "disable_mobdrops.disableSquidDrop", false, "If set to true, squids are not allowed to drop Squid Meat");
        FoodExpansionConfig.disableHorseMeatDrop = getBoolean(config, "disable_mobdrops.disableHorseMeatDrop", false, "If set to true, horses are not allowed to drop Horse Meat");
        FoodExpansionConfig.disableBatWingDrop = getBoolean(config, "disable_mobdrops.disableBatWingDrop", false, "If set to true, bats are not allowed to drop Bat Wings");
        FoodExpansionConfig.disableWolfMeatDrop = getBoolean(config, "disable_mobdrops.disableWolfMeatDrop", false, "If set to true, wolves are not allowed to drop Wolf Meat");
        FoodExpansionConfig.disableOcelotMeatDrop = getBoolean(config, "disable_mobdrops.disableOcelotMeatDrop", false, "If set to true, ocelots are not allowed to drop Ocelot Meat");
        FoodExpansionConfig.disableParrotMeatDrop = getBoolean(config, "disable_mobdrops.disableParrotMeatDrop", false, "If set to true, parrots are not allowed to drop Parrot Meat");
        FoodExpansionConfig.disableLlamaMeatDrop = getBoolean(config, "disable_mobdrops.disableLlamaMeatDrop", false, "If set to true, llamas are not allowed to drop Llama Meat");
        FoodExpansionConfig.disablePolarBearMeatDrop = getBoolean(config, "disable_mobdrops.disablePolarBearMeatDrop", false, "If set to true, polar bears are not allowed to drop Polar Bear Meat");

        config.save();
        config.close();
    }

    private static boolean getBoolean(CommentedFileConfig config, String path, boolean defaultValue, String comment) {
        if (!config.contains(path)) {
            config.set(path, defaultValue);
        }
        config.setComment(path, comment);
        return config.get(path);
    }

    @SuppressWarnings("unchecked")
    private static List<String> getList(CommentedFileConfig config, String path, List<String> defaultValue, String comment) {
        if (!config.contains(path)) {
            config.set(path, defaultValue);
        }
        config.setComment(path, comment);
        return config.get(path);
    }
}
