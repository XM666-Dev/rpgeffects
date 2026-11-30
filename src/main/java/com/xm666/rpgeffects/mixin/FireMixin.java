package com.xm666.rpgeffects.mixin;

import com.xm666.rpgeffects.RPGEffectsConfig;
import com.xm666.rpgeffects.RPGMobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

public class FireMixin {
    @Mixin(Entity.class)
    private static class EntityMixin {
        @ModifyConstant(method = "baseTick", constant = @Constant(intValue = 20))
        private int modifyInterval(int constant) {
            if (RPGEffectsConfig.LINEAR_EFFECT_SCALING.get() || !((Object) this instanceof LivingEntity living))
                return constant;

            var burning = living.getEffect(RPGMobEffects.BURNING);
            if (burning == null) return constant;

            return 10;
        }

        @ModifyArg(method = "baseTick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;hurt(Lnet/minecraft/world/damagesource/DamageSource;F)Z"))
        private float modifyAmount(float amount) {
            if (!((Object) this instanceof LivingEntity living)) return amount;

            var burning = living.getEffect(RPGMobEffects.BURNING);
            if (burning == null) return amount;

            if (RPGEffectsConfig.LINEAR_EFFECT_SCALING.get()) {
                return amount * (burning.getAmplifier() + 2.0F);
            }
            return Math.scalb(amount, burning.getAmplifier());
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
