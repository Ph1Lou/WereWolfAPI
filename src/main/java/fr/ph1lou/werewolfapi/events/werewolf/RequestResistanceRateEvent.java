package fr.ph1lou.werewolfapi.events.werewolf;

import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

/**
 * Appelé quand un joueur qui a l'effet Résistance est frappé par un autre joueur.
 * Permet de réduire le taux (Résistance 0.5) ou de l'augmenter pour ce joueur.
 */
public class RequestResistanceRateEvent extends Event {

    private static final HandlerList HANDLERS_LIST = new HandlerList();
    private final IPlayerWW playerWW;
    private int resistanceRate;

    public RequestResistanceRateEvent(IPlayerWW playerWW, int resistanceRate) {
        this.playerWW = playerWW;
        this.resistanceRate = resistanceRate;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS_LIST;
    }

    @NotNull
    @Override
    public HandlerList getHandlers() {
        return HANDLERS_LIST;
    }

    public IPlayerWW getPlayerWW() {
        return playerWW;
    }

    public int getResistanceRate() {
        return this.resistanceRate;
    }

    public void setResistanceRate(int resistanceRate) {
        this.resistanceRate = resistanceRate;
    }
}

