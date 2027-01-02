package fr.ph1lou.werewolfapi.events.roles.witch;

import fr.ph1lou.werewolfapi.annotations.TellableStoryEvent;
import fr.ph1lou.werewolfapi.basekeys.RoleBase;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

@StatisticsEvent(key = "werewolf.witch_curse")
@TellableStoryEvent(roleKey = RoleBase.WITCH, key = "werewolf.tellable_story.witch_curse")
public class WitchCurseEvent extends SelectionEvent {

    public WitchCurseEvent(IPlayerWW playerWW, IPlayerWW targetWW) {
        super(playerWW, targetWW);
    }

}
