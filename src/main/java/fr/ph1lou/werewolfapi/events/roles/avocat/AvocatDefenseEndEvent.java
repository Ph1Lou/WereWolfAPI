package fr.ph1lou.werewolfapi.events.roles.avocat;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsExtraInt;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsPlayer;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsTarget;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.GameEvent;

@StatisticsEvent(key = "werewolf.avocat_defense_end")
public class AvocatDefenseEndEvent extends GameEvent {

    private final IPlayerWW playerWW;
    private final IPlayerWW targetWW;
    private final int honorAmount;

    public AvocatDefenseEndEvent(IPlayerWW playerWW, IPlayerWW targetWW, int honorAmount) {
        this.playerWW = playerWW;
        this.targetWW = targetWW;
        this.honorAmount = honorAmount;
    }

    @StatisticsPlayer
    public IPlayerWW getPlayerWW() {
        return playerWW;
    }

    @StatisticsTarget
    public IPlayerWW getTargetWW() {
        return targetWW;
    }

    @StatisticsExtraInt
    public int getHonorAmount() {
        return honorAmount;
    }

}
