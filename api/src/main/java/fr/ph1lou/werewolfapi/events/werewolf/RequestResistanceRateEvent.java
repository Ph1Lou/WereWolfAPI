package fr.ph1lou.werewolfapi.events.werewolf;

import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.GameEvent;

/**
 * Appelé quand un joueur qui a l'effet Résistance est frappé par un autre joueur.
 * Permet de réduire le taux (Résistance 0.5) ou de l'augmenter pour ce joueur.
 */
public class RequestResistanceRateEvent extends GameEvent {

    private final IPlayerWW playerWW;
    private int resistanceRate;

    public RequestResistanceRateEvent(IPlayerWW playerWW, int resistanceRate) {
        this.playerWW = playerWW;
        this.resistanceRate = resistanceRate;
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

