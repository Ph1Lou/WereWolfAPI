package fr.ph1lou.werewolfapi.events.game.permissions;

import fr.ph1lou.werewolfapi.platform.GameEvent;

import java.util.UUID;

public class ModeratorEvent extends GameEvent {

    private final UUID playerUUID;
    private boolean isModerator;

    public ModeratorEvent(UUID playerUUID, boolean isModerator) {
        this.playerUUID = playerUUID;
        this.isModerator = isModerator;
    }

    public UUID getPlayerUUID() {
        return playerUUID;
    }

    public boolean isModerator() {
        return isModerator;
    }

    public void setModerator(boolean b) {
        this.isModerator = b;
    }
}