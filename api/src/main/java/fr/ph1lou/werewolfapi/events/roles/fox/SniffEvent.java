package fr.ph1lou.werewolfapi.events.roles.fox;

import fr.ph1lou.werewolfapi.annotations.SpyEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsExtraInfo;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

@StatisticsEvent(key = "werewolf.sniff")
@SpyEvent
public class SniffEvent extends SelectionEvent {

    private boolean isWereWolf;

    public SniffEvent(IPlayerWW playerWW, IPlayerWW targetWW, boolean isWereWolf) {
        super(playerWW, targetWW);
        this.isWereWolf = isWereWolf;
    }

    public boolean isWereWolf() {
        return isWereWolf;
    }

    public void setWereWolf(boolean wereWolf) {
        isWereWolf = wereWolf;
    }

    @StatisticsExtraInfo
    public String getExtraInfo() {
        return isWereWolf() ? "werewolf.roles.fox.werewolf" : "werewolf.roles.fox.not_werewolf";
    }
}