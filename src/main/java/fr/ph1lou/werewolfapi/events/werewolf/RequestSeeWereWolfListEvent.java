package fr.ph1lou.werewolfapi.events.werewolf;

import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.GameEvent;

public class RequestSeeWereWolfListEvent extends GameEvent {

    private final IPlayerWW playerWW;
    private boolean accept = false;

    public RequestSeeWereWolfListEvent(IPlayerWW playerWW) {
        this.playerWW = playerWW;
    }

    public IPlayerWW getPlayerWW() {
        return playerWW;
    }

    public boolean isAccept() {
        return accept;
    }

    public void setAccept(boolean accept) {
        this.accept = accept;
    }
}