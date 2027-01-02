package fr.ph1lou.werewolfapi.events.roles.innkeeper;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsExtraInt;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

@StatisticsEvent(key = "werewolf.innkeeper.meet")
public class InnkeeperInfoMeetEvent extends SelectionEvent {

    private final int number;

    public InnkeeperInfoMeetEvent(IPlayerWW playerWW, IPlayerWW target, int number) {
        super(playerWW, target);
        this.number = number;
    }

    @StatisticsExtraInt
    public int getNumber() {
        return number;
    }
}
