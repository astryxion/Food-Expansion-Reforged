package lellson.foodexpansion.crafting.conditions;

import com.google.gson.JsonObject;
import lellson.foodexpansion.FoodExpansionConfig;
import lellson.foodexpansion.Reference;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceConditions;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import org.apache.logging.log4j.LogManager;

public class ConfigEnabledCondition {
    public static void register() {
        ResourceConditions.register(new ResourceLocation(Reference.MODID, "config_enabled"), ConfigEnabledCondition::test);
    }

    private static boolean test(JsonObject object) {
        String configKey = GsonHelper.getAsString(object, "config_key");
        try {
            return !FoodExpansionConfig.class.getField(configKey).getBoolean(null);
        } catch (IllegalAccessException | NoSuchFieldException e) {
            LogManager.getLogger(Reference.MODID).warn("No " + configKey + " configuration found! Details: " + e.getMessage());
            return false;
        }
    }
}
