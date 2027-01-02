package fr.ph1lou.werewolfapi.events.roles.charmer;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

@StatisticsEvent(key = "werewolf.charmer_charmed")
public class CharmerEvent extends SelectionEvent {

    public CharmerEvent(IPlayerWW playerWW, IPlayerWW charmerWW) {
        super(playerWW, charmerWW);
    }

}