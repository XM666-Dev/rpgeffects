package com.xm666.rpgeffects.mixin.rpgeffects;

import com.llamalad7.mixinextras.sugar.Local;
import com.xm666.rpgeffects.MixinConfig;
import com.xm666.rpgeffects.handler.HealOrHarmHandler;
import com.xm666.rpgeffects.handler.PoisonHandler;
import com.xm666.rpgeffects.handler.RegenerationHandler;
import com.xm666.rpgeffects.handler.WitherHandler;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MobEffect.class)
abstract class MobEffectMixin {
    @Inject(method = "isDurationEffectTick", at = @At("HEAD"), cancellable = true)
    private void rpgeffects$scaleIntervals(int ticks, int amplifier, CallbackInfoReturnable<Boolean> callback) {
        Object effect = this;
        if (effect == MobEffects.REGENERATION && MixinConfig.enabled(MixinConfig.REGENERATION_SCALING)) {
            callback.setReturnValue(ticks % RegenerationHandler.getHealingInterval(amplifier) == 0);
        } else if (effect == MobEffects.POISON && MixinConfig.enabled(MixinConfig.POISON_SCALING)) {
            int interval = Math.max(PoisonHandler.getDamageFrequency(amplifier), PoisonHandler.MIN_DAMAGE_INTERVAL);
            callback.setReturnValue(ticks % interval == 0);
        } else if (effect == MobEffects.WITHER && MixinConfig.enabled(MixinConfig.WITHER_SCALING)) {
            int interval = Math.max(WitherHandler.getDamageFrequency(amplifier), WitherHandler.MIN_DAMAGE_INTERVAL);
            callback.setReturnValue(ticks % interval == 0);
        }
    }

    @ModifyArg(method = "applyEffectTick", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/entity/LivingEntity;heal(F)V", ordinal = 0))
    private float rpgeffects$scaleRegeneration(float amount, @Local(argsOnly = true) int amplifier) {
        return MixinConfig.enabled(MixinConfig.REGENERATION_SCALING)
                ? RegenerationHandler.getHealingAmount(amount, amplifier) : amount;
    }

    @ModifyArg(method = "applyEffectTick", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/entity/LivingEntity;hurt(Lnet/minecraft/world/damagesource/DamageSource;F)Z", ordinal = 0))
    private float rpgeffects$scalePoison(float amount, @Local(argsOnly = true) LivingEntity entity,
                                         @Local(argsOnly = true) int amplifier) {
        if (!MixinConfig.enabled(MixinConfig.POISON_SCALING)) return amount;
        return Math.max(0.0F, Math.min(entity.getHealth() - 1.0F, PoisonHandler.getCompensatedDamage(amount, amplifier)));
    }

    @ModifyArg(method = "applyEffectTick", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/entity/LivingEntity;hurt(Lnet/minecraft/world/damagesource/DamageSource;F)Z", ordinal = 1))
    private float rpgeffects$scaleWither(float amount, @Local(argsOnly = true) int amplifier) {
        return MixinConfig.enabled(MixinConfig.WITHER_SCALING) ? WitherHandler.getCompensatedDamage(amount, amplifier) : amount;
    }

    @ModifyArg(method = "applyEffectTick", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/entity/LivingEntity;heal(F)V", ordinal = 1))
    private float rpgeffects$scaleDirectHealing(float amount, @Local(argsOnly = true) int amplifier) {
        return HealOrHarmHandler.scaleDirectAmount(amount, amplifier, 4);
    }

    @ModifyArg(method = "applyEffectTick", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/entity/LivingEntity;hurt(Lnet/minecraft/world/damagesource/DamageSource;F)Z", ordinal = 2))
    private float rpgeffects$scaleDirectDamage(float amount, @Local(argsOnly = true) int amplifier) {
        return HealOrHarmHandler.scaleDirectAmount(amount, amplifier, 6);
    }

    @ModifyArg(method = "applyInstantenousEffect", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/entity/LivingEntity;heal(F)V"))
    private float rpgeffects$scaleInstantHealing(float amount, @Local(argsOnly = true) int amplifier,
                                                 @Local(argsOnly = true) double scale) {
        return HealOrHarmHandler.scaleInstantAmount(amount, amplifier, scale, 4);
    }

    @ModifyArg(method = "applyInstantenousEffect", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/entity/LivingEntity;hurt(Lnet/minecraft/world/damagesource/DamageSource;F)Z"))
    private float rpgeffects$scaleInstantDamage(float amount, @Local(argsOnly = true) int amplifier,
                                                @Local(argsOnly = true) double scale) {
        return HealOrHarmHandler.scaleInstantAmount(amount, amplifier, scale, 6);
    }
}
