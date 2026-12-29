package com.xm666.rpgeffects;

import net.neoforged.neoforge.common.ModConfigSpec;

public final class MixinConfig {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    private static final ModConfigSpec.Builder EFFECTS = BUILDER
            .push("effects");

    public static final ModConfigSpec.BooleanValue LINEAR_EFFECT_SCALING = BUILDER
            .comment("Scale damage and healing linearly with effect level instead of increasing tick frequency.")
            .define("linearEffectScaling", false);

    public static final ModConfigSpec.BooleanValue REGENERATION_SCALING = BUILDER
            .comment("Enable custom regeneration timing and healing scaling.")
            .define("regenerationScaling", true);

    public static final ModConfigSpec.BooleanValue POISON_SCALING = BUILDER
            .comment("Enable custom poison timing and damage scaling.")
            .define("poisonScaling", true);

    public static final ModConfigSpec.BooleanValue WITHER_SCALING = BUILDER
            .comment("Enable custom wither timing and damage scaling.")
            .define("witherScaling", true);

    public static final ModConfigSpec.BooleanValue INSTANT_EFFECT_SCALING = BUILDER
            .comment("Enable custom instant health and damage scaling in linear mode.")
            .define("instantEffectScaling", true);

    public static final ModConfigSpec.BooleanValue BURNING = BUILDER
            .comment("Register the Burning effect. Restart required.")
            .define("burning", true);

    public static final ModConfigSpec.BooleanValue HEAVY_STEPS = BUILDER
            .comment("Register the Heavy Steps effect. Restart required.")
            .define("heavySteps", true);

    private static final ModConfigSpec.Builder EFFECTS_END = BUILDER
            .pop();

    private static final ModConfigSpec.Builder LEVELS = BUILDER.push("levels");

    public static final ModConfigSpec.BooleanValue EXTENDED_EFFECT_LEVELS = BUILDER
            .comment("Allow effect amplifiers outside the vanilla 0-255 range in commands and saved effects.")
            .define("extendedEffectLevels", true);

    public static final ModConfigSpec.BooleanValue NUMERIC_EFFECT_LEVELS = BUILDER
            .comment("Show numbers for potion potency translation keys.")
            .define("numericEffectLevels", true);

    public static final ModConfigSpec.BooleanValue NUMERIC_ENCHANTMENT_LEVELS = BUILDER
            .comment("Show numbers for enchantment level translation keys.")
            .define("numericEnchantmentLevels", true);

    private static final ModConfigSpec.Builder LEVELS_END = BUILDER.pop();

    public static final ModConfigSpec SPEC = BUILDER.build();
}
