package fr.ph1lou.werewolfapi.events.game.honor;

import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;

public class HonorChangeEvent extends GameEvent implements CancellableEvent {

    private final IPlayerWW playerWW;
    private final int oldHonor;
    private boolean cancel = false;

    public HonorChangeEvent(IPlayerWW playerWW, int oldHonor) {
        this.playerWW = playerWW;
        this.oldHonor = oldHonor;
    }

    public IPlayerWW getPlayerWW() {
        return playerWW;
    }

    public int getOldHonor() {
        return oldHonor;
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
