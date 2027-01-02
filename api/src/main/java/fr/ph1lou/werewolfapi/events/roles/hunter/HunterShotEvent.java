package fr.ph1lou.werewolfapi.events.roles.hunter;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

@StatisticsEvent(key = "werewolf.hunter_shoot_event")
public class HunterShotEvent extends SelectionEvent {

    public HunterShotEvent(IPlayerWW sourceWW, IPlayerWW targetWW) {
        super(sourceWW, targetWW);
    }

}
