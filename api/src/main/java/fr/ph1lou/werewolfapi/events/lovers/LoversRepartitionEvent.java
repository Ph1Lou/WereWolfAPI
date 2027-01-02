package fr.ph1lou.werewolfapi.events.lovers;

import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;

public class LoversRepartitionEvent extends GameEvent implements CancellableEvent {

    private boolean cancel = false;

    @Override
    public boolean isCancelled() {
        return this.cancel;
    }

    @Override
    public void setCancelled(boolean cancel) {
        this.cancel = cancel;
    }
}