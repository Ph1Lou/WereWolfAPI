package fr.ph1lou.werewolfapi.events.roles.librarian;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsExtraInfo;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

@StatisticsEvent(key = "werewolf.give_back_book")
public class LibrarianGiveBackEvent extends SelectionEvent {

    private String info;

    public LibrarianGiveBackEvent(IPlayerWW playerWW, IPlayerWW targetWW, String info) {
        super(playerWW, targetWW);
        this.info = info;
    }

    @StatisticsExtraInfo
    public String getInfo() {
        return info;
    }

    public void setInfo(String info) {
        this.info = info;
    }

}