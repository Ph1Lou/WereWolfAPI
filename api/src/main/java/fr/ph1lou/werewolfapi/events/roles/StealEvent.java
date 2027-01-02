package fr.ph1lou.werewolfapi.events.roles;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsExtraInfo;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

@StatisticsEvent(key = "werewolf.steal")
public class StealEvent extends SelectionEvent {

    private final String role;

    public StealEvent(IPlayerWW thiefWW, IPlayerWW playerWW, String role) {
        super(thiefWW, playerWW);
        this.role = role;
    }

    @StatisticsExtraInfo

    public String getRole() {
        return role;
    }
}
