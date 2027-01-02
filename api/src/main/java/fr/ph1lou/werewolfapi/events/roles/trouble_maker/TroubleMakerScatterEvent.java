package fr.ph1lou.werewolfapi.events.roles.trouble_maker;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsPlayer;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;

/**
 * Le Trublion disperse volontairement les autres joueurs sur la carte.
 * La dispersion automatique à sa mort est signalée par {@link TroubleMakerDeathEvent}.
 * Annulé, il garde son pouvoir.
 */
@StatisticsEvent(key = "werewolf.trouble_maker_scatter")
public class TroubleMakerScatterEvent extends GameEvent implements CancellableEvent {

    private final IPlayerWW playerWW;
    private boolean cancel = false;

    public TroubleMakerScatterEvent(IPlayerWW playerWW) {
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
