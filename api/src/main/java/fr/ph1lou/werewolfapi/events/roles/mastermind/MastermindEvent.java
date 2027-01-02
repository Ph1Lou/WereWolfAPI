package fr.ph1lou.werewolfapi.events.roles.mastermind;

import fr.ph1lou.werewolfapi.annotations.TellableStoryEvent;
import fr.ph1lou.werewolfapi.basekeys.RoleBase;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

@StatisticsEvent(key = "werewolf.mastermind_event")
@TellableStoryEvent(roleKey = RoleBase.MASTERMIND, key = "werewolf.tellable_story.mastermind")
public class MastermindEvent extends SelectionEvent {

    public MastermindEvent(IPlayerWW playerWW, IPlayerWW target) {
        super(playerWW, target);

    }

}

