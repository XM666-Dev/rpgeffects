package com.xm666.rpgeffects;

import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.effect.MobEffectInstance;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;

@EventBusSubscriber(modid = RPGEffects.MODID)
public final class RPGEffectEvents {
    private RPGEffectEvents() {
    }

    @SubscribeEvent
    public static void increaseFireDamage(LivingIncomingDamageEvent event) {
        MobEffectInstance burning = event.getEntity().getEffect(RPGMobEffects.BURNING);
        if (burning != null && event.getSource().is(DamageTypeTags.IS_FIRE)) {
            event.setAmount(event.getAmount() * (1.5F + 0.5F * burning.getAmplifier()));
        }
    }
}
