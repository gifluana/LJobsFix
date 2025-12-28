package com.lunazstudios.ljobsfix;

import com.daqem.arc.registry.ArcRegistry;
import com.lunazstudios.ljobsfix.action.FishedLootEvents;
import com.lunazstudios.ljobsfix.action.LjobsfixActionTypes;
import com.lunazstudios.ljobsfix.reward.LjobsfixRewardTypes;
import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import org.slf4j.Logger;

@Mod(Ljobsfix.MOD_ID)
public class Ljobsfix {
    public static final String MOD_ID = "ljobsfix";
    private static final Logger LOGGER = LogUtils.getLogger();

    public Ljobsfix(IEventBus modEventBus, ModContainer modContainer) {
        ArcRegistry.init();
        LjobsfixActionTypes.init();
        modEventBus.addListener(this::commonSetup);

        NeoForge.EVENT_BUS.register(new FishedLootEvents());
        NeoForge.EVENT_BUS.register(this);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        LjobsfixRewardTypes.init();
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {

    }
}
