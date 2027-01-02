package fr.ph1lou.werewolfapi.events.random_events;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsExtraInfo;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsPlayer;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;

@StatisticsEvent(key = "werewolf.rumors_write_event")
public class RumorsWriteEvent extends GameEvent implements CancellableEvent {

    private final IPlayerWW playerWW;
    private final String message;
    private boolean cancel = false;

    public RumorsWriteEvent(IPlayerWW playerWW, String message) {
        this.playerWW = playerWW;
        this.message = message;
    }

    @Override
    public boolean isCancelled() {
        return cancel;
    }

    @Override
    public void setCancelled(boolean cancel) {
        this.cancel = cancel;
    }

    @StatisticsPlayer
    public IPlayerWW getPlayerWW() {
        return playerWW;
    }

    @StatisticsExtraInfo
    public String getMessage() {
        return message;
    }
}
