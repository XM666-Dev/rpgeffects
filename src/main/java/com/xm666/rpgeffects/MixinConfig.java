package com.xm666.rpgeffects;

import com.electronwill.nightconfig.core.file.CommentedFileConfig;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.fml.loading.FMLPaths;

public final class MixinConfig {
    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    private static final ForgeConfigSpec.Builder EFFECTS = BUILDER
            .push("effects");

    public static final ForgeConfigSpec.BooleanValue LINEAR_EFFECT_SCALING = BUILDER
            .comment("Scale damage and healing linearly with effect level instead of increasing tick frequency.")
            .define("linearEffectScaling", false);

    public static final ForgeConfigSpec.BooleanValue REGENERATION_SCALING = BUILDER
            .comment("Enable custom regeneration timing and healing scaling.")
            .define("regenerationScaling", true);

    public static final ForgeConfigSpec.BooleanValue POISON_SCALING = BUILDER
            .comment("Enable custom poison timing and damage scaling.")
            .define("poisonScaling", true);

    public static final ForgeConfigSpec.BooleanValue WITHER_SCALING = BUILDER
            .comment("Enable custom wither timing and damage scaling.")
            .define("witherScaling", true);

    public static final ForgeConfigSpec.BooleanValue INSTANT_EFFECT_SCALING = BUILDER
            .comment("Enable custom instant health and damage scaling in linear mode.")
            .define("instantEffectScaling", true);

    public static final ForgeConfigSpec.BooleanValue BURNING = BUILDER
            .comment("Register the Burning effect. Restart required.")
            .define("burning", true);

    public static final ForgeConfigSpec.BooleanValue HEAVY_STEPS = BUILDER
            .comment("Register the Heavy Steps effect. Restart required.")
            .define("heavySteps", true);

    private static final ForgeConfigSpec.Builder EFFECTS_END = BUILDER
            .pop();

    private static final ForgeConfigSpec.Builder LEVELS = BUILDER.push("levels");

    public static final ForgeConfigSpec.BooleanValue EXTENDED_EFFECT_LEVELS = BUILDER
            .comment("Allow effect amplifiers outside the vanilla 0-255 range in commands and saved effects.")
            .define("extendedEffectLevels", true);

    public static final ForgeConfigSpec.BooleanValue NUMERIC_EFFECT_LEVELS = BUILDER
            .comment("Show numbers for potion potency translation keys.")
            .define("numericEffectLevels", true);

    public static final ForgeConfigSpec.BooleanValue NUMERIC_ENCHANTMENT_LEVELS = BUILDER
            .comment("Show numbers for enchantment level translation keys.")
            .define("numericEnchantmentLevels", true);

    private static final ForgeConfigSpec.Builder LEVELS_END = BUILDER.pop();

    public static final ForgeConfigSpec SPEC = BUILDER.build();

    private MixinConfig() {
    }

    public static void load() {
        var path = FMLPaths.CONFIGDIR.get().resolve("rpgeffects-startup.toml");
        var config = CommentedFileConfig.builder(path).sync().build();
        config.load();
        SPEC.setConfig(config);
    }

    public static boolean enabled(ForgeConfigSpec.BooleanValue option) {
        return SPEC.isLoaded() ? option.get() : option.getDefault();
    }
}
