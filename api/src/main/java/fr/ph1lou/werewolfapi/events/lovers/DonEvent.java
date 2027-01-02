package fr.ph1lou.werewolfapi.events.lovers;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsExtraInt;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsPlayer;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsTarget;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;

@StatisticsEvent(key = "werewolf.don")
public class DonEvent extends GameEvent implements CancellableEvent {

    private final IPlayerWW playerWW;
    private final IPlayerWW receiverWW;
    private final int don;
    private boolean cancel = false;

    public DonEvent(IPlayerWW playerWW, IPlayerWW receiverWW, int don) {
        this.playerWW = playerWW;
        this.receiverWW = receiverWW;
        this.don = don;
    }

    @StatisticsPlayer
    public IPlayerWW getPlayerWW() {
        return playerWW;
    }

    @StatisticsTarget
    public IPlayerWW getReceiverWW() {
        return receiverWW;
    }

    @StatisticsExtraInt
    public int getDon() {
        return don;
    }

    @Override
    public boolean isCancelled() {
        return cancel;
    }

    @Override
    public void setCancelled(boolean cancel) {
        this.cancel = cancel;
    }
}

