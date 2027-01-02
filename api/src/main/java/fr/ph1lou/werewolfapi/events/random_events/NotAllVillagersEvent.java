package fr.ph1lou.werewolfapi.events.random_events;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;

/**
 * Les Villageois spéciaux apparaissent comme de Simples Villageois à leur mort.
 * Annulé, leurs rôles restent visibles.
 */
@StatisticsEvent(key = "werewolf.not_all_villagers_event")
public class NotAllVillagersEvent extends GameEvent implements CancellableEvent {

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
