package fr.ph1lou.werewolfapi.events.roles.flute_player;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

@StatisticsEvent(key = "werewolf.enchanted")
public class EnchantedEvent extends SelectionEvent {
    public EnchantedEvent(IPlayerWW playerWW, IPlayerWW playerWW1) {
        super(playerWW, playerWW1);
    }

}

