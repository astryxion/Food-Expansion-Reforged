package lellson.foodexpansion.crafting.conditions;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lellson.foodexpansion.FoodExpansionConfig;
import lellson.foodexpansion.Reference;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.common.conditions.ICondition;
import org.apache.logging.log4j.LogManager;

public class ConfigEnabledCondition implements ICondition {
    private static final ResourceLocation NAME = ResourceLocation.fromNamespaceAndPath(Reference.MODID, "config_enabled");
    public static final MapCodec<ConfigEnabledCondition> CODEC = RecordCodecBuilder.mapCodec(
            builder -> builder
                    .group(
                            Codec.STRING.fieldOf("config_key").forGetter(ConfigEnabledCondition::config_key))
                    .apply(builder, ConfigEnabledCondition::new));
    private final String config_key;

    public ConfigEnabledCondition(String config_key) {
        this.config_key = config_key;
    }

    private String config_key() {
        return config_key;
    }

    @Override
    public boolean test(IContext context) {
        try {
            return !FoodExpansionConfig.class.getField(config_key).getBoolean(null);
        } catch (IllegalAccessException | NoSuchFieldException e) {
            LogManager.getLogger(Reference.MODID).warn("No " + config_key + " configuration found! Details: " + e.getMessage());
            return false;
        }
    }

    @Override
    public MapCodec<? extends ICondition> codec() {
        return CODEC;
    }

    @Override
    public String toString() {
        return "config_enabled(\"" + config_key + "\")";
    }

    public static class Serializer {
        public static final MapCodec<ConfigEnabledCondition> INSTANCE = ConfigEnabledCondition.CODEC;
    }
}
