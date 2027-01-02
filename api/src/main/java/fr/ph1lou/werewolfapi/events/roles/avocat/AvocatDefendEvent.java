package fr.ph1lou.werewolfapi.events.roles.avocat;

import fr.ph1lou.werewolfapi.annotations.TellableStoryEvent;
import fr.ph1lou.werewolfapi.basekeys.RoleBase;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

@TellableStoryEvent(roleKey = RoleBase.AVOCAT, key = "werewolf.tellable_story.avocat_defend")
@StatisticsEvent(key = "werewolf.avocat_defend")
public class AvocatDefendEvent extends SelectionEvent {

    public AvocatDefendEvent(IPlayerWW playerWW, IPlayerWW targetWW) {
        super(playerWW, targetWW);
    }

}
