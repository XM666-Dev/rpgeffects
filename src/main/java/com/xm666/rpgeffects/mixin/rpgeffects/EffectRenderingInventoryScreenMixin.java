package com.xm666.rpgeffects.mixin.rpgeffects;

import com.xm666.rpgeffects.MixinConfig;
import net.minecraft.client.gui.screens.inventory.EffectRenderingInventoryScreen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffectInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EffectRenderingInventoryScreen.class)
abstract class EffectRenderingInventoryScreenMixin {
    @Inject(method = "getEffectName", at = @At("HEAD"), cancellable = true)
    private void rpgeffects$showNumericEffectLevel(MobEffectInstance effect, CallbackInfoReturnable<Component> callback) {
        if (effect.getAmplifier() > 0 && MixinConfig.enabled(MixinConfig.NUMERIC_EFFECT_LEVELS)) {
            callback.setReturnValue(effect.getEffect().getDisplayName().copy().append(CommonComponents.SPACE)
                    .append(Long.toString((long) effect.getAmplifier() + 1)));
        }
    }
}
