package fr.ph1lou.werewolfapi.events.random_events;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

@StatisticsEvent(key = "werewolf.random_events.vaccination")
public class VaccinationEvent extends SelectionEvent {
    public VaccinationEvent(IPlayerWW infectFatherWW, IPlayerWW vaccinatedPlayerWW) {
        super(infectFatherWW, vaccinatedPlayerWW);
    }

}
