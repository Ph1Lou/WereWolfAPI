package fr.ph1lou.werewolfapi.events.roles.sister;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsPlayer;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsTargets;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;
import org.jetbrains.annotations.Nullable;

import java.util.Set;

@StatisticsEvent(key = "werewolf.sister_death")
public class SisterDeathEvent extends GameEvent implements CancellableEvent {

    private final IPlayerWW sister;
    private final Set<IPlayerWW> allSisters;
    private final IPlayerWW killer;
    private boolean cancel = false;

    public SisterDeathEvent(IPlayerWW sister, Set<IPlayerWW> allSisters, IPlayerWW killer) {
        this.sister = sister;
        this.allSisters = allSisters;
        this.killer = killer;
    }

    @StatisticsPlayer
    public IPlayerWW getSister() {
        return sister;
    }

    @StatisticsTargets
    public Set<IPlayerWW> getAllSisters() {
        return allSisters;
    }

    @Nullable
    public IPlayerWW getKiller() {
        return killer;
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

