package fr.ph1lou.werewolfapi.events.roles.remulusremus;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

@StatisticsEvent(key = "werewolf.romulusremus_mother_death")
public class MotherDeathEvent extends SelectionEvent {

    public MotherDeathEvent(IPlayerWW mother, IPlayerWW target) {
        super(mother, target);

    }

}

