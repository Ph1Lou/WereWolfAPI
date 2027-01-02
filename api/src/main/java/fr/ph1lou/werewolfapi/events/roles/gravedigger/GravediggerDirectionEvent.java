package fr.ph1lou.werewolfapi.events.roles.gravedigger;

import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;

/**
 * @author havwila
 */

public class GravediggerDirectionEvent extends GameEvent implements CancellableEvent {

    private final IPlayerWW sourceWW;
    private final IPlayerWW targetWW;
    private boolean cancelled;
    private double angle;

    public GravediggerDirectionEvent(double angle, IPlayerWW sourceWW, IPlayerWW targetWW) {
        this.angle = angle;
        this.sourceWW = sourceWW;
        this.targetWW = targetWW;
    }

    @Override
    public boolean isCancelled() {
        return cancelled;
    }

    @Override
    public void setCancelled(boolean b) {
        cancelled = b;
    }

    public double getAngle() {
        return angle;
    }

    public void setAngle(double angle) {
        this.angle = angle;
    }

    public IPlayerWW getSourceWW() {
        return sourceWW;
    }

    public IPlayerWW getTargetWW() {
        return targetWW;
    }
}
