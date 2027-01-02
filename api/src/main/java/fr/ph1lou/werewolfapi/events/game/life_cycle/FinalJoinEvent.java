package fr.ph1lou.werewolfapi.events.game.life_cycle;

import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.GameEvent;

public class FinalJoinEvent extends GameEvent {

    private final IPlayerWW playerWW;

    public FinalJoinEvent(IPlayerWW playerWW) {
        this.playerWW = playerWW;
    }

    public IPlayerWW getPlayerWW() {
        return playerWW;
    }

}