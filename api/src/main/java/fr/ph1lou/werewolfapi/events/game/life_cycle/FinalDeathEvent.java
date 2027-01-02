package fr.ph1lou.werewolfapi.events.game.life_cycle;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsTarget;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import org.jetbrains.annotations.Nullable;

import java.util.Set;

@StatisticsEvent(key = "werewolf.final_kill")
public class FinalDeathEvent extends FirstDeathEvent {

    public FinalDeathEvent(IPlayerWW playerWW, Set<IPlayerWW> lastStrikers) {
        super(playerWW, lastStrikers);
    }

    @Nullable
    @StatisticsTarget
    public IPlayerWW getTarget() {
        return getPlayerWW().getLastKiller().isPresent() ?
                getPlayerWW().getLastKiller().get() : null;
    }
}
