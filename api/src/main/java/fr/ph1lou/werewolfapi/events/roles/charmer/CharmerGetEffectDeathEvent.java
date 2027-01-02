package fr.ph1lou.werewolfapi.events.roles.charmer;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsPlayer;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsTargets;
import fr.ph1lou.werewolfapi.lovers.ILover;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;

import java.util.HashSet;
import java.util.Set;

@StatisticsEvent(key = "werewolf.charmer_get_effect")
public class CharmerGetEffectDeathEvent extends GameEvent implements CancellableEvent {

    private final IPlayerWW playerWW;

    private final ILover lover;

    private boolean cancel = false;

    public CharmerGetEffectDeathEvent(IPlayerWW playerWW, ILover lover) {
        this.playerWW = playerWW;
        this.lover = lover;
    }

    @StatisticsPlayer
    public IPlayerWW getPlayerWW() {
        return playerWW;
    }

    public ILover getLover() {
        return lover;
    }

    @Override
    public boolean isCancelled() {
        return this.cancel;
    }

    @Override
    public void setCancelled(boolean cancel) {
        this.cancel = cancel;
    }

    @StatisticsTargets
    public Set<IPlayerWW> getTargets() {
        return new HashSet<>(this.getLover().getLovers());
    }
}
