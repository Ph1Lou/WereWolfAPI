package fr.ph1lou.werewolfapi.events.game.honor;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsTargets;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

import java.util.Set;

/**
 * Des joueurs vont être sanctionnés pour avoir joué dans un groupe trop grand.
 * L'ensemble peut être modifié, par exemple pour épargner un joueur.
 */
@StatisticsEvent(key = "werewolf.oversized_group")
public class OversizedGroupEvent extends Event implements Cancellable {

    private static final HandlerList HANDLERS_LIST = new HandlerList();

    private final Set<IPlayerWW> playersWW;
    private boolean cancel = false;

    public OversizedGroupEvent(Set<IPlayerWW> playersWW) {
        this.playersWW = playersWW;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS_LIST;
    }

    @NotNull
    @Override
    public HandlerList getHandlers() {
        return HANDLERS_LIST;
    }

    @StatisticsTargets
    public Set<IPlayerWW> getPlayersWW() {
        return this.playersWW;
    }

    @Override
    public boolean isCancelled() {
        return this.cancel;
    }

    @Override
    public void setCancelled(boolean cancel) {
        this.cancel = cancel;
    }
}
