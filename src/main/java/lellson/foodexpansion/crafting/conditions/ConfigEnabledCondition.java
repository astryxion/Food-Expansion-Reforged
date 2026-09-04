package lellson.foodexpansion.crafting.conditions;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lellson.foodexpansion.FoodExpansionConfig;
import lellson.foodexpansion.Reference;
import net.neoforged.neoforge.common.conditions.ICondition;
import org.apache.logging.log4j.LogManager;

public class ConfigEnabledCondition implements ICondition {
    public static final MapCodec<ConfigEnabledCondition> CODEC = RecordCodecBuilder.mapCodec(
            builder -> builder
                    .group(Codec.STRING.fieldOf("config_key").forGetter(ConfigEnabledCondition::configKey))
                    .apply(builder, ConfigEnabledCondition::new));

    private final String configKey;

    public ConfigEnabledCondition(String configKey) {
        this.configKey = configKey;
    }

    private String configKey() {
        return configKey;
    }

    @Override
    public boolean test(IContext context) {
        try {
            return !FoodExpansionConfig.class.getField(configKey).getBoolean(null);
        } catch (IllegalAccessException | NoSuchFieldException e) {
            LogManager.getLogger(Reference.MODID).warn("No " + configKey + " configuration found! Details: " + e.getMessage());
            return false;
        }
    }

    @Override
    public MapCodec<? extends ICondition> codec() {
        return CODEC;
    }

    @Override
    public String toString() {
        return "config_enabled(\"" + configKey + "\")";
    }
}
