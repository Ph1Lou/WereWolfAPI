package fr.ph1lou.werewolfapi.events.werewolf;

import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.platform.Position;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

public class WereWolfHowlingEvent extends SelectionEvent {

    private final Position position;

    private int duration = 60 * 20;

    public WereWolfHowlingEvent(IPlayerWW playerWW, IPlayerWW target, Position position) {
        super(playerWW, target);
        this.position = position;
    }

    public Position getPosition() {
        return position;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }
}

