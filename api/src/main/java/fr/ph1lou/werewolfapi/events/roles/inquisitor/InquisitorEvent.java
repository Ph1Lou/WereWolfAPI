package fr.ph1lou.werewolfapi.events.roles.inquisitor;

import fr.ph1lou.werewolfapi.annotations.TellableStoryEvent;
import fr.ph1lou.werewolfapi.basekeys.RoleBase;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

@StatisticsEvent(key = "werewolf.inquisitor_event")
@TellableStoryEvent(roleKey = RoleBase.INQUISITOR, key = "werewolf.tellable_story.inquisitor")
public class InquisitorEvent extends SelectionEvent {

    public InquisitorEvent(IPlayerWW sourceWW, IPlayerWW targetWW) {
        super(sourceWW, targetWW);
    }

}
