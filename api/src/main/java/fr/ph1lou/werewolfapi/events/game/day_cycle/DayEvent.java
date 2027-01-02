package fr.ph1lou.werewolfapi.events.game.day_cycle;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsExtraInt;
import fr.ph1lou.werewolfapi.platform.GameEvent;

@StatisticsEvent(key = "werewolf.day")
public class DayEvent extends GameEvent {

    private final int number;

    public DayEvent(int number) {
        this.number = number;
    }

    @StatisticsExtraInt
    public int getNumber() {
        return number;
    }
}
