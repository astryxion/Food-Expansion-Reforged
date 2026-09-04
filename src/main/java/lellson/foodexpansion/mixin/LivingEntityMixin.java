package lellson.foodexpansion.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import lellson.foodexpansion.FoodExpansion;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {
    @WrapOperation(
            method = "completeUsingItem",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/item/ItemStack;finishUsingItem(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/LivingEntity;)Lnet/minecraft/world/item/ItemStack;"
            )
    )
    private ItemStack foodexpansion$handleBowlStacks(ItemStack instance, Level level, LivingEntity entity, Operation<ItemStack> original) {
        ItemStack before = instance.copy();
        ItemStack result = original.call(instance, level, entity);
        if (entity instanceof Player player) {
            return FoodExpansion.handleBowlStackFinish(player, before, result);
        }
        return result;
    }
}
