package com.xm666.rpgeffects.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;

public final class BurningEffect extends MobEffect {
    private static final int TICKS_PER_SECOND = 20;
    private static final int INFINITE_FIRE_SECONDS = 5;

    public BurningEffect() {
        super(MobEffectCategory.HARMFUL, 0xE25822);
    }

    public void ignite(LivingEntity entity, MobEffectInstance effect) {
        if (entity.level().isClientSide || entity.fireImmune()) return;

        int duration = effect.getDuration();
        if (effect.isInfiniteDuration()) {
            entity.setSecondsOnFire(INFINITE_FIRE_SECONDS);
        } else if (duration > 0) {
            // Round up partial seconds and keep the vanilla seconds-to-ticks conversion in range.
            int seconds = (int) ((duration + TICKS_PER_SECOND - 1L) / TICKS_PER_SECOND);
            entity.setSecondsOnFire(Math.min(seconds, Integer.MAX_VALUE / TICKS_PER_SECOND));
        }
    }

    @Override
    public boolean isDurationEffectTick(int ticks, int amplifier) {
        return true;
    }

    @Override
    public void applyEffectTick(LivingEntity entity, int amplifier) {
        // Renew infinite effects after a natural burnout. Extinguishing leaves a negative fire timer.
        if (entity.getRemainingFireTicks() != 0) return;
        MobEffectInstance effect = entity.getEffect(this);
        if (effect != null && effect.isInfiniteDuration()) ignite(entity, effect);
    }
}
