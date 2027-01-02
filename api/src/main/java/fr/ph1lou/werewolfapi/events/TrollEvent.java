package fr.ph1lou.werewolfapi.events;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsExtraInfo;
import fr.ph1lou.werewolfapi.platform.GameEvent;

@StatisticsEvent(key = "werewolf.troll")
public class TrollEvent extends GameEvent {

    private final String key;

    public TrollEvent(String key) {
        this.key = key;
    }

    @StatisticsExtraInfo
    public String getTrollKey() {
        return this.key;
    }

}