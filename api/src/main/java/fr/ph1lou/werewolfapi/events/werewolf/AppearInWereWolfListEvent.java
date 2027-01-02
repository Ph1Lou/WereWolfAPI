package fr.ph1lou.werewolfapi.events.werewolf;

import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

public class AppearInWereWolfListEvent extends SelectionEvent {

    private boolean appear = false;

    public AppearInWereWolfListEvent(IPlayerWW playerWW, IPlayerWW target) {
        super(playerWW, target);
    }

    public boolean isAppear() {
        return appear;
    }

    public void setAppear(boolean appear) {
        this.appear = appear;
    }
}