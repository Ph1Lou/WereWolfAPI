package fr.ph1lou.werewolfapi.events.random_events;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsExtraInt;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsPlayer;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;

/**
 * L'Ours mal léché change le nombre de grognements du Montreur d'Ours.
 * Annulé, l'Ours grogne normalement.
 */
@StatisticsEvent(key = "werewolf.poorly_groomed_bear")
public class GrumpyBearEvent extends GameEvent implements CancellableEvent {

    private final IPlayerWW playerWW;
    private final int modifier;
    private boolean cancel = false;

    public GrumpyBearEvent(IPlayerWW playerWW, int modifier) {
        this.playerWW = playerWW;
        this.modifier = modifier;
    }

    @StatisticsPlayer
    public IPlayerWW getPlayerWW() {
        return playerWW;
    }

    /**
     * @return 1 pour un grognement de plus, -1 pour un de moins
     */
    @StatisticsExtraInt
    public int getModifier() {
        return modifier;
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
