package fr.ph1lou.werewolfapi.events.game.actionablestory;

import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;

public class ActionableStoryEvent extends GameEvent implements CancellableEvent {

    private final IPlayerWW player;
    private final String event;
    private boolean cancel = false;

    public ActionableStoryEvent(IPlayerWW player, String event) {
        this.player = player;
        this.event = event;
    }

    public IPlayerWW getPlayer() {
        return player;
    }

    @Override
    public boolean isCancelled() {
        return this.cancel;
    }

    @Override
    public void setCancelled(boolean cancel) {
        this.cancel = cancel;
    }

    public String getEvent() {
        return event;
    }
}