package fr.ph1lou.werewolfapi.events.werewolf;

import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.GameEvent;

public class RequestStrengthRateEvent extends GameEvent {

    private final IPlayerWW playerWW;
    private int strengthRate;

    public RequestStrengthRateEvent(IPlayerWW playerWW, int strengthRate) {
        this.playerWW = playerWW;
        this.strengthRate = strengthRate;
    }

    public IPlayerWW getPlayerWW() {
        return playerWW;
    }

    public int getStrengthRate() {
        return this.strengthRate;
    }

    public void setStrengthRate(int strengthRate) {
        this.strengthRate = strengthRate;
    }
}

