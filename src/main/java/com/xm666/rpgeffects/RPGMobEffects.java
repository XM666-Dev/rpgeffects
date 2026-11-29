package com.xm666.rpgeffects;

import com.xm666.rpgeffects.effect.BurningEffect;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class RPGMobEffects {
    private static final DeferredRegister<MobEffect> MOB_EFFECTS =
            DeferredRegister.create(Registries.MOB_EFFECT, RPGEffects.MODID);

    public static final DeferredHolder<MobEffect, MobEffect> BURNING =
            MOB_EFFECTS.register("burning", BurningEffect::new);

    public static final DeferredHolder<MobEffect, MobEffect> HEAVY_STEPS = MOB_EFFECTS.register(
            "heavy_steps",
            () -> new BasicEffect(MobEffectCategory.HARMFUL, 0x5B554D)
                    .addAttributeModifier(
                            Attributes.JUMP_STRENGTH,
                            ResourceLocation.fromNamespaceAndPath(RPGEffects.MODID, "heavy_steps"),
                            -0.25,
                            AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));

    private RPGMobEffects() {
    }

    public static void register(IEventBus modEventBus) {
        MOB_EFFECTS.register(modEventBus);
    }

    private static final class BasicEffect extends MobEffect {
        private BasicEffect(MobEffectCategory category, int color) {
            super(category, color);
        }
    }
}
