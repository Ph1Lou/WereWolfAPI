package fr.ph1lou.werewolfapi.events.roles.twin;

import fr.ph1lou.werewolfapi.annotations.SpyEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsExtraInfo;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

@StatisticsEvent(key = "werewolf.twin_role")
@SpyEvent
public class TwinRoleEvent extends SelectionEvent {

    public TwinRoleEvent(IPlayerWW playerWW, IPlayerWW targetWW) {
        super(playerWW, targetWW);
    }

    @StatisticsExtraInfo
    public String getExtraInfo() {
        return getTargetWW().getRole().getDisplayRole();
    }
}

