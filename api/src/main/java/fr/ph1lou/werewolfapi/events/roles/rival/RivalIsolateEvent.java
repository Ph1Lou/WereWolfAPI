package fr.ph1lou.werewolfapi.events.roles.rival;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

/**
 * Le Rival isole un Amoureux, qui ne peut plus donner ni recevoir de vie.
 * Annulé, l'utilisation n'est pas décomptée.
 */
@StatisticsEvent(key = "werewolf.rival_isolate")
public class RivalIsolateEvent extends SelectionEvent {

    public RivalIsolateEvent(IPlayerWW playerWW, IPlayerWW targetWW) {
        super(playerWW, targetWW);
    }

}
