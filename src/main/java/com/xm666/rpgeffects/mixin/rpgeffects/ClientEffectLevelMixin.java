package com.xm666.rpgeffects.mixin.rpgeffects;

import com.xm666.rpgeffects.MixinConfig;
import net.minecraft.client.gui.screens.inventory.EffectRenderingInventoryScreen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.effect.MobEffectInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public class ClientEffectLevelMixin {
    @Mixin(EffectRenderingInventoryScreen.class)
    private static class EffectRenderingInventoryScreenMixin {
        @Inject(method = "getEffectName", at = @At("HEAD"), cancellable = true)
        private void useNumericEffectLevel(MobEffectInstance effect, CallbackInfoReturnable<Component> callback) {
            if (!MixinConfig.NUMERIC_EFFECT_LEVELS.get()) return;
            MutableComponent name = effect.getEffect().value().getDisplayName().copy();
            if (effect.getAmplifier() >= 1) {
                name.append(CommonComponents.SPACE)
                        .append(Component.literal(Integer.toString(effect.getAmplifier() + 1)));
            }
            callback.setReturnValue(name);
        }
    }
}
