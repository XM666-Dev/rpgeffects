package com.xm666.rpgeffects.handler;

import com.xm666.rpgeffects.MixinConfig;

public class HealOrHarmHandler {
    public static float scaleDirectAmount(float amount, int amplifier, int baseAmount) {
        if (!MixinConfig.enabled(MixinConfig.INSTANT_EFFECT_SCALING) || !MixinConfig.enabled(MixinConfig.LINEAR_EFFECT_SCALING)) {
            return amount;
        }
        return baseAmount * (amplifier + 1.0F);
    }

    public static float scaleInstantAmount(float amount, int amplifier, double health, int baseAmount) {
        if (!MixinConfig.enabled(MixinConfig.INSTANT_EFFECT_SCALING) || !MixinConfig.enabled(MixinConfig.LINEAR_EFFECT_SCALING)) {
            return amount;
        }
        return (float) (int) (health * baseAmount * (amplifier + 1.0) + 0.5);
    }
}
