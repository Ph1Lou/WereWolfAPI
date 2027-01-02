package fr.ph1lou.werewolfapi.events.roles.sister;

import fr.ph1lou.werewolfapi.annotations.SpyEvent;
import fr.ph1lou.werewolfapi.annotations.TellableStoryEvent;
import fr.ph1lou.werewolfapi.basekeys.RoleBase;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsExtraInfo;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

@StatisticsEvent(key = "werewolf.sister_role_name")
@TellableStoryEvent(roleKey = RoleBase.SISTER, key = "werewolf.tellable_story.sister_see_role")
@SpyEvent
public class SisterSeeRoleEvent extends SelectionEvent {

    public SisterSeeRoleEvent(IPlayerWW playerWW, IPlayerWW targetWW) {
        super(playerWW, targetWW);
    }

    @StatisticsExtraInfo
    public String getExtraInfo() {
        return getTargetWW() == null ? "pve" :
                getTargetWW().getRole().getKey();
    }

}

