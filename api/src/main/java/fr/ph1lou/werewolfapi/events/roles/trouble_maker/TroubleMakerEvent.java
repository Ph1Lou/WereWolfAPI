package fr.ph1lou.werewolfapi.events.roles.trouble_maker;

import fr.ph1lou.werewolfapi.annotations.TellableStoryEvent;
import fr.ph1lou.werewolfapi.basekeys.RoleBase;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

@StatisticsEvent(key = "werewolf.trouble")
@TellableStoryEvent(roleKey = RoleBase.TROUBLEMAKER, key = "werewolf.tellable_story.trouble_maker")
public class TroubleMakerEvent extends SelectionEvent {

    public TroubleMakerEvent(IPlayerWW playerWW, IPlayerWW targetWW) {
        super(playerWW, targetWW);
    }

}

