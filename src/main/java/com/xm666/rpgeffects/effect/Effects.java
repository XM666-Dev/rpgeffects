package com.xm666.rpgeffects.effect;

import com.xm666.rpgeffects.MixinConfig;
import com.xm666.rpgeffects.RPGEffects;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public final class Effects {
    private static final DeferredRegister<MobEffect> MOB_EFFECTS =
            DeferredRegister.create(Registries.MOB_EFFECT, RPGEffects.MODID);

    public static final RegistryObject<MobEffect> BURNING =
            MixinConfig.enabled(MixinConfig.BURNING) ? MOB_EFFECTS.register("burning", BurningEffect::new) : null;

    public static final RegistryObject<MobEffect> HEAVY_STEPS =
            MixinConfig.enabled(MixinConfig.HEAVY_STEPS) ? MOB_EFFECTS.register("heavy_steps", HeavyStepsEffect::new) : null;

    public static void register(IEventBus modEventBus) {
        MOB_EFFECTS.register(modEventBus);
    }
}
