package fr.ph1lou.werewolfapi.events.roles.will_o_the_wisp;

import fr.ph1lou.werewolfapi.annotations.SpyEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsExtraInfo;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

@StatisticsEvent(key = "werewolf.will_o_the_wisp_recover_role")
@SpyEvent
public class WillOTheWispRecoverRoleEvent extends SelectionEvent {

    private String key;

    public WillOTheWispRecoverRoleEvent(IPlayerWW playerWW, IPlayerWW targetWW, String key) {
        super(playerWW, targetWW);
        this.key = key;
    }

    @StatisticsExtraInfo
    public String getRoleKey() {
        return key;
    }

    public void setRoleKey(String key) {
        this.key = key;
    }

}

