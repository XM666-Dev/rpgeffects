package com.xm666.rpgeffects.mixin.rpgeffects;

import com.xm666.rpgeffects.MixinConfig;
import net.minecraft.network.chat.contents.TranslatableContents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(TranslatableContents.class)
abstract class ComponentMixin {
    @Shadow
    public abstract String getKey();

    @ModifyArg(method = "decompose", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/network/chat/contents/TranslatableContents;decomposeTemplate(Ljava/lang/String;Ljava/util/function/Consumer;)V"),
            index = 0)
    private String rpgeffects$useNumericLevel(String template) {
        String key = getKey();
        String prefix;
        int offset;
        if (key.startsWith("potion.potency.") && MixinConfig.enabled(MixinConfig.NUMERIC_EFFECT_LEVELS)) {
            prefix = "potion.potency.";
            offset = 1;
        } else if (key.startsWith("enchantment.level.") && MixinConfig.enabled(MixinConfig.NUMERIC_ENCHANTMENT_LEVELS)) {
            prefix = "enchantment.level.";
            offset = 0;
        } else {
            return template;
        }

        String suffix = key.substring(prefix.length());
        try {
            int level = Integer.parseInt(suffix);
            if (Integer.toString(level).equals(suffix)) {
                return Long.toString((long) level + offset);
            }
        } catch (NumberFormatException ignored) {
            // Other mods can use nonnumeric keys in these namespaces.
        }
        return template;
    }
}
