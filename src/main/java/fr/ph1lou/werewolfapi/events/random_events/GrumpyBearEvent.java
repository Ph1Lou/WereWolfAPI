package fr.ph1lou.werewolfapi.events.random_events;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsExtraInt;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsPlayer;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

/**
 * L'Ours mal léché change le nombre de grognements du Montreur d'Ours.
 * Annulé, l'Ours grogne normalement.
 */
@StatisticsEvent(key = "werewolf.poorly_groomed_bear")
public class GrumpyBearEvent extends Event implements Cancellable {

    private static final HandlerList HANDLERS_LIST = new HandlerList();
    private final IPlayerWW playerWW;
    private final int modifier;
    private boolean cancel = false;

    public GrumpyBearEvent(IPlayerWW playerWW, int modifier) {
        this.playerWW = playerWW;
        this.modifier = modifier;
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
