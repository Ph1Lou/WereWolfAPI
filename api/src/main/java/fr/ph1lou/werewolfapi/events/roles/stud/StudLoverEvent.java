package fr.ph1lou.werewolfapi.events.roles.stud;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

@StatisticsEvent(key = "werewolf.stud_lover")
public class StudLoverEvent extends SelectionEvent {

    public StudLoverEvent(IPlayerWW playerWW, IPlayerWW targetWW) {
        super(playerWW, targetWW);
    }

}

