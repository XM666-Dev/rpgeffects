package com.xm666.rpgeffects.mixin.rpgeffects;

import com.xm666.rpgeffects.MixinConfig;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.item.enchantment.Enchantment;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(Enchantment.class)
public class EnchantmentLevelMixin {
    @Redirect(method = "getFullname", at = @At(value = "INVOKE", target = "Lnet/minecraft/network/chat/Component;translatable(Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;"))
    private static MutableComponent useNumericEnchantmentLevel(String translationKey) {
        if (!MixinConfig.NUMERIC_ENCHANTMENT_LEVELS.get()) return Component.translatable(translationKey);
        int level = Integer.parseInt(translationKey.substring(translationKey.lastIndexOf('.') + 1));
        return Component.literal(Integer.toString(level));
    }
}
