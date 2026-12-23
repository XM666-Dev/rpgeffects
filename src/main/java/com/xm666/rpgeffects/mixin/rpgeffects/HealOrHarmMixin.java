package com.xm666.rpgeffects.mixin.rpgeffects;

import com.llamalad7.mixinextras.sugar.Local;
import com.xm666.rpgeffects.MixinConfig;
import com.xm666.rpgeffects.handler.HealOrHarmHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

public class HealOrHarmMixin {
    @Mixin(targets = "net.minecraft.world.effect.HealOrHarmMobEffect")
    private static class HealOrHarmMobEffectMixin {
        @ModifyArg(method = "applyEffectTick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;heal(F)V"))
        private float scaleDirectHealing(float healAmount, @Local(argsOnly = true) int amplifier) {
            return HealOrHarmHandler.scaleDirectAmount(healAmount, amplifier, 4);
        }

        @ModifyArg(method = "applyEffectTick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;hurt(Lnet/minecraft/world/damagesource/DamageSource;F)Z"))
        private float scaleDirectDamage(float amount, @Local(argsOnly = true) int amplifier) {
            return HealOrHarmHandler.scaleDirectAmount(amount, amplifier, 6);
        }

        @ModifyArg(method = "applyInstantenousEffect", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;heal(F)V"))
        private float scaleInstantHealing(float healAmount, @Local(argsOnly = true) int amplifier, @Local(argsOnly = true) double health) {
            return MixinConfig.INSTANT_EFFECT_SCALING.get() ? HealOrHarmHandler.scaleInstantAmount(healAmount, amplifier, health, 4) : healAmount;
        }

        @ModifyArg(method = "applyInstantenousEffect", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;hurt(Lnet/minecraft/world/damagesource/DamageSource;F)Z"))
        private float scaleInstantDamage(float amount, @Local(argsOnly = true) int amplifier, @Local(argsOnly = true) double health) {
            return MixinConfig.INSTANT_EFFECT_SCALING.get() ? HealOrHarmHandler.scaleInstantAmount(amount, amplifier, health, 6) : amount;
        }
    }
}
