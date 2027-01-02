package fr.ph1lou.werewolfapi.events.roles.succubus;

import fr.ph1lou.werewolfapi.annotations.TellableStoryEvent;
import fr.ph1lou.werewolfapi.basekeys.RoleBase;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

@StatisticsEvent(key = "werewolf.begin_charm")
@TellableStoryEvent(roleKey = RoleBase.SUCCUBUS, key = "werewolf.tellable_story.begin_charm")
public class BeginCharmEvent extends SelectionEvent {

    public BeginCharmEvent(IPlayerWW playerWW, IPlayerWW targetWW) {
        super(playerWW, targetWW);
    }

}

