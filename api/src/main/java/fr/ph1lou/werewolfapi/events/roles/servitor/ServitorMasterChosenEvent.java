package fr.ph1lou.werewolfapi.events.roles.servitor;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

/**
 * @author Héphaïsto
 * Event called when the servitor master is selected
 */

@StatisticsEvent(key = "werewolf.servitor_master_chosen")
public class ServitorMasterChosenEvent extends SelectionEvent {

    public ServitorMasterChosenEvent(IPlayerWW servitor, IPlayerWW master) {
        super(servitor, master);
    }

}
