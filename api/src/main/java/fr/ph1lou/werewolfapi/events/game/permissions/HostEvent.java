package fr.ph1lou.werewolfapi.events.game.permissions;

import fr.ph1lou.werewolfapi.platform.GameEvent;

import java.util.UUID;

public class HostEvent extends GameEvent {

    private final UUID playerUUID;
    private boolean isHost;

    public HostEvent(UUID playerUUID, boolean isHost) {
        this.playerUUID = playerUUID;
        this.isHost = isHost;
    }

    public UUID getPlayerUUID() {
        return playerUUID;
    }

    public boolean isHost() {
        return isHost;
    }

    public void setHost(boolean b) {
        this.isHost = b;
    }
}