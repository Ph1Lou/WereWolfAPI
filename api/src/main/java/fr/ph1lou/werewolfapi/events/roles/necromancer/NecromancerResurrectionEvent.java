package fr.ph1lou.werewolfapi.events.roles.necromancer;

import fr.ph1lou.werewolfapi.annotations.TellableStoryEvent;
import fr.ph1lou.werewolfapi.basekeys.RoleBase;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsTarget;
import fr.ph1lou.werewolfapi.events.game.life_cycle.ResurrectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

@StatisticsEvent(key = "werewolf.necromancer_event")
@TellableStoryEvent(roleKey = RoleBase.NECROMANCER, key = "werewolf.tellable_story.necromancer_resurrection")
public class NecromancerResurrectionEvent extends ResurrectionEvent {

    private final IPlayerWW targetWW;

    public NecromancerResurrectionEvent(IPlayerWW playerWW, IPlayerWW targetWW) {
        super(playerWW);
        this.targetWW = targetWW;
    }

    @StatisticsTarget
    public IPlayerWW getTargetWW() {
        return targetWW;
    }
}