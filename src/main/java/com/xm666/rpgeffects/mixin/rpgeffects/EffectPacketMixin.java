package com.xm666.rpgeffects.mixin.rpgeffects;

import com.xm666.rpgeffects.MixinConfig;
import com.xm666.rpgeffects.effect.EffectAmplifierAccess;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.protocol.game.ClientboundUpdateMobEffectPacket;
import net.minecraft.world.effect.MobEffectInstance;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientboundUpdateMobEffectPacket.class)
abstract class EffectPacketMixin implements EffectAmplifierAccess {
    @Shadow
    @Final
    private byte effectAmplifier;
    @Unique
    private Integer rpgeffects$extendedAmplifier;

    @Inject(method = "<init>(ILnet/minecraft/world/effect/MobEffectInstance;)V", at = @At("RETURN"))
    private void rpgeffects$capture(int id, MobEffectInstance effect, CallbackInfo callback) {
        int amplifier = effect.getAmplifier();
        if (MixinConfig.enabled(MixinConfig.EXTENDED_EFFECT_LEVELS) && (amplifier > Byte.MAX_VALUE || amplifier < 0)) {
            rpgeffects$extendedAmplifier = amplifier;
        }
    }

    @Inject(method = "<init>(Lnet/minecraft/network/FriendlyByteBuf;)V", at = @At("RETURN"))
    private void rpgeffects$decode(FriendlyByteBuf buffer, CallbackInfo callback) {
        if (buffer.isReadable()) rpgeffects$extendedAmplifier = buffer.readVarInt();
    }

    @Inject(method = "write", at = @At("RETURN"))
    private void rpgeffects$encode(FriendlyByteBuf buffer, CallbackInfo callback) {
        if (rpgeffects$extendedAmplifier != null) buffer.writeVarInt(rpgeffects$extendedAmplifier);
    }

    @Override
    public int rpgeffects$getAmplifier() {
        return rpgeffects$extendedAmplifier == null ? effectAmplifier : rpgeffects$extendedAmplifier;
    }
}
