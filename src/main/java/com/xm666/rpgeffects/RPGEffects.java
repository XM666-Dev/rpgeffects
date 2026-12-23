package com.xm666.rpgeffects;

import com.mojang.logging.LogUtils;
import com.xm666.rpgeffects.effect.Effects;
import com.xm666.rpgeffects.handler.ClientConfigHandler;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;
import org.slf4j.Logger;

@Mod(RPGEffects.MODID)
public class RPGEffects {
    public static final String MODID = "rpgeffects";
    public static final Logger LOGGER = LogUtils.getLogger();

    public RPGEffects(IEventBus modEventBus, ModContainer modContainer) {
        Effects.register(modEventBus);

        if (!FMLEnvironment.dist.isClient()) return;

        ClientConfigHandler.register(modContainer);
    }
}
