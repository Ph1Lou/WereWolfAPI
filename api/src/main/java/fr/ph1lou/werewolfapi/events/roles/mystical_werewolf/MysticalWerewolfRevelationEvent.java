package fr.ph1lou.werewolfapi.events.roles.mystical_werewolf;

import fr.ph1lou.werewolfapi.annotations.SpyEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsExtraInfo;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

@StatisticsEvent(key = "werewolf.mystical_reveal")
@SpyEvent
public class MysticalWerewolfRevelationEvent extends SelectionEvent {

    public MysticalWerewolfRevelationEvent(IPlayerWW playerWW, IPlayerWW targetWW) {
        super(playerWW, targetWW);
    }

    @StatisticsExtraInfo
    public String getExtraInfo() {
        return getTargetWW().getRole().getDisplayRole();
    }
}

