package fr.ph1lou.werewolfapi.events.random_events;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;

import java.util.Set;

@StatisticsEvent(key = "werewolf.night_assembly_end_event")
public class NightAssemblyEndEvent extends GameEvent implements CancellableEvent {

    private final Set<IPlayerWW> voters;
    private boolean cancel = false;

    public NightAssemblyEndEvent(Set<IPlayerWW> voters) {
        this.voters = voters;
    }

    @Override
    public boolean isCancelled() {
        return cancel;
    }

    @Override
    public void setCancelled(boolean cancel) {
        this.cancel = cancel;
    }

    public Set<IPlayerWW> getVoters() {
        return voters;
    }
}
