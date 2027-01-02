package fr.ph1lou.werewolfapi.events.random_events;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsPlayer;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;

/**
 * Le Gri-gri d'immunité annule les votes contre le joueur qui le porte.
 * Annulé, le Gri-gri est gardé et les votes comptent.
 */
@StatisticsEvent(key = "werewolf.gri_gri_protect")
public class GriGriProtectEvent extends GameEvent implements CancellableEvent {

    private final IPlayerWW playerWW;
    private boolean cancel = false;

    public GriGriProtectEvent(IPlayerWW playerWW) {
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
