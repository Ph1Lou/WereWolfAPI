package fr.ph1lou.werewolfapi.events.werewolf;

import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.GameEvent;

public class WereWolfCanSpeakInChatEvent extends GameEvent {

    private final IPlayerWW playerWW;
    private boolean canSpeak = false;

    public WereWolfCanSpeakInChatEvent(IPlayerWW playerWW) {
        this.playerWW = playerWW;
    }

    public IPlayerWW getPlayerWW() {
        return playerWW;
    }

    public boolean canSpeak() {
        return canSpeak;
    }

    public void setCanSpeak(boolean canSpeak) {
        this.canSpeak = canSpeak;
    }
}

