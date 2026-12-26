package dev.frankheijden.insights.listeners;

import dev.frankheijden.insights.api.InsightsPlugin;
import io.papermc.paper.event.entity.EntityBreakByEntityEvent;
import io.papermc.paper.event.entity.EntityBreakEvent;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Hanging;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;

public class PaperEntityBreakListener extends PaperEntityListener {

    public PaperEntityBreakListener(InsightsPlugin plugin) {
        super(plugin);
    }

    /**
     * Handles the EntityBreakEvent for Cushions.
     * Hanging entities also fire this event, but those are handled through the HangingBreakEvent.
     */
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onEntityBreak(EntityBreakEvent event) {
        Entity entity = event.getEntity();
        if (entity instanceof Hanging) return;

        Entity remover = event instanceof EntityBreakByEntityEvent byEntityEvent ? byEntityEvent.getRemover() : null;
        handleEntityBreak(entity, remover);
    }
}
