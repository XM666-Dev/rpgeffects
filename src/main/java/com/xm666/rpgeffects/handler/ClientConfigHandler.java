package com.xm666.rpgeffects.handler;

import com.xm666.rpgeffects.MixinConfig;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraftforge.client.ConfigScreenHandler;
import net.minecraftforge.fml.ModLoadingContext;

public final class ClientConfigHandler {
    private ClientConfigHandler() {
    }

    public static void register() {
        ModLoadingContext.get().registerExtensionPoint(ConfigScreenHandler.ConfigScreenFactory.class,
                () -> new ConfigScreenHandler.ConfigScreenFactory((minecraft, parent) -> create(parent)));
    }

    private static Screen create(Screen parent) {
        var builder = ConfigBuilder.create().setParentScreen(parent).setTitle(text("title"))
                .setSavingRunnable(MixinConfig.SPEC::save);
        var entries = builder.entryBuilder();
        var category0 = builder.getOrCreateCategory(text("effects"));
        category0.addEntry(entries.startBooleanToggle(text("linearEffectScaling"), MixinConfig.LINEAR_EFFECT_SCALING.get())
                .setDefaultValue(MixinConfig.LINEAR_EFFECT_SCALING.getDefault()).setTooltip(text("linearEffectScaling.tooltip"))
                .setSaveConsumer(MixinConfig.LINEAR_EFFECT_SCALING::set).build());
        category0.addEntry(entries.startBooleanToggle(text("regenerationScaling"), MixinConfig.REGENERATION_SCALING.get())
                .setDefaultValue(MixinConfig.REGENERATION_SCALING.getDefault()).setTooltip(text("regenerationScaling.tooltip"))
                .setSaveConsumer(MixinConfig.REGENERATION_SCALING::set).build());
        category0.addEntry(entries.startBooleanToggle(text("poisonScaling"), MixinConfig.POISON_SCALING.get())
                .setDefaultValue(MixinConfig.POISON_SCALING.getDefault()).setTooltip(text("poisonScaling.tooltip"))
                .setSaveConsumer(MixinConfig.POISON_SCALING::set).build());
        category0.addEntry(entries.startBooleanToggle(text("witherScaling"), MixinConfig.WITHER_SCALING.get())
                .setDefaultValue(MixinConfig.WITHER_SCALING.getDefault()).setTooltip(text("witherScaling.tooltip"))
                .setSaveConsumer(MixinConfig.WITHER_SCALING::set).build());
        category0.addEntry(entries.startBooleanToggle(text("instantEffectScaling"), MixinConfig.INSTANT_EFFECT_SCALING.get())
                .setDefaultValue(MixinConfig.INSTANT_EFFECT_SCALING.getDefault()).setTooltip(text("instantEffectScaling.tooltip"))
                .setSaveConsumer(MixinConfig.INSTANT_EFFECT_SCALING::set).build());
        category0.addEntry(entries.startBooleanToggle(text("burning"), MixinConfig.BURNING.get())
                .setDefaultValue(MixinConfig.BURNING.getDefault()).setTooltip(text("burning.tooltip"))
                .setSaveConsumer(MixinConfig.BURNING::set).build());
        category0.addEntry(entries.startBooleanToggle(text("heavySteps"), MixinConfig.HEAVY_STEPS.get())
                .setDefaultValue(MixinConfig.HEAVY_STEPS.getDefault()).setTooltip(text("heavySteps.tooltip"))
                .setSaveConsumer(MixinConfig.HEAVY_STEPS::set).build());
        var category1 = builder.getOrCreateCategory(text("levels"));
        category1.addEntry(entries.startBooleanToggle(text("extendedEffectLevels"), MixinConfig.EXTENDED_EFFECT_LEVELS.get())
                .setDefaultValue(MixinConfig.EXTENDED_EFFECT_LEVELS.getDefault()).setTooltip(text("extendedEffectLevels.tooltip"))
                .setSaveConsumer(MixinConfig.EXTENDED_EFFECT_LEVELS::set).build());
        category1.addEntry(entries.startBooleanToggle(text("numericEffectLevels"), MixinConfig.NUMERIC_EFFECT_LEVELS.get())
                .setDefaultValue(MixinConfig.NUMERIC_EFFECT_LEVELS.getDefault()).setTooltip(text("numericEffectLevels.tooltip"))
                .setSaveConsumer(MixinConfig.NUMERIC_EFFECT_LEVELS::set).build());
        category1.addEntry(entries.startBooleanToggle(text("numericEnchantmentLevels"), MixinConfig.NUMERIC_ENCHANTMENT_LEVELS.get())
                .setDefaultValue(MixinConfig.NUMERIC_ENCHANTMENT_LEVELS.getDefault()).setTooltip(text("numericEnchantmentLevels.tooltip"))
                .setSaveConsumer(MixinConfig.NUMERIC_ENCHANTMENT_LEVELS::set).build());
        return builder.build();
    }

    private static Component text(String key) {
        return Component.translatable("rpgeffects.configuration." + key);
    }
}
