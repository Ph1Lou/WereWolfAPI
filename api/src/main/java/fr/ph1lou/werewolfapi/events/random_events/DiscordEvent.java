package fr.ph1lou.werewolfapi.events.random_events;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsTargets;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;

import java.util.Set;

@StatisticsEvent(key = "werewolf.discord")
public class DiscordEvent extends GameEvent implements CancellableEvent {

    private final Set<IPlayerWW> playerWWs;
    private boolean cancel = false;

    public DiscordEvent(Set<IPlayerWW> playerWWs) {
        this.playerWWs = playerWWs;
    }

    @Override
    public boolean isCancelled() {
        return cancel;
    }

    @Override
    public void setCancelled(boolean cancel) {
        this.cancel = cancel;
    }

    @StatisticsTargets
    public Set<IPlayerWW> getPlayerWWs() {
        return playerWWs;
    }
}

