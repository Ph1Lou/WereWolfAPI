package fr.ph1lou.werewolfapi.events.game.honor;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsTargets;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;

import java.util.Set;

/**
 * Des joueurs vont être sanctionnés pour avoir joué dans un groupe trop grand.
 * L'ensemble peut être modifié, par exemple pour épargner un joueur.
 */
@StatisticsEvent(key = "werewolf.oversized_group")
public class OversizedGroupEvent extends GameEvent implements CancellableEvent {

    private final Set<IPlayerWW> playersWW;
    private boolean cancel = false;

    public OversizedGroupEvent(Set<IPlayerWW> playersWW) {
        this.playersWW = playersWW;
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
