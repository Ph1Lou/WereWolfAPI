package fr.ph1lou.werewolfapi.events.werewolf;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsExtraInfo;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsPlayer;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.GameEvent;

@StatisticsEvent(key = "werewolf.werewolf_message")
public class WereWolfSiteChatEvent extends GameEvent {

    private final IPlayerWW playerWW;
    private final String message;

    public WereWolfSiteChatEvent(IPlayerWW playerWW, String message) {
        this.playerWW = playerWW;
        this.message = message;
    }

    @StatisticsPlayer
    public IPlayerWW getPlayerWW() {
        return this.playerWW;
    }

    @StatisticsExtraInfo
    public String getMessage() {
        return message;
    }
}
