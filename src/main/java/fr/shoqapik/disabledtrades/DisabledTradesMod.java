package fr.shoqapik.disabledtrades;

import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import org.slf4j.Logger;

@Mod(DisabledTradesMod.MODID)
public class DisabledTradesMod {

    public static final String MODID = "disabledtrades";
    private static final Logger LOGGER = LogUtils.getLogger();

    public DisabledTradesMod(IEventBus modEventBus) {
        // Both events are on the GAME bus in NeoForge 1.21.1
        NeoForge.EVENT_BUS.register(new TradesEventHandler());
        NeoForge.EVENT_BUS.register(new InteractEventHandler());

        LOGGER.info("[DisabledTrades] Mod initialized.");
    }
}
