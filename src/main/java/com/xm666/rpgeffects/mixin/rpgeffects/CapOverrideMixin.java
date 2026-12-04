package com.xm666.rpgeffects.mixin.rpgeffects;

import com.mojang.serialization.Codec;
import net.minecraft.server.commands.EffectCommands;
import net.minecraft.world.effect.MobEffectInstance;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Redirect;

public class CapOverrideMixin {
    @Mixin(MobEffectInstance.class)
    private static class MobEffectInstanceMixin {
        @ModifyConstant(method = "<init>(Lnet/minecraft/core/Holder;IIZZZLnet/minecraft/world/effect/MobEffectInstance;)V", constant = @Constant(intValue = 0))
        private static int modifyLowerLimit(int constant) {
            return Integer.MIN_VALUE;
        }

        @ModifyConstant(method = "<init>(Lnet/minecraft/core/Holder;IIZZZLnet/minecraft/world/effect/MobEffectInstance;)V", constant = @Constant(intValue = 255))
        private static int modifyUpperLimit(int constant) {
            return Integer.MAX_VALUE;
        }
    }

    @Mixin(targets = "net.minecraft.world.effect.MobEffectInstance$Details")
    private static class MobEffectInstanceDetailsMixin {
        @Redirect(method = "lambda$static$1", at = @At(value = "FIELD", target = "Lnet/minecraft/util/ExtraCodecs;UNSIGNED_BYTE:Lcom/mojang/serialization/Codec;", opcode = Opcodes.GETSTATIC))
        private static Codec<Integer> allowAnyAmplifierInCodec() {
            return Codec.INT;
        }
    }

    @Mixin(EffectCommands.class)
    private static class EffectCommandsMixin {
        @ModifyConstant(method = "register", constant = @Constant(intValue = 0))
        private static int modifyLowerLimit(int constant) {
            return Integer.MIN_VALUE;
        }

        @ModifyConstant(method = "register", constant = @Constant(intValue = 255))
        private static int modifyUpperLimit(int constant) {
            return Integer.MAX_VALUE;
        }
    }
}
