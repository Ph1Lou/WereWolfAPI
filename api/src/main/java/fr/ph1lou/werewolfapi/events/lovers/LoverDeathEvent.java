package fr.ph1lou.werewolfapi.events.lovers;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsTargets;
import fr.ph1lou.werewolfapi.lovers.ILover;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.GameEvent;

import java.util.HashSet;
import java.util.Set;

@StatisticsEvent(key = "werewolf.lover_death")
public class LoverDeathEvent extends GameEvent {

    private final ILover lover;

    public LoverDeathEvent(ILover lover) {
        this.lover = lover;
    }

    public ILover getLover() {
        return this.lover;
    }

    @StatisticsTargets
    public Set<IPlayerWW> getTargets() {
        return new HashSet<>(this.lover.getLovers());
    }
}
