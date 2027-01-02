package fr.ph1lou.werewolfapi.events.werewolf;

import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.player.utils.Formatter;
import fr.ph1lou.werewolfapi.platform.GameEvent;

import java.util.ArrayList;
import java.util.List;

public class WereWolfChatPrefixEvent extends GameEvent {

    private final IPlayerWW playerWW;
    private final IPlayerWW requester;
    private final List<Formatter> formatters = new ArrayList<>();
    private String prefix = "werewolf.commands.player.ww_chat.prefix";

    public WereWolfChatPrefixEvent(IPlayerWW playerWW, IPlayerWW requester) {
        this.playerWW = playerWW;
        this.requester = requester;
    }

    public IPlayerWW getPlayerWW() {
        return this.playerWW;
    }

    public IPlayerWW getRequester() {
        return this.requester;
    }

    public String getPrefix() {
        return prefix;
    }

    public void setPrefix(String prefix) {
        this.prefix = prefix;
    }

    public List<? extends Formatter> getFormatters() {
        return this.formatters;
    }

    public void addFormatter(Formatter formatter) {
        this.formatters.add(formatter);
    }
}
