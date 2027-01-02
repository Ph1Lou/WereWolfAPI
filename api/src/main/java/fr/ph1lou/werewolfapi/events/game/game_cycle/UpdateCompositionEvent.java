package fr.ph1lou.werewolfapi.events.game.game_cycle;

import fr.ph1lou.werewolfapi.enums.UpdateCompositionReason;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;

public class UpdateCompositionEvent extends GameEvent implements CancellableEvent {

    private final UpdateCompositionReason reason;

    private final IPlayerWW playerWW;
    private final String key;
    private final int modifier;
    private boolean cancel = true;

    public UpdateCompositionEvent(IPlayerWW playerWW, String key, UpdateCompositionReason reason, int modifier) {
        this.playerWW = playerWW;
        this.key = key;
        this.reason = reason;
        this.modifier = modifier;
    }

    public int getModifier() {
        return this.modifier;
    }

    @Override
    public boolean isCancelled() {
        return this.cancel;
    }

    @Override
    public void setCancelled(boolean cancel) {
        this.cancel = cancel;
    }

    public UpdateCompositionReason getReason() {
        return reason;
    }

    public String getKey() {
        return key;
    }

    public IPlayerWW getPlayerWW() {
        return playerWW;
    }
}