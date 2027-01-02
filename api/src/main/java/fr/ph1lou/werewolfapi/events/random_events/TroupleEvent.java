package fr.ph1lou.werewolfapi.events.random_events;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsPlayer;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsTargets;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;

import java.util.Set;

@StatisticsEvent(key = "werewolf.trouple_event")
public class TroupleEvent extends GameEvent implements CancellableEvent {

    private final Set<IPlayerWW> playersUUID;
    private final IPlayerWW playerWW;
    private boolean cancel = false;

    public TroupleEvent(IPlayerWW playerWW, Set<IPlayerWW> playerWWS) {
        this.playerWW = playerWW;
        this.playersUUID = playerWWS;
    }

    @StatisticsTargets
    public Set<IPlayerWW> getPlayerWWs() {
        return playersUUID;
    }

    @StatisticsPlayer
    public IPlayerWW getPlayerWW() {
        return playerWW;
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

