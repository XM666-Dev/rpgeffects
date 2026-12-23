package com.xm666.rpgeffects.effect;

import com.xm666.rpgeffects.MixinConfig;
import com.xm666.rpgeffects.RPGEffects;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class Effects {
    private static final DeferredRegister<MobEffect> MOB_EFFECTS =
            DeferredRegister.create(Registries.MOB_EFFECT, RPGEffects.MODID);

    public static final DeferredHolder<MobEffect, MobEffect> BURNING =
            MixinConfig.BURNING.get() ? MOB_EFFECTS.register("burning", BurningEffect::new) : null;

    public static final DeferredHolder<MobEffect, MobEffect> HEAVY_STEPS =
            MixinConfig.HEAVY_STEPS.get() ? MOB_EFFECTS.register("heavy_steps", HeavyStepsEffect::new) : null;

    public static void register(IEventBus modEventBus) {
        MOB_EFFECTS.register(modEventBus);
    }
}
