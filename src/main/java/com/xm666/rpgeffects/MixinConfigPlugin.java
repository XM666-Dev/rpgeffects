package com.xm666.rpgeffects;

import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.loading.FMLLoader;
import net.neoforged.fml.mclanguageprovider.MinecraftModContainer;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

import java.util.List;
import java.util.Set;

public class MixinConfigPlugin implements IMixinConfigPlugin {
    private String mixinPackage;

    @Override
    public void onLoad(String mixinPackage) {
        var container = new MinecraftModContainer(FMLLoader.getLoadingModList().getModFileById(RPGEffects.MODID).getMods().getFirst());
        container.registerConfig(ModConfig.Type.STARTUP, MixinConfig.SPEC);
        this.mixinPackage = mixinPackage;
    }

    @Override
    public String getRefMapperConfig() {
        return "";
    }

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        if (!MixinConfig.BURNING.get() && mixinClassName.startsWith(mixinPackage + ".rpgeffects.FireMixin$"))
            return false;
        var packageFromIndex = mixinPackage.length() + 1;
        var packageToIndex = mixinClassName.indexOf('.', packageFromIndex);
        var packageName = mixinClassName.substring(packageFromIndex, packageToIndex);
        return FMLLoader.getLoadingModList().getModFileById(packageName) != null;
    }

    @Override
    public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {
    }

    @Override
    public List<String> getMixins() {
        return List.of();
    }

    @Override
    public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
    }

    @Override
    public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
    }
}
