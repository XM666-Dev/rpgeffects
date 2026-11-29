package com.xm666.rpgeffects.handler;

public final class RegenerationHandler {
    public static final int MIN_HEALING_INTERVAL = 1;
    private static final int BASE_HEALING_INTERVAL = 50;
    private static final int MAX_FREQUENCY_AMPLIFIER = 5;

    private RegenerationHandler() {
    }

    public static int getHealingInterval(int amplifier) {
        if (amplifier > MAX_FREQUENCY_AMPLIFIER) {
            return MIN_HEALING_INTERVAL;
        }
        return Math.max(BASE_HEALING_INTERVAL >> amplifier, MIN_HEALING_INTERVAL);
    }

    public static float getHealingAmount(float baseAmount, int amplifier, float missingHealth) {
        if (amplifier <= MAX_FREQUENCY_AMPLIFIER) {
            return baseAmount;
        }

        double scaledAmount = Math.scalb((double) baseAmount, amplifier - MAX_FREQUENCY_AMPLIFIER);
        return (float) Math.min(scaledAmount, missingHealth);
    }
}
