package fr.ph1lou.werewolfapi.events.game.utils;

import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;

public class GoldenAppleParticleEvent extends GameEvent implements CancellableEvent {

    private final IPlayerWW playerWW;
    private boolean cancel = false;

    public GoldenAppleParticleEvent(IPlayerWW playerWW) {
        this.playerWW = playerWW;
    }

    public IPlayerWW getPlayerWW() {
        return playerWW;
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
