package fr.shoqapik.disabledtrades;

import net.minecraft.world.entity.npc.Villager;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

public class InteractEventHandler {

    @SubscribeEvent
    public void onPlayerInteractMob(PlayerInteractEvent.EntityInteract event) {
        if (event.getTarget() instanceof Villager) {
            event.setCanceled(true);
        }
    }
}
