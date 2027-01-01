package com.xm666.rpgeffects.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

public class HeavyStepsEffect extends MobEffect {
    public static final double JUMP_PENALTY = -0.05;

    public HeavyStepsEffect() {
        super(MobEffectCategory.HARMFUL, 0x5B554D);
        addAttributeModifier(Attributes.JUMP_STRENGTH, "0ba49ee3-b495-4103-ba73-2b3b529160b4",
                JUMP_PENALTY, AttributeModifier.Operation.ADDITION);
    }

    @Override
    public double getAttributeModifierValue(int amplifier, AttributeModifier modifier) {
        return modifier.getAmount() * (amplifier + 1.0);
    }
}
