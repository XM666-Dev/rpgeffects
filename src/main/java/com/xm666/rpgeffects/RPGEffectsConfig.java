package com.xm666.rpgeffects;

import net.neoforged.neoforge.common.ModConfigSpec;

public final class RPGEffectsConfig {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    private static final ModConfigSpec.Builder EFFECTS = BUILDER
            .push("effects");

    public static final ModConfigSpec.BooleanValue LINEAR_EFFECT_SCALING = BUILDER
            .comment("Scale damage and healing linearly with effect level instead of increasing tick frequency.")
            .define("linearEffectScaling", false);

    private static final ModConfigSpec.Builder EFFECTS_END = BUILDER
            .pop();

    public static final ModConfigSpec SPEC = BUILDER
            .build();
}
