package fr.ph1lou.werewolfapi.events.roles.pyromane;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsPlayer;
import fr.ph1lou.werewolfapi.buildings.IBuilding;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

/**
 * Le Pyromane piège un bâtiment, qui s'enflammera dès qu'un joueur y entrera.
 * Annulé, il garde son pouvoir.
 */
@StatisticsEvent(key = "werewolf.pyromane_trap")
public class PyromaneTrapEvent extends Event implements Cancellable {

    private static final HandlerList HANDLERS_LIST = new HandlerList();
    private final IPlayerWW playerWW;
    private final IBuilding building;
    private boolean cancel = false;

    public PyromaneTrapEvent(IPlayerWW playerWW, IBuilding building) {
        this.playerWW = playerWW;
        this.building = building;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS_LIST;
    }

    @NotNull
    @Override
    public HandlerList getHandlers() {
        return HANDLERS_LIST;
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
