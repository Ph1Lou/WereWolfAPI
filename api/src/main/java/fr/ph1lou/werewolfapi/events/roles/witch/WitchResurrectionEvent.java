package fr.ph1lou.werewolfapi.events.roles.witch;

import fr.ph1lou.werewolfapi.annotations.TellableStoryEvent;
import fr.ph1lou.werewolfapi.basekeys.RoleBase;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

@StatisticsEvent(key = "werewolf.witch_revive")
@TellableStoryEvent(roleKey = RoleBase.WITCH, key = "werewolf.tellable_story.witch_resurrection")
public class WitchResurrectionEvent extends SelectionEvent {

    public WitchResurrectionEvent(IPlayerWW playerWW, IPlayerWW targetWW) {
        super(playerWW, targetWW);

    }

}