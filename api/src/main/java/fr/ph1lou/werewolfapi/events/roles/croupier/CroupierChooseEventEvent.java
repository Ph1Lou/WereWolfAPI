package fr.ph1lou.werewolfapi.events.roles.croupier;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

@StatisticsEvent(key = "werewolf.croupier_choose")
public class CroupierChooseEventEvent extends SelectionEvent {

    public CroupierChooseEventEvent(IPlayerWW playerWW, IPlayerWW targetUUID) {
        super(playerWW, targetUUID);

    }

}

