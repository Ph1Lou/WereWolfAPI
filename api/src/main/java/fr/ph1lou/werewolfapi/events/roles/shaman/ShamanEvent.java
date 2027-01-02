package fr.ph1lou.werewolfapi.events.roles.shaman;

import fr.ph1lou.werewolfapi.annotations.TellableStoryEvent;
import fr.ph1lou.werewolfapi.basekeys.RoleBase;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

@StatisticsEvent(key = "werewolf.shaman")
@TellableStoryEvent(roleKey = RoleBase.SHAMAN, key = "werewolf.tellable_story.shaman")
public class ShamanEvent extends SelectionEvent {

    public ShamanEvent(IPlayerWW playerWW, IPlayerWW targetWW) {
        super(playerWW, targetWW);
    }

}
