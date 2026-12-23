package com.xm666.rpgeffects.mixin.rpgeffects;

import com.llamalad7.mixinextras.sugar.Local;
import com.xm666.rpgeffects.MixinConfig;
import com.xm666.rpgeffects.handler.RegenerationHandler;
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
            if (!MixinConfig.REGENERATION_SCALING.get()) return;
            callback.setReturnValue(duration % RegenerationHandler.getHealingInterval(amplifier) == 0);
        }

        @ModifyArg(method = "applyEffectTick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;heal(F)V"))
        private float compensateLostHealing(float amount, @Local(argsOnly = true) int amplifier) {
            if (!MixinConfig.REGENERATION_SCALING.get()) return amount;
            return RegenerationHandler.getHealingAmount(amount, amplifier);
        }
    }
}
