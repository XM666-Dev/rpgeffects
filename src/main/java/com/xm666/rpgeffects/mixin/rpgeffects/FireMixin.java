package com.xm666.rpgeffects.mixin.rpgeffects;

import com.xm666.rpgeffects.RPGEffectsConfig;
import com.xm666.rpgeffects.RPGMobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

public class FireMixin {
    @Mixin(MobEffectInstance.class)
    private static class MobEffectInstanceMixin {
        @Inject(method = "onEffectStarted", at = @At("TAIL"))
        private void igniteForEffectDuration(LivingEntity livingEntity, CallbackInfo callback) {
            var effect = (MobEffectInstance) (Object) this;
            if (effect.getEffect().equals(RPGMobEffects.BURNING)) {
                livingEntity.igniteForTicks(effect.getDuration());
            }
        }
    }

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
    }
}
