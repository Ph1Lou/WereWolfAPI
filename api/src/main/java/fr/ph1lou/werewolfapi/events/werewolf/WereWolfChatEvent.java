package fr.ph1lou.werewolfapi.events.werewolf;

import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

public class WereWolfChatEvent extends SelectionEvent {

    private final String message;

    public WereWolfChatEvent(IPlayerWW playerWW, IPlayerWW target, String message) {
        super(playerWW, target);
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}

