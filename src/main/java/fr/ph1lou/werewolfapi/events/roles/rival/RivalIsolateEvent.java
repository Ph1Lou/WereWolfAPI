package fr.ph1lou.werewolfapi.events.roles.rival;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

/**
 * Le Rival isole un Amoureux, qui ne peut plus donner ni recevoir de vie.
 * Annulé, l'utilisation n'est pas décomptée.
 */
@StatisticsEvent(key = "werewolf.rival_isolate")
public class RivalIsolateEvent extends SelectionEvent {

    private static final HandlerList HANDLERS_LIST = new HandlerList();

    public RivalIsolateEvent(IPlayerWW playerWW, IPlayerWW targetWW) {
        super(playerWW, targetWW);
    }

    public static HandlerList getHandlerList() {
        return HANDLERS_LIST;
    }

    @NotNull
    @Override
    public HandlerList getHandlers() {
        return HANDLERS_LIST;
    }
}
