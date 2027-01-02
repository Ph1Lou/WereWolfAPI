package fr.ph1lou.werewolfapi.events;

import fr.ph1lou.werewolfapi.enums.TextColor;
import fr.ph1lou.werewolfapi.platform.GameEvent;

import java.util.UUID;

public class UpdatePlayerNameTagEvent extends GameEvent {

    private final UUID playerUUID;
    private final UUID targetUUID;
    private boolean tabVisibility = true;
    private TextColor chatColor = TextColor.WHITE;
    private String prefix;
    private String suffix = "";
    private boolean visibility = true;

    public UpdatePlayerNameTagEvent(UUID playerUUID, UUID targetUUID, String prefix) {
        this.playerUUID = playerUUID;
        this.targetUUID = targetUUID;
        this.prefix = prefix;
    }

    public UUID getPlayerUUID() {
        return playerUUID;
    }

    public String getPrefix() {
        return prefix;
    }

    public void setPrefix(String prefix) {
        this.prefix = prefix;
    }

    public String getSuffix() {
        return suffix;
    }

    public void setSuffix(String suffix) {
        this.suffix = suffix;
    }

    public boolean isVisibility() {
        return visibility;
    }

    public void setVisibility(boolean visibility) {
        this.visibility = visibility;
    }

    public boolean isTabVisibility() {
        return tabVisibility;
    }

    public void setTabVisibility(boolean tabVisibility) {
        this.tabVisibility = tabVisibility;
    }

    public UUID getTargetUUID() {
        return targetUUID;
    }

    public TextColor getChatColor() {
        return chatColor;
    }

    public void setChatColor(TextColor chatColor) {
        this.chatColor = chatColor;
    }
}

