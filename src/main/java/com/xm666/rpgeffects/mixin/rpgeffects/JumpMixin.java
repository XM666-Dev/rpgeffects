package com.xm666.rpgeffects.mixin.rpgeffects;

import com.xm666.rpgeffects.effect.Effects;
import com.xm666.rpgeffects.effect.HeavyStepsEffect;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(LivingEntity.class)
abstract class JumpMixin {
    @ModifyConstant(method = "getJumpPower", constant = @Constant(floatValue = 0.42F))
    private float rpgeffects$reduceJump(float power) {
        LivingEntity entity = (LivingEntity) (Object) this;
        if (Effects.HEAVY_STEPS == null || !Effects.HEAVY_STEPS.isPresent()) return power;
        var effect = entity.getEffect(Effects.HEAVY_STEPS.get());
        return effect == null ? power : (float) Math.max(0.0, power + HeavyStepsEffect.JUMP_PENALTY * (effect.getAmplifier() + 1.0));
    }
}
