package com.xm666.rpgeffects.mixin.rpgeffects;

import com.llamalad7.mixinextras.sugar.Local;
import com.xm666.rpgeffects.MixinConfig;
import com.xm666.rpgeffects.handler.PoisonHandler;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public class PoisonMixin {
    @Mixin(targets = "net.minecraft.world.effect.PoisonMobEffect")
    private static class PoisonMobEffectMixin {
        @Inject(method = "shouldApplyEffectTickThisTick", at = @At("HEAD"), cancellable = true)
        private void limitDamageFrequency(int duration, int amplifier, CallbackInfoReturnable<Boolean> callback) {
            if (!MixinConfig.POISON_SCALING.get()) return;
            var frequency = PoisonHandler.getDamageFrequency(amplifier);
            var interval = Math.max(frequency, PoisonHandler.MIN_DAMAGE_INTERVAL);
            callback.setReturnValue(duration % interval == 0);
        }

        @ModifyArg(method = "applyEffectTick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;hurt(Lnet/minecraft/world/damagesource/DamageSource;F)Z"))
        private float compensateLostDamage(float amount, @Local(argsOnly = true) LivingEntity entity, @Local(argsOnly = true) int amplifier) {
            if (!MixinConfig.POISON_SCALING.get()) return amount;
            var compensatedDamage = PoisonHandler.getCompensatedDamage(amount, amplifier);
            var nonLethalDamage = entity.getHealth() - 1.0F;
            return Math.clamp(nonLethalDamage, 0.0F, compensatedDamage);
        }
    }
}
