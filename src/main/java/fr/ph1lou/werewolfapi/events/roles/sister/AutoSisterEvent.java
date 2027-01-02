package fr.ph1lou.werewolfapi.events.roles.sister;

import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

/**
 * Le moment où les Sœurs se découvrent. Chacune déclenche alors un {@link SisterRevealEvent}.
 */
public class AutoSisterEvent extends Event {

    private static final HandlerList HANDLERS_LIST = new HandlerList();

    public static HandlerList getHandlerList() {
        return HANDLERS_LIST;
    }

    @NotNull
    @Override
    public HandlerList getHandlers() {
        return HANDLERS_LIST;
    }

}