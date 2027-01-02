package fr.ph1lou.werewolfapi.events.werewolf;

import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.GameEvent;

public class WereWolfCanHowlingEvent extends GameEvent {

    private final IPlayerWW playerWW;

    private boolean canHowling = false;

    public WereWolfCanHowlingEvent(IPlayerWW playerWW) {
        this.playerWW = playerWW;
    }

    public IPlayerWW getPlayerWW() {
        return playerWW;
    }

    public boolean isCanHowling() {
        return canHowling;
    }

    public void setCanHowling(boolean canHowling) {
        this.canHowling = canHowling;
    }
}

