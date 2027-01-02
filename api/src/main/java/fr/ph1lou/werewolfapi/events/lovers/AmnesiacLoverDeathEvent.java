package fr.ph1lou.werewolfapi.events.lovers;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsPlayer;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsTarget;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.GameEvent;
import org.jetbrains.annotations.NotNull;

@StatisticsEvent(key = "werewolf.amnesiac_lover_death")
public class AmnesiacLoverDeathEvent extends GameEvent {

    private final IPlayerWW playerWW1;
    private final IPlayerWW playerWW2;

    public AmnesiacLoverDeathEvent(@NotNull IPlayerWW playerWW1, @NotNull IPlayerWW playerWW2) {
        this.playerWW1 = playerWW1;
        this.playerWW2 = playerWW2;
    }

    @StatisticsPlayer
    public IPlayerWW getPlayerWW1() {
        return playerWW1;
    }

    @StatisticsTarget
    public IPlayerWW getPlayerWW2() {
        return playerWW2;
    }

}
