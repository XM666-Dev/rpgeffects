package com.xm666.rpgeffects;

import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.loading.FMLEnvironment;
import org.slf4j.Logger;

@Mod(RPGEffects.MODID)
public class RPGEffects {
    public static final String MODID = "rpgeffects";
    public static final Logger LOGGER = LogUtils.getLogger();

    public RPGEffects(IEventBus modEventBus, ModContainer modContainer) {
        RPGMobEffects.register(modEventBus);
        modContainer.registerConfig(ModConfig.Type.COMMON, RPGEffectsConfig.SPEC);

        if (!FMLEnvironment.dist.isClient()) return;

        RPGEffectsClientConfig.register(modContainer);
    }
}
