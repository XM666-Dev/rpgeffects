package com.xm666.rpgeffects.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.xm666.rpgeffects.handler.RegenerationHandler;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public class RegenerationMixin {
    @Mixin(targets = "net.minecraft.world.effect.RegenerationMobEffect")
    private static class RegenerationMobEffectMixin {
        @Inject(method = "shouldApplyEffectTickThisTick", at = @At("HEAD"), cancellable = true)
        private void limitHealingFrequency(int duration, int amplifier, CallbackInfoReturnable<Boolean> callback) {
            callback.setReturnValue(duration % RegenerationHandler.getHealingInterval(amplifier) == 0);
        }

        @ModifyArg(method = "applyEffectTick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;heal(F)V"))
        private float compensateLostHealing(float amount, @Local(argsOnly = true) LivingEntity entity, @Local(argsOnly = true) int amplifier) {
            var missingHealth = entity.getMaxHealth() - entity.getHealth();
            return RegenerationHandler.getHealingAmount(amount, amplifier, missingHealth);
        }
    }
}
