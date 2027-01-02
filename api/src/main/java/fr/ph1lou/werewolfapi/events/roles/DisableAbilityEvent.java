package fr.ph1lou.werewolfapi.events.roles;

import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;

public class DisableAbilityEvent extends GameEvent implements CancellableEvent {

    private final IPlayerWW targetWW;
    private final boolean disable;
    private boolean cancelled = false;

    /**
     * @param targetWW Affected player
     * @param disable  True if target's ability is to be disabled, false if it is to be enabled
     */
    public DisableAbilityEvent(IPlayerWW targetWW, boolean disable) {
        this.targetWW = targetWW;
        this.disable = disable;
    }

    @Override
    public boolean isCancelled() {
        return cancelled;
    }

    @Override
    public void setCancelled(boolean b) {
        cancelled = b;
    }

    public IPlayerWW getTargetPlayer() {
        return targetWW;
    }

    /**
     * @return True if target's ability is to be disabled, false if it is to be enabled
     */
    public boolean isDisableMode() {
        return disable;
    }
}
