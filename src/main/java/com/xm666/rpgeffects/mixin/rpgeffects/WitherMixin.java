package com.xm666.rpgeffects.mixin.rpgeffects;

import com.llamalad7.mixinextras.sugar.Local;
import com.xm666.rpgeffects.MixinConfig;
import com.xm666.rpgeffects.handler.WitherHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public class WitherMixin {
    @Mixin(targets = "net.minecraft.world.effect.WitherMobEffect")
    private static class WitherMobEffectMixin {
        @Inject(method = "shouldApplyEffectTickThisTick", at = @At("HEAD"), cancellable = true)
        private void limitDamageFrequency(int duration, int amplifier, CallbackInfoReturnable<Boolean> callback) {
            if (!MixinConfig.WITHER_SCALING.get()) return;
            var frequency = WitherHandler.getDamageFrequency(amplifier);
            var interval = Math.max(frequency, WitherHandler.MIN_DAMAGE_INTERVAL);
            callback.setReturnValue(duration % interval == 0);
        }

        @ModifyArg(method = "applyEffectTick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;hurt(Lnet/minecraft/world/damagesource/DamageSource;F)Z"))
        private float compensateLostDamage(float amount, @Local(argsOnly = true) int amplifier) {
            if (!MixinConfig.WITHER_SCALING.get()) return amount;
            return WitherHandler.getCompensatedDamage(amount, amplifier);
        }
    }
}
