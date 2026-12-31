package com.xm666.rpgeffects.handler;

import com.xm666.rpgeffects.MixinConfig;

public final class RegenerationHandler {
    public static final int MIN_HEALING_INTERVAL = 1;
    private static final int BASE_HEALING_INTERVAL = 50;
    private static final int MAX_FREQUENCY_AMPLIFIER = 5;

    public static int getHealingInterval(int amplifier) {
        if (MixinConfig.enabled(MixinConfig.LINEAR_EFFECT_SCALING)) {
            return BASE_HEALING_INTERVAL;
        }
        if (amplifier > MAX_FREQUENCY_AMPLIFIER) {
            return MIN_HEALING_INTERVAL;
        }
        return Math.max(BASE_HEALING_INTERVAL >> amplifier, MIN_HEALING_INTERVAL);
    }

    public static float getHealingAmount(float baseAmount, int amplifier) {
        if (MixinConfig.enabled(MixinConfig.LINEAR_EFFECT_SCALING)) {
            return baseAmount * (amplifier + 1.0F);
        }
        if (amplifier <= MAX_FREQUENCY_AMPLIFIER) {
            return baseAmount;
        }

        double scaledAmount = Math.scalb((double) baseAmount, amplifier - MAX_FREQUENCY_AMPLIFIER);
        return (float) scaledAmount;
    }
}
