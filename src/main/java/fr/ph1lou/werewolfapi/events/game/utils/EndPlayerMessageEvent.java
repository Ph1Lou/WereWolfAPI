package fr.ph1lou.werewolfapi.events.game.utils;

import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.GameEvent;

public class EndPlayerMessageEvent extends GameEvent {

    private final IPlayerWW playerWW;
    private StringBuilder endMessage;

    public EndPlayerMessageEvent(IPlayerWW playerWW, StringBuilder endMessage) {
        this.playerWW = playerWW;
        this.endMessage = endMessage;
    }

    public IPlayerWW getPlayerWW() {
        return playerWW;
    }

    public StringBuilder getEndMessage() {
        return endMessage;
    }

    public void setEndMessage(StringBuilder endMessage) {
        this.endMessage = endMessage;
    }
}

