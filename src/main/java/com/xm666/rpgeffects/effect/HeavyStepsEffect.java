package com.xm666.rpgeffects.effect;

import com.xm666.rpgeffects.RPGEffects;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

public class HeavyStepsEffect extends MobEffect {
    public HeavyStepsEffect() {
        super(MobEffectCategory.HARMFUL, 0x5B554D);

        addAttributeModifier(
                Attributes.JUMP_STRENGTH,
                ResourceLocation.fromNamespaceAndPath(RPGEffects.MODID, "heavy_steps"),
                -0.25,
                AttributeModifier.Operation.ADD_VALUE
        );
    }
}
