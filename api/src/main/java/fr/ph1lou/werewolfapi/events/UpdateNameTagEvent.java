package fr.ph1lou.werewolfapi.events;

import fr.ph1lou.werewolfapi.platform.OnlinePlayer;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.GameEvent;

import java.util.UUID;

public class UpdateNameTagEvent extends GameEvent {

    private final UUID uuid;

    public UpdateNameTagEvent(IPlayerWW playerWW) {
        this.uuid = playerWW.getUUID();
    }

    public UpdateNameTagEvent(OnlinePlayer player) {
        this.uuid = player.getUniqueId();
    }

    public UUID getUUID() {
        return this.uuid;
    }

}