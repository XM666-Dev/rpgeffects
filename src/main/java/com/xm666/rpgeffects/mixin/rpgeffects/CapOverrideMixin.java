package com.xm666.rpgeffects.mixin.rpgeffects;

import com.xm666.rpgeffects.MixinConfig;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.commands.EffectCommands;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public class CapOverrideMixin {
    @Mixin(MobEffectInstance.class)
    private static class MobEffectInstanceMixin {
        @Shadow
        private int amplifier;

        @Inject(method = "writeDetailsTo", at = @At("TAIL"))
        private void rpgeffects$saveFullAmplifier(CompoundTag tag, CallbackInfo callback) {
            if (MixinConfig.enabled(MixinConfig.EXTENDED_EFFECT_LEVELS) && (amplifier > Byte.MAX_VALUE || amplifier < 0)) {
                tag.putInt("rpgeffects:amplifier", amplifier);
            }
        }

        @Inject(method = "loadSpecifiedEffect", at = @At("RETURN"))
        private static void rpgeffects$readFullAmplifier(MobEffect effect, CompoundTag tag,
                                                         CallbackInfoReturnable<MobEffectInstance> callback) {
            if (MixinConfig.enabled(MixinConfig.EXTENDED_EFFECT_LEVELS) && tag.contains("rpgeffects:amplifier", 3)) {
                ((MobEffectInstanceMixin) (Object) callback.getReturnValue()).amplifier = tag.getInt("rpgeffects:amplifier");
            }
        }
    }

    @Mixin(EffectCommands.class)
    private static class EffectCommandsMixin {
        @ModifyConstant(method = "register", constant = @Constant(intValue = 0))
        private static int rpgeffects$modifyLowerLimit(int limit) {
            return MixinConfig.enabled(MixinConfig.EXTENDED_EFFECT_LEVELS) ? Integer.MIN_VALUE : limit;
        }

        @ModifyConstant(method = "register", constant = @Constant(intValue = 255))
        private static int rpgeffects$modifyUpperLimit(int limit) {
            return MixinConfig.enabled(MixinConfig.EXTENDED_EFFECT_LEVELS) ? Integer.MAX_VALUE : limit;
        }
    }
}
