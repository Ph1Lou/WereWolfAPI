package fr.ph1lou.werewolfapi.events.werewolf;

import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;

public class WereWolfKillEvent extends GameEvent implements CancellableEvent {

    private final IPlayerWW werewolfWW;
    private final IPlayerWW victimWW;
    private boolean cancel = false;

    public WereWolfKillEvent(IPlayerWW werewolfWW, IPlayerWW victimWW) {
        this.werewolfWW = werewolfWW;
        this.victimWW = victimWW;
    }

    @Override
    public boolean isCancelled() {
        return cancel;
    }

    @Override
    public void setCancelled(boolean b) {
        cancel = b;
    }

    public IPlayerWW getWerewolf() {
        return this.werewolfWW;
    }

    public IPlayerWW getVictimWW() {
        return this.victimWW;
    }

}
