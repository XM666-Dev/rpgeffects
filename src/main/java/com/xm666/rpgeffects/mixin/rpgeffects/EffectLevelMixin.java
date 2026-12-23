package com.xm666.rpgeffects.mixin.rpgeffects;

import com.xm666.rpgeffects.MixinConfig;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.item.alchemy.PotionContents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

public class EffectLevelMixin {
    @Mixin(PotionContents.class)
    private static class PotionContentsMixin {
        @Redirect(method = "addPotionTooltip(Ljava/lang/Iterable;Ljava/util/function/Consumer;FF)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/network/chat/Component;translatable(Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;", ordinal = 1))
        private static MutableComponent useNumericEffectLevel(String translationKey) {
            if (!MixinConfig.NUMERIC_EFFECT_LEVELS.get()) return Component.translatable(translationKey);
            int amplifier = Integer.parseInt(translationKey.substring(translationKey.lastIndexOf('.') + 1));
            return Component.literal(Integer.toString(amplifier + 1));
        }
    }
}
