package fr.ph1lou.werewolfapi.events.roles.guard;

import fr.ph1lou.werewolfapi.annotations.TellableStoryEvent;
import fr.ph1lou.werewolfapi.basekeys.RoleBase;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

@StatisticsEvent(key = "werewolf.guard_resurrection")
@TellableStoryEvent(roleKey = RoleBase.GUARD, key = "werewolf.tellable_story.guard_resurrection")
public class GuardResurrectionEvent extends SelectionEvent {

    public GuardResurrectionEvent(IPlayerWW playerWW, IPlayerWW targetWW) {
        super(playerWW, targetWW);

    }

}