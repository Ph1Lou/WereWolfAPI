package fr.ph1lou.werewolfapi.events.roles.pyromane;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsPlayer;
import fr.ph1lou.werewolfapi.buildings.IBuilding;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;

/**
 * Le Pyromane piège un bâtiment, qui s'enflammera dès qu'un joueur y entrera.
 * Annulé, il garde son pouvoir.
 */
@StatisticsEvent(key = "werewolf.pyromane_trap")
public class PyromaneTrapEvent extends GameEvent implements CancellableEvent {

    private final IPlayerWW playerWW;
    private final IBuilding building;
    private boolean cancel = false;

    public PyromaneTrapEvent(IPlayerWW playerWW, IBuilding building) {
        this.playerWW = playerWW;
        this.building = building;
    }

    @StatisticsPlayer
    public IPlayerWW getPlayerWW() {
        return playerWW;
    }

    /**
     * @return le bâtiment piégé
     */
    public IBuilding getBuilding() {
        return building;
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
