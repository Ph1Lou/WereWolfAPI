package fr.ph1lou.werewolfapi.events.roles.vaudouiste;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

@StatisticsEvent(key = "werewolf.voodoo_create_doll_event")
public class VoodooCreateDollEvent extends SelectionEvent {

    public VoodooCreateDollEvent(IPlayerWW playerWW, IPlayerWW targetWW) {
        super(playerWW, targetWW);
    }

}
