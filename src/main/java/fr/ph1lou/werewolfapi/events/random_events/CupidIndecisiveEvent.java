package fr.ph1lou.werewolfapi.events.random_events;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;

/**
 * Le Cupidon Indécis inverse la façon dont le couple est choisi : par Cupidon ou au hasard.
 * Annulé, la configuration reste la même.
 */
@StatisticsEvent(key = "werewolf.cupid_indecisive")
public class CupidIndecisiveEvent extends GameEvent implements CancellableEvent {

    private boolean cancel = false;

    @Override
    public boolean isCancelled() {
        return cancel;
    }

    @Override
    public void setCancelled(boolean cancel) {
        this.cancel = cancel;
    }
}
