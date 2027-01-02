package fr.ph1lou.werewolfapi.events.roles;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsPlayer;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsTarget;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;

public class SelectionEvent extends GameEvent implements CancellableEvent {

    private final IPlayerWW playerWW;
    private final IPlayerWW targetWW;
    private boolean cancel = false;

    public SelectionEvent(IPlayerWW playerWW, IPlayerWW targetWW) {
        this.playerWW = playerWW;
        this.targetWW = targetWW;
    }

    @StatisticsPlayer
    public final IPlayerWW getPlayerWW() {
        return this.playerWW;
    }

    @StatisticsTarget
    public final IPlayerWW getTargetWW() {
        return targetWW;
    }

    @Override
    public boolean isCancelled() {
        return cancel;
    }

    @Override
    public void setCancelled(boolean b) {
        this.cancel = b;
    }
}

