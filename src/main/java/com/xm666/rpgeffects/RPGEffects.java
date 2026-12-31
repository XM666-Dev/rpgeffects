package com.xm666.rpgeffects;

import com.mojang.logging.LogUtils;
import com.xm666.rpgeffects.effect.Effects;
import com.xm666.rpgeffects.handler.ClientConfigHandler;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;
import org.slf4j.Logger;

@Mod(RPGEffects.MODID)
public class RPGEffects {
    public static final String MODID = "rpgeffects";
    public static final Logger LOGGER = LogUtils.getLogger();

    public RPGEffects() {
        MixinConfig.load();
        Effects.register(FMLJavaModLoadingContext.get().getModEventBus());
        if (FMLEnvironment.dist.isClient()) ClientConfigHandler.register();
    }
}
