package fr.ph1lou.werewolfapi.events.roles.charmer;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsExtraInfo;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

@StatisticsEvent(key = "werewolf.charmed_death_event")
public class CharmedDeathEvent extends SelectionEvent {

    private final boolean beforeCountDown;

    public CharmedDeathEvent(IPlayerWW playerWW, IPlayerWW charmerWW, boolean beforeCountDown) {
        super(playerWW, charmerWW);
        this.beforeCountDown = beforeCountDown;
    }

    public boolean isBeforeCountDown() {
        return this.beforeCountDown;
    }

    @StatisticsExtraInfo
    public String getExtraInfo() {
        return isBeforeCountDown() ? "werewolf.before_count_down" :
                "werewolf.after_count_down";
    }
}