package fr.ph1lou.werewolfapi.events.random_events;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;

/**
 * Le Coup de foudre : les Amoureux se découvrent en se croisant.
 * Annulé, la configuration reste la même.
 */
@StatisticsEvent(key = "werewolf.love_at_first_sight")
public class LoveAtFirstSightEvent extends GameEvent implements CancellableEvent {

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
