package com.xm666.rpgeffects.mixin;

import com.xm666.rpgeffects.RPGMobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

public class FireMixin {
    @Mixin(Entity.class)
    private static class EntityMixin {
        @ModifyArg(method = "baseTick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;hurt(Lnet/minecraft/world/damagesource/DamageSource;F)Z"))
        private float modifyAmount(float amount) {
            if (!((Object) this instanceof LivingEntity living)) return amount;

            var burning = living.getEffect(RPGMobEffects.BURNING);
            if (burning == null) return amount;

            return amount + burning.getAmplifier() + 1;
        }

        @ModifyArg(method = "baseTick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;setRemainingFireTicks(I)V", ordinal = 1))
        private int modifyRemainingFireTicks(int remainingFireTicks) {
            if (remainingFireTicks > 0 || !((Object) this instanceof LivingEntity living)) return remainingFireTicks;

            var burning = living.getEffect(RPGMobEffects.BURNING);
            if (burning == null) return remainingFireTicks;

            return 20;
        }
    }
}
