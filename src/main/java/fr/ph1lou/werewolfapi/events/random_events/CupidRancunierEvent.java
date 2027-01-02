package fr.ph1lou.werewolfapi.events.random_events;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsPlayer;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;

/**
 * Le couple de Cupidon est mort : il devient Rancunier et doit gagner seul.
 * Annulé, il garde son camp.
 */
@StatisticsEvent(key = "werewolf.cupid_rancunier")
public class CupidRancunierEvent extends GameEvent implements CancellableEvent {

    private final IPlayerWW playerWW;
    private boolean cancel = false;

    public CupidRancunierEvent(IPlayerWW playerWW) {
        this.playerWW = playerWW;
    }

    @StatisticsPlayer
    public IPlayerWW getPlayerWW() {
        return playerWW;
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
