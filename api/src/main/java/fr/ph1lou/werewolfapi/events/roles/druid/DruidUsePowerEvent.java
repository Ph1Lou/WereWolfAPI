package fr.ph1lou.werewolfapi.events.roles.druid;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsExtraInt;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsPlayer;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsTargets;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@StatisticsEvent(key = "werewolf.druid_power")
public class DruidUsePowerEvent extends GameEvent implements CancellableEvent {

    private final IPlayerWW playerWW;
    private final int darkAura;
    private final List<IPlayerWW> playerWWs;
    private boolean cancel = false;

    public DruidUsePowerEvent(IPlayerWW playerWW, int darkAura, List<IPlayerWW> playerWWs) {
        this.playerWW = playerWW;
        this.darkAura = darkAura;
        this.playerWWs = playerWWs;
    }

    @StatisticsPlayer
    public IPlayerWW getPlayerWW() {
        return this.playerWW;
    }

    @StatisticsExtraInt
    public int getDarkAura() {
        return darkAura;
    }

    @Override
    public boolean isCancelled() {
        return cancel;
    }

    @Override
    public void setCancelled(boolean cancel) {
        this.cancel = cancel;
    }

    public List<IPlayerWW> getPlayerWWs() {
        return playerWWs;
    }

    @StatisticsTargets
    public Set<IPlayerWW> getTargets() {
        return new HashSet<>(playerWWs);
    }
}

