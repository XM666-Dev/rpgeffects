package com.xm666.rpgeffects.mixin.rpgeffects;

import com.llamalad7.mixinextras.sugar.Local;
import com.xm666.rpgeffects.effect.EffectAmplifierAccess;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.ClientboundUpdateMobEffectPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(ClientPacketListener.class)
abstract class ClientEffectMixin {
    @ModifyArg(method = "handleUpdateMobEffect", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/effect/MobEffectInstance;<init>(Lnet/minecraft/world/effect/MobEffect;IIZZZLnet/minecraft/world/effect/MobEffectInstance;Ljava/util/Optional;)V"),
            index = 2)
    private int rpgeffects$useExtendedAmplifier(int original,
                                                @Local(argsOnly = true) ClientboundUpdateMobEffectPacket packet) {
        return ((EffectAmplifierAccess) packet).rpgeffects$getAmplifier();
    }
}
