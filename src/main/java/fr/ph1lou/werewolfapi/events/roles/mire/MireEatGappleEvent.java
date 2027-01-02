package fr.ph1lou.werewolfapi.events.roles.mire;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

@StatisticsEvent(key = "werewolf.mire_eat_gapple")
public class MireEatGappleEvent extends SelectionEvent {

    public MireEatGappleEvent(IPlayerWW playerWW, IPlayerWW selectionWW) {
        super(playerWW, selectionWW);
    }

}

