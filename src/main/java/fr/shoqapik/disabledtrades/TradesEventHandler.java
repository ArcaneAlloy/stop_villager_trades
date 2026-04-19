package fr.shoqapik.disabledtrades;

import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.village.VillagerTradesEvent;

public class TradesEventHandler {

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void onVillagerTrades(VillagerTradesEvent event) {
        // Clear each trade list individually - do NOT call getTrades().clear()
        // as that breaks mods like neapolitan that expect the map keys to exist
        event.getTrades().forEach((level, list) -> list.clear());
    }
}
