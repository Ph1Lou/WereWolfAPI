package fr.ph1lou.werewolfapi.events.roles.avenger_werewolf;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

/**
 * @deprecated Le Loup-Garou Vengeur gagne maintenant des cœurs pour chaque Loup-Garou mort, sans enregistrement.
 */
@Deprecated
@StatisticsEvent(key = "werewolf.avenger_list_register")
public class RegisterAvengerListEvent extends SelectionEvent {

    public RegisterAvengerListEvent(IPlayerWW playerWW, IPlayerWW targetWW) {
        super(playerWW, targetWW);
    }

}