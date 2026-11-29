package com.xm666.rpgeffects.handler;

public final class PoisonHandler {
    public static final int MIN_DAMAGE_INTERVAL = 10;
    private static final int BASE_DAMAGE_INTERVAL = 25;
    private static final int MAX_FREQUENCY_AMPLIFIER = 4;

    private PoisonHandler() {
    }

    public static int getDamageFrequency(int amplifier) {
        if (amplifier > MAX_FREQUENCY_AMPLIFIER) {
            return 1;
        }
        return Math.max(BASE_DAMAGE_INTERVAL >> amplifier, 1);
    }

    public static float getCompensatedDamage(float baseDamage, int amplifier) {
        var frequency = getDamageFrequency(amplifier);
        if (frequency >= MIN_DAMAGE_INTERVAL) {
            return baseDamage;
        }

        var damage = baseDamage * MIN_DAMAGE_INTERVAL / frequency;
        if (amplifier > MAX_FREQUENCY_AMPLIFIER) {
            damage = Math.scalb(damage, amplifier - MAX_FREQUENCY_AMPLIFIER);
        }
        return damage;
    }
}
