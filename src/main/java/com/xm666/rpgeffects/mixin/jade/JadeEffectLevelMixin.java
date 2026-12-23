package com.xm666.rpgeffects.mixin.jade;

import com.xm666.rpgeffects.MixinConfig;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.effect.MobEffectInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import snownee.jade.addon.vanilla.StatusEffectsProvider;

@Mixin(StatusEffectsProvider.class)
public class JadeEffectLevelMixin {
    @Inject(method = "getEffectName", at = @At("HEAD"), cancellable = true)
    private static void useNumericEffectLevel(MobEffectInstance mobEffectInstance, CallbackInfoReturnable<Component> callback) {
        if (!MixinConfig.NUMERIC_EFFECT_LEVELS.get()) return;
        MutableComponent name = mobEffectInstance.getEffect().value().getDisplayName().copy();
        if (mobEffectInstance.getAmplifier() >= 1) {
            name.append(CommonComponents.SPACE)
                    .append(Component.literal(Integer.toString(mobEffectInstance.getAmplifier() + 1)));
        }
        callback.setReturnValue(name);
    }
}
