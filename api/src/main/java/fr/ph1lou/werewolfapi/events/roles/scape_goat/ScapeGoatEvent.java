package fr.ph1lou.werewolfapi.events.roles.scape_goat;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

@StatisticsEvent(key = "werewolf.scape_goat")
public class ScapeGoatEvent extends SelectionEvent {

    public ScapeGoatEvent(IPlayerWW playerWW, IPlayerWW target) {
        super(playerWW, target);

    }

}

