package fr.ph1lou.werewolfapi.events.random_events;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import org.bukkit.Location;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

/**
 * Le Gri-gri d'immunité apparaît dans le coffre d'un bureau de vote.
 * {@link GriGriSpawnEvent} marque seulement la fin du minuteur : les bureaux peuvent apparaître plus tard.
 * Annulé, il n'apparaît pas.
 */
@StatisticsEvent(key = "werewolf.gri_gri_appear")
public class GriGriAppearEvent extends Event implements Cancellable {

    private static final HandlerList HANDLERS_LIST = new HandlerList();
    private final Location location;
    private boolean cancel = false;

    public GriGriAppearEvent(Location location) {
        this.location = location;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS_LIST;
    }

    @NotNull
    @Override
    public HandlerList getHandlers() {
        return HANDLERS_LIST;
    }

    /**
     * @return la position du coffre
     */
    public Location getLocation() {
        return location;
    }

    @Override
    public boolean isCancelled() {
        return cancel;
    }

    @Override
    public void setCancelled(boolean cancel) {
        this.cancel = cancel;
    }
}
