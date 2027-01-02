package fr.ph1lou.werewolfapi.events.game.vote;

import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;

import java.util.List;

public class MultiVoteResultEvent extends GameEvent implements CancellableEvent {

    private final List<IPlayerWW> playerWW;
    private boolean cancel = false;

    public MultiVoteResultEvent(List<IPlayerWW> playerWW) {
        this.playerWW = playerWW;
    }

    public List<IPlayerWW> getPlayerWW() {
        return playerWW;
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
