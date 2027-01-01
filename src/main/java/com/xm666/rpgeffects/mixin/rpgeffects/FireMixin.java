package com.xm666.rpgeffects.mixin.rpgeffects;

import com.xm666.rpgeffects.MixinConfig;
import com.xm666.rpgeffects.effect.BurningEffect;
import com.xm666.rpgeffects.effect.Effects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

public class FireMixin {
    @Mixin(LivingEntity.class)
    private abstract static class LivingEntityMixin {
        @Inject(method = "onEffectAdded", at = @At("TAIL"))
        private void rpgeffects$igniteOnAdd(MobEffectInstance effect, Entity source, CallbackInfo callback) {
            if (effect.getEffect() instanceof BurningEffect burning) {
                burning.ignite((LivingEntity) (Object) this, effect);
            }
        }

        @Inject(method = "onEffectUpdated", at = @At("TAIL"))
        private void rpgeffects$igniteOnUpdate(MobEffectInstance effect, boolean updateAttributes, Entity source,
                                               CallbackInfo callback) {
            if (updateAttributes && effect.getEffect() instanceof BurningEffect burning) {
                burning.ignite((LivingEntity) (Object) this, effect);
            }
        }
    }

    @Mixin(Entity.class)
    private abstract static class EntityMixin {
        @ModifyConstant(method = "baseTick", constant = @Constant(intValue = 20))
        private int rpgeffects$modifyInterval(int interval) {
            return !MixinConfig.enabled(MixinConfig.LINEAR_EFFECT_SCALING) && rpgeffects$burning() != null ? 10 : interval;
        }

        @ModifyArg(method = "baseTick", at = @At(value = "INVOKE",
                target = "Lnet/minecraft/world/entity/Entity;hurt(Lnet/minecraft/world/damagesource/DamageSource;F)Z"))
        private float rpgeffects$modifyAmount(float amount) {
            MobEffectInstance burning = rpgeffects$burning();
            if (burning == null) return amount;
            return MixinConfig.enabled(MixinConfig.LINEAR_EFFECT_SCALING)
                    ? amount * (burning.getAmplifier() + 2.0F) : Math.scalb(amount, burning.getAmplifier());
        }

        @Unique
        private MobEffectInstance rpgeffects$burning() {
            if ((Object) this instanceof LivingEntity living && Effects.BURNING != null && Effects.BURNING.isPresent()) {
                return living.getEffect(Effects.BURNING.get());
            }
            return null;
        }
    }
}
