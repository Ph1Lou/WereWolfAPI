package fr.ph1lou.werewolfapi.events.roles.guard;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

@StatisticsEvent(key = "werewolf.guard_event")
public class GuardEvent extends SelectionEvent {

    public GuardEvent(IPlayerWW playerWW, IPlayerWW targetUUID) {
        super(playerWW, targetUUID);

    }

}

