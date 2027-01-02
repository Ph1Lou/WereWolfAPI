package fr.ph1lou.werewolfapi.events.roles.servitor;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

/**
 * @author Héphaïsto
 * Event called when a master kill a servitor for the first time, the master is now definitive
 */

@StatisticsEvent(key = "werewolf.servitor_definitive_master")
public class ServitorDefinitiveMasterEvent extends SelectionEvent {
    public ServitorDefinitiveMasterEvent(IPlayerWW servitor, IPlayerWW master) {
        super(servitor, master);
    }

}
