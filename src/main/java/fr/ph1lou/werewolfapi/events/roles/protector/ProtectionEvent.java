package fr.ph1lou.werewolfapi.events.roles.protector;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

@StatisticsEvent(key = "werewolf.protection")
public class ProtectionEvent extends SelectionEvent {

    public ProtectionEvent(IPlayerWW playerWW, IPlayerWW target) {
        super(playerWW, target);

    }

}

