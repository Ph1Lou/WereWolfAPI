package fr.ph1lou.werewolfapi.events.roles.spy;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsExtraInt;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

@StatisticsEvent(key = "werewolf.spy_result_event")
public class SpyResultEvent extends SelectionEvent {

    private final int actions;

    public SpyResultEvent(IPlayerWW playerWW, IPlayerWW target, int actions) {
        super(playerWW, target);
        this.actions = actions;
    }

    @StatisticsExtraInt
    public int getActionsNumber() {
        return actions;
    }
}

