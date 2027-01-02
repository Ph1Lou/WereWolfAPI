package fr.ph1lou.werewolfapi.events.roles.angel;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

@StatisticsEvent(key = "werewolf.fallen_angel_kill_target")
public class FallenAngelTargetDeathEvent extends SelectionEvent {

    public FallenAngelTargetDeathEvent(IPlayerWW playerWW, IPlayerWW targetWW) {
        super(playerWW, targetWW);

    }

}

