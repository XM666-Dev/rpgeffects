package com.xm666.rpgeffects.mixin.rpgeffects;

import com.xm666.rpgeffects.MixinConfig;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentContents;
import net.minecraft.network.chat.contents.PlainTextContents;
import net.minecraft.network.chat.contents.TranslatableContents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(Component.class)
public interface ComponentMixin {
    @ModifyArg(method = {
            "translatable(Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;",
            "translatable(Ljava/lang/String;[Ljava/lang/Object;)Lnet/minecraft/network/chat/MutableComponent;",
            "translatableWithFallback(Ljava/lang/String;Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;",
            "translatableWithFallback(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)Lnet/minecraft/network/chat/MutableComponent;"
    }, at = @At(value = "INVOKE", target = "Lnet/minecraft/network/chat/MutableComponent;create(Lnet/minecraft/network/chat/ComponentContents;)Lnet/minecraft/network/chat/MutableComponent;"), index = 0)
    private static ComponentContents useNumericLevel(ComponentContents contents) {
        if (!(contents instanceof TranslatableContents translation)) return contents;

        String key = translation.getKey();
        String prefix;
        int offset;
        if (key.startsWith("potion.potency.") && MixinConfig.NUMERIC_EFFECT_LEVELS.get()) {
            prefix = "potion.potency.";
            offset = 1;
        } else if (key.startsWith("enchantment.level.") && MixinConfig.NUMERIC_ENCHANTMENT_LEVELS.get()) {
            prefix = "enchantment.level.";
            offset = 0;
        } else {
            return contents;
        }

        String suffix = key.substring(prefix.length());
        try {
            int level = Integer.parseInt(suffix);
            if (Integer.toString(level).equals(suffix)) {
                return PlainTextContents.create(Long.toString((long) level + offset));
            }
        } catch (NumberFormatException ignored) {
            // Other mods can use nonnumeric keys in these namespaces.
        }
        return contents;
    }
}
