package com.xm666.rpgeffects.mixin.jade;

import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.effect.MobEffectInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import snownee.jade.addon.vanilla.StatusEffectsProvider;

@Mixin(value = StatusEffectsProvider.class, remap = false)
public class JadeEffectLevelMixin {
    @Inject(method = "getEffectName", at = @At("HEAD"), cancellable = true)
    private static void useNumericEffectLevel(MobEffectInstance effect, CallbackInfoReturnable<Component> callback) {
        MutableComponent name = effect.getEffect().value().getDisplayName().copy();
        if (effect.getAmplifier() >= 1) {
            name.append(CommonComponents.SPACE)
                    .append(Component.literal(Integer.toString(effect.getAmplifier() + 1)));
        }
        callback.setReturnValue(name);
    }
}
