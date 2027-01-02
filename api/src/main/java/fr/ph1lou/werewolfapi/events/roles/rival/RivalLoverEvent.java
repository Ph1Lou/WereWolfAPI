package fr.ph1lou.werewolfapi.events.roles.rival;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

@StatisticsEvent(key = "werewolf.rival_lover")
public class RivalLoverEvent extends SelectionEvent {

    public RivalLoverEvent(IPlayerWW playerWW, IPlayerWW targetWW) {
        super(playerWW, targetWW);
    }

}

