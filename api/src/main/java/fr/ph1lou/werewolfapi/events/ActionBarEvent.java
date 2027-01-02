package fr.ph1lou.werewolfapi.events;

import fr.ph1lou.werewolfapi.platform.GameEvent;

import java.util.UUID;

public class ActionBarEvent extends GameEvent {

    private final UUID playerUUID;
    private final StringBuilder actionBar = new StringBuilder();

    public ActionBarEvent(UUID playerUUID) {
        this.playerUUID = playerUUID;
    }

    public UUID getPlayerUUID() {
        return playerUUID;
    }

    public StringBuilder getActionBar() {
        return actionBar;
    }
}

