package com.xm666.rpgeffects.mixin.rpgeffects;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.xm666.rpgeffects.effect.Effects;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LivingEntity.class)
abstract class JumpMixin {
    @ModifyReturnValue(method = "getJumpPower", at = @At("RETURN"))
    private float rpgeffects$reduceJump(float power) {
        LivingEntity entity = (LivingEntity) (Object) this;
        if (Effects.HEAVY_STEPS == null || !Effects.HEAVY_STEPS.isPresent()) return power;
        var effect = entity.getEffect(Effects.HEAVY_STEPS.get());
        return effect == null ? power : Math.max(0.0F, power - 0.05F * (effect.getAmplifier() + 1.0F));
    }
}
