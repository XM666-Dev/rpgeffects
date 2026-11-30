package com.xm666.rpgeffects;

import com.xm666.rpgeffects.effect.BurningEffect;
import com.xm666.rpgeffects.effect.HeavyStepsEffect;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class RPGMobEffects {
    private static final DeferredRegister<MobEffect> MOB_EFFECTS =
            DeferredRegister.create(Registries.MOB_EFFECT, RPGEffects.MODID);

    public static final DeferredHolder<MobEffect, MobEffect> BURNING =
            MOB_EFFECTS.register("burning", BurningEffect::new);

    public static final DeferredHolder<MobEffect, MobEffect> HEAVY_STEPS =
            MOB_EFFECTS.register("heavy_steps", HeavyStepsEffect::new);

    public static void register(IEventBus modEventBus) {
        MOB_EFFECTS.register(modEventBus);
    }

    private static final class BasicEffect extends MobEffect {
        private BasicEffect(MobEffectCategory category, int color) {
            super(category, color);
        }
    }
}
