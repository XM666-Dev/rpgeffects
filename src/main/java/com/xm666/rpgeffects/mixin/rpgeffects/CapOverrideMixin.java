package com.xm666.rpgeffects.mixin.rpgeffects;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.mojang.serialization.Codec;
import com.xm666.rpgeffects.MixinConfig;
import net.minecraft.server.commands.EffectCommands;
import net.minecraft.world.effect.MobEffectInstance;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

public class CapOverrideMixin {
    @Mixin(MobEffectInstance.class)
    private static class MobEffectInstanceMixin {
        @ModifyConstant(method = "<init>(Lnet/minecraft/core/Holder;IIZZZLnet/minecraft/world/effect/MobEffectInstance;)V", constant = @Constant(intValue = 0))
        private static int modifyLowerLimit(int constant) {
            return MixinConfig.EXTENDED_EFFECT_LEVELS.get() ? Integer.MIN_VALUE : constant;
        }

        @ModifyConstant(method = "<init>(Lnet/minecraft/core/Holder;IIZZZLnet/minecraft/world/effect/MobEffectInstance;)V", constant = @Constant(intValue = 255))
        private static int modifyUpperLimit(int constant) {
            return MixinConfig.EXTENDED_EFFECT_LEVELS.get() ? Integer.MAX_VALUE : constant;
        }
    }

    @Mixin(targets = "net.minecraft.world.effect.MobEffectInstance$Details")
    private static class MobEffectInstanceDetailsMixin {
        @ModifyExpressionValue(method = "lambda$static$1", at = @At(value = "FIELD", target = "Lnet/minecraft/util/ExtraCodecs;UNSIGNED_BYTE:Lcom/mojang/serialization/Codec;", opcode = Opcodes.GETSTATIC))
        private static Codec<Integer> allowAnyAmplifierInCodec(Codec<Integer> original) {
            return MixinConfig.EXTENDED_EFFECT_LEVELS.get() ? Codec.INT : original;
        }
    }

    @Mixin(EffectCommands.class)
    private static class EffectCommandsMixin {
        @ModifyConstant(method = "register", constant = @Constant(intValue = 0))
        private static int modifyLowerLimit(int constant) {
            return MixinConfig.EXTENDED_EFFECT_LEVELS.get() ? Integer.MIN_VALUE : constant;
        }

        @ModifyConstant(method = "register", constant = @Constant(intValue = 255))
        private static int modifyUpperLimit(int constant) {
            return MixinConfig.EXTENDED_EFFECT_LEVELS.get() ? Integer.MAX_VALUE : constant;
        }
    }
}
