package fr.ph1lou.werewolfapi.events.roles.infect_father_of_the_wolves;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

@StatisticsEvent(key = "werewolf.corruption_complete")
public class CorruptionCompleteEvent extends SelectionEvent {

    public CorruptionCompleteEvent(IPlayerWW playerWW, IPlayerWW targetWW) {
        super(playerWW, targetWW);
    }

}
