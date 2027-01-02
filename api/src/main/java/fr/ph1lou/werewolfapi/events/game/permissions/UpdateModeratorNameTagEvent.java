package fr.ph1lou.werewolfapi.events.game.permissions;

import fr.ph1lou.werewolfapi.enums.TextColor;
import fr.ph1lou.werewolfapi.platform.GameEvent;

import java.util.UUID;

public class UpdateModeratorNameTagEvent extends GameEvent {

    private final UUID playerUUID;
    private TextColor prefix = TextColor.WHITE;
    private String suffix = "";

    public UpdateModeratorNameTagEvent(UUID playerUUID) {
        this.playerUUID = playerUUID;
    }

    public UUID getPlayerUUID() {
        return playerUUID;
    }

    public TextColor getPrefix() {
        return prefix;
    }

    public void setPrefix(TextColor prefix) {
        this.prefix = prefix;
    }

    public String getSuffix() {
        return suffix;
    }

    public void setSuffix(String suffix) {
        this.suffix = suffix;
    }

}

