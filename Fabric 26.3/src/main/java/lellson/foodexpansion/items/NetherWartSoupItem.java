package lellson.foodexpansion.items;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

public class NetherWartSoupItem extends BasicFoodItem {

    public NetherWartSoupItem(Item.Properties properties) {
        super(properties);
    }

    @Override
    public @NotNull ItemStack finishUsingItem(@NotNull ItemStack stack, @NotNull Level worldIn, @NotNull LivingEntity entityLiving) {
        entityLiving.igniteForTicks(100);
        entityLiving.getActiveEffects().removeIf(effect -> !effect.getEffect().value().isBeneficial());
        return super.finishUsingItem(stack, worldIn, entityLiving);
    }
}
