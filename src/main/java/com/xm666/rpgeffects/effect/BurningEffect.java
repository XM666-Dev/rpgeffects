package com.xm666.rpgeffects.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;

public final class BurningEffect extends MobEffect {
    public BurningEffect() {
        super(MobEffectCategory.HARMFUL, 0xE25822);
    }

    @Override
    public void onEffectStarted(LivingEntity livingEntity, int amplifier) {
        livingEntity.setRemainingFireTicks(20);
    }
}
