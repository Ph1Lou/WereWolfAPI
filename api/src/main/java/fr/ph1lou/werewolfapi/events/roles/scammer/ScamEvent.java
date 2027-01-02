package fr.ph1lou.werewolfapi.events.roles.scammer;

import fr.ph1lou.werewolfapi.annotations.TellableStoryEvent;
import fr.ph1lou.werewolfapi.basekeys.RoleBase;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

@StatisticsEvent(key = "werewolf.scam_event")
@TellableStoryEvent(roleKey = RoleBase.SCAMMER, key = "werewolf.tellable_story.scam")
public class ScamEvent extends SelectionEvent {

    public ScamEvent(IPlayerWW playerWW, IPlayerWW targetWW) {
        super(playerWW, targetWW);
    }

}
