package fr.ph1lou.werewolfapi.events.elections;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

@StatisticsEvent(key = "werewolf.elections.mayor_golden_apple")
public class MayorGoldenAppleEvent extends SelectionEvent {

    public MayorGoldenAppleEvent(IPlayerWW playerWW, IPlayerWW targetWW) {
        super(playerWW, targetWW);
    }

}
