package lellson.foodexpansion.crafting.conditions;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lellson.foodexpansion.FoodExpansionConfig;
import lellson.foodexpansion.Reference;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceCondition;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceConditionType;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceConditions;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.jetbrains.annotations.Nullable;

public class ConfigEnabledCondition implements ResourceCondition {
    public static final MapCodec<ConfigEnabledCondition> CODEC = RecordCodecBuilder.mapCodec(
            builder -> builder
                    .group(Codec.STRING.fieldOf("config_key").forGetter(ConfigEnabledCondition::configKey))
                    .apply(builder, ConfigEnabledCondition::new));

    public static final ResourceConditionType<ConfigEnabledCondition> TYPE =
            ResourceConditionType.create(ResourceLocation.fromNamespaceAndPath(Reference.MODID, "config_enabled"), CODEC);

    private final String configKey;

    public ConfigEnabledCondition(String configKey) {
        this.configKey = configKey;
    }

    private String configKey() {
        return configKey;
    }

    public static void register() {
        ResourceConditions.register(TYPE);
    }

    @Override
    public ResourceConditionType<?> getType() {
        return TYPE;
    }

    @Override
    public boolean test(@Nullable HolderLookup.Provider registryLookup) {
        try {
            return !FoodExpansionConfig.class.getField(configKey).getBoolean(null);
        } catch (IllegalAccessException | NoSuchFieldException e) {
            LogManager.getLogger(Reference.MODID).warn("No " + configKey + " configuration found! Details: " + e.getMessage());
            return false;
        }
    }
}
