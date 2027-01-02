package fr.ph1lou.werewolfapi.events.roles.sister;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsPlayer;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsTargets;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;

import java.util.Set;

/**
 * Une Sœur découvre les autres Sœurs en vie.
 */
@StatisticsEvent(key = "werewolf.sister_reveal")
public class SisterRevealEvent extends GameEvent implements CancellableEvent {

    private final IPlayerWW playerWW;
    private final Set<IPlayerWW> sisters;
    private boolean cancel = false;

    public SisterRevealEvent(IPlayerWW playerWW, Set<IPlayerWW> sisters) {
        this.playerWW = playerWW;
        this.sisters = sisters;
    }

    @StatisticsPlayer
    public IPlayerWW getPlayerWW() {
        return this.playerWW;
    }

    @StatisticsTargets
    public Set<IPlayerWW> getSisters() {
        return sisters;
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

