package fr.ph1lou.werewolfapi.events.random_events;

import fr.ph1lou.werewolfapi.platform.Position;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;

/**
 * Le Gri-gri d'immunité apparaît dans le coffre d'un bureau de vote.
 * {@link GriGriSpawnEvent} marque seulement la fin du minuteur : les bureaux peuvent apparaître plus tard.
 * Annulé, il n'apparaît pas.
 */
@StatisticsEvent(key = "werewolf.gri_gri_appear")
public class GriGriAppearEvent extends GameEvent implements CancellableEvent {

    private final Position position;
    private boolean cancel = false;

    public GriGriAppearEvent(Position position) {
        this.position = position;
    }

    /**
     * @return la position du coffre
     */
    public Position getPosition() {
        return position;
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
