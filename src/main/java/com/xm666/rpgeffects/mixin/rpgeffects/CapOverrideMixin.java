package com.xm666.rpgeffects.mixin.rpgeffects;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.xm666.rpgeffects.MixinConfig;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.server.commands.EffectCommands;
import net.minecraft.world.effect.MobEffectInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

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

        @ModifyExpressionValue(method = "loadSpecifiedEffect", at = @At(value = "INVOKE",
                target = "Ljava/lang/Math;max(II)I", remap = false))
        private static int rpgeffects$readFullAmplifier(int vanilla, @Local(argsOnly = true) CompoundTag tag) {
            return MixinConfig.enabled(MixinConfig.EXTENDED_EFFECT_LEVELS) && tag.contains("rpgeffects:amplifier", Tag.TAG_INT)
                    ? tag.getInt("rpgeffects:amplifier") : vanilla;
        }
    }

    @Mixin(EffectCommands.class)
    private static class EffectCommandsMixin {
        @Unique
        private static final String INTEGER_BOUNDS =
                "Lcom/mojang/brigadier/arguments/IntegerArgumentType;integer(II)Lcom/mojang/brigadier/arguments/IntegerArgumentType;";

        @WrapOperation(method = "register", at = @At(value = "INVOKE", target = INTEGER_BOUNDS, remap = false),
                slice = @Slice(from = @At(value = "INVOKE", target = INTEGER_BOUNDS, ordinal = 1, remap = false)),
                require = 2)
        private static IntegerArgumentType rpgeffects$extendAmplifierBounds(int min, int max,
                                                                            Operation<IntegerArgumentType> original) {
            if (MixinConfig.enabled(MixinConfig.EXTENDED_EFFECT_LEVELS)) {
                return original.call(Integer.MIN_VALUE, Integer.MAX_VALUE);
            }
            return original.call(min, max);
        }
    }
}
