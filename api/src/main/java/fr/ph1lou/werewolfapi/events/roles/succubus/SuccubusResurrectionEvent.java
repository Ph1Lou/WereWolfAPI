package fr.ph1lou.werewolfapi.events.roles.succubus;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsTarget;
import fr.ph1lou.werewolfapi.events.game.life_cycle.ResurrectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

@StatisticsEvent(key = "werewolf.succubus_resurrection")
public class SuccubusResurrectionEvent extends ResurrectionEvent {

    private final IPlayerWW targetWW;

    public SuccubusResurrectionEvent(IPlayerWW playerWW, IPlayerWW targetWW) {
        super(playerWW);
        this.targetWW = targetWW;
    }

    @StatisticsTarget
    public IPlayerWW getTargetWW() {
        return targetWW;
    }
}